package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAchieveAdapter;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.headview.UserAchieveHeadView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.q;
import f.a.r;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class UserAchieveDialog extends BaseBottomDialogFragment {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4489g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4490h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f4491i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public NestedScrollView q;
    public SmartRefreshLayout r;
    public RecyclerView s;
    public UserAchieveAdapter t;
    public UserAchieveHeadView u;
    public UserEntity v;
    public String w;
    public String x;

    /* renamed from: f  reason: collision with root package name */
    public int f4488f = 1;
    public String y = "0";
    public boolean z = false;

    /* loaded from: classes2.dex */
    public class a implements UserAchieveHeadView.a {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.headview.UserAchieveHeadView.a
        public void a() {
            UserAchieveDialog.this.x = "1";
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum = 1;
            userAchieveDialog.a(userAchieveDialog.x, UserAchieveDialog.this.pageNum, false, true);
        }

        @Override // com.slzhibo.library.ui.view.headview.UserAchieveHeadView.a
        public void b() {
            UserAchieveDialog.this.x = "2";
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum = 1;
            userAchieveDialog.a(userAchieveDialog.x, UserAchieveDialog.this.pageNum, false, true);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            UserAchieveEntity userAchieveEntity = (UserAchieveEntity) baseQuickAdapter.getItem(i2);
            if (userAchieveEntity != null) {
                UserAchieveDialog.this.a(2);
                UserAchieveDialog.this.a(userAchieveEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements OnLoadMoreListener {
        public c() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            UserAchieveDialog userAchieveDialog = UserAchieveDialog.this;
            userAchieveDialog.pageNum++;
            userAchieveDialog.a(userAchieveDialog.x, UserAchieveDialog.this.pageNum, false, false);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<HttpResultPageModel<UserAchieveEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4495b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f4496c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, boolean z, boolean z2) {
            super(context);
            this.f4495b = z;
            this.f4496c = z2;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<UserAchieveEntity> httpResultPageModel) {
            List<UserAchieveEntity> list;
            if (httpResultPageModel != null && (list = httpResultPageModel.dataList) != null) {
                if (this.f4496c) {
                    UserAchieveDialog.this.t.setNewData(list);
                } else {
                    UserAchieveDialog.this.t.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(UserAchieveDialog.this.r, httpResultPageModel.isMorePage(), this.f4496c);
                UserAchieveDialog.this.a(1);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            UserAchieveDialog.this.t();
            if (!this.f4496c) {
                UserAchieveDialog.this.r.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            if (this.f4495b) {
                UserAchieveDialog.this.v();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<HttpResultPageModel<UserAchieveEntity>> {
        public e(UserAchieveDialog userAchieveDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.y = bundle.getString(ConstantUtils.RESULT_COUNT, "0");
        this.z = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.v = (UserEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        UserEntity userEntity = this.v;
        String str = "";
        this.w = userEntity == null ? str : userEntity.getUserId();
        UserEntity userEntity2 = this.v;
        if (userEntity2 != null) {
            str = TextUtils.isEmpty(userEntity2.getUserRole()) ? this.v.getRole() : this.v.getUserRole();
        }
        this.x = str;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        if (this.z) {
            return super.getDimAmount();
        }
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_achieve_ta_achieve_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4489g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.a(view2);
            }
        });
        this.u.setOnAchieveTagClickListener(new a());
        this.t.setOnItemClickListener(new b());
        this.f4490h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.b(view2);
            }
        });
        this.r.setOnLoadMoreListener(new c());
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserAchieveDialog.this.c(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4489g = (ImageView) view.findViewById(R$id.iv_close);
        this.f4490h = (ImageView) view.findViewById(R$id.iv_help);
        this.f4491i = (ImageView) view.findViewById(R$id.iv_detail_achieve);
        this.j = (ImageView) view.findViewById(R$id.iv_star_bg);
        this.k = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.l = (TextView) view.findViewById(R$id.tv_achieve_title);
        this.m = (TextView) view.findViewById(R$id.tv_activity_title);
        this.n = (TextView) view.findViewById(R$id.tv_activity_time);
        this.o = (TextView) view.findViewById(R$id.tv_loading);
        this.p = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.q = (NestedScrollView) view.findViewById(R$id.rl_achieve_detail_bg);
        this.r = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.s = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        UserAchieveHeadView userAchieveHeadView;
        super.onResume();
        if (!(this.v == null || (userAchieveHeadView = this.u) == null)) {
            userAchieveHeadView.a(AppUtils.isAnchor(this.x), this.v.getName(), this.v.getAvatar(), this.y);
        }
        this.pageNum = 1;
        a(this.x, this.pageNum, true, true);
    }

    public final void r() {
        UserAchieveHeadView userAchieveHeadView;
        this.u = new UserAchieveHeadView(this.mContext);
        this.t = new UserAchieveAdapter(R$layout.fq_item_grid_achieve_ta_achieve_view);
        this.s.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.s.setHasFixedSize(true);
        this.s.setAdapter(this.t);
        this.t.bindToRecyclerView(this.s);
        this.t.addHeaderView(this.u);
        if (this.v != null && (userAchieveHeadView = this.u) != null) {
            userAchieveHeadView.a(AppUtils.isAnchor(this.x), this.v.getName(), this.v.getAvatar(), this.y);
        }
    }

    public final void t() {
        this.p.setVisibility(0);
        this.o.setVisibility(4);
        this.r.setVisibility(4);
        this.q.setVisibility(4);
    }

    public final void v() {
        this.o.setVisibility(0);
        this.p.setVisibility(4);
        this.r.setVisibility(4);
        this.q.setVisibility(4);
    }

    public /* synthetic */ void b(View view) {
        CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_ACHIEVEMENT_DESC, getString(R$string.fq_achieve_rule_tips), true, 0.46d).show(getChildFragmentManager());
    }

    public /* synthetic */ void c(View view) {
        this.pageNum = 1;
        a(this.x, this.pageNum, true, true);
    }

    public static UserAchieveDialog a(UserEntity userEntity, String str) {
        UserAchieveDialog userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    public static UserAchieveDialog a(UserEntity userEntity, String str, boolean z) {
        UserAchieveDialog userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    public /* synthetic */ void a(View view) {
        if (this.f4488f == 1) {
            dismiss();
        } else {
            a(1);
        }
    }

    public final void a(String str, int i2, boolean z, boolean z2) {
        ApiRetrofit.getInstance().getApiService().getAchieveWallService(new RequestParams().getAchievementWallParams(this.w, str, i2)).c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new d(this.mContext, z, z2));
    }

    public final void a(int i2) {
        this.f4488f = i2;
        int i3 = 4;
        this.o.setVisibility(4);
        this.p.setVisibility(4);
        this.k.setVisibility(i2 == 1 ? 0 : 4);
        this.r.setVisibility(i2 == 1 ? 0 : 4);
        NestedScrollView nestedScrollView = this.q;
        if (i2 == 2) {
            i3 = 0;
        }
        nestedScrollView.setVisibility(i3);
        this.f4489g.setImageResource(i2 == 1 ? R$drawable.fq_ic_achieve_close_white : R$drawable.fq_ic_achieve_back_white);
        this.j.setImageResource(i2 == 1 ? R$drawable.fq_ic_achieve_star_bg : R$drawable.fq_ic_achieve_star_bg_2);
    }

    public final void a(UserAchieveEntity userAchieveEntity) {
        GlideUtils.loadImage(this.mContext, this.f4491i, userAchieveEntity.url);
        this.l.setText(userAchieveEntity.name);
        this.m.setText(userAchieveEntity.remark);
        if (userAchieveEntity.isForeverValid()) {
            this.n.setText(this.mContext.getString(R$string.fq_achieve_get_achieve_time_desc, userAchieveEntity.getCreateTime(), getString(R$string.fq_achieve_get_achieve_forever_valid)));
        } else {
            this.n.setText(this.mContext.getString(R$string.fq_achieve_get_achieve_time_desc, userAchieveEntity.getCreateTime(), getString(R$string.fq_achieve_get_achieve_valid_days, userAchieveEntity.getDays())));
        }
    }
}

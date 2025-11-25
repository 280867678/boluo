package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.LiveVipAdapter;
import com.slzhibo.library.ui.view.dialog.VipDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.VipEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.h;
import e.t.a.i.v;
import f.a.q;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class VipDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView f4536f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4537g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4538h;

    /* renamed from: i  reason: collision with root package name */
    public ProgressBar f4539i;
    public LinearLayout j;
    public LinearLayout k;
    public long l = 0;
    public int m = 2;
    public LiveVipAdapter n;
    public AnchorEntity o;
    public h p;

    /* loaded from: classes2.dex */
    public class a implements r<List<UserEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(List<UserEntity> list) {
            if (list != null) {
                VipDialog.this.n.setNewData(list);
                VipDialog.this.k.setVisibility(list.isEmpty() ? 8 : 0);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            VipDialog.this.d(false);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            VipDialog.this.d(false);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            VipDialog.this.d(true);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<List<UserEntity>> {
        public b(VipDialog vipDialog) {
        }
    }

    public final void d(boolean z) {
        int i2 = 0;
        this.f4539i.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.j;
        if (z) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.o = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.l = bundle.getLong(ConstantUtils.RESULT_COUNT, 0L);
        this.m = bundle.getInt(ConstantUtils.RESULT_FLAG, 2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.74d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_vip_top;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.n.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.p3
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                VipDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
        v.a().a(this.f4538h, 500, new v.c() { // from class: e.t.a.h.f.b.o3
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                VipDialog.this.a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4536f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f4537g = (TextView) view.findViewById(R$id.tv_vip_count);
        this.f4538h = (TextView) view.findViewById(R$id.tv_open);
        this.f4539i = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.j = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.k = (LinearLayout) view.findViewById(R$id.ll_footer_bg);
        this.f4537g.setText(getString(R$string.fq_vip_place_count, AppUtils.formatLiveVipCount(this.l)));
        this.f4538h.setText(AppUtils.isNobilityUser() ? R$string.fq_nobility_renewal_fee : R$string.fq_nobility_open);
        int i2 = 4;
        if (!AppUtils.isEnableNobility()) {
            this.f4538h.setVisibility(4);
        } else {
            TextView textView = this.f4538h;
            if (AppUtils.isAudienceLiveType(this.m)) {
                i2 = 0;
            }
            textView.setVisibility(i2);
        }
        r();
        t();
    }

    public final void r() {
        this.n = new LiveVipAdapter(R$layout.fq_item_list_vip);
        this.f4536f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4536f.setAdapter(this.n);
        this.n.bindToRecyclerView(this.f4536f);
        this.n.setEmptyView(new VipEmptyView(this.mContext));
    }

    public final void t() {
        AnchorEntity anchorEntity = this.o;
        if (anchorEntity != null) {
            ApiRetrofit.getInstance().getApiService().getVipSeatListService(new RequestParams().getVipSeatListParams(anchorEntity.liveId)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a());
        }
    }

    public final void v() {
        if (AppUtils.isAudienceLiveType(this.m)) {
            AppUtils.toNobilityOpenActivity(this.mContext, this.o);
        }
    }

    public static VipDialog a(AnchorEntity anchorEntity, long j, int i2, h hVar) {
        Bundle bundle = new Bundle();
        VipDialog vipDialog = new VipDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putLong(ConstantUtils.RESULT_COUNT, j);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i2);
        vipDialog.setArguments(bundle);
        vipDialog.a(hVar);
        return vipDialog;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        h hVar;
        UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i2);
        if (userEntity != null && (hVar = this.p) != null) {
            hVar.a(userEntity);
        }
    }

    public /* synthetic */ void a(Object obj) {
        v();
    }

    public void a(h hVar) {
        this.p = hVar;
    }
}

package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.adapter.AnchorGuardAdapter;
import com.slzhibo.library.ui.view.dialog.GuardListDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.emptyview.GuardListEmptyView;
import com.slzhibo.library.ui.view.headview.GuardListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import f.a.q;
import f.a.r;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class GuardListDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f4163b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f4164c;

    /* renamed from: d  reason: collision with root package name */
    public StateView f4165d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4166e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4167f;

    /* renamed from: g  reason: collision with root package name */
    public GuardListEmptyView f4168g;

    /* renamed from: h  reason: collision with root package name */
    public AnchorGuardAdapter f4169h;

    /* renamed from: i  reason: collision with root package name */
    public View.OnClickListener f4170i;
    public GuardListHeadView j;
    public int k = 1;
    public GuardItemEntity l;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            GuardListDialog.a(GuardListDialog.this);
            GuardListDialog.this.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            GuardListDialog.this.k = 1;
            GuardListDialog.this.a(true, false);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f4172a;

        public b(boolean z) {
            this.f4172a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                if (this.f4172a) {
                    GuardListDialog.this.j.a(httpResultPageModel.dataList);
                    if (httpResultPageModel.dataList.size() >= 1) {
                        if (NumberUtils.string2int(httpResultPageModel.dataList.get(0).contribution, 0) > 0) {
                            AnchorGuardAdapter anchorGuardAdapter = GuardListDialog.this.f4169h;
                            List<AnchorEntity> list = httpResultPageModel.dataList;
                            anchorGuardAdapter.setNewData(list.subList(1, list.size()));
                        } else {
                            GuardListDialog.this.f4169h.setNewData(httpResultPageModel.dataList);
                        }
                    }
                } else {
                    GuardListDialog.this.f4169h.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(GuardListDialog.this.f4163b, httpResultPageModel.isMorePage(), this.f4172a);
                GuardListDialog.this.c(httpResultPageModel.isNoEmptyData());
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!this.f4172a) {
                GuardListDialog.this.f4163b.finishLoadMore();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<HttpResultPageModel<AnchorEntity>> {
        public c(GuardListDialog guardListDialog) {
        }
    }

    private void setOpenGuardListener(View.OnClickListener onClickListener) {
        this.f4170i = onClickListener;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_anchor_guard;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4165d.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.f.b.j0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                GuardListDialog.this.t();
            }
        });
        this.f4163b.setOnRefreshLoadMoreListener(new a());
        this.f4166e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardListDialog.this.a(view2);
            }
        });
        this.f4167f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardListDialog.this.b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        GuardItemEntity guardItemEntity;
        this.l = (GuardItemEntity) getArguments().getParcelable("serItem");
        int argumentsInt = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.f4163b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f4164c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f4166e = (TextView) view.findViewById(R$id.tv_open);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.rl_continue_bg);
        TextView textView = (TextView) view.findViewById(R$id.tv_continue_tips);
        this.f4167f = (TextView) view.findViewById(R$id.tv_continue);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R$id.rl_open_bg);
        View findViewById = view.findViewById(R$id.v_divider);
        this.f4168g = (GuardListEmptyView) view.findViewById(R$id.empty_view);
        this.f4165d = StateView.a((ViewGroup) ((FrameLayout) view.findViewById(R$id.fl_content_view)));
        ((TextView) view.findViewById(R$id.tv_guard_num)).setText(q());
        r();
        a(true, true);
        findViewById.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        relativeLayout2.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        if (AppUtils.isAudienceLiveType(argumentsInt) && (guardItemEntity = this.l) != null) {
            if (TextUtils.equals(guardItemEntity.userGuardType, "0")) {
                relativeLayout.setVisibility(4);
                this.f4166e.setVisibility(0);
                return;
            }
            relativeLayout.setVisibility(0);
            this.f4166e.setVisibility(4);
            textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_guard_open_maturity_date_tips, a(this.l.userGuardType), this.l.userGuardExpireTime)));
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        setOpenGuardListener(null);
    }

    public final String q() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mContext.getString(R$string.fq_guard_anchor));
        stringBuffer.append("(");
        stringBuffer.append(this.l.anchorGuardCount);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public final void r() {
        this.j = new GuardListHeadView(this.mContext);
        this.f4164c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4169h = new AnchorGuardAdapter(R$layout.fq_item_list_anchor_guard);
        this.f4164c.setAdapter(this.f4169h);
        this.f4169h.bindToRecyclerView(this.f4164c);
        this.f4169h.addHeaderView(this.j);
    }

    public /* synthetic */ void t() {
        this.k = 1;
        a(true, true);
    }

    public static /* synthetic */ int a(GuardListDialog guardListDialog) {
        int i2 = guardListDialog.k;
        guardListDialog.k = i2 + 1;
        return i2;
    }

    public /* synthetic */ void b(View view) {
        if (this.f4170i != null) {
            dismiss();
            this.f4170i.onClick(view);
        }
    }

    public final void c(boolean z) {
        int i2 = 4;
        this.f4168g.setVisibility(z ? 4 : 0);
        RecyclerView recyclerView = this.f4164c;
        if (z) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
    }

    public static GuardListDialog a(int i2, GuardItemEntity guardItemEntity, View.OnClickListener onClickListener) {
        GuardListDialog guardListDialog = new GuardListDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("serItem", guardItemEntity);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i2);
        guardListDialog.setOpenGuardListener(onClickListener);
        guardListDialog.setArguments(bundle);
        return guardListDialog;
    }

    public /* synthetic */ void a(View view) {
        if (this.f4170i != null) {
            dismiss();
            this.f4170i.onClick(view);
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.l != null) {
            ApiRetrofit.getInstance().getApiService().getAnchorGuardListService(new RequestParams().getAnchorGuardListParams(this.l.anchorId, this.k)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new HttpRxObserver(this.mContext, new b(z), this.f4165d, z2));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String a(String str) {
        char c2;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return this.mContext.getString(R$string.fq_guard_week);
        }
        if (c2 != 1) {
            return c2 != 2 ? "" : this.mContext.getString(R$string.fq_guard_year);
        }
        return this.mContext.getString(R$string.fq_guard_month);
    }
}

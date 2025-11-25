package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.QMTaskListAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import f.a.r;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class QMTaskListDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4431f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4432g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4433h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f4434i;
    public RecyclerView j;
    public ImageView k;
    public SmartRefreshLayout l;
    public View m;
    public QMTaskListAdapter n;
    public QMTaskListAdapter o;
    public String p;
    public e.t.a.h.d.l q;
    public SureCancelDialog r;
    public f.a.y.b s;

    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<HttpResultPageModel<QMInteractTaskEntity>> {
        public a(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<Object> {
        public c(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4441b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f4442c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String str, ResultCallBack resultCallBack) {
            super(context);
            this.f4441b = str;
            this.f4442c = resultCallBack;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (TextUtils.equals(this.f4441b, ConstantUtils.QM_TASK_STATUS_204)) {
                QMTaskListDialog.this.dismiss();
            }
            ResultCallBack resultCallBack = this.f4442c;
            if (resultCallBack != null) {
                resultCallBack.onSuccess(obj);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            ResultCallBack resultCallBack = this.f4442c;
            if (resultCallBack != null) {
                resultCallBack.onError(i2, str);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<Object> {
        public e(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {
        public f(QMTaskListDialog qMTaskListDialog) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ QMInteractTaskEntity f4444b;

        public g(QMInteractTaskEntity qMInteractTaskEntity) {
            this.f4444b = qMInteractTaskEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMTaskListDialog.this.a(this.f4444b.id, ConstantUtils.QM_TASK_STATUS_204);
        }
    }

    /* loaded from: classes2.dex */
    public class h implements f.a.a0.e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4446b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f4447c;

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<Object> {

            /* renamed from: com.slzhibo.library.ui.view.dialog.QMTaskListDialog$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0031a implements ResultCallBack<Object> {
                public C0031a() {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    QMTaskListDialog.this.e(true);
                }
            }

            public a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                h hVar = h.this;
                QMTaskListDialog.this.a(hVar.f4446b, ConstantUtils.QM_TASK_STATUS_202, new C0031a());
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
            }
        }

        public h(String str, String str2) {
            this.f4446b = str;
            this.f4447c = str2;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (QMTaskListDialog.this.s != null) {
                QMTaskListDialog.this.a(this.f4446b, this.f4447c, new a());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMTaskListDialog.this.q != null) {
                QMTaskListDialog.this.q.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!QMTaskListDialog.this.f4432g.isSelected()) {
                QMTaskListDialog.this.d(true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!QMTaskListDialog.this.f4433h.isSelected()) {
                QMTaskListDialog.this.d(false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class l implements OnRefreshLoadMoreListener {
        public l() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            QMTaskListDialog qMTaskListDialog = QMTaskListDialog.this;
            qMTaskListDialog.pageNum++;
            qMTaskListDialog.e(false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            QMTaskListDialog.this.e(true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class m implements BaseQuickAdapter.OnItemChildClickListener {
        public m() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            int id = view.getId();
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null) {
                if (id == R$id.tv_refuse) {
                    QMTaskListDialog.this.a(false, ConstantUtils.QM_TASK_STATUS_202, i2, baseQuickAdapter, qMInteractTaskEntity);
                } else if (id == R$id.tv_accept) {
                    QMTaskListDialog.this.a(true, ConstantUtils.QM_TASK_STATUS_203, i2, baseQuickAdapter, qMInteractTaskEntity);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class n implements BaseQuickAdapter.OnItemChildClickListener {
        public n() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            String str;
            int id = view.getId();
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null && id == R$id.tv_status) {
                if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203)) {
                    str = ConstantUtils.QM_TASK_STATUS_204;
                } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204)) {
                    str = ConstantUtils.QM_TASK_STATUS_205;
                } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103)) {
                    str = ConstantUtils.QM_TASK_STATUS_104;
                } else {
                    str = TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) ? ConstantUtils.QM_TASK_STATUS_102 : "";
                }
                QMTaskListDialog.this.a(false, str, i2, baseQuickAdapter, qMInteractTaskEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class o extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public o(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }

        public void accept(List<QMInteractTaskEntity> list) {
            if (list != null) {
                QMTaskListDialog.this.o.setNewData(list);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class p extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public p(QMTaskListDialog qMTaskListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class q extends SimpleRxObserver<HttpResultPageModel<QMInteractTaskEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4458b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context, boolean z) {
            super(context);
            this.f4458b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<QMInteractTaskEntity> httpResultPageModel) {
            if (httpResultPageModel != null && httpResultPageModel.dataList != null) {
                if (this.f4458b) {
                    QMTaskListDialog.this.n.replaceData(httpResultPageModel.dataList);
                } else {
                    QMTaskListDialog.this.n.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(QMTaskListDialog.this.l, httpResultPageModel.isMorePage(), this.f4458b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            if (!this.f4458b) {
                QMTaskListDialog.this.l.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    public final boolean a(int i2) {
        return i2 == 200074 || i2 == 200006 || i2 == 200073 || i2 == 200503;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        dismissDialogFragment(this.r);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.p = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_task;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.k.setOnClickListener(new i());
        this.f4432g.setOnClickListener(new j());
        this.f4433h.setOnClickListener(new k());
        this.l.setOnRefreshLoadMoreListener(new l());
        this.n.setOnItemChildClickListener(new m());
        this.o.setOnItemChildClickListener(new n());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4431f = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f4432g = (TextView) view.findViewById(R$id.tv_selected);
        this.f4433h = (TextView) view.findViewById(R$id.tv_accepted);
        this.f4434i = (RecyclerView) view.findViewById(R$id.rv_selected_list);
        this.j = (RecyclerView) view.findViewById(R$id.rv_accepted_list);
        this.k = (ImageView) view.findViewById(R$id.iv_add);
        this.l = (SmartRefreshLayout) view.findViewById(R$id.refresh_selected_list);
        this.m = view.findViewById(R$id.rl_selected_list_bg);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f4431f, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        t();
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        d(true);
    }

    public final void r() {
        ((DefaultItemAnimator) this.j.getItemAnimator()).setSupportsChangeAnimations(false);
        this.j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.o = new QMTaskListAdapter(R$layout.fq_item_list_qm_task_detail);
        this.j.setAdapter(this.o);
        this.o.bindToRecyclerView(this.j);
        this.o.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    public final void t() {
        ((DefaultItemAnimator) this.f4434i.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f4434i.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.n = new QMTaskListAdapter(R$layout.fq_item_list_qm_task_detail);
        this.f4434i.setAdapter(this.n);
        this.n.bindToRecyclerView(this.f4434i);
        this.n.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().anchorAcceptedTaskListService(new RequestParams().getIntimateTaskListParams(this.p, "2")).c(new p(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((r) new o(this.mContext));
    }

    public final void w() {
        f.a.y.b bVar = this.s;
        if (bVar != null && !bVar.isDisposed()) {
            this.s.dispose();
            this.s = null;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4435b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ BaseQuickAdapter f4436c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f4437d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ QMInteractTaskEntity f4438e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f4439f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, boolean z, BaseQuickAdapter baseQuickAdapter, String str, QMInteractTaskEntity qMInteractTaskEntity, int i2) {
            super(context);
            this.f4435b = z;
            this.f4436c = baseQuickAdapter;
            this.f4437d = str;
            this.f4438e = qMInteractTaskEntity;
            this.f4439f = i2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
            if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_202) != false) goto L_0x0038;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
            if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_102) != false) goto L_0x0081;
         */
        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void accept(Object r8) {
            /*
                r7 = this;
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                r8.dismissLoadingDialog()
                com.slzhibo.library.utils.adapter.BaseQuickAdapter r8 = r7.f4436c
                boolean r8 = r8 instanceof com.slzhibo.library.ui.adapter.QMTaskListAdapter
                if (r8 == 0) goto L_0x00b2
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                android.widget.TextView r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.b(r8)
                boolean r8 = r8.isSelected()
                r0 = 0
                r1 = -1
                r2 = 1
                if (r8 == 0) goto L_0x004d
                java.lang.String r8 = r7.f4437d
                int r3 = r8.hashCode()
                switch(r3) {
                    case 49588: goto L_0x002e;
                    case 49589: goto L_0x0024;
                    default: goto L_0x0023;
                }
            L_0x0023:
                goto L_0x0037
            L_0x0024:
                java.lang.String r0 = "203"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0037
                r0 = 1
                goto L_0x0038
            L_0x002e:
                java.lang.String r3 = "202"
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L_0x0037
                goto L_0x0038
            L_0x0037:
                r0 = -1
            L_0x0038:
                if (r0 == 0) goto L_0x00b2
                if (r0 == r2) goto L_0x003e
                goto L_0x00b2
            L_0x003e:
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                int r0 = com.slzhibo.library.R$string.fq_qm_task_accept_success_tips
                r8.showToast(r0)
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                com.slzhibo.library.model.QMInteractTaskEntity r0 = r7.f4438e
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog.a(r8, r0)
                goto L_0x00b2
            L_0x004d:
                java.lang.String r8 = r7.f4437d
                int r3 = r8.hashCode()
                java.lang.String r4 = "204"
                r5 = 3
                r6 = 2
                switch(r3) {
                    case 48627: goto L_0x0077;
                    case 48629: goto L_0x006d;
                    case 49590: goto L_0x0065;
                    case 49591: goto L_0x005b;
                    default: goto L_0x005a;
                }
            L_0x005a:
                goto L_0x0080
            L_0x005b:
                java.lang.String r0 = "205"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0080
                r0 = 2
                goto L_0x0081
            L_0x0065:
                boolean r8 = r8.equals(r4)
                if (r8 == 0) goto L_0x0080
                r0 = 3
                goto L_0x0081
            L_0x006d:
                java.lang.String r0 = "104"
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L_0x0080
                r0 = 1
                goto L_0x0081
            L_0x0077:
                java.lang.String r3 = "102"
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L_0x0080
                goto L_0x0081
            L_0x0080:
                r0 = -1
            L_0x0081:
                if (r0 == 0) goto L_0x00b2
                if (r0 == r2) goto L_0x009b
                if (r0 == r6) goto L_0x009b
                if (r0 == r5) goto L_0x008a
                goto L_0x00b2
            L_0x008a:
                com.slzhibo.library.model.QMInteractTaskEntity r8 = r7.f4438e
                r8.status = r4
                com.slzhibo.library.utils.adapter.BaseQuickAdapter r0 = r7.f4436c
                int r1 = r7.f4439f
                r0.setData(r1, r8)
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                r8.dismiss()
                goto L_0x00b2
            L_0x009b:
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                e.t.a.h.d.l r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.a(r8)
                if (r8 == 0) goto L_0x00b2
                com.slzhibo.library.ui.view.dialog.QMTaskListDialog r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.this
                e.t.a.h.d.l r8 = com.slzhibo.library.ui.view.dialog.QMTaskListDialog.a(r8)
                com.slzhibo.library.model.QMInteractTaskEntity r0 = r7.f4438e
                java.lang.String r0 = r0.id
                java.lang.String r1 = r7.f4437d
                r8.a(r0, r1)
            L_0x00b2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.b.accept(java.lang.Object):void");
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            QMTaskListDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            if (this.f4435b) {
                QMTaskListDialog.this.showLoadingDialog(true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            QMTaskListDialog.this.dismissLoadingDialog();
            if (TextUtils.equals(this.f4437d, ConstantUtils.QM_TASK_STATUS_203) && QMTaskListDialog.this.a(i2)) {
                QMInteractTaskEntity qMInteractTaskEntity = this.f4438e;
                qMInteractTaskEntity.isStartTask = true;
                this.f4436c.setData(this.f4439f, qMInteractTaskEntity);
                QMTaskListDialog.this.b(this.f4438e.id, this.f4437d);
            }
            if (i2 == 200158 || i2 == 200159) {
                QMTaskListDialog.this.e(true);
            }
        }
    }

    public final void d(boolean z) {
        this.f4432g.setTextColor(ContextCompat.getColor(this.mContext, z ? R$color.fq_qm_primary : R$color.fq_qm_primary_light_2));
        int i2 = 0;
        this.f4432g.setBackgroundResource(z ? R$drawable.fq_qm_primary_btn_light : 0);
        this.f4433h.setTextColor(ContextCompat.getColor(this.mContext, !z ? R$color.fq_qm_primary : R$color.fq_qm_primary_light_2));
        this.f4433h.setBackgroundResource(!z ? R$drawable.fq_qm_primary_btn_light : 0);
        this.m.setVisibility(z ? 0 : 4);
        this.j.setVisibility(!z ? 0 : 4);
        this.f4432g.setSelected(z);
        this.f4433h.setSelected(!z);
        ImageView imageView = this.k;
        if (z) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        if (z) {
            e(true);
        } else {
            v();
        }
    }

    public final void e(boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        w();
        ApiRetrofit.getInstance().getApiService().anchorSelectTaskListService(new RequestParams().getIntimateTaskListParams(this.pageNum, this.p, "1")).c(new a(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((r) new q(this.mContext, z));
    }

    public final void b(String str, String str2) {
        this.s = f.a.m.e(10L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new h(str, str2));
    }

    public final void a(boolean z, String str, int i2, BaseQuickAdapter baseQuickAdapter, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.isEmpty(str)) {
            ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(qMInteractTaskEntity.id, str)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((r) new b(this.mContext, z, baseQuickAdapter, str, qMInteractTaskEntity, i2));
        }
    }

    public void a(String str, String str2) {
        a(str, str2, (ResultCallBack<Object>) null);
    }

    public void a(String str, String str2, ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(str, str2)).c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(this.mContext, str2, resultCallBack));
    }

    public final void a(QMInteractTaskEntity qMInteractTaskEntity) {
        this.r = SureCancelDialog.a(this.mContext.getString(R$string.fq_qm_task_start_tips, qMInteractTaskEntity.putName), qMInteractTaskEntity.taskName, this.mContext.getString(R$string.fq_qm_task_later_play_tips), this.mContext.getString(R$string.fq_qm_task_start_play_tips), R$color.fq_colorRed, new f(this), new g(qMInteractTaskEntity));
        this.r.show(getChildFragmentManager());
    }
}

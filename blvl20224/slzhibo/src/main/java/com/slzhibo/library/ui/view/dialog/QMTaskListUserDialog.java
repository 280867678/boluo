package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.ui.adapter.QMTaskListUserAdapter;
import com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import e.t.a.f.k;
import e.t.a.h.d.l;
import e.t.a.i.v;
import f.a.a0.h;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class QMTaskListUserDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4460f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f4461g;

    /* renamed from: h  reason: collision with root package name */
    public SmartRefreshLayout f4462h;

    /* renamed from: i  reason: collision with root package name */
    public QMTaskListUserAdapter f4463i;
    public String j;
    public l k;
    public QMInteractTaskEntity l;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            QMTaskListUserDialog qMTaskListUserDialog = QMTaskListUserDialog.this;
            qMTaskListUserDialog.pageNum++;
            qMTaskListUserDialog.d(false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemChildClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null && view.getId() == R$id.tv_status && QMTaskListUserDialog.this.k != null) {
                QMTaskListUserDialog.this.k.a(QMTaskListUserDialog.this.a(qMInteractTaskEntity));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<QMInteractTaskListEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskListEntity qMInteractTaskListEntity) {
            if (qMInteractTaskListEntity == null) {
                QMTaskListUserDialog.this.f4463i.setNewData(null);
            } else if (qMInteractTaskListEntity.intimateTaskList == null) {
                QMTaskListUserDialog.this.f4463i.setNewData(null);
            } else {
                QMTaskListUserDialog.this.f4463i.setNewData(qMInteractTaskListEntity.intimateTaskList);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<QMInteractTaskListEntity> {
        public d(QMTaskListUserDialog qMTaskListUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<Boolean> {
        public e(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            QMTaskListUserDialog.this.f4463i.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<Boolean> {
        public f() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            QMTaskListUserDialog.this.f4463i.notifyDataSetChanged();
        }
    }

    public final void d(boolean z) {
        ApiRetrofit.getInstance().getApiService().userTaskListService(new RequestParams().getLiveId(this.j)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.j = bundle.getString(ConstantUtils.RESULT_ID);
        this.l = (QMInteractTaskEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_task_user;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4462h.setOnRefreshLoadMoreListener(new a());
        this.f4463i.setOnItemChildClickListener(new b());
        v.a().a(view.findViewById(R$id.tv_send_invitation), 500, new v.c() { // from class: e.t.a.h.f.b.k2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                QMTaskListUserDialog.this.a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4460f = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f4461g = (RecyclerView) view.findViewById(R$id.rv_selected_list);
        this.f4462h = (SmartRefreshLayout) view.findViewById(R$id.refresh_selected_list);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f4460f, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.l != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.l);
            this.f4463i.setNewData(arrayList);
            return;
        }
        v();
    }

    public final void r() {
        ((DefaultItemAnimator) this.f4461g.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f4461g.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4463i = new QMTaskListUserAdapter(R$layout.fq_item_list_qm_task_detail);
        this.f4461g.setAdapter(this.f4463i);
        this.f4463i.bindToRecyclerView(this.f4461g);
        this.f4463i.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    public boolean t() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.f4463i.getData()) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return false;
            }
        }
        return true;
    }

    public void v() {
        this.pageNum = 1;
        d(true);
    }

    public void b(final List<QMInteractTaskEntity> list) {
        if (list != null && !list.isEmpty()) {
            m.a(this.f4463i.getData()).c(new h() { // from class: e.t.a.h.f.b.m2
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.a(list, (List) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new e(this.mContext));
        }
    }

    public static QMTaskListUserDialog a(String str, QMInteractTaskEntity qMInteractTaskEntity, l lVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        QMTaskListUserDialog qMTaskListUserDialog = new QMTaskListUserDialog();
        qMTaskListUserDialog.setArguments(bundle);
        qMTaskListUserDialog.a(lVar);
        return qMTaskListUserDialog;
    }

    public static /* synthetic */ Boolean b(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it.next();
            if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                qMInteractTaskEntity.status = ConstantUtils.QM_TASK_STATUS_103;
            }
        }
        return true;
    }

    public /* synthetic */ void a(Object obj) {
        if (this.k == null) {
            return;
        }
        if (t()) {
            this.k.a();
        } else {
            showToast(R$string.fq_qm_start_task_wait_tips);
        }
    }

    public void a(l lVar) {
        this.k = lVar;
    }

    public final GiftDownloadItemEntity a(QMInteractTaskEntity qMInteractTaskEntity) {
        return k.g().d(qMInteractTaskEntity.giftMarkId);
    }

    public static /* synthetic */ Boolean a(List list, List list2) throws Exception {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                QMInteractTaskEntity qMInteractTaskEntity2 = (QMInteractTaskEntity) it2.next();
                if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                }
            }
        }
        return true;
    }

    public void a(final String str) {
        if (!TextUtils.isEmpty(str)) {
            m.a(this.f4463i.getData()).c(new h() { // from class: e.t.a.h.f.b.l2
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return QMTaskListUserDialog.b(str, (List) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new f());
        }
    }
}

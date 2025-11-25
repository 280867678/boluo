package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ProgressBar;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.m;
import f.a.q;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingAllDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView f4469f;

    /* renamed from: g  reason: collision with root package name */
    public ProgressBar f4470g;

    /* renamed from: h  reason: collision with root package name */
    public int f4471h;

    /* renamed from: i  reason: collision with root package name */
    public RankingAdapter f4472i;
    public m j;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            AnchorEntity anchorEntity;
            if (RankingAllDialog.this.j != null && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null) {
                RankingAllDialog.this.j.a(anchorEntity);
                if (RankingAllDialog.this.f4471h == 4) {
                    RankingAllDialog.this.dismiss();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements r<List<AnchorEntity>> {
        public b() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                RankingAllDialog.this.f4472i.d(4);
                RankingAllDialog.this.f4472i.setNewData(list);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            RankingAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            RankingAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            RankingAllDialog.this.d(true);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<AnchorEntity>> {
        public c(RankingAllDialog rankingAllDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<List<AnchorEntity>> {
        public d() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                RankingAllDialog.this.f4472i.d(5);
                RankingAllDialog.this.f4472i.setNewData(list);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            RankingAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            RankingAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            RankingAllDialog.this.d(true);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<List<AnchorEntity>> {
        public e(RankingAllDialog rankingAllDialog) {
        }
    }

    public final void d(boolean z) {
        int i2 = 0;
        this.f4470g.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.f4469f;
        if (z) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f4614e;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_top_all;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4472i.setOnItemClickListener(new a());
        this.f4472i.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.f.b.n2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                RankingAllDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4471h = getArgumentsInt("topTagValue", 4);
        this.f4469f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f4470g = (ProgressBar) view.findViewById(R$id.progress_wheel);
        ((DefaultItemAnimator) this.f4469f.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f4469f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4472i = new RankingAdapter(R$layout.fq_item_list_live_top_new, 4);
        this.f4469f.setAdapter(this.f4472i);
        this.f4472i.bindToRecyclerView(this.f4469f);
        this.f4472i.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        r();
    }

    public final void r() {
        if (this.f4471h == 4) {
            ApiRetrofit.getInstance().getApiService().getCharmTopListService(new RequestParams().getHomeTopParams("all")).c(new c(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b());
        } else {
            ApiRetrofit.getInstance().getApiService().getStrengthTopListService(new RequestParams().getHomeStrengthTopParams("all")).c(new e(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new d());
        }
    }

    public static RankingAllDialog a(int i2, m mVar) {
        Bundle bundle = new Bundle();
        RankingAllDialog rankingAllDialog = new RankingAllDialog();
        bundle.putInt("topTagValue", i2);
        rankingAllDialog.setArguments(bundle);
        rankingAllDialog.a(mVar);
        return rankingAllDialog;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && this.j != null && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            this.j.a(view, anchorEntity);
        }
    }

    public void a(m mVar) {
        this.j = mVar;
    }
}

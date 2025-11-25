package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.view.dialog.DedicateTopAllDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.h;
import f.a.q;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class DedicateTopAllDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView f4116f;

    /* renamed from: g  reason: collision with root package name */
    public ProgressBar f4117g;

    /* renamed from: h  reason: collision with root package name */
    public DedicateTopAdapter f4118h;

    /* renamed from: i  reason: collision with root package name */
    public AnchorEntity f4119i;
    public String j;
    public int k = 2;
    public h l;

    /* loaded from: classes2.dex */
    public class a implements r<List<AnchorEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                DedicateTopAllDialog.this.f4118h.setNewData(list);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            DedicateTopAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            DedicateTopAllDialog.this.d(false);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            DedicateTopAllDialog.this.d(true);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<List<AnchorEntity>> {
        public b(DedicateTopAllDialog dedicateTopAllDialog) {
        }
    }

    public final void d(boolean z) {
        int i2 = 0;
        this.f4117g.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.f4116f;
        if (z) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.k = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.f4119i = (AnchorEntity) bundle.getParcelable("anchorId_key");
        AnchorEntity anchorEntity = this.f4119i;
        this.j = anchorEntity != null ? anchorEntity.userId : "";
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f4614e;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_dedicate_top_all;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4118h.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.i
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                DedicateTopAllDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4116f = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f4117g = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.f4116f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4118h = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top_live, true);
        this.f4116f.setAdapter(this.f4118h);
        this.f4118h.bindToRecyclerView(this.f4116f);
        this.f4118h.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        a(this.j);
    }

    public static DedicateTopAllDialog a(int i2, AnchorEntity anchorEntity, h hVar) {
        Bundle bundle = new Bundle();
        DedicateTopAllDialog dedicateTopAllDialog = new DedicateTopAllDialog();
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i2);
        bundle.putParcelable("anchorId_key", anchorEntity);
        dedicateTopAllDialog.setArguments(bundle);
        dedicateTopAllDialog.a(hVar);
        return dedicateTopAllDialog;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (anchorEntity != null) {
            if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                h hVar = this.l;
                if (hVar != null) {
                    hVar.a(AppUtils.formatUserEntity(anchorEntity));
                    return;
                }
                return;
            }
            NobilityOpenTipsDialog.a(13, new View.OnClickListener() { // from class: e.t.a.h.f.b.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DedicateTopAllDialog.this.a(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void a(View view) {
        h hVar;
        if (!AppUtils.isAnchorLiveType(this.k) && (hVar = this.l) != null) {
            hVar.a();
        }
    }

    public final void a(String str) {
        ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams("all", str)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a());
    }

    public void a(h hVar) {
        this.l = hVar;
    }
}

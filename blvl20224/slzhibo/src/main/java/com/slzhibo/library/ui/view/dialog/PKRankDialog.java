package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.PKRankingAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.headview.PKRankHeadView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.d.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PKRankDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4320f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4321g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f4322h;

    /* renamed from: i  reason: collision with root package name */
    public PKRankHeadView f4323i;
    public PKRankingAdapter j;
    public String k;
    public m l;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
            if (anchorEntity != null && PKRankDialog.this.l != null) {
                PKRankDialog.this.l.a(anchorEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PKRankDialog.this.v();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<List<AnchorEntity>> {
        public c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            PKRankDialog.this.f4320f.setVisibility(4);
            PKRankDialog.this.f4321g.setVisibility(0);
            PKRankDialog.this.f4322h.setVisibility(4);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            PKRankDialog.this.f4320f.setVisibility(0);
            PKRankDialog.this.f4321g.setVisibility(4);
            PKRankDialog.this.f4322h.setVisibility(4);
        }

        public void accept(List<AnchorEntity> list) {
            PKRankDialog.this.f4320f.setVisibility(4);
            PKRankDialog.this.f4321g.setVisibility(4);
            PKRankDialog.this.f4322h.setVisibility(0);
            PKRankDialog.this.f4323i.a(list);
            if (list.size() > 3) {
                PKRankDialog.this.j.setNewData(list.subList(3, list.size()));
            } else {
                PKRankDialog.this.j.setNewData(PKRankDialog.this.r());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<List<AnchorEntity>> {
        public d(PKRankDialog pKRankDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.k = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pk_rank;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4323i.setOnUserCardCallback(this.l);
        this.j.setOnItemClickListener(new a());
        this.f4321g.setOnClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4320f = (TextView) view.findViewById(R$id.tv_loading);
        this.f4321g = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f4322h = (RecyclerView) view.findViewById(R$id.recycler_view_ranking);
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        v();
    }

    public final List<AnchorEntity> r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        return arrayList;
    }

    public final void t() {
        this.f4323i = new PKRankHeadView(this.mContext);
        this.j = new PKRankingAdapter(R$layout.fq_item_list_pk_rank);
        this.f4322h.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4322h.setAdapter(this.j);
        this.j.bindToRecyclerView(this.f4322h);
        this.j.addHeaderView(this.f4323i);
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getPKRankListService(new RequestParams().getLiveId(this.k)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }

    public static PKRankDialog a(String str, m mVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        PKRankDialog pKRankDialog = new PKRankDialog();
        pKRankDialog.setArguments(bundle);
        pKRankDialog.a(mVar);
        return pKRankDialog;
    }

    public void a(m mVar) {
        this.l = mVar;
    }
}

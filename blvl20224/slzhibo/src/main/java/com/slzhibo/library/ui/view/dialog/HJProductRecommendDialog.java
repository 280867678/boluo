package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.activity.home.VodPlayerActivity;
import com.slzhibo.library.ui.adapter.HJProductDetailAdapter;
import com.slzhibo.library.ui.adapter.HJProductRecommendAdapter;
import com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerProductDetail;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.HJProductDetailHeadView;
import com.slzhibo.library.ui.view.headview.HJProductListHeadView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductRecommendDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4193f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4194g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4195h;

    /* renamed from: i  reason: collision with root package name */
    public SmartRefreshLayout f4196i;
    public RecyclerView j;
    public SmartRefreshLayout k;
    public RecyclerView l;
    public HJProductListHeadView m;
    public HJProductDetailHeadView n;
    public HJProductRecommendAdapter o;
    public HJProductDetailAdapter p;
    public HJProductBuyDialog q;
    public String r;
    public String s;
    public String t;
    public String u;
    public boolean v = false;
    public boolean w = true;
    public int x = 1;
    public int y = 100;
    public e.t.a.h.d.d z;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.d.q.f {
        public a() {
        }

        @Override // e.t.a.h.d.q.f, e.t.a.h.d.d
        public void a() {
            super.a();
            HJProductRecommendDialog.this.v();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<List<HJProductEntity>> {
        public b(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }

        public void accept(List<HJProductEntity> list) {
            HJProductRecommendDialog.this.o.setNewData(list);
            HJProductRecommendDialog.this.m.a(list.size());
        }
    }

    /* loaded from: classes2.dex */
    public class c implements f.a.a0.h<List<HJProductEntity>, f.a.p<List<HJProductEntity>>> {
        public c() {
        }

        /* renamed from: a */
        public f.a.p<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
            return f.a.m.a(HJProductRecommendDialog.this.b(list));
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<List<HJProductEntity>> {
        public d(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<HttpResultPageModel<HJProductDetailEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4200b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, boolean z) {
            super(context);
            this.f4200b = z;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                List<HJProductDetailEntity> list = httpResultPageModel.dataList;
                if (this.f4200b) {
                    HJProductRecommendDialog.this.p.setNewData(list);
                    HJProductRecommendDialog.this.n.a(httpResultPageModel.totalRowsCount);
                } else {
                    HJProductRecommendDialog.this.p.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(HJProductRecommendDialog.this.k, httpResultPageModel.isMorePage(), this.f4200b);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (!this.f4200b) {
                HJProductRecommendDialog.this.k.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<HttpResultPageModel<HJProductDetailEntity>> {
        public f(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class g extends SimpleRxObserver<MyAccountEntity> {
        public g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            HJProductRecommendDialog.this.dismissLoadingDialog();
            HJProductRecommendDialog.this.showToast(R$string.fq_hj_buy_success_tips);
            HJProductRecommendDialog.this.v = true;
            HJProductRecommendDialog.this.g(true);
            HJProductRecommendDialog.this.n.a(true);
            if (HJProductRecommendDialog.this.z != null) {
                HJProductRecommendDialog.this.z.a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            HJProductRecommendDialog.this.dismissLoadingDialog();
            if (AppUtils.isBalanceNotEnoughToRecharge(HJProductRecommendDialog.this.mContext, i2)) {
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            HJProductRecommendDialog.this.showLoadingDialog(true);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ServerResultFunction<MyAccountEntity> {
        public h(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<HJProductEntity> {
        public i(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(HJProductEntity hJProductEntity) {
            HJProductRecommendDialog.this.u = hJProductEntity.getPurchasedPrice();
            if (TextUtils.equals(HJProductRecommendDialog.this.r, UserInfoManager.getInstance().getUserId())) {
                HJProductRecommendDialog.this.v = true;
            } else {
                HJProductRecommendDialog.this.v = hJProductEntity.isProductPurchasedFlag();
            }
            HJProductRecommendDialog.this.n.a(hJProductEntity, HJProductRecommendDialog.this.v);
            HJProductRecommendDialog.this.d(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class j extends ServerResultFunction<HJProductEntity> {
        public j(HJProductRecommendDialog hJProductRecommendDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class l extends SimpleRxObserver<Boolean> {
        public l() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            HJProductRecommendDialog.this.o.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class m implements f.a.a0.e<List<HJProductEntity>> {
        public m() {
        }

        /* renamed from: a */
        public void accept(List<HJProductEntity> list) throws Exception {
            HJProductRecommendDialog.this.o.replaceData(list);
        }
    }

    /* loaded from: classes2.dex */
    public class n implements f.a.a0.h<List<HJProductEntity>, f.a.p<List<HJProductEntity>>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4207b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f4208c;

        /* loaded from: classes2.dex */
        public class a implements Comparator<HJProductEntity> {
            public a(n nVar) {
            }

            /* renamed from: a */
            public int compare(HJProductEntity hJProductEntity, HJProductEntity hJProductEntity2) {
                int string2int = NumberUtils.string2int(hJProductEntity.sequence) - NumberUtils.string2int(hJProductEntity2.sequence);
                if (string2int > 0) {
                    return 1;
                }
                return string2int < 0 ? -1 : 0;
            }
        }

        public n(boolean z, String str) {
            this.f4207b = z;
            this.f4208c = str;
        }

        /* renamed from: a */
        public f.a.p<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
            for (HJProductEntity hJProductEntity : list) {
                if (!this.f4207b) {
                    hJProductEntity.setHotFlag(false);
                } else if (TextUtils.equals(this.f4208c, hJProductEntity.productId)) {
                    hJProductEntity.setHotFlag(true);
                } else {
                    hJProductEntity.setHotFlag(false);
                }
            }
            if (this.f4207b) {
                list = HJProductRecommendDialog.this.b(list);
            }
            if (!this.f4207b) {
                Collections.sort(list, new a(this));
            }
            return f.a.m.a(list);
        }
    }

    /* loaded from: classes2.dex */
    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.a(1);
        }
    }

    /* loaded from: classes2.dex */
    public class p implements BaseQuickAdapter.OnItemChildClickListener {
        public p() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null && view.getId() == R$id.tv_action) {
                HJProductRecommendDialog.this.a(hJProductEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class q implements BaseQuickAdapter.OnItemClickListener {
        public q() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null) {
                HJProductRecommendDialog.this.a(hJProductEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class r implements BaseQuickAdapter.OnItemClickListener {
        public r() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) baseQuickAdapter.getItem(i2);
            if (hJProductDetailEntity != null) {
                if (!HJProductRecommendDialog.this.v) {
                    HJProductRecommendDialog.this.x();
                    return;
                }
                Intent intent = new Intent(HJProductRecommendDialog.this.mContext, VodPlayerActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductDetailEntity);
                HJProductRecommendDialog.this.startActivity(intent);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class s implements OnRefreshLoadMoreListener {
        public s() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
            hJProductRecommendDialog.pageNum++;
            hJProductRecommendDialog.e(false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductRecommendDialog.this.e(true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class t implements OnRefreshLoadMoreListener {
        public t() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductRecommendDialog.m(HJProductRecommendDialog.this);
            HJProductRecommendDialog.this.d(false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductRecommendDialog.this.w();
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog.this.v();
        }
    }

    /* loaded from: classes2.dex */
    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
            hJProductRecommendDialog.w = !hJProductRecommendDialog.w;
            HJProductRecommendDialog.this.n.setSortTypeText(HJProductRecommendDialog.this.w);
            HJProductRecommendDialog.this.d(true);
        }
    }

    public static /* synthetic */ int m(HJProductRecommendDialog hJProductRecommendDialog) {
        int i2 = hJProductRecommendDialog.x;
        hJProductRecommendDialog.x = i2 + 1;
        return i2;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        dismissDialogFragment(this.q);
        super.dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.s = bundle.getString(ConstantUtils.RESULT_ID);
        this.r = bundle.getString(ConstantUtils.RESULT_FLAG);
        HJProductEntity hJProductEntity = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.7d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hj_product_recommend;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4195h.setOnClickListener(new k());
        this.f4194g.setOnClickListener(new o());
        this.o.setOnItemChildClickListener(new p());
        this.o.setOnItemClickListener(new q());
        this.p.setOnItemClickListener(new r());
        this.f4196i.setOnRefreshLoadMoreListener(new s());
        this.k.setOnRefreshLoadMoreListener(new t());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4193f = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.f4194g = (TextView) view.findViewById(R$id.tv_product_detail);
        this.f4195h = (ImageView) view.findViewById(R$id.iv_close);
        this.f4196i = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout_list);
        this.j = (RecyclerView) view.findViewById(R$id.rv_product_list);
        this.k = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout_detail);
        this.l = (RecyclerView) view.findViewById(R$id.rv_product_detail);
        r();
        t();
        a(1);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        a(1);
        e(true);
    }

    public final void r() {
        this.n = new HJProductDetailHeadView(this.mContext);
        this.p = new HJProductDetailAdapter(R$layout.fq_item_list_hj_live_product_content);
        this.l.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.l.setHasFixedSize(true);
        this.l.addItemDecoration(new RVDividerProductDetail(this.mContext, R$color.fq_colorBgPrimary_2));
        this.l.setAdapter(this.p);
        this.p.bindToRecyclerView(this.l);
        this.p.addHeaderView(this.n);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.p.setHeaderAndEmpty(true);
        this.n.setSubscribeClickListener(new u());
        this.n.setSortTypeClickListener(new v());
    }

    public final void t() {
        this.m = new HJProductListHeadView(this.mContext);
        this.j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.o = new HJProductRecommendAdapter(R$layout.fq_item_list_hj_live_product);
        this.j.setAdapter(this.o);
        this.o.bindToRecyclerView(this.j);
        this.o.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.o.addHeaderView(this.m);
    }

    public final void v() {
        if (isRestrictionUser()) {
            ApiRetrofit.getInstance().getApiService().userProductBuyService(new RequestParams().getBuyProductParams(this.t, this.u)).c(new h(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new g(this.mContext));
        }
    }

    public final void w() {
        ApiRetrofit.getInstance().getApiService().productInfoService(new RequestParams().getProductIdParams(this.t)).c(new j(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new i(this.mContext));
    }

    public final void x() {
        a aVar = new a();
        if (this.q == null) {
            this.q = HJProductBuyDialog.b(aVar);
            this.q.show(getChildFragmentManager());
            return;
        }
        this.q.setArguments(new Bundle());
        this.q.a((e.t.a.h.d.d) aVar);
        showDialogFragment(this.q);
    }

    public final HJProductEntity f(List<HJProductEntity> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HJProductEntity hJProductEntity : list) {
            if (hJProductEntity.isHotFlag()) {
                return hJProductEntity;
            }
        }
        return null;
    }

    public final void g(final boolean z) {
        f.a.m.a(this.o.getData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.b.e1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return HJProductRecommendDialog.this.a(z, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new l());
    }

    public final List<HJProductEntity> b(List<HJProductEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            while (i2 < list.size()) {
                i2++;
                list.get(i2).sequence = String.valueOf(i2);
            }
            HJProductEntity f2 = f(list);
            if (f2 == null) {
                return list;
            }
            arrayList.add(f2);
            for (HJProductEntity hJProductEntity : list) {
                if (!hJProductEntity.isHotFlag()) {
                    arrayList.add(hJProductEntity);
                }
            }
            e.b.a.b.j.d(arrayList);
        }
        return arrayList;
    }

    public final void d(boolean z) {
        if (z) {
            this.x = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductDetailListService(new RequestParams().getProductDetailListParams(this.t, this.w ? "1" : "2", this.x)).c(new f(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new e(this.mContext, z));
    }

    public final void e(boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductListService(new RequestParams().getPageListByShelfIdParams(this.s, this.pageNum, this.y)).c(new d(this)).a(new c()).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new b(this.mContext));
    }

    public static HJProductRecommendDialog a(String str, String str2, HJProductEntity hJProductEntity, e.t.a.h.d.d dVar) {
        Bundle bundle = new Bundle();
        HJProductRecommendDialog hJProductRecommendDialog = new HJProductRecommendDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_FLAG, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductRecommendDialog.setArguments(bundle);
        hJProductRecommendDialog.a(dVar);
        return hJProductRecommendDialog;
    }

    public void a(e.t.a.h.d.d dVar) {
        this.z = dVar;
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f4196i.setVisibility(i2 == 1 ? 0 : 4);
        this.k.setVisibility(i2 == 2 ? 0 : 4);
        this.f4193f.setVisibility(i2 == 1 ? 0 : 4);
        this.f4195h.setVisibility(i2 == 1 ? 0 : 4);
        TextView textView = this.f4194g;
        if (i2 != 2) {
            i3 = 4;
        }
        textView.setVisibility(i3);
    }

    public final void a(HJProductEntity hJProductEntity) {
        this.t = hJProductEntity.productId;
        this.w = true;
        this.n.setSortTypeText(true);
        this.f4194g.setText(hJProductEntity.productName);
        a(2);
        w();
    }

    public /* synthetic */ Boolean a(boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HJProductEntity hJProductEntity = (HJProductEntity) it.next();
            if (TextUtils.equals(this.t, hJProductEntity.productId)) {
                hJProductEntity.setProductPurchasedStatus(z);
            }
        }
        return true;
    }

    public void a(String str, boolean z) {
        f.a.m.a(this.o.getData()).a((f.a.a0.h) new n(z, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new m());
    }
}

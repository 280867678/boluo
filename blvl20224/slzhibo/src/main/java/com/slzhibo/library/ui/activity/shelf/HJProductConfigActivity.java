package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.event.HJProductUpdateEvent;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.ui.adapter.HJProductConfigAdapter;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.HJProductListEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.e.y;
import e.t.a.h.f.g.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductConfigActivity extends BaseActivity<y> implements r {
    public BGATitleBar n;
    public TextView o;
    public TextView p;
    public TextView q;
    public View r;
    public View s;
    public SmartRefreshLayout t;
    public RecyclerView u;
    public HJProductListEmptyView v;
    public HJProductConfigAdapter w;
    public HJProductActionMenuDialog x;
    public boolean y = false;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemChildClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null) {
                int id = view.getId();
                if (id == R$id.iv_more) {
                    HJProductConfigActivity.this.a(i2, hJProductEntity);
                } else if (id == R$id.iv_sort_choose) {
                    HJProductConfigActivity.this.b(hJProductEntity);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity.this.c((HJProductEntity) null);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((y) HJProductConfigActivity.this.f3101d).a(1, HJProductConfigActivity.this.w.b());
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((y) HJProductConfigActivity.this.f3101d).a(2, HJProductConfigActivity.this.w.b());
        }
    }

    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f3421b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f3422c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f3423d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ HJProductEntity f3424e;

        public e(boolean z, List list, int i2, HJProductEntity hJProductEntity) {
            this.f3421b = z;
            this.f3422c = list;
            this.f3423d = i2;
            this.f3424e = hJProductEntity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f3421b) {
                ((y) HJProductConfigActivity.this.f3101d).a(3, this.f3422c);
            } else {
                ((y) HJProductConfigActivity.this.f3101d).a(3, this.f3423d, this.f3424e, this.f3422c);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends e.t.a.h.d.q.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ HJProductEntity f3426a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f3427b;

        public f(HJProductEntity hJProductEntity, int i2) {
            this.f3426a = hJProductEntity;
            this.f3427b = i2;
        }

        @Override // e.t.a.h.d.q.f, e.t.a.h.d.d
        public void a(int i2) {
            super.a(i2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f3426a.id);
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        HJProductConfigActivity.this.a(false, this.f3427b, this.f3426a, (List<String>) arrayList);
                    } else if (i2 == 8) {
                        Intent intent = new Intent(HJProductConfigActivity.this.f3100c, WebViewActivity.class);
                        intent.putExtra("url", AppUtils.getImgDownloadURl() + "build/sales-data.html?productId=" + this.f3426a.id);
                        intent.putExtra("title", HJProductConfigActivity.this.getString(R$string.fq_hj_sales_data));
                        HJProductConfigActivity.this.startActivity(intent);
                    }
                } else if (this.f3426a.isForbiddenFlag()) {
                    HJProductConfigActivity.this.j(R$string.fq_hj_product_down_fail_tips);
                } else {
                    ((y) HJProductConfigActivity.this.f3101d).a(2, this.f3427b, this.f3426a, arrayList);
                }
            } else if (this.f3426a.isForbiddenFlag()) {
                HJProductConfigActivity.this.j(R$string.fq_hj_product_up_fail_tips);
            } else {
                ((y) HJProductConfigActivity.this.f3101d).a(1, this.f3427b, this.f3426a, arrayList);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g extends SimpleRxObserver<Boolean> {
        public g() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            HJProductConfigActivity.this.w.a();
            HJProductConfigActivity.this.w.notifyDataSetChanged();
            HJProductConfigActivity.this.r.setVisibility(HJProductConfigActivity.this.w.getData().isEmpty() ? 8 : 0);
            HJProductConfigActivity.this.q0();
        }
    }

    /* loaded from: classes2.dex */
    public class h implements BGATitleBar.e {
        public h() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void a() {
            HJProductConfigActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void c() {
            HJProductConfigActivity.this.q0();
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void d() {
        }
    }

    /* loaded from: classes2.dex */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity.this.c((HJProductEntity) null);
        }
    }

    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.l0()) {
                HJProductConfigActivity.this.j(R$string.fq_hj_select_product_tips);
            } else {
                HJProductConfigActivity.this.o0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.l0()) {
                HJProductConfigActivity.this.j(R$string.fq_hj_select_product_tips);
            } else {
                HJProductConfigActivity.this.n0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!HJProductConfigActivity.this.l0()) {
                HJProductConfigActivity.this.j(R$string.fq_hj_select_product_tips);
                return;
            }
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.a(true, -1, (HJProductEntity) null, hJProductConfigActivity.w.b());
        }
    }

    /* loaded from: classes2.dex */
    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.y = !hJProductConfigActivity.y;
            HJProductConfigActivity.this.w.b(HJProductConfigActivity.this.y);
            HJProductConfigActivity.this.q.setText(HJProductConfigActivity.this.y ? R$string.fq_hj_product_status_all_uncheck : R$string.fq_hj_product_status_all_check);
            HJProductConfigActivity hJProductConfigActivity2 = HJProductConfigActivity.this;
            hJProductConfigActivity2.k(hJProductConfigActivity2.i0());
        }
    }

    /* loaded from: classes2.dex */
    public class n implements OnRefreshLoadMoreListener {
        public n() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductConfigActivity hJProductConfigActivity = HJProductConfigActivity.this;
            hJProductConfigActivity.f3105h++;
            hJProductConfigActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductConfigActivity.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class o implements StateView.e {
        public o() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            HJProductConfigActivity.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public class p implements BaseQuickAdapter.OnItemClickListener {
        public p() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null) {
                if (HJProductConfigActivity.this.w.e()) {
                    HJProductConfigActivity.this.b(hJProductEntity);
                } else if (hJProductEntity.isForbiddenFlag()) {
                    HJProductConfigActivity.this.j(R$string.fq_hj_product_is_forbidden_tips);
                } else {
                    HJProductConfigActivity.this.c(hJProductEntity);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_product_config;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.a(new h());
        this.p.setOnClickListener(new i());
        findViewById(R$id.tv_status_all_up).setOnClickListener(new j());
        findViewById(R$id.tv_status_all_down).setOnClickListener(new k());
        this.o.setOnClickListener(new l());
        this.q.setOnClickListener(new m());
        this.t.setOnRefreshLoadMoreListener(new n());
        this.f3103f.setOnRetryClickListener(new o());
        this.w.setOnItemClickListener(new p());
        this.w.setOnItemChildClickListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.r
    public void b(int i2) {
    }

    @Override // e.t.a.h.f.g.r
    public void c(int i2) {
    }

    public final void h0() {
        f.a.m.a(this.w.getData()).c(new f.a.a0.h() { // from class: e.t.a.h.a.e.a
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return HJProductConfigActivity.this.c((List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new g());
    }

    public final int i0() {
        return this.w.c();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        this.r = findViewById(R$id.rl_bottom_bg);
        this.p = (TextView) findViewById(R$id.tv_add_product);
        this.q = (TextView) findViewById(R$id.tv_status_all_uncheck);
        this.s = findViewById(R$id.ll_status_bg);
        this.o = (TextView) findViewById(R$id.tv_status_del);
        this.t = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.u = (RecyclerView) findViewById(R$id.recycler_view);
        k0();
        j0();
        a(true, true);
        if (SysConfigInfoManager.getInstance().isShowHjGuide()) {
            SysConfigInfoManager.getInstance().setShowHjGuide(false);
            p0();
        }
    }

    public final void j0() {
        this.v = new HJProductListEmptyView(this.f3100c);
        this.u.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.w = new HJProductConfigAdapter(R$layout.fq_hj_item_list_product_config, false);
        this.u.setAdapter(this.w);
        this.w.bindToRecyclerView(this.u);
        this.w.setEmptyView(this.v);
        this.v.setAddProductClickListener(new b());
        k(0);
    }

    public final void k0() {
        this.n.c(R$drawable.fq_ic_title_back);
        this.n.d(getString(R$string.fq_hj_product_config));
        this.n.c(getString(R$string.fq_hj_product_status_batch_eidt));
    }

    public final boolean l0() {
        return i0() > 0;
    }

    public final void m0() {
        h.a.a.c.d().a(new HJProductUpdateEvent());
    }

    public final void n0() {
        SureCancelDialog.a(this.f3100c.getString(R$string.fq_hj_shelf_all_down_title_tips), this.f3100c.getString(R$string.fq_hj_shelf_all_down_content_tips), this.f3100c.getString(R$string.fq_btn_cancel), this.f3100c.getString(R$string.fq_hj_sure_shelf_all_down), R$color.fq_text_black, new d()).show(getSupportFragmentManager());
    }

    public final void o0() {
        SureCancelDialog.a(this.f3100c.getString(R$string.fq_hj_shelf_all_up_title_tips), this.f3100c.getString(R$string.fq_hj_shelf_all_up_content_tips), this.f3100c.getString(R$string.fq_btn_cancel), this.f3100c.getString(R$string.fq_hj_sure_shelf_all_up), R$color.fq_text_black, new c()).show(getSupportFragmentManager());
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 11000) {
            a(false, true);
        }
    }

    public final void p0() {
        ActivityListEntity activityListEntity = new ActivityListEntity();
        activityListEntity.urlLink = AppUtils.getImgDownloadURl() + "build/goods-setting-desc.html";
        GiftBagWebViewDialog.a(activityListEntity).show(getSupportFragmentManager());
    }

    public final void q0() {
        HJProductConfigAdapter hJProductConfigAdapter = this.w;
        hJProductConfigAdapter.a(!hJProductConfigAdapter.e());
        this.n.c(getString(this.w.e() ? R$string.fq_btn_cancel : R$string.fq_hj_product_status_batch_eidt));
        int i2 = 0;
        this.s.setVisibility(this.w.e() ? 0 : 4);
        TextView textView = this.p;
        if (this.w.e()) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    public /* synthetic */ Boolean c(List list) throws Exception {
        list.removeAll(this.w.d());
        return true;
    }

    public final void k(int i2) {
        TextView textView = this.o;
        textView.setText(getString(R$string.fq_hj_product_status_del) + "(" + i2 + ")");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public y z() {
        return new y(this.f3100c, this);
    }

    public final void b(HJProductEntity hJProductEntity) {
        this.w.a(hJProductEntity);
        this.y = this.w.c() == this.w.getData().size();
        this.q.setText(this.y ? R$string.fq_hj_product_status_all_uncheck : R$string.fq_hj_product_status_all_check);
        k(i0());
    }

    public final void c(HJProductEntity hJProductEntity) {
        Intent intent = new Intent(this.f3100c, HJProductAddActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductEntity);
        startActivityForResult(intent, 11000);
    }

    public final void a(boolean z, boolean z2) {
        if (z2) {
            this.f3105h = 1;
        }
        ((y) this.f3101d).a(this.f3103f, z, this.f3105h, z2);
    }

    @Override // e.t.a.h.f.g.r
    public void a(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            int i2 = 0;
            this.y = false;
            this.q.setText(R$string.fq_hj_product_status_all_check);
            k(0);
            this.w.a();
            this.w.setNewData(list);
            View view = this.r;
            if (list.isEmpty()) {
                i2 = 8;
            }
            view.setVisibility(i2);
        } else {
            this.w.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.t, z, z2);
    }

    @Override // e.t.a.h.f.g.r
    public void a(boolean z) {
        if (!z) {
            this.t.finishLoadMore();
        }
    }

    @Override // e.t.a.h.f.g.r
    public void a(int i2, int i3, HJProductEntity hJProductEntity) {
        if (i2 != 1) {
            int i4 = 0;
            if (i2 == 2) {
                m0();
                j(R$string.fq_hj_shelf_all_down_success_tips);
                hJProductEntity.setPutAwayFlag(false);
                this.w.setData(i3, hJProductEntity);
            } else if (i2 == 3) {
                m0();
                this.w.remove(i3);
                View view = this.r;
                if (this.w.getData().isEmpty()) {
                    i4 = 8;
                }
                view.setVisibility(i4);
            }
        } else {
            j(R$string.fq_hj_shelf_all_up_success_tips);
            hJProductEntity.setPutAwayFlag(true);
            this.w.setData(i3, hJProductEntity);
        }
    }

    @Override // e.t.a.h.f.g.r
    public void a(int i2) {
        if (i2 == 1) {
            j(R$string.fq_hj_shelf_all_up_success_tips);
            a(false, true);
            q0();
        } else if (i2 == 2) {
            m0();
            j(R$string.fq_hj_shelf_all_down_success_tips);
            a(false, true);
            q0();
        } else if (i2 == 3) {
            m0();
            h0();
        }
    }

    public final void a(boolean z, int i2, HJProductEntity hJProductEntity, List<String> list) {
        SureCancelDialog.a(null, this.f3100c.getString(R$string.fq_hj_product_delete_tips), this.f3100c.getString(R$string.fq_btn_cancel), this.f3100c.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new e(z, list, i2, hJProductEntity)).show(getSupportFragmentManager());
    }

    public final void a(int i2, HJProductEntity hJProductEntity) {
        f fVar = new f(hJProductEntity, i2);
        if (this.x == null) {
            this.x = HJProductActionMenuDialog.a(hJProductEntity, fVar);
            this.x.show(getSupportFragmentManager());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.x.setArguments(bundle);
        this.x.a(fVar);
        this.x.show(getSupportFragmentManager());
    }
}

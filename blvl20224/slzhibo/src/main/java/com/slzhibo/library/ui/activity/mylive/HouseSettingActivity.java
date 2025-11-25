package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.event.BannedEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.activity.mylive.HouseSettingActivity;
import com.slzhibo.library.ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.ui.adapter.HouseAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.a.c.v2;
import e.t.a.h.e.f0;
import e.t.a.h.f.g.z;
import e.t.a.i.a0;
import f.a.q;
import f.a.r;
import f.a.y.b;
import h.a.a.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class HouseSettingActivity extends BaseActivity<f0> implements z {
    public EditText n;
    public TextView o;
    public TextView p;
    public RecyclerView q;
    public RecyclerView r;
    public SmartRefreshLayout s;
    public HouseAdapter t;
    public BannedSearchAdapter u;
    public boolean v = false;
    public String w = "";
    public AtomicInteger x = new AtomicInteger(0);

    /* loaded from: classes2.dex */
    public class a implements r<String> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(String str) {
            if (!TextUtils.isEmpty(str)) {
                HouseSettingActivity.this.r.setVisibility(0);
                HouseSettingActivity.this.q.setVisibility(4);
                HouseSettingActivity.this.u.setNewData(HouseSettingActivity.this.j(str));
                return;
            }
            HouseSettingActivity.this.r.setVisibility(4);
            HouseSettingActivity.this.q.setVisibility(0);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_banned_setting;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.v0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                HouseSettingActivity.this.j0();
            }
        });
        this.s.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.a.c.u0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                HouseSettingActivity.this.a(refreshLayout);
            }
        });
        e.t.a.h.f.k.a0.d.a.a(this.n).c(v2.f12172b).a(300L, TimeUnit.MILLISECONDS).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a());
        this.t.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.y0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                HouseSettingActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.t0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                HouseSettingActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HouseSettingActivity.this.a(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void U() {
        super.U();
        a(false, true);
    }

    public final void h0() {
        ((DefaultItemAnimator) this.q.getItemAnimator()).setSupportsChangeAnimations(false);
        this.q.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.q.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.t = new HouseAdapter(R$layout.fq_item_list_house_setting, this.v);
        this.q.setAdapter(this.t);
        this.t.bindToRecyclerView(this.q);
        this.t.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 35));
    }

    public final void i0() {
        this.r.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.r.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.u = new BannedSearchAdapter(R$layout.fq_item_list_search_setting);
        this.r.setAdapter(this.u);
        this.u.bindToRecyclerView(this.r);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        int i2 = 0;
        this.v = getIntent().getBooleanExtra(ConstantUtils.SEARCH_RESULT, false);
        a(getString(R$string.fq_my_live_house_setting), R$drawable.fq_ic_search_gray_dark, new View.OnClickListener() { // from class: e.t.a.h.a.c.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HouseSettingActivity.this.b(view);
            }
        });
        this.n = (EditText) findViewById(R$id.et_search);
        this.o = (TextView) findViewById(R$id.tv_cancel);
        this.p = (TextView) findViewById(R$id.tv_current_count);
        this.q = (RecyclerView) findViewById(R$id.recycler_view);
        this.r = (RecyclerView) findViewById(R$id.recycler_search);
        this.s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.s.setEnableLoadMore(!this.v);
        this.n.setHint(R$string.fq_my_live_house_manager_search_hint);
        int i3 = 8;
        findViewById(R$id.tb_prepare_title_bar).setVisibility(this.v ? 8 : 0);
        this.p.setVisibility(this.v ? 8 : 0);
        View findViewById = findViewById(R$id.ll_search_bg);
        if (this.v) {
            i3 = 0;
        }
        findViewById.setVisibility(i3);
        RecyclerView recyclerView = this.r;
        if (!this.v) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
        findViewById(R$id.rl_content).setBackgroundColor(ContextCompat.getColor(this.f3100c, this.v ? R$color.fq_colorWhite : 17170445));
        h0();
        i0();
        boolean z = this.v;
        if (z) {
            this.f3103f.b();
        } else {
            ((f0) this.f3101d).a(this.f3103f, z, this.w, this.f3105h, true, false);
        }
    }

    public final List<MenuEntity> j(String str) {
        ArrayList arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.setMenuTitle(str);
        arrayList.add(menuEntity);
        return arrayList;
    }

    public /* synthetic */ void j0() {
        this.f3105h = 1;
        a(true, true);
    }

    public final void k(int i2) {
        if (i2 > 200) {
            i2 = 200;
        }
        this.p.setVisibility(i2 > 0 ? 0 : 4);
        this.p.setText(getString(R$string.fq_my_live_current_house_personal, new Object[]{Integer.valueOf(i2), 200}));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.v) {
            this.f3105h = 1;
            ((f0) this.f3101d).a(this.f3103f, false, this.w, this.f3105h, true, true);
        }
    }

    public /* synthetic */ void b(View view) {
        Intent intent = new Intent(this.f3100c, HouseSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public f0 z() {
        return new f0(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        ((f0) this.f3101d).a(this.f3103f, this.v, this.w, this.f3105h, z, z2);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        this.f3105h++;
        a(false, false);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        a0.a(this.f3099b);
        this.r.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
        this.w = menuEntity != null ? menuEntity.getMenuTitle() : "";
        ((f0) this.f3101d).a(this.f3103f, this.w, true);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, final int i2) {
        final BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i2);
        if (bannedEntity == null || view.getId() != R$id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            j(R$string.fq_dont_setting_house_manager_yourself);
        } else if (bannedEntity.isHouseManager()) {
            SureCancelDialog.a(getString(R$string.fq_sure_cancel_house_manager), new View.OnClickListener() { // from class: e.t.a.h.a.c.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HouseSettingActivity.this.a(bannedEntity, i2, view2);
                }
            }).show(getSupportFragmentManager());
        } else {
            ((f0) this.f3101d).a(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i2, bannedEntity);
        }
    }

    @Override // e.t.a.h.f.g.z
    public void b(List<BannedEntity> list) {
        if (list != null) {
            this.n.setText("");
            this.t.setNewData(list);
        }
    }

    public /* synthetic */ void a(BannedEntity bannedEntity, int i2, View view) {
        ((f0) this.f3101d).a(bannedEntity.userId, bannedEntity.isHouseManager() ? 2 : 1, i2, bannedEntity);
    }

    public /* synthetic */ void a(View view) {
        a0.a(this.f3099b);
        onBackPressed();
    }

    @Override // e.t.a.h.f.g.z
    public void a(int i2, List<BannedEntity> list, boolean z, boolean z2) {
        this.x.set(i2);
        k(i2);
        if (z2) {
            this.t.setNewData(list);
        } else {
            this.t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.s, z, z2);
    }

    @Override // e.t.a.h.f.g.z
    public void a(int i2, BannedEntity bannedEntity) {
        bannedEntity.managerStatus = bannedEntity.isHouseManager() ? "0" : "1";
        this.t.setData(i2, bannedEntity);
        j(bannedEntity.isHouseManager() ? R$string.fq_setting_house_manager_suc : R$string.fq_cancel_house_manager_suc);
        if (!this.v && !bannedEntity.isHouseManager()) {
            this.t.remove(i2);
            this.x.decrementAndGet();
            k(this.x.get());
        }
        if (this.v) {
            c.d().a(new BannedEvent());
        }
    }
}

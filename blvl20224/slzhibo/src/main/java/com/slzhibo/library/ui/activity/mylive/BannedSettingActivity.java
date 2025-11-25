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
import com.slzhibo.library.ui.activity.mylive.BannedSettingActivity;
import com.slzhibo.library.ui.adapter.BannedAdapter;
import com.slzhibo.library.ui.adapter.BannedSearchAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.MyLiveBannedDialog;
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
import e.t.a.h.e.p;
import e.t.a.h.f.b.t3;
import e.t.a.h.f.g.i;
import e.t.a.i.a0;
import f.a.q;
import f.a.r;
import f.a.y.b;
import h.a.a.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class BannedSettingActivity extends BaseActivity<p> implements i {
    public EditText n;
    public TextView o;
    public TextView p;
    public RecyclerView q;
    public RecyclerView r;
    public SmartRefreshLayout s;
    public BannedAdapter t;
    public BannedSearchAdapter u;
    public boolean v = false;
    public String w = "";

    /* loaded from: classes2.dex */
    public class a implements r<String> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(String str) {
            if (!TextUtils.isEmpty(str)) {
                BannedSettingActivity.this.r.setVisibility(0);
                BannedSettingActivity.this.q.setVisibility(4);
                BannedSettingActivity.this.u.setNewData(BannedSettingActivity.this.j(str));
                return;
            }
            BannedSettingActivity.this.r.setVisibility(4);
            BannedSettingActivity.this.q.setVisibility(0);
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
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.t
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                BannedSettingActivity.this.j0();
            }
        });
        this.s.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.a.c.q
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                BannedSettingActivity.this.a(refreshLayout);
            }
        });
        e.t.a.h.f.k.a0.d.a.a(this.n).c(v2.f12172b).a(300L, TimeUnit.MILLISECONDS).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a());
        this.t.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.u
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BannedSettingActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.r
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BannedSettingActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.a(view);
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
        this.t = new BannedAdapter(R$layout.fq_item_list_banned_setting);
        this.q.setAdapter(this.t);
        this.t.bindToRecyclerView(this.q);
        this.t.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 36));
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
        a(getString(R$string.fq_my_live_banned_setting), R$drawable.fq_ic_search_gray_dark, new View.OnClickListener() { // from class: e.t.a.h.a.c.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannedSettingActivity.this.b(view);
            }
        });
        this.n = (EditText) findViewById(R$id.et_search);
        this.o = (TextView) findViewById(R$id.tv_cancel);
        this.p = (TextView) findViewById(R$id.tv_current_count);
        this.q = (RecyclerView) findViewById(R$id.recycler_view);
        this.r = (RecyclerView) findViewById(R$id.recycler_search);
        this.s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.s.setEnableLoadMore(!this.v);
        this.n.setHint(R$string.fq_my_live_banned_search_hint);
        int i3 = 8;
        findViewById(R$id.tb_prepare_title_bar).setVisibility(this.v ? 8 : 0);
        findViewById(R$id.ll_search_bg).setVisibility(this.v ? 0 : 8);
        TextView textView = this.p;
        if (!this.v) {
            i3 = 0;
        }
        textView.setVisibility(i3);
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
            ((p) this.f3101d).a(this.f3103f, z, this.w, this.f3105h, true, false);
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

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof BannedEvent) && !this.v) {
            this.f3105h = 1;
            ((p) this.f3101d).a(this.f3103f, false, this.w, this.f3105h, true, true);
        }
    }

    public /* synthetic */ void b(View view) {
        Intent intent = new Intent(this.f3100c, BannedSettingActivity.class);
        intent.putExtra(ConstantUtils.SEARCH_RESULT, true);
        startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public p z() {
        return new p(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        ((p) this.f3101d).a(this.f3103f, this.v, this.w, this.f3105h, z, z2);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        this.f3105h++;
        a(false, false);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        a0.a(this.f3099b);
        this.r.setVisibility(8);
        MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
        if (menuEntity != null) {
            this.w = menuEntity.getMenuTitle();
            ((p) this.f3101d).a(this.f3103f, menuEntity.getMenuTitle(), true);
        }
    }

    public /* synthetic */ void a(final BaseQuickAdapter baseQuickAdapter, View view, final int i2) {
        final BannedEntity bannedEntity = (BannedEntity) baseQuickAdapter.getItem(i2);
        if (bannedEntity == null || view.getId() != R$id.tv_banned) {
            return;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), bannedEntity.userId)) {
            j(R$string.fq_dont_setting_bannd_yourself);
        } else if (bannedEntity.isBanned()) {
            MyLiveBannedDialog.a(bannedEntity.name, new View.OnClickListener() { // from class: e.t.a.h.a.c.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BannedSettingActivity.this.a(bannedEntity, baseQuickAdapter, i2, view2);
                }
            }).show(getSupportFragmentManager());
        } else {
            t3.a(this.f3100c, new t3.j() { // from class: e.t.a.h.a.c.v
                @Override // e.t.a.h.f.b.t3.j
                public final void a(long j) {
                    BannedSettingActivity.this.a(bannedEntity, baseQuickAdapter, i2, j);
                }
            });
        }
    }

    @Override // e.t.a.h.f.g.i
    public void b(List<BannedEntity> list) {
        if (list != null) {
            this.n.setText("");
            this.t.setNewData(list);
        }
    }

    @Override // e.t.a.h.f.g.i
    public void b(int i2, BannedEntity bannedEntity) {
        if (!this.v && !bannedEntity.isBanned()) {
            this.t.remove(i2);
            this.p.setVisibility(this.t.getData().size() > 0 ? 0 : 4);
            this.p.setText(getString(R$string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(this.t.getData().size())}));
        }
        if (this.v) {
            c.d().a(new BannedEvent());
        }
    }

    public /* synthetic */ void a(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i2, View view) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        baseQuickAdapter.setData(i2, bannedEntity);
        ((p) this.f3101d).a(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, bannedEntity.duration, i2, bannedEntity);
    }

    public /* synthetic */ void a(BannedEntity bannedEntity, BaseQuickAdapter baseQuickAdapter, int i2, long j) {
        bannedEntity.banPostStatus = bannedEntity.isBanned() ? "0" : "1";
        bannedEntity.duration = String.valueOf(j);
        baseQuickAdapter.setData(i2, bannedEntity);
        ((p) this.f3101d).a(bannedEntity.userId, bannedEntity.isBanned() ? 1 : 2, String.valueOf(j), i2, bannedEntity);
    }

    public /* synthetic */ void a(View view) {
        a0.a(this.f3099b);
        onBackPressed();
    }

    @Override // e.t.a.h.f.g.i
    public void a(int i2, List<BannedEntity> list, boolean z, boolean z2) {
        this.p.setVisibility(i2 > 0 ? 0 : 4);
        this.p.setText(getString(R$string.fq_my_live_current_banned_personal, new Object[]{Integer.valueOf(i2)}));
        if (z2) {
            this.t.setNewData(list);
        } else {
            this.t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.s, z, z2);
    }
}

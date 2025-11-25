package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.ui.activity.mylive.BusinessIncomeActivity;
import com.slzhibo.library.ui.adapter.YXGameIncomeAdapter;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.q;
import e.t.a.h.f.g.j;
import e.t.a.h.f.k.x.d.h;
import e.t.a.i.i;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class BusinessIncomeActivity extends BaseActivity<q> implements j {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public YXGameIncomeAdapter s;
    public e.t.a.h.f.k.x.h.c t;
    public Date u;
    public e.t.a.h.f.k.x.h.c v;
    public Date w;
    public boolean x = false;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            BusinessIncomeActivity businessIncomeActivity = BusinessIncomeActivity.this;
            businessIncomeActivity.f3105h++;
            businessIncomeActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            BusinessIncomeActivity.this.m0();
            BusinessIncomeActivity.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_GAME_INCOME_RULE, BusinessIncomeActivity.this.getString(R$string.fq_yx_settlement_rule), true, BusinessIncomeActivity.this.getString(R$string.fq_yx_i_know), 0.57d).show(BusinessIncomeActivity.this.getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_business_income;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BusinessIncomeActivity.this.a(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BusinessIncomeActivity.this.b(view);
            }
        });
        this.n.setOnRefreshLoadMoreListener(new a());
        this.f3103f.setOnRetryClickListener(new b());
        findViewById(R$id.tv_help).setOnClickListener(new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.j
    public void Z() {
    }

    public /* synthetic */ void b(View view) {
        e.t.a.h.f.k.x.h.c cVar = this.v;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // e.t.a.h.f.g.j
    public void g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            this.r.setText("0.00");
        } else {
            this.r.setText(AppUtils.formatDisplayPrice(str, false));
        }
    }

    public final void h0() {
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.o.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_colorWhite, 14.0f));
        this.s = new YXGameIncomeAdapter(R$layout.fq_item_list_yx_game_income, this.x);
        this.o.setAdapter(this.s);
        this.s.bindToRecyclerView(this.o);
        this.s.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 64));
    }

    public final void i0() {
        this.w = new Date();
        Calendar instance = Calendar.getInstance();
        instance.setTime(this.w);
        k0();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2021, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2031, 11, 30);
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f3100c, new h() { // from class: e.t.a.h.a.c.y
            @Override // e.t.a.h.f.k.x.d.h
            public final void a(Date date, View view) {
                BusinessIncomeActivity.this.a(date, view);
            }
        });
        bVar.a(new boolean[]{true, true, true, false, false, false});
        bVar.c(getString(R$string.fq_yx_end_date));
        bVar.a(this.f3100c.getString(R$string.fq_btn_cancel));
        bVar.b(this.f3100c.getString(R$string.fq_done));
        bVar.c(true);
        bVar.a(false);
        bVar.f(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        bVar.d(ContextCompat.getColor(this.f3100c, R$color.fq_colorRed));
        bVar.b(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        bVar.e(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        bVar.a(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        bVar.c(20);
        bVar.a(instance);
        bVar.a(instance2, instance3);
        bVar.a(k(0), k(1), k(2), k(3), k(4), k(5));
        this.v = bVar.a();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.x = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        i(R$string.fq_yx_business_activity_income);
        this.p = (TextView) findViewById(R$id.tv_start_date);
        this.q = (TextView) findViewById(R$id.tv_end_date);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.r = (TextView) findViewById(R$id.tv_income_amount);
        h0();
        l0();
        i0();
        m0();
        a(true, true);
    }

    public final void j0() {
        this.p.setText(new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(this.u));
    }

    public final String k(int i2) {
        return AppUtils.getTimePickerTimeLabel(this.f3100c, i2);
    }

    public final void k0() {
        this.q.setText(new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(this.w));
    }

    public final void l0() {
        this.u = i.a(new Date(), -1);
        Calendar instance = Calendar.getInstance();
        instance.setTime(this.u);
        j0();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2021, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2031, 11, 30);
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f3100c, new h() { // from class: e.t.a.h.a.c.z
            @Override // e.t.a.h.f.k.x.d.h
            public final void a(Date date, View view) {
                BusinessIncomeActivity.this.b(date, view);
            }
        });
        bVar.a(new boolean[]{true, true, true, false, false, false});
        bVar.c(getString(R$string.fq_yx_start_date));
        bVar.a(this.f3100c.getString(R$string.fq_btn_cancel));
        bVar.b(this.f3100c.getString(R$string.fq_done));
        bVar.c(true);
        bVar.a(false);
        bVar.f(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        bVar.d(ContextCompat.getColor(this.f3100c, R$color.fq_colorRed));
        bVar.b(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        bVar.e(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        bVar.a(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        bVar.c(20);
        bVar.a(instance);
        bVar.a(instance2, instance3);
        bVar.a(k(0), k(1), k(2), k(3), k(4), k(5));
        this.t = bVar.a();
    }

    public final void m0() {
        ((q) this.f3101d).a(a(this.u), a(this.w), this.x);
    }

    public /* synthetic */ void b(Date date, View view) {
        this.u = date;
        j0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public q z() {
        return new q(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        e.t.a.h.f.k.x.h.c cVar = this.t;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // e.t.a.h.f.g.j
    public void a(List<GameEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.s.setNewData(list);
        } else {
            this.s.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.n, z, z2);
    }

    @Override // e.t.a.h.f.g.j
    public void a(boolean z) {
        if (!z) {
            this.n.finishLoadMore();
        }
    }

    public final void a(boolean z, boolean z2) {
        String a2 = a(this.u);
        String a3 = a(this.w);
        if (z2) {
            this.f3105h = 1;
        }
        ((q) this.f3101d).a(this.f3103f, z, a2, a3, this.f3105h, z2, this.x);
    }

    public /* synthetic */ void a(Date date, View view) {
        if (date.getTime() < this.u.getTime()) {
            j(R$string.fq_yx_end_date_select_error_tips);
            return;
        }
        this.w = date;
        k0();
        m0();
        a(false, true);
    }

    public final String a(Date date) {
        return i.a(date, "yyyy-MM-dd");
    }
}

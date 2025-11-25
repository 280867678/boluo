package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.ui.activity.mylive.MyTicketActivity;
import com.slzhibo.library.ui.adapter.MyTicketAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.e.o0;
import e.t.a.h.f.g.i0;
import e.t.a.h.f.k.x.d.h;
import e.t.a.h.f.k.x.h.c;
import e.t.a.i.i;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class MyTicketActivity extends BaseActivity<o0> implements i0 {
    public TextView n;
    public TextView o;
    public TextView p;
    public SmartRefreshLayout q;
    public RecyclerView r;
    public c s;
    public MyTicketAdapter u;
    public boolean t = true;
    public String v = i.c("yyyy-MM-dd");

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyTicketActivity myTicketActivity = MyTicketActivity.this;
            myTicketActivity.f3105h++;
            myTicketActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements h {
        public b() {
        }

        @Override // e.t.a.h.f.k.x.d.h
        public void a(Date date, View view) {
            MyTicketActivity.this.p.setText(i.a(date, "yyyy年MM月dd日"));
            MyTicketActivity.this.v = i.a(date, "yyyy-MM-dd");
            MyTicketActivity myTicketActivity = MyTicketActivity.this;
            myTicketActivity.f3105h = 1;
            myTicketActivity.a(false, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_my_ticket;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.p2
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                MyTicketActivity.this.j0();
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.a(view);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.b(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.c(view);
            }
        });
        this.q.setOnRefreshLoadMoreListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public /* synthetic */ void b(View view) {
        a(false, false, true);
    }

    public /* synthetic */ void c(View view) {
        c cVar = this.s;
        if (cVar != null) {
            cVar.n();
        }
    }

    public final void h0() {
        this.r.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.u = new MyTicketAdapter(R$layout.fq_item_list_lottery_my_ticket, this.t);
        this.r.setAdapter(this.u);
        this.u.bindToRecyclerView(this.r);
        this.u.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c));
    }

    public final void i0() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f3100c, new b());
        bVar.a(new boolean[]{true, true, true, false, false, false});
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
        this.s = bVar.a();
        if (e.b.a.b.b.b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.s.e().getLayoutParams();
            layoutParams.bottomMargin = e.b.a.b.b.a();
            this.s.e().setLayoutParams(layoutParams);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_lottery_my_ticket);
        this.n = (TextView) findViewById(R$id.tv_get_record);
        this.o = (TextView) findViewById(R$id.tv_use_record);
        this.p = (TextView) findViewById(R$id.tv_calendar);
        this.r = (RecyclerView) findViewById(R$id.recycler_view);
        this.q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.p.setText(i.c("yyyy年MM月dd日"));
        h0();
        i0();
        a(true, true, true);
    }

    public /* synthetic */ void j0() {
        a(true, true);
    }

    public final String k(int i2) {
        return AppUtils.getTimePickerTimeLabel(this.f3100c, i2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public o0 z() {
        return new o0(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        this.q.resetNoMoreData();
        ((o0) this.f3101d).a(this.f3103f, this.v, this.t ? 1 : 2, this.f3105h, z, z2);
    }

    public /* synthetic */ void a(View view) {
        a(true, false, true);
    }

    @Override // e.t.a.h.f.g.i0
    public void a(List<MyTicketEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.u.setNewData(list);
        } else {
            this.u.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.q, z, z2);
    }

    @Override // e.t.a.h.f.g.i0
    public void a(boolean z) {
        if (!z) {
            this.q.finishLoadMore();
        }
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        this.f3105h = 1;
        this.t = z;
        this.n.setSelected(z);
        this.o.setSelected(!z);
        this.u.a(z);
        a(z2, z3);
    }
}

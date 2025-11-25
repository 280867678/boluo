package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.ui.activity.mylive.MyClanActivity;
import com.slzhibo.library.ui.adapter.MyClanAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.l0;
import e.t.a.h.f.g.f0;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class MyClanActivity extends BaseActivity<l0> implements f0 {
    public TextView n;
    public TextView o;
    public TextView p;
    public SmartRefreshLayout q;
    public RecyclerView r;
    public MyClanAdapter s;
    public int t = -1;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.n.isSelected()) {
                MyClanActivity.this.a(-1, false, true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.o.isSelected()) {
                MyClanActivity.this.a(1, false, true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.p.isSelected()) {
                MyClanActivity.this.a(0, false, true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements OnRefreshLoadMoreListener {
        public d() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyClanActivity myClanActivity = MyClanActivity.this;
            myClanActivity.f3105h++;
            myClanActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            MyClanActivity myClanActivity = MyClanActivity.this;
            myClanActivity.f3105h = 1;
            myClanActivity.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements BaseQuickAdapter.OnItemClickListener {
        public e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MyClanEntity myClanEntity = (MyClanEntity) baseQuickAdapter.getItem(i2);
            if (myClanEntity != null) {
                LiveEntity liveEntity = new LiveEntity();
                liveEntity.liveId = myClanEntity.liveId;
                AppUtils.startSLLiveActivity(MyClanActivity.this.f3100c, liveEntity, "2", MyClanActivity.this.getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_my_clan;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.m1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                MyClanActivity.this.i0();
            }
        });
        this.n.setOnClickListener(new a());
        this.o.setOnClickListener(new b());
        this.p.setOnClickListener(new c());
        this.q.setOnRefreshLoadMoreListener(new d());
        this.s.setOnItemClickListener(new e());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        this.r.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.r.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.s = new MyClanAdapter(R$layout.fq_item_list_my_clan);
        this.r.setAdapter(this.s);
        this.s.bindToRecyclerView(this.r);
        this.s.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c));
        this.s.a(this.t);
    }

    public /* synthetic */ void i0() {
        this.f3105h = 1;
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_clan);
        this.n = (TextView) findViewById(R$id.tv_all_record);
        this.o = (TextView) findViewById(R$id.tv_already_record);
        this.p = (TextView) findViewById(R$id.tv_not_record);
        this.r = (RecyclerView) findViewById(R$id.recycler_view);
        this.q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        String[] stringArray = this.f3100c.getResources().getStringArray(R$array.fq_live_status_menu);
        this.n.setText(stringArray[0]);
        this.o.setText(stringArray[1]);
        this.p.setText(stringArray[2]);
        h0();
        a(-1, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public l0 z() {
        return new l0(this.f3100c, this);
    }

    public final void a(int i2, boolean z, boolean z2) {
        boolean z3 = true;
        this.f3105h = 1;
        this.t = i2;
        this.s.a(i2);
        this.n.setSelected(i2 == -1);
        this.o.setSelected(i2 == 1);
        TextView textView = this.p;
        if (i2 != 0) {
            z3 = false;
        }
        textView.setSelected(z3);
        a(z, z2);
    }

    public final void a(boolean z, boolean z2) {
        this.q.resetNoMoreData();
        ((l0) this.f3101d).a(this.f3103f, this.t, this.f3105h, z, z2);
    }

    @Override // e.t.a.h.f.g.f0
    public void a(List<MyClanEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.s.setNewData(list);
        } else {
            this.s.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.q, z, z2);
    }

    @Override // e.t.a.h.f.g.f0
    public void a(boolean z) {
        if (!z) {
            this.q.finishLoadMore();
        }
    }
}

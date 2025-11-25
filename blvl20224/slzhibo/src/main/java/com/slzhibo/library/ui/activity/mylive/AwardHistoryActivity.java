package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.ui.adapter.AwardsHistoryAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.o;
import e.t.a.h.f.g.h;
import e.t.a.h.f.k.x.d.f;
import e.t.a.h.f.k.x.h.c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AwardHistoryActivity extends BaseActivity<o> implements h {
    public LinearLayout n;
    public TextView o;
    public TextView p;
    public RelativeLayout q;
    public SmartRefreshLayout r;
    public RecyclerView s;
    public AwardsHistoryAdapter t;
    public c u;
    public e.t.a.h.f.k.x.h.b<String> v;
    public Date w;
    public String x;
    public String y = "";
    public boolean z = true;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            AwardHistoryEntity awardHistoryEntity = (AwardHistoryEntity) baseQuickAdapter.getItem(i2);
            if (awardHistoryEntity != null) {
                Intent intent = new Intent(AwardHistoryActivity.this.f3100c, AwardDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AwardHistoryActivity.this.z ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
                intent.putExtra(ConstantUtils.RESULT_ID, awardHistoryEntity.getWinningRecordId());
                intent.putExtra(ConstantUtils.RESULT_FLAG, AwardHistoryActivity.this.z);
                AwardHistoryActivity.this.startActivity(intent);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnRefreshLoadMoreListener {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
            awardHistoryActivity.f3105h++;
            awardHistoryActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
            awardHistoryActivity.f3105h = 1;
            awardHistoryActivity.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_awards_history;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.t.setOnItemClickListener(new a());
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.m
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                AwardHistoryActivity.this.k0();
            }
        });
        this.r.setOnRefreshLoadMoreListener(new b());
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.a(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.b(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public /* synthetic */ void c(View view) {
        a(AppealHistoryActivity.class);
    }

    public final void h0() {
        this.s.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.t = new AwardsHistoryAdapter(this.z, R$layout.fq_item_list_awards_history);
        this.s.setAdapter(this.t);
        this.t.bindToRecyclerView(this.s);
        this.t.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, this.z ? 54 : 53));
    }

    public final void i0() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R$string.fq_hd_text_all));
        arrayList.addAll(Arrays.asList(getResources().getStringArray(R$array.fq_given_award_status)));
        e.t.a.h.f.k.x.b.a aVar = new e.t.a.h.f.k.x.b.a(this.f3100c, new f() { // from class: e.t.a.h.a.c.n
            @Override // e.t.a.h.f.k.x.d.f
            public final void a(int i2, int i3, int i4, View view) {
                AwardHistoryActivity.this.a(arrayList, i2, i3, i4, view);
            }
        });
        aVar.a(this.f3100c.getString(R$string.fq_btn_cancel));
        aVar.b(this.f3100c.getString(R$string.fq_done));
        aVar.a(true);
        aVar.f(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        aVar.d(ContextCompat.getColor(this.f3100c, R$color.fq_colorRed));
        aVar.b(ContextCompat.getColor(this.f3100c, R$color.fq_text_black));
        aVar.e(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        aVar.a(ContextCompat.getColor(this.f3100c, R$color.fq_colorWhite));
        aVar.c(20);
        this.v = aVar.a();
        this.v.a(arrayList);
        if (e.b.a.b.b.b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.v.e().getLayoutParams();
            layoutParams.bottomMargin = e.b.a.b.b.a();
            this.v.e().setLayoutParams(layoutParams);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.z = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.z) {
            a(R$string.fq_hd_awards_history, R$string.fq_hd_appeal_history, new View.OnClickListener() { // from class: e.t.a.h.a.c.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AwardHistoryActivity.this.c(view);
                }
            });
        } else {
            i(R$string.fq_my_live_give_awards);
        }
        this.n = (LinearLayout) findViewById(R$id.ll_selector);
        this.o = (TextView) findViewById(R$id.fq_tv_date_pick);
        this.p = (TextView) findViewById(R$id.fq_tv_status_pick);
        this.q = (RelativeLayout) findViewById(R$id.rl_tips_shadow_bg);
        this.s = (RecyclerView) findViewById(R$id.recycler_view);
        this.r = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        int i2 = 8;
        findViewById(R$id.v_divider).setVisibility(this.z ? 8 : 0);
        findViewById(R$id.v_divider_2).setVisibility(this.z ? 8 : 0);
        findViewById(R$id.v_top).setVisibility(!this.z ? 8 : 0);
        this.n.setVisibility(this.z ? 8 : 0);
        RelativeLayout relativeLayout = this.q;
        if (this.z) {
            i2 = 0;
        }
        relativeLayout.setVisibility(i2);
        this.o.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(new Date()));
        h0();
        j0();
        i0();
        a(true, true);
    }

    public final void j0() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f3100c, new e.t.a.h.f.k.x.d.h() { // from class: e.t.a.h.a.c.k
            @Override // e.t.a.h.f.k.x.d.h
            public final void a(Date date, View view) {
                AwardHistoryActivity.this.a(date, view);
            }
        });
        bVar.a(new boolean[]{true, true, false, false, false, false});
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
        bVar.a(l(0), l(1), l(2), l(3), l(4), l(5));
        this.u = bVar.a();
        if (e.b.a.b.b.b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.u.e().getLayoutParams();
            layoutParams.bottomMargin = e.b.a.b.b.a();
            this.u.e().setLayoutParams(layoutParams);
        }
    }

    public final String k(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "" : "3" : "2" : "1" : "0";
    }

    public /* synthetic */ void k0() {
        a(true, true);
    }

    public final String l(int i2) {
        return AppUtils.getTimePickerTimeLabel(this.f3100c, i2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof AwardDetailEvent) {
            this.f3105h = 1;
            a(false, true);
        }
    }

    public /* synthetic */ void b(View view) {
        e.t.a.h.f.k.x.h.b<String> bVar = this.v;
        if (bVar != null) {
            bVar.n();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public o z() {
        return new o(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        ((o) this.f3101d).a(this.z, this.x, this.y, this.f3103f, this.f3105h, z, z2);
    }

    public /* synthetic */ void a(View view) {
        c cVar = this.u;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // e.t.a.h.f.g.h
    public void a(List<AwardHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.t.setNewData(list);
            if (this.z) {
                this.q.setVisibility(list.isEmpty() ? 8 : 0);
            }
        } else {
            this.t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.r, z, z2);
    }

    @Override // e.t.a.h.f.g.h
    public void a(boolean z) {
        if (!z) {
            this.r.finishLoadMore();
        }
    }

    public /* synthetic */ void a(Date date, View view) {
        this.w = date;
        this.o.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(this.w));
        this.x = String.valueOf(this.w.getTime());
        this.f3105h = 1;
        a(false, true);
    }

    public /* synthetic */ void a(ArrayList arrayList, int i2, int i3, int i4, View view) {
        this.p.setText((CharSequence) arrayList.get(i2));
        this.y = k(i2);
        this.f3105h = 1;
        a(false, true);
    }
}

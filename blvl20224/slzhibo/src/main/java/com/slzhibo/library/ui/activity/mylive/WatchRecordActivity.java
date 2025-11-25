package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.ui.adapter.WatchRecordAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.k1;
import e.t.a.h.f.g.c1;
import e.t.a.i.h;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchRecordActivity extends BaseActivity<k1> implements c1 {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public WatchRecordAdapter p;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.WatchRecordActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class View$OnClickListenerC0027a implements View.OnClickListener {
            public View$OnClickListenerC0027a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.a(WatchRecordEntity.class);
                WatchRecordActivity.this.p.a();
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WatchRecordActivity.this.p == null || WatchRecordActivity.this.p.getData().size() != 0) {
                SureCancelDialog.a(WatchRecordActivity.this.getString(R$string.fq_sure_clear_all_record), new View$OnClickListenerC0027a()).show(WatchRecordActivity.this.getSupportFragmentManager());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            WatchRecordActivity watchRecordActivity = WatchRecordActivity.this;
            watchRecordActivity.f3105h = 1;
            watchRecordActivity.i0();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemChildClickListener {

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ LiveEntity f3376b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ int f3377c;

            public a(LiveEntity liveEntity, int i2) {
                this.f3376b = liveEntity;
                this.f3377c = i2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h.a(WatchRecordEntity.class, "liveId = ?", this.f3376b.liveId);
                WatchRecordActivity.this.p.remove(this.f3377c);
            }
        }

        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            LiveEntity a2 = WatchRecordActivity.this.a((WatchRecordEntity) baseQuickAdapter.getItem(i2));
            if (view.getId() == R$id.rl_content) {
                if (a2 != null) {
                    AppUtils.startSLLiveActivity(WatchRecordActivity.this.f3100c, a2, "2", WatchRecordActivity.this.getString(R$string.fq_live_enter_source_watch_history));
                }
            } else if (view.getId() == R$id.tv_delete) {
                SureCancelDialog.a(WatchRecordActivity.this.getString(R$string.fq_sure_del_all_record), new a(a2, i2)).show(WatchRecordActivity.this.getSupportFragmentManager());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<List<WatchRecordEntity>> {
        public d() {
        }

        /* renamed from: a */
        public void onNext(List<WatchRecordEntity> list) {
            WatchRecordActivity.this.p.setNewData(list);
        }

        @Override // f.a.r
        public void onComplete() {
            if (WatchRecordActivity.this.f3103f != null) {
                WatchRecordActivity.this.f3103f.b();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (WatchRecordActivity.this.f3103f != null) {
                WatchRecordActivity.this.f3103f.d();
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (WatchRecordActivity.this.f3103f != null) {
                WatchRecordActivity.this.f3103f.c();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements f.a.a0.h<Boolean, List<WatchRecordEntity>> {
        public e(WatchRecordActivity watchRecordActivity) {
        }

        /* renamed from: a */
        public List<WatchRecordEntity> apply(Boolean bool) {
            return h.a(WatchRecordEntity.class, "liveTime desc", "userId = ?", UserInfoManager.getInstance().getUserId());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_watch_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new b());
        this.p.setOnItemChildClickListener(new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        ((DefaultItemAnimator) this.o.getItemAnimator()).setSupportsChangeAnimations(false);
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.o.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.p = new WatchRecordAdapter(R$layout.fq_item_list_watch_record);
        this.o.setAdapter(this.p);
        this.p.bindToRecyclerView(this.o);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 39));
    }

    public final void i0() {
        m.a(true).c(new e(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        a(R$string.fq_my_live_watch_record, R$string.fq_text_history_clear, new a());
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.n.setEnableRefresh(false);
        this.n.setEnableLoadMore(false);
        h0();
        i0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public k1 z() {
        return new k1(this.f3100c, this);
    }

    public final LiveEntity a(WatchRecordEntity watchRecordEntity) {
        LiveEntity liveEntity = new LiveEntity();
        if (watchRecordEntity == null) {
            return liveEntity;
        }
        liveEntity.liveId = watchRecordEntity.liveId;
        liveEntity.liveCoverUrl = watchRecordEntity.coverUrl;
        liveEntity.tag = watchRecordEntity.label;
        liveEntity.topic = watchRecordEntity.title;
        liveEntity.nickname = watchRecordEntity.anchorNickname;
        return liveEntity;
    }
}

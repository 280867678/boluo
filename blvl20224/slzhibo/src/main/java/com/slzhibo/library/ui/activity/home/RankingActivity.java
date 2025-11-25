package com.slzhibo.library.ui.activity.home;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.ui.activity.home.RankingActivity;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.widget.LoadingView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.a.a.j0;
import e.t.a.h.d.q.k;
import e.t.a.h.e.y0;
import e.t.a.h.f.g.r0;
import e.t.a.i.h;
import e.t.a.i.o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingActivity extends BaseActivity<y0> implements r0 {
    public int A = 4;
    public int B = 1;
    public SparseArray<List<AnchorEntity>> C = new SparseArray<>();
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public RecyclerView s;
    public SmartRefreshLayout t;
    public LinearLayout u;
    public RelativeLayout v;
    public LoadingView w;
    public LinearLayout x;
    public RankingAdapter y;
    public RankingHeadView z;

    /* loaded from: classes2.dex */
    public class b extends k {
        public b() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(View view) {
            AppUtils.toNobilityOpenActivity(RankingActivity.this.f3100c, null);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(UserEntity userEntity, String str) {
            super.a(userEntity, str);
            UserAchieveDialog.a(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class c extends k {
        public c() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(UserEntity userEntity, String str) {
            super.a(userEntity, str);
            UserAchieveDialog.a(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void b(AnchorEntity anchorEntity) {
            super.b(anchorEntity);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_ranking;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.a(view);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.b(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.c(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.d(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.e(view);
            }
        });
        this.t.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.a.a.n
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingActivity.this.a(refreshLayout);
            }
        });
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.a.s
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                RankingActivity.this.j0();
            }
        });
        this.y.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.a.r
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                RankingActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.y.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.l
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                RankingActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
        this.z.setOnUserCardCallback(new a());
        findViewById(R$id.tv_bottom_top).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingActivity.this.f(view);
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
        k0();
        a(false, false);
    }

    public /* synthetic */ void e(View view) {
        a(3, true, false);
    }

    public /* synthetic */ void f(View view) {
        RankingAllDialog.a(this.A, new j0(this)).show(getSupportFragmentManager());
    }

    public /* synthetic */ void g(View view) {
        AppUtils.toNobilityOpenActivity(this.f3100c, null);
    }

    public final String h0() {
        int i2 = this.B;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_WEEK : "month" : ConstantUtils.TOP_DAY;
    }

    public final void i0() {
        ((DefaultItemAnimator) this.s.getItemAnimator()).setSupportsChangeAnimations(false);
        this.z = new RankingHeadView(this.f3100c);
        this.s.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.y = new RankingAdapter(R$layout.fq_item_list_live_top_new, 4);
        this.s.setAdapter(this.y);
        this.y.bindToRecyclerView(this.s);
        this.y.addHeaderView(this.z);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_home_top);
        this.p = (TextView) findViewById(R$id.tv_day_top);
        this.q = (TextView) findViewById(R$id.tv_month_top);
        this.r = (TextView) findViewById(R$id.tv_all_top);
        this.n = (TextView) findViewById(R$id.tv_charm_top);
        this.o = (TextView) findViewById(R$id.tv_strength_top);
        this.s = (RecyclerView) findViewById(R$id.recycler_view);
        this.u = (LinearLayout) findViewById(R$id.ll_empty_view);
        this.w = (LoadingView) findViewById(R$id.iv_loading);
        this.x = (LinearLayout) findViewById(R$id.ll_content_bg);
        TextView textView = (TextView) findViewById(R$id.tv_bottom_top);
        this.t = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.v = (RelativeLayout) findViewById(R$id.rl_bottom_top_bg);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        i0();
        n(4);
        ((y0) this.f3101d).a(this.w, this.x);
    }

    public /* synthetic */ void j0() {
        this.C.clear();
        a(true, false);
    }

    public final List<AnchorEntity> k(int i2) {
        if (i2 == 1) {
            return this.C.get(11);
        }
        if (i2 == 2) {
            return this.C.get(12);
        }
        if (i2 != 3) {
            return new ArrayList();
        }
        return this.C.get(13);
    }

    public final void k0() {
        if (this.A == 4) {
            int i2 = this.B;
            if (i2 == 1) {
                this.C.remove(11);
            } else if (i2 == 2) {
                this.C.remove(12);
            } else if (i2 == 3) {
                this.C.remove(13);
            }
        } else {
            int i3 = this.B;
            if (i3 == 1) {
                this.C.remove(21);
            } else if (i3 == 2) {
                this.C.remove(22);
            } else if (i3 == 3) {
                this.C.remove(23);
            }
        }
    }

    public final List<AnchorEntity> l(int i2) {
        if (i2 == 1) {
            return this.C.get(21);
        }
        if (i2 == 2) {
            return this.C.get(22);
        }
        if (i2 != 3) {
            return new ArrayList();
        }
        return this.C.get(23);
    }

    public final void l0() {
        this.w.setVisibility(4);
        this.x.setVisibility(0);
        this.w.c();
    }

    public final void m(int i2) {
        Drawable drawable = ContextCompat.getDrawable(this.f3100c, R$drawable.fq_shape_top_tag_red_divider);
        this.p.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 1 ? drawable : null);
        this.q.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 2 ? drawable : null);
        TextView textView = this.r;
        if (i2 != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    public final void n(int i2) {
        this.A = i2;
        boolean z = true;
        this.n.setSelected(i2 == 4);
        TextView textView = this.o;
        if (i2 != 5) {
            z = false;
        }
        textView.setSelected(z);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.C;
        if (sparseArray != null) {
            sparseArray.clear();
            this.C = null;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof LiveTopAttentionEvent) {
            k0();
            a(false, false);
        }
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
        l0();
    }

    public /* synthetic */ void c(View view) {
        a(1, true, false);
    }

    public /* synthetic */ void d(View view) {
        a(2, true, false);
    }

    public final void e(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.f3100c, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_ranking));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public y0 z() {
        return new y0(this.f3100c, this);
    }

    /* loaded from: classes2.dex */
    public class a extends k {
        public a() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                if (RankingActivity.this.A == 5) {
                    RankingActivity.this.d(anchorEntity);
                } else {
                    RankingActivity.this.e(anchorEntity);
                }
            }
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(View view, AnchorEntity anchorEntity) {
            if (AppUtils.isAttentionUser(RankingActivity.this.f3100c, anchorEntity.userId) && RankingActivity.this.A != 5) {
                RankingActivity.this.a(anchorEntity, view);
            }
        }
    }

    public /* synthetic */ void b(View view) {
        n(5);
        this.y.d(5);
        a(true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r7.equals(com.slzhibo.library.utils.ConstantUtils.TOP_DAY) != false) goto L_0x0045;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(List<String> r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x004f
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L_0x000a
            goto L_0x004f
        L_0x000a:
            r1 = 0
            java.lang.Object r7 = r7.get(r1)
            java.lang.String r7 = (java.lang.String) r7
            r2 = -1
            int r3 = r7.hashCode()
            r4 = 99228(0x1839c, float:1.39048E-40)
            r5 = 2
            if (r3 == r4) goto L_0x003b
            r1 = 3645428(0x379ff4, float:5.108333E-39)
            if (r3 == r1) goto L_0x0031
            r1 = 104080000(0x6342280, float:3.3879584E-35)
            if (r3 == r1) goto L_0x0027
            goto L_0x0044
        L_0x0027:
            java.lang.String r1 = "month"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 2
            goto L_0x0045
        L_0x0031:
            java.lang.String r1 = "week"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x003b:
            java.lang.String r3 = "day"
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r1 = -1
        L_0x0045:
            if (r1 == 0) goto L_0x004f
            if (r1 == r0) goto L_0x004d
            if (r1 == r5) goto L_0x004c
            return r0
        L_0x004c:
            return r5
        L_0x004d:
            r7 = 3
            return r7
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.home.RankingActivity.c(java.util.List):int");
    }

    @Override // e.t.a.h.f.g.r0
    public void d() {
        this.p.setVisibility(0);
        this.r.setVisibility(0);
        this.q.setVisibility(0);
        a(1, false, true);
    }

    public /* synthetic */ void a(View view) {
        n(4);
        this.y.d(4);
        a(true, false);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (this.A == 5) {
            d(anchorEntity);
        } else if (anchorEntity != null) {
            e(anchorEntity);
        }
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        k0();
        a(false, false);
        this.t.finishRefresh();
    }

    public final void d(List<AnchorEntity> list) {
        if (list != null) {
            this.z.a(list, this.A);
            if (list.size() >= 1) {
                this.y.setNewData(list.subList(1, list.size()));
            }
            int i2 = 0;
            this.u.setVisibility(list.size() == 0 ? 0 : 4);
            RecyclerView recyclerView = this.s;
            if (list.size() == 0) {
                i2 = 4;
            }
            recyclerView.setVisibility(i2);
        }
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null && AppUtils.isAttentionUser(this.f3100c, anchorEntity.userId)) {
            a(anchorEntity, view);
        }
    }

    @Override // e.t.a.h.f.g.r0
    public void b(List<AnchorEntity> list, int i2, boolean z) {
        if (z) {
            l0();
        }
        if (list != null) {
            a(list, i2);
            d(list);
        }
    }

    public final void d(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.a(13, new View.OnClickListener() { // from class: e.t.a.h.a.a.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingActivity.this.g(view);
                }
            }).show(getSupportFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            UserNobilityAvatarDialog.a(anchorEntity, 2, false, false, false, new b()).show(getSupportFragmentManager());
        } else {
            UserNormalAvatarDialog.a(anchorEntity, 2, false, false, false, new c()).show(getSupportFragmentManager());
        }
    }

    public final void b(List<AnchorEntity> list, int i2) {
        if (i2 == 1) {
            this.C.put(21, list);
        } else if (i2 == 2) {
            this.C.put(22, list);
        } else if (i2 == 3) {
            this.C.put(23, list);
        }
    }

    public final void a(int i2, boolean z, boolean z2) {
        this.B = i2;
        boolean z3 = false;
        this.p.setSelected(i2 == 1);
        this.q.setSelected(i2 == 2);
        TextView textView = this.r;
        if (i2 == 3) {
            z3 = true;
        }
        textView.setSelected(z3);
        m(i2);
        a(z, z2);
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.A == 4) {
            List<AnchorEntity> k = k(this.B);
            if (k != null) {
                d(k);
                return;
            }
            T t = this.f3101d;
            if (t != 0) {
                ((y0) t).a(this.f3103f, h0(), this.B, z3, z2);
                return;
            }
            return;
        }
        List<AnchorEntity> l = l(this.B);
        if (l != null) {
            d(l);
            return;
        }
        T t2 = this.f3101d;
        if (t2 != 0) {
            ((y0) t2).b(this.f3103f, h0(), this.B, z3, z2);
        }
    }

    @Override // e.t.a.h.f.g.r0
    public void a(List<AnchorEntity> list, int i2, boolean z) {
        if (z) {
            l0();
        }
        if (list != null) {
            b(list, i2);
            d(list);
        }
    }

    @Override // e.t.a.h.f.g.r0
    public void a() {
        h.a.a.c.d().b(new AttentionEvent());
    }

    @Override // e.t.a.h.f.g.r0
    public void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.p.setVisibility(0);
            this.r.setVisibility(0);
            this.q.setVisibility(0);
            a(1, false, true);
            return;
        }
        for (String str : list) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case 96673:
                    if (str.equals("all")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 99228:
                    if (str.equals(ConstantUtils.TOP_DAY)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3645428:
                    if (str.equals(ConstantUtils.TOP_WEEK)) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 104080000:
                    if (str.equals("month")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                this.p.setVisibility(0);
            } else if (c2 == 1) {
                this.r.setVisibility(0);
            } else if (c2 == 2) {
                this.q.setVisibility(0);
            } else if (c2 == 3) {
                this.v.setVisibility(0);
            }
        }
        a(c(list), false, true);
    }

    public final void a(List<AnchorEntity> list, int i2) {
        if (i2 == 1) {
            this.C.put(11, list);
        } else if (i2 == 2) {
            this.C.put(12, list);
        } else if (i2 == 3) {
            this.C.put(13, list);
        }
    }

    public final void a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        j(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        h.a(anchorEntity.userId, z);
        ((y0) this.f3101d).a(anchorEntity.userId, z ? 1 : 0);
        o.a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.name, getString(R$string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }
}

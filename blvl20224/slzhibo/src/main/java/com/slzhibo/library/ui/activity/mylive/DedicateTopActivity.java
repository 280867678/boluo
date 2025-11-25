package com.slzhibo.library.ui.activity.mylive;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.activity.mylive.DedicateTopActivity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.u;
import e.t.a.h.f.g.n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class DedicateTopActivity extends BaseActivity<u> implements n {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public RecyclerView r;
    public SmartRefreshLayout s;
    public DedicateTopAdapter t;
    public int u = 1;
    public SparseArray<List<AnchorEntity>> v = new SparseArray<>();

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_dedicate_top;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.a(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.b(view);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.c(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DedicateTopActivity.this.d(view);
            }
        });
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.n0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                DedicateTopActivity.this.j0();
            }
        });
        this.s.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.a.c.r0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                DedicateTopActivity.this.a(refreshLayout);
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
        this.f3105h = 1;
        a(false, true);
    }

    public /* synthetic */ void a(View view) {
        a(1, true, true);
    }

    public /* synthetic */ void b(View view) {
        a(4, true, true);
    }

    public /* synthetic */ void c(View view) {
        a(3, true, true);
    }

    public /* synthetic */ void d(View view) {
        a(2, true, true);
    }

    public final String h0() {
        int i2 = this.u;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? ConstantUtils.TOP_DAY : "month" : ConstantUtils.TOP_WEEK : "all" : ConstantUtils.TOP_DAY;
    }

    public final void i0() {
        ((DefaultItemAnimator) this.r.getItemAnimator()).setSupportsChangeAnimations(false);
        this.r.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.t = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top);
        this.r.setAdapter(this.t);
        this.t.bindToRecyclerView(this.r);
        this.t.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 33));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_dedicate);
        this.n = (TextView) findViewById(R$id.tv_day_top);
        this.o = (TextView) findViewById(R$id.tv_week_top);
        this.p = (TextView) findViewById(R$id.tv_month_top);
        this.q = (TextView) findViewById(R$id.tv_all_top);
        this.r = (RecyclerView) findViewById(R$id.recycler_view);
        this.s = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        i0();
        a(1, true, true);
    }

    public /* synthetic */ void j0() {
        this.v.clear();
        this.f3105h = 1;
        a(true, true);
    }

    public final List<AnchorEntity> k(int i2) {
        SparseArray<List<AnchorEntity>> sparseArray = this.v;
        if (sparseArray == null) {
            return null;
        }
        if (i2 == 1) {
            return sparseArray.get(11);
        }
        if (i2 == 2) {
            return sparseArray.get(13);
        }
        if (i2 == 3) {
            return sparseArray.get(12);
        }
        if (i2 != 4) {
            return new ArrayList();
        }
        return sparseArray.get(14);
    }

    public final void k0() {
        SparseArray<List<AnchorEntity>> sparseArray = this.v;
        if (sparseArray != null) {
            int i2 = this.u;
            if (i2 == 1) {
                sparseArray.remove(11);
            } else if (i2 == 2) {
                sparseArray.remove(13);
            } else if (i2 == 3) {
                sparseArray.remove(12);
            } else if (i2 == 4) {
                sparseArray.remove(14);
            }
        }
    }

    public final void l(int i2) {
        Drawable drawable = getResources().getDrawable(R$drawable.fq_shape_top_tag_red_divider);
        this.n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 1 ? drawable : null);
        this.p.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 4 ? drawable : null);
        this.o.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 3 ? drawable : null);
        TextView textView = this.q;
        if (i2 != 2) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.v;
        if (sparseArray != null) {
            sparseArray.clear();
            this.v = null;
        }
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        k0();
        this.f3105h = 1;
        a(false, true);
        this.s.finishRefresh();
    }

    public final List<AnchorEntity> c(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.isEmpty() ? new ArrayList() : list;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public u z() {
        return new u(this.f3100c, this);
    }

    public final void a(int i2, boolean z, boolean z2) {
        this.u = i2;
        boolean z3 = false;
        this.n.setSelected(i2 == 1);
        this.o.setSelected(i2 == 3);
        this.p.setSelected(i2 == 4);
        TextView textView = this.q;
        if (i2 == 2) {
            z3 = true;
        }
        textView.setSelected(z3);
        l(i2);
        a(z, z2);
    }

    public final void a(boolean z, boolean z2) {
        List<AnchorEntity> k = k(this.u);
        if (k != null) {
            this.t.setNewData(k);
        } else {
            ((u) this.f3101d).a(this.f3103f, h0(), this.f3105h, z, z2);
        }
    }

    @Override // e.t.a.h.f.g.n
    public void a(List<AnchorEntity> list, boolean z, boolean z2) {
        a(list, this.u);
        this.t.setNewData(list);
    }

    public final void a(List<AnchorEntity> list, int i2) {
        if (this.v == null) {
            this.v = new SparseArray<>();
        }
        if (i2 == 1) {
            this.v.put(11, c(list));
        } else if (i2 == 2) {
            this.v.put(13, c(list));
        } else if (i2 == 3) {
            this.v.put(12, c(list));
        } else if (i2 == 4) {
            this.v.put(14, c(list));
        }
    }
}

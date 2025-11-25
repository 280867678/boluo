package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.WithdrawAccountActivity;
import com.blmvl.blvl.adapter.WithdrawAccountAdapter;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.blmvl.blvl.event.DelWithdrawAccountEvent;
import com.blmvl.blvl.event.SelectWithdrawAccountEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.f.x;
import e.c.a.k.a0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WithdrawAccountActivity extends AbsActivity implements d, WithdrawAccountAdapter.a, BaseListViewAdapter.a<WithdrawAccountBean> {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f638b;

    /* renamed from: c  reason: collision with root package name */
    public SmartRefreshLayout f639c;

    /* renamed from: d  reason: collision with root package name */
    public MultipleStatusLayout f640d;

    /* renamed from: e  reason: collision with root package name */
    public WithdrawAccountAdapter f641e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f642f = false;

    /* renamed from: g  reason: collision with root package name */
    public int f643g;

    /* renamed from: h  reason: collision with root package name */
    public Dialog f644h;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            WithdrawAccountActivity.this.G();
            if (WithdrawAccountActivity.this.f641e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f640d.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            WithdrawAccountActivity.this.G();
            if (!TextUtils.isEmpty(str)) {
                m0.c(WithdrawAccountActivity.this, str);
            }
            if (WithdrawAccountActivity.this.f641e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f640d.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            WithdrawAccountActivity.this.G();
            if (WithdrawAccountActivity.this.f641e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f640d.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List parseArray;
            super.onSuccess(str, str2, z, z2);
            WithdrawAccountActivity.this.G();
            try {
                if (!TextUtils.isEmpty(str) && (parseArray = JSON.parseArray(str, WithdrawAccountBean.class)) != null && !parseArray.isEmpty()) {
                    WithdrawAccountActivity.this.f641e.refreshAddItems(parseArray);
                }
                if (WithdrawAccountActivity.this.f641e.getItemCount() == 0) {
                    WithdrawAccountActivity.this.f640d.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements p.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WithdrawAccountBean f646a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f647b;

        /* loaded from: classes.dex */
        public class a extends e.c.a.i.a {
            public a() {
            }

            @Override // e.c.a.i.a
            public void onError() {
                super.onError();
                p.a(WithdrawAccountActivity.this.f644h);
            }

            @Override // e.c.a.i.a
            public void onException(int i2, String str) {
                super.onException(i2, str);
                p.a(WithdrawAccountActivity.this.f644h);
                if (!TextUtils.isEmpty(str)) {
                    m0.c(WithdrawAccountActivity.this, str);
                }
            }

            @Override // e.c.a.i.a
            public void onNetworkError() {
                super.onNetworkError();
                p.a(WithdrawAccountActivity.this.f644h);
            }

            @Override // e.c.a.i.a
            public void onSuccess(String str, String str2, boolean z, boolean z2) {
                try {
                    p.a(WithdrawAccountActivity.this.f644h);
                    if (WithdrawAccountActivity.this.f641e != null) {
                        WithdrawAccountActivity.this.f641e.removeItem(b.this.f647b);
                    }
                    if (WithdrawAccountActivity.this.f641e.getItemCount() == 0) {
                        WithdrawAccountActivity.this.f640d.c();
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        m0.c(WithdrawAccountActivity.this, str2);
                    }
                    c.d().a(new DelWithdrawAccountEvent(b.this.f646a));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        public b(WithdrawAccountBean withdrawAccountBean, int i2) {
            this.f646a = withdrawAccountBean;
            this.f647b = i2;
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            WithdrawAccountActivity withdrawAccountActivity = WithdrawAccountActivity.this;
            p.a(withdrawAccountActivity, withdrawAccountActivity.f644h);
            e.c.a.i.d.d(this.f646a.getId(), new a());
        }
    }

    public final void G() {
        this.f642f = false;
        this.f639c.d();
        p.a(this.f644h);
    }

    public final void N() {
        this.f638b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f639c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f639c.a(a0.b(this));
        this.f639c.a(this);
        this.f640d = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f640d.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WithdrawAccountActivity.this.a(view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f638b.setLayoutManager(linearLayoutManager);
        this.f641e = new WithdrawAccountAdapter(this.f643g, this);
        this.f641e.setOnItemClickListener(this);
        this.f638b.setAdapter(this.f641e);
        this.f639c.a();
        this.f644h = p.a(this);
    }

    public final void Q() {
        this.f640d.a();
        p.a(this, this.f644h);
        e.c.a.i.d.y(new a());
    }

    public final void R() {
        if (!this.f642f) {
            this.f642f = true;
            Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        try {
            x xVar = new x(this);
            xVar.a(new x.b() { // from class: e.c.a.c.r2
                @Override // e.c.a.f.x.b
                public final void onComplete() {
                    WithdrawAccountActivity.this.R();
                }
            });
            p.a(this, xVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_withdraw_account;
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        R();
    }

    public static void a(Context context, int i2) {
        Intent intent = new Intent(context, WithdrawAccountActivity.class);
        intent.putExtra("accountID", i2);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.f643g = getIntent().getIntExtra("accountID", -1);
        N();
        d(getString(R.string.str_withdraw_account));
        c(getString(R.string.str_add));
        v.a("BL_WITHDRAW_ACCOUNT_PAGE");
    }

    public /* synthetic */ void a(View view) {
        this.f639c.a();
    }

    @Override // com.blmvl.blvl.adapter.WithdrawAccountAdapter.a
    public void a(WithdrawAccountBean withdrawAccountBean, int i2) {
        p.a(this, n.a((int) R.string.withdraw_account_delete), new b(withdrawAccountBean, i2));
    }

    public void a(View view, WithdrawAccountBean withdrawAccountBean, int i2) {
        c.d().a(new SelectWithdrawAccountEvent(withdrawAccountBean));
        finish();
    }
}

package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.ui.activity.mylive.MyAccountActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenRecordActivity;
import com.slzhibo.library.ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.j0;
import e.t.a.h.f.g.d0;
import e.t.a.i.o;
import e.t.a.i.v;

/* loaded from: classes2.dex */
public class MyAccountActivity extends BaseActivity<j0> implements d0 {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public boolean r = false;

    /* loaded from: classes2.dex */
    public class a implements v.c {
        public a() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            MyAccountActivity.this.a(NobilityOpenRecordActivity.class);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements v.c {
        public b() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            Intent intent = new Intent(MyAccountActivity.this.f3100c, IncomeRecordActivity.class);
            intent.putExtra(ConstantUtils.IS_AUTH, MyAccountActivity.this.r);
            MyAccountActivity.this.startActivity(intent);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements v.c {
        public c() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            AppUtils.onRechargeListener(MyAccountActivity.this.f3100c);
            o.d(MyAccountActivity.this.getString(R$string.fq_my_account_recharge_entrance));
        }
    }

    /* loaded from: classes2.dex */
    public class d implements v.c {
        public d() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            NobilityGoldUseDescDialog.a("typeGold").show(MyAccountActivity.this.getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_my_account;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.h1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                MyAccountActivity.this.h0();
            }
        });
        v.a().a(findViewById(R$id.tv_nobility_open), 500, new a());
        v.a().a(findViewById(R$id.tv_income_record), 500, new b());
        v.a().a(findViewById(R$id.tv_recharge), 500, new c());
        v.a().a(findViewById(R$id.iv_help), 500, new d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.d0
    public void b() {
    }

    public /* synthetic */ void h0() {
        ((j0) this.f3101d).a(this.f3103f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.r = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        this.n = (TextView) findViewById(R$id.tv_gold);
        this.o = (TextView) findViewById(R$id.tv_gold_general);
        this.p = (TextView) findViewById(R$id.tv_gold_nobility);
        this.q = (TextView) findViewById(R$id.tv_frozen);
        d(getString(R$string.fq_my_account));
        ((j0) this.f3101d).a(this.f3103f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            ((j0) this.f3101d).a(this.f3103f);
        }
    }

    @Override // e.t.a.h.f.g.d0
    public void a(MyAccountEntity myAccountEntity) {
        this.q.setVisibility(myAccountEntity.isFrozen() ? 0 : 4);
        this.n.setText(AppUtils.formatDisplayPrice(myAccountEntity.getAccountBalance(), true));
        this.o.setText(Html.fromHtml(getString(R$string.fq_my_account_virtual_currency_general, new Object[]{AppUtils.formatDisplayPrice(myAccountEntity.price, true)})));
        this.p.setText(Html.fromHtml(getString(R$string.fq_my_account_virtual_currency_nobility, new Object[]{AppUtils.formatDisplayPrice(myAccountEntity.nobilityPrice, true)})));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public j0 z() {
        return new j0(this.f3100c, this);
    }
}

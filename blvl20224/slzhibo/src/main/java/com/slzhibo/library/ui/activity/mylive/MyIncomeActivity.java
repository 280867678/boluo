package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import e.t.a.h.a.c.n1;
import e.t.a.h.a.c.o1;
import e.t.a.h.e.m0;
import e.t.a.h.f.g.g0;

/* loaded from: classes2.dex */
public class MyIncomeActivity extends BaseActivity<m0> implements g0 {
    public static /* synthetic */ void a(View view) {
    }

    public static /* synthetic */ void b(View view) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_my_income;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        findViewById(R$id.tv_convert).setOnClickListener(n1.f12129b);
        findViewById(R$id.tv_withdraw).setOnClickListener(o1.f12136b);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_my_income);
        TextView textView = (TextView) findViewById(R$id.tv_number);
        ((m0) this.f3101d).i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public m0 z() {
        return new m0(this.f3100c, this);
    }
}

package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import e.c.a.k.v;
import e.f.a.d.s;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class RechargeResultActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public TextView f407b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f408c;

    public static void a(Context context) {
        s.a(context, RechargeResultActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.c(true);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f407b = (TextView) findViewById(R.id.btn_back_home);
        this.f408c = (TextView) findViewById(R.id.btn_view_record);
        this.f407b.setOnClickListener(this);
        this.f408c.setOnClickListener(this);
        v.a("BL_RECHARGE_RESULT_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_back_home) {
            finish();
            MainActivity.a(this);
        } else if (view.getId() == R.id.btn_view_record) {
            finish();
            RechargeRecordActivity.a(this);
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_recharge_result;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
    }
}

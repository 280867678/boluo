package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.WithdrawApplySuccessActivity;
import e.c.a.k.v;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WithdrawApplySuccessActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public TextView f659b;

    public static void a(Context context) {
        context.startActivity(new Intent(context, WithdrawApplySuccessActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.c(true);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f659b = (TextView) findViewById(R.id.btn_finish);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_withdraw_apply_success;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        this.f659b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WithdrawApplySuccessActivity.this.a(view);
            }
        });
        v.a("BL_WITHDRAW_APPLY_SUCCESS_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

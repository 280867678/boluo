package com.comod.baselib.activity;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import com.comod.baselib.BaseAppContext;
import com.comod.baselib.R$color;
import com.comod.baselib.R$id;
import e.k.a.g;

/* loaded from: classes.dex */
public abstract class AbsActivity extends AppCompatActivity {
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.a(true, R$color.white);
        b2.c(true);
        b2.c(R$color.white);
        b2.w();
    }

    public abstract void a(Bundle bundle);

    public void backClick(View view) {
        try {
            if (view.getId() == R$id.img_back) {
                onBackPressed();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            B();
            BaseAppContext.a().a(this);
            setContentView(z());
            a(bundle);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            BaseAppContext.a().b(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void subTitleClick(View view) {
    }

    public abstract int z();
}

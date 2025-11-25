package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.RegisterLoginActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.i.d;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.q0;
import e.k.a.g;
import h.a.a.c;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class RegisterLoginActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public Dialog f409b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f410c;

    /* renamed from: d  reason: collision with root package name */
    public RoundedImageView f411d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f412e;

    /* renamed from: f  reason: collision with root package name */
    public EditText f413f;

    /* renamed from: g  reason: collision with root package name */
    public EditText f414g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f415h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f416i;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m.a(RegisterLoginActivity.this.f409b);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (TextUtils.isEmpty(str)) {
                str = q0.a((int) R.string.str_register_fail);
            }
            m0.a(str);
            m.a(RegisterLoginActivity.this.f409b);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m0.a(q0.a((int) R.string.str_register_success));
            m.a(RegisterLoginActivity.this.f409b);
            c.d().a(new RegSuccessEvent());
            RegisterLoginActivity.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m.a(RegisterLoginActivity.this.f409b);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (TextUtils.isEmpty(str)) {
                str = q0.a((int) R.string.str_login_fail);
            }
            m0.a(str);
            m.a(RegisterLoginActivity.this.f409b);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m0.a(q0.a((int) R.string.str_login_success));
            m.a(RegisterLoginActivity.this.f409b);
            c.d().a(new RegSuccessEvent());
            RegisterLoginActivity.this.finish();
        }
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
        this.f410c = (ImageView) findViewById(R.id.img_close);
        this.f410c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterLoginActivity.this.a(view);
            }
        });
        this.f411d = (RoundedImageView) findViewById(R.id.img_avatar);
        s.a(AppUser.getInstance().getUser().getAvatar_url(), this.f411d);
        this.f412e = (TextView) findViewById(R.id.tv_register_tips);
        this.f412e.setText("歡迎來到菠蘿視頻");
        this.f413f = (EditText) findViewById(R.id.et_phone);
        this.f414g = (EditText) findViewById(R.id.et_password);
        this.f415h = (TextView) findViewById(R.id.btn_register);
        this.f416i = (TextView) findViewById(R.id.btn_login);
        this.f415h.setOnClickListener(this);
        this.f416i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String trim = this.f413f.getText().toString().trim();
        String trim2 = this.f414g.getText().toString().trim();
        if (view.getId() == R.id.btn_register) {
            if (trim.equals("")) {
                m0.a(q0.a((int) R.string.str_input_phone_hint));
            } else if (trim2.equals("")) {
                m0.a(q0.a((int) R.string.input_password_hint));
            } else {
                m.a(this, this.f409b);
                d.d(trim, trim2, new a());
            }
        } else if (view.getId() != R.id.btn_login) {
        } else {
            if (trim.equals("")) {
                m0.a(q0.a((int) R.string.str_input_phone_hint));
            } else if (trim2.equals("")) {
                m0.a(q0.a((int) R.string.input_password_hint));
            } else {
                m.a(this, this.f409b);
                d.b(trim, trim2, new b());
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_registr_login;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, RegisterLoginActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        this.f409b = m.a(this, q0.a((int) R.string.loading));
        v.a("BL_REGISTER_LOGIN_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.SwitchAccountActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.k.a.g;
import h.a.a.c;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SwitchAccountActivity extends AbsActivity implements TextWatcher, View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f511b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f512c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f513d;

    /* renamed from: e  reason: collision with root package name */
    public String f514e = "";

    /* renamed from: f  reason: collision with root package name */
    public String f515f;

    /* renamed from: g  reason: collision with root package name */
    public Dialog f516g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f517h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f518i;
    public TextView j;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(SwitchAccountActivity.this.f516g);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(SwitchAccountActivity.this.f516g);
            if (!TextUtils.isEmpty(str)) {
                m0.c(SwitchAccountActivity.this, str);
            } else {
                m0.c(SwitchAccountActivity.this, n.a((int) R.string.login_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(SwitchAccountActivity.this.f516g);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SwitchAccountActivity.this.G();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.h.a<UserBean> {
        public b() {
        }

        public void a(UserBean userBean) {
            p.a(SwitchAccountActivity.this.f516g);
            if (userBean != null) {
                SwitchAccountActivity switchAccountActivity = SwitchAccountActivity.this;
                m0.c(switchAccountActivity, switchAccountActivity.getResources().getString(R.string.login_success));
                SwitchAccountActivity.this.finish();
                c.d().a(new RegSuccessEvent());
            }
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
        d.b(new b());
    }

    public final void N() {
        try {
            this.f515f = getIntent().getStringExtra("phone_num");
            this.f514e = getIntent().getStringExtra("country_code");
            if (!TextUtils.isEmpty(this.f515f) && !TextUtils.isEmpty(this.f514e)) {
                this.f511b = (ImageView) findViewById(R.id.img_close);
                this.f511b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SwitchAccountActivity.this.a(view);
                    }
                });
                this.f512c = (EditText) findViewById(R.id.edit_password);
                this.f512c.addTextChangedListener(this);
                this.f513d = (TextView) findViewById(R.id.btn_switch);
                this.f513d.setOnClickListener(this);
                this.f517h = (TextView) findViewById(R.id.tv_find_pwd);
                this.f517h.setOnClickListener(this);
                this.f518i = (RoundedImageView) findViewById(R.id.img_avatar);
                s.b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f518i);
                this.j = (TextView) findViewById(R.id.tv_register_tips);
                this.j.setText("歡迎來到菠蘿視頻");
                return;
            }
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        try {
            String trim = this.f512c.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f512c.setError(n.a((int) R.string.reg_input_pwd_1));
                this.f512c.requestFocus();
                return;
            }
            this.f516g = p.a(this, n.a((int) R.string.login_ing));
            p.a(this, this.f516g);
            h(trim);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        this.f513d.setEnabled(!TextUtils.isEmpty(this.f512c.getText().toString().trim()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    public final void h(String str) {
        try {
            d.f(this.f515f, str, new a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_switch) {
            Q();
        } else if (view.getId() == R.id.tv_find_pwd) {
            RetrievePwdVerifyActivity.a(this);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        R();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_switch_account;
    }

    public static void a(Context context, String str, String str2) {
        Intent intent = new Intent(context, SwitchAccountActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        N();
        v.a("BL_SWITCH_ACCOUNT_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

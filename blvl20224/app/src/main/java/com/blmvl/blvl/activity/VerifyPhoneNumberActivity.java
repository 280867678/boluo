package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VerifyPhoneNumberActivity;
import com.blmvl.blvl.bean.AppUser;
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
import h.a.a.l;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VerifyPhoneNumberActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f540b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f541c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f542d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f543e;

    /* renamed from: f  reason: collision with root package name */
    public String f544f = "86";

    /* renamed from: g  reason: collision with root package name */
    public Dialog f545g;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f546h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f547i;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f548a;

        public a(String str) {
            this.f548a = str;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(VerifyPhoneNumberActivity.this.f545g);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(VerifyPhoneNumberActivity.this.f545g);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VerifyPhoneNumberActivity.this, str);
            } else {
                m0.c(VerifyPhoneNumberActivity.this, n.a((int) R.string.verify_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(VerifyPhoneNumberActivity.this.f545g);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            if (!JSON.parseObject(str).getBooleanValue("has")) {
                VerifyPhoneNumberActivity verifyPhoneNumberActivity = VerifyPhoneNumberActivity.this;
                RegisterOrLoginActivity.a(verifyPhoneNumberActivity, verifyPhoneNumberActivity.f544f, this.f548a);
            } else {
                VerifyPhoneNumberActivity verifyPhoneNumberActivity2 = VerifyPhoneNumberActivity.this;
                SwitchAccountActivity.a(verifyPhoneNumberActivity2, verifyPhoneNumberActivity2.f544f, this.f548a);
            }
            p.a(VerifyPhoneNumberActivity.this.f545g);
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
        try {
            this.f540b = (ImageView) findViewById(R.id.img_close);
            this.f540b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VerifyPhoneNumberActivity.this.a(view);
                }
            });
            this.f541c = (TextView) findViewById(R.id.tv_country_code);
            this.f541c.setOnClickListener(this);
            this.f542d = (EditText) findViewById(R.id.et_phone);
            this.f542d.addTextChangedListener(this);
            this.f543e = (TextView) findViewById(R.id.btn_next);
            this.f543e.setOnClickListener(this);
            this.f546h = (RoundedImageView) findViewById(R.id.img_avatar);
            s.b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f546h);
            this.f547i = (TextView) findViewById(R.id.tv_register_tips);
            this.f547i.setText("歡迎來到菠蘿視頻");
            c.d().c(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        this.f543e.setEnabled(!TextUtils.isEmpty(this.f542d.getText().toString().trim()));
    }

    public final void Q() {
        String trim = this.f542d.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f542d.setError(n.a((int) R.string.str_input_phone_hint));
            this.f542d.requestFocus();
            return;
        }
        h(trim);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    public final void h(String str) {
        try {
            this.f545g = p.a(this, n.a((int) R.string.verifying));
            p.a(this, this.f545g);
            d.h(this.f544f, str, new a(str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1 && i3 == -1 && intent != null && intent.getExtras() != null) {
            this.f544f = intent.getExtras().getString("country_code");
            this.f541c.setText(String.format("+%s", this.f544f));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_country_code) {
            SelectCountryCodeActivity.a(this, this.f544f, 1);
        } else if (view.getId() == R.id.btn_next) {
            Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        finish();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_verify_phone_number;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        v.a("BL_VERIFY_PHONE_NUMBER_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

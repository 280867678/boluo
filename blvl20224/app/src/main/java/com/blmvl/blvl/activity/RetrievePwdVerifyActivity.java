package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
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
import com.blmvl.blvl.activity.RetrievePwdVerifyActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.ModPwdSuccessEvent;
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
public class RetrievePwdVerifyActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f445b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f446c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f447d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f448e;

    /* renamed from: f  reason: collision with root package name */
    public String f449f = "86";

    /* renamed from: g  reason: collision with root package name */
    public Dialog f450g;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f451h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f452i;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f453a;

        public a(String str) {
            this.f453a = str;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(RetrievePwdVerifyActivity.this.f450g);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RetrievePwdVerifyActivity.this.f450g);
            if (!TextUtils.isEmpty(str)) {
                m0.c(RetrievePwdVerifyActivity.this, str);
            } else {
                m0.c(RetrievePwdVerifyActivity.this, n.a((int) R.string.verify_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RetrievePwdVerifyActivity.this.f450g);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!JSON.parseObject(str).getBooleanValue("has")) {
                    RegisterOrLoginActivity.a(RetrievePwdVerifyActivity.this, RetrievePwdVerifyActivity.this.f449f, this.f453a);
                } else {
                    RetrievePwdActivity.a(RetrievePwdVerifyActivity.this, RetrievePwdVerifyActivity.this.f449f, this.f453a);
                }
                p.a(RetrievePwdVerifyActivity.this.f450g);
            } catch (Exception e2) {
                e2.printStackTrace();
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
        try {
            c.d().c(this);
            this.f445b = (ImageView) findViewById(R.id.img_close);
            this.f445b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RetrievePwdVerifyActivity.this.a(view);
                }
            });
            this.f446c = (TextView) findViewById(R.id.tv_country_code);
            this.f446c.setOnClickListener(this);
            this.f447d = (EditText) findViewById(R.id.et_phone);
            this.f447d.addTextChangedListener(this);
            this.f448e = (TextView) findViewById(R.id.btn_next);
            this.f448e.setOnClickListener(this);
            this.f451h = (RoundedImageView) findViewById(R.id.img_avatar);
            s.b(this, AppUser.getInstance().getUser().getAvatar_url(), this.f451h);
            this.f452i = (TextView) findViewById(R.id.tv_register_tips);
            this.f452i.setText("歡迎來到菠蘿視頻");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        String trim = this.f447d.getText().toString().trim();
        this.f448e.setEnabled(!TextUtils.isEmpty(trim) && trim.length() == 11);
    }

    public final void Q() {
        String trim = this.f447d.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f447d.setError(n.a((int) R.string.str_input_phone_hint));
            this.f447d.requestFocus();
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
        this.f450g = p.a(this, n.a((int) R.string.verifying));
        p.a(this, this.f450g);
        d.h(this.f449f, str, new a(str));
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 2 && i3 == -1 && intent != null) {
            try {
                if (intent.getExtras() != null) {
                    this.f449f = intent.getExtras().getString("country_code");
                    this.f446c.setText(String.format("+%s", this.f449f));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_country_code) {
            SelectCountryCodeActivity.a(this, this.f449f, 2);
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
    public void onModPwdSuccessEvent(ModPwdSuccessEvent modPwdSuccessEvent) {
        finish();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_retrieve_pwd_verify;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, RetrievePwdVerifyActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        v.a("BL_RETRIEVE_PWD_VERIFY_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

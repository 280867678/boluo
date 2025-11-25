package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class ModifyPwdActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public EditText f361b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f362c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f363d;

    /* renamed from: e  reason: collision with root package name */
    public Dialog f364e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f365f;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(ModifyPwdActivity.this.f364e);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(ModifyPwdActivity.this.f364e);
            if (!TextUtils.isEmpty(str)) {
                m0.c(ModifyPwdActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(ModifyPwdActivity.this.f364e);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            p.a(ModifyPwdActivity.this.f364e);
            ModifyPwdActivity.this.finish();
            ModifyPwdActivity modifyPwdActivity = ModifyPwdActivity.this;
            m0.c(modifyPwdActivity, modifyPwdActivity.getResources().getString(R.string.modify_pwd_success));
        }
    }

    public final void G() {
        this.f361b.addTextChangedListener(this);
        this.f362c.addTextChangedListener(this);
        this.f363d.addTextChangedListener(this);
    }

    public final void N() {
        String trim = this.f361b.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f361b.setError(n.a((int) R.string.modify_pwd_old_1));
            return;
        }
        String trim2 = this.f362c.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            this.f362c.setError(n.a((int) R.string.modify_pwd_new_1));
            return;
        }
        String trim3 = this.f363d.getText().toString().trim();
        if (TextUtils.isEmpty(trim3)) {
            this.f363d.setError(n.a((int) R.string.modify_pwd_confirm_1));
        } else if (!trim2.equals(trim3)) {
            this.f363d.setError(n.a((int) R.string.reg_pwd_error));
        } else {
            p.a(this, this.f364e);
            d.c(trim, trim3, new a());
        }
    }

    public final void Q() {
        this.f365f.setEnabled(!TextUtils.isEmpty(this.f361b.getText().toString().trim()) && !TextUtils.isEmpty(this.f362c.getText().toString().trim()) && !TextUtils.isEmpty(this.f363d.getText().toString().trim()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        d.b("modPwd");
        super.onDestroy();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_modify_pwd;
    }

    public static void a(Context context) {
        s.a(context, ModifyPwdActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(n.a((int) R.string.modify_pwd));
        this.f361b = (EditText) findViewById(R.id.edit_old);
        this.f362c = (EditText) findViewById(R.id.edit_new);
        this.f363d = (EditText) findViewById(R.id.edit_confirm);
        this.f365f = (TextView) findViewById(R.id.btn_confirm);
        this.f365f.setOnClickListener(this);
        this.f364e = p.a(this, getString(R.string.modify_pwd_img));
        G();
        v.a("BL_MOD_PWD_PAGE");
    }
}

package com.blmvl.blvl.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.RetrievePwdActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.event.ModPwdSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.f.g0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class RetrievePwdActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f433b;

    /* renamed from: c  reason: collision with root package name */
    public Dialog f434c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f435d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f436e;

    /* renamed from: f  reason: collision with root package name */
    public EditText f437f;

    /* renamed from: g  reason: collision with root package name */
    public EditText f438g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f439h;

    /* renamed from: i  reason: collision with root package name */
    public String f440i;
    public String k;
    public String l;
    public RoundedImageView n;
    public TextView o;
    public String j = "";
    public int m = 60;
    @SuppressLint({"HandlerLeak"})
    public Handler p = new a();
    public final e.c.a.i.a q = new c();

    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            RetrievePwdActivity.b(RetrievePwdActivity.this);
            if (RetrievePwdActivity.this.m > 0) {
                RetrievePwdActivity.this.f436e.setText(String.format("%s(%ss)", RetrievePwdActivity.this.l, String.valueOf(RetrievePwdActivity.this.m)));
                if (RetrievePwdActivity.this.p != null) {
                    RetrievePwdActivity.this.p.sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                return;
            }
            RetrievePwdActivity.this.f436e.setText(RetrievePwdActivity.this.k);
            RetrievePwdActivity.this.m = 60;
            if (RetrievePwdActivity.this.f436e != null) {
                RetrievePwdActivity.this.f436e.setEnabled(true);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            p.a(RetrievePwdActivity.this.f434c);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RetrievePwdActivity.this.f434c);
            if (!TextUtils.isEmpty(str)) {
                m0.c(RetrievePwdActivity.this, str);
            } else {
                m0.c(RetrievePwdActivity.this, n.a((int) R.string.reset_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RetrievePwdActivity.this.f434c);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            m0.c(RetrievePwdActivity.this, n.a((int) R.string.reset_success));
            RetrievePwdActivity.this.finish();
            h.a.a.c.d().a(new ModPwdSuccessEvent());
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(RetrievePwdActivity.this.f434c);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RetrievePwdActivity.this.f434c);
            if (i2 == 666) {
                RetrievePwdActivity.this.U();
            } else if (!TextUtils.isEmpty(str)) {
                m0.c(RetrievePwdActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RetrievePwdActivity.this.f434c);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(RetrievePwdActivity.this.f434c);
                RetrievePwdActivity.this.f436e.setEnabled(false);
                if (RetrievePwdActivity.this.p != null) {
                    RetrievePwdActivity.this.p.sendEmptyMessage(0);
                }
                m0.c(RetrievePwdActivity.this, RetrievePwdActivity.this.getString(R.string.get_code_success));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements g0.b {
        public d() {
        }

        @Override // e.c.a.f.g0.b
        public void a(String str) {
            e.c.a.i.d.c(RetrievePwdActivity.this.j, RetrievePwdActivity.this.f440i, str, RetrievePwdActivity.this.q);
        }
    }

    public static /* synthetic */ int b(RetrievePwdActivity retrievePwdActivity) {
        int i2 = retrievePwdActivity.m;
        retrievePwdActivity.m = i2 - 1;
        return i2;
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
        this.f439h.setEnabled(!TextUtils.isEmpty(this.f435d.getText().toString().trim()) && !TextUtils.isEmpty(this.f437f.getText().toString().trim()) && !TextUtils.isEmpty(this.f438g.getText().toString().trim()));
    }

    public final void N() {
        this.f435d.requestFocus();
        this.f434c = p.a(this, n.a((int) R.string.getting));
        p.a(this, this.f434c);
        e.c.a.i.d.c(this.j, this.f440i, "", this.q);
    }

    public final void Q() {
        try {
            this.f440i = getIntent().getStringExtra("phone_num");
            this.j = getIntent().getStringExtra("country_code");
            if (!TextUtils.isEmpty(this.f440i) && !TextUtils.isEmpty(this.j)) {
                this.f433b = (ImageView) findViewById(R.id.img_close);
                this.f433b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RetrievePwdActivity.this.a(view);
                    }
                });
                this.f435d = (EditText) findViewById(R.id.edit_code);
                this.f435d.addTextChangedListener(this);
                this.f436e = (TextView) findViewById(R.id.btn_code);
                this.f436e.setEnabled(!TextUtils.isEmpty(this.f440i));
                this.f436e.setOnClickListener(this);
                this.f437f = (EditText) findViewById(R.id.et_pwd);
                this.f438g = (EditText) findViewById(R.id.et_confirm_pwd);
                this.f437f.addTextChangedListener(this);
                this.f438g.addTextChangedListener(this);
                this.f439h = (TextView) findViewById(R.id.btn_confirm_modify);
                this.f439h.setOnClickListener(this);
                this.k = n.a((int) R.string.reg_get_code);
                this.l = n.a((int) R.string.str_get_code_again);
                this.n = (RoundedImageView) findViewById(R.id.img_avatar);
                s.b(this, AppUser.getInstance().getUser().getAvatar_url(), this.n);
                this.o = (TextView) findViewById(R.id.tv_register_tips);
                this.o.setText("歡迎來到菠蘿視頻");
                return;
            }
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        try {
            if (TextUtils.isEmpty(this.f440i)) {
                m0.c(this, n.a((int) R.string.str_input_phone_hint));
                return;
            }
            String trim = this.f435d.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f435d.setError(n.a((int) R.string.str_input_code_hint));
                this.f435d.requestFocus();
                return;
            }
            String trim2 = this.f437f.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                this.f437f.setError(n.a((int) R.string.reg_input_pwd_1));
                this.f437f.requestFocus();
                return;
            }
            String trim3 = this.f438g.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                this.f438g.setError(n.a((int) R.string.reg_input_pwd_2));
                this.f438g.requestFocus();
            } else if (!trim2.equals(trim3)) {
                m0.c(this, n.a((int) R.string.pwd_not_same));
            } else {
                this.f434c = p.a(this, n.a((int) R.string.resetting));
                p.a(this, this.f434c);
                a(this.f440i, trim, trim3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        p.a(this, new g0(this, new d()));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_code) {
            N();
        } else if (id == R.id.btn_confirm_modify) {
            R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.p = null;
        }
        e.c.a.i.d.b("getRegisterCode");
        e.c.a.i.d.b("getBaseInfo");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_retrieve_pwd;
    }

    public static void a(Context context, String str, String str2) {
        Intent intent = new Intent(context, RetrievePwdActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        Q();
        v.a("BL_RETRIEVE_PWD_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    public final void a(String str, String str2, String str3) {
        e.c.a.i.d.a(str, str3, str2, new b());
    }
}

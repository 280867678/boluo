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
import com.blmvl.blvl.activity.RegisterOrLoginActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.f.g0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.k.a.g;
import h.a.a.l;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class RegisterOrLoginActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public EditText f419b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f420c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f421d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f422e;

    /* renamed from: f  reason: collision with root package name */
    public View f423f;

    /* renamed from: h  reason: collision with root package name */
    public String f425h;

    /* renamed from: i  reason: collision with root package name */
    public String f426i;
    public Dialog j;
    public ImageView k;
    public String m;
    public RoundedImageView n;
    public TextView o;

    /* renamed from: g  reason: collision with root package name */
    public int f424g = 60;
    public String l = "";
    @SuppressLint({"HandlerLeak"})
    public Handler p = new a();
    public TextWatcher q = new b();
    public final e.c.a.i.a r = new c();

    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                RegisterOrLoginActivity.b(RegisterOrLoginActivity.this);
                if (RegisterOrLoginActivity.this.f424g > 0) {
                    RegisterOrLoginActivity.this.f422e.setText(String.format("%s(%ss)", RegisterOrLoginActivity.this.f426i, String.valueOf(RegisterOrLoginActivity.this.f424g)));
                    if (RegisterOrLoginActivity.this.p != null) {
                        RegisterOrLoginActivity.this.p.sendEmptyMessageDelayed(0, 1000L);
                    }
                } else {
                    RegisterOrLoginActivity.this.f422e.setText(RegisterOrLoginActivity.this.f425h);
                    RegisterOrLoginActivity.this.f424g = 60;
                    if (RegisterOrLoginActivity.this.f422e != null) {
                        RegisterOrLoginActivity.this.f422e.setEnabled(true);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            RegisterOrLoginActivity.this.G();
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(RegisterOrLoginActivity.this.j);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RegisterOrLoginActivity.this.j);
            if (i2 == 666) {
                RegisterOrLoginActivity.this.U();
            } else if (!TextUtils.isEmpty(str)) {
                m0.c(RegisterOrLoginActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RegisterOrLoginActivity.this.j);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(RegisterOrLoginActivity.this.j);
                RegisterOrLoginActivity.this.f422e.setEnabled(false);
                if (RegisterOrLoginActivity.this.p != null) {
                    RegisterOrLoginActivity.this.p.sendEmptyMessage(0);
                }
                m0.c(RegisterOrLoginActivity.this, RegisterOrLoginActivity.this.getString(R.string.str_get_code_success));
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
            e.c.a.i.d.d(RegisterOrLoginActivity.this.l, RegisterOrLoginActivity.this.m, str, RegisterOrLoginActivity.this.r);
        }
    }

    /* loaded from: classes.dex */
    public class e extends e.c.a.i.a {
        public e() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            p.a(RegisterOrLoginActivity.this.j);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RegisterOrLoginActivity.this.j);
            if (!TextUtils.isEmpty(str)) {
                m0.c(RegisterOrLoginActivity.this, str);
            } else {
                m0.c(RegisterOrLoginActivity.this, n.a((int) R.string.login_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RegisterOrLoginActivity.this.j);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            RegisterOrLoginActivity.this.N();
        }
    }

    /* loaded from: classes.dex */
    public class f extends e.c.a.h.a<UserBean> {
        public f() {
        }

        public void a(UserBean userBean) {
            p.a(RegisterOrLoginActivity.this.j);
            if (userBean != null) {
                h.a.a.c.d().a(new RegSuccessEvent());
            }
        }
    }

    public static /* synthetic */ int b(RegisterOrLoginActivity registerOrLoginActivity) {
        int i2 = registerOrLoginActivity.f424g;
        registerOrLoginActivity.f424g = i2 - 1;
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
        this.f423f.setEnabled(!TextUtils.isEmpty(this.f419b.getText().toString().trim()) && !TextUtils.isEmpty(this.f420c.getText().toString().trim()));
    }

    public final void N() {
        e.c.a.i.d.b(new f());
    }

    public final void Q() {
        this.f419b.requestFocus();
        this.j = p.a(this, n.a((int) R.string.str_getting));
        p.a(this, this.j);
        e.c.a.i.d.d(this.l, this.m, "", this.r);
    }

    public final void R() {
        try {
            if (TextUtils.isEmpty(this.m)) {
                m0.c(this, n.a((int) R.string.str_input_phone_hint));
                return;
            }
            String trim = this.f419b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                this.f419b.setError(n.a((int) R.string.str_input_code_hint));
                this.f419b.requestFocus();
                return;
            }
            String trim2 = this.f420c.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                this.f420c.setError(n.a((int) R.string.reg_input_pwd_1));
                this.f420c.requestFocus();
                return;
            }
            String trim3 = this.f421d.getText().toString().trim();
            this.j = p.a(this, n.a((int) R.string.login_ing));
            p.a(this, this.j);
            a(this.l, this.m, trim, trim2, trim3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        p.a(this, new g0(this, new d()));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        h.a.a.c.d().d(this);
        e.c.a.i.d.b("getRegisterCode");
        e.c.a.i.d.b("register");
        e.c.a.i.d.b("getBaseInfo");
        Handler handler = this.p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.p = null;
        }
        super.onDestroy();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        m0.c(this, getResources().getString(R.string.login_success));
        finish();
    }

    public void registerClick(View view) {
        if (view.getId() == R.id.btn_code) {
            Q();
        } else if (view.getId() == R.id.btn_register) {
            R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_register_or_login;
    }

    public static void a(Context context, String str, String str2) {
        Intent intent = new Intent(context, RegisterOrLoginActivity.class);
        intent.putExtra("phone_num", str2);
        intent.putExtra("country_code", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.m = getIntent().getStringExtra("phone_num");
        this.l = getIntent().getStringExtra("country_code");
        if (TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.l)) {
            finish();
            return;
        }
        this.f419b = (EditText) findViewById(R.id.edit_code);
        this.f420c = (EditText) findViewById(R.id.edit_password);
        this.f421d = (EditText) findViewById(R.id.edit_invite_code);
        this.f422e = (TextView) findViewById(R.id.btn_code);
        this.f422e.setEnabled(!TextUtils.isEmpty(this.m));
        this.f423f = findViewById(R.id.btn_register);
        this.f425h = n.a((int) R.string.reg_get_code);
        this.f426i = n.a((int) R.string.str_get_code_again);
        this.f419b.addTextChangedListener(this.q);
        this.f420c.addTextChangedListener(this.q);
        this.k = (ImageView) findViewById(R.id.img_close);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterOrLoginActivity.this.a(view);
            }
        });
        this.n = (RoundedImageView) findViewById(R.id.img_avatar);
        s.b(this, AppUser.getInstance().getUser().getAvatar_url(), this.n);
        this.o = (TextView) findViewById(R.id.tv_register_tips);
        this.o.setText("歡迎來到菠蘿視頻");
        h.a.a.c.d().c(this);
        v.a("BL_REGISTER_OR_LOGIN_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    public final void a(String str, String str2, String str3, String str4, String str5) {
        e.c.a.i.d.a(str, str2, str3, str4, str5, new e());
    }
}

package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.SettingActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.ConfigBean;
import e.c.a.f.n0;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.d;
import e.f.a.d.m0;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SettingActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f475b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f476c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f477d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f478e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f479f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f480g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f481h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f482i;
    public n0 j;
    public n0.b k = new b();

    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<ConfigBean> {
        public a() {
        }

        public void a(ConfigBean configBean) {
            if (configBean == null) {
                return;
            }
            if (configBean.getVersion() == null || e.f.a.d.n0.c(SettingActivity.this, configBean.getVersion().getVersion())) {
                m0.a(SettingActivity.this, (int) R.string.str_version_latest);
                return;
            }
            if (SettingActivity.this.j == null) {
                SettingActivity settingActivity = SettingActivity.this;
                settingActivity.j = new n0(settingActivity, configBean.getVersion());
            }
            SettingActivity.this.j.a(SettingActivity.this.k);
            SettingActivity settingActivity2 = SettingActivity.this;
            p.a(settingActivity2, settingActivity2.j);
        }
    }

    /* loaded from: classes.dex */
    public class b implements n0.b {
        public b() {
        }

        @Override // e.c.a.f.n0.b
        public void a(String str) {
        }

        @Override // e.c.a.f.n0.b
        public void onCancel() {
            p.a(SettingActivity.this.j);
        }
    }

    public final void G() {
        try {
            AppConfig.getInstance().getConfig(new a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            final Dialog a2 = p.a(this, getString(R.string.str_clear_cache_ing));
            p.a(this, a2);
            d.a(this);
            new Handler().postDelayed(new Runnable() { // from class: e.c.a.c.b1
                @Override // java.lang.Runnable
                public final void run() {
                    SettingActivity.this.a(a2);
                }
            }, 2000L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String Q() {
        return d.b(this);
    }

    public final void R() {
        this.f475b = (LinearLayout) findViewById(R.id.layout_exchange);
        this.f475b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.a(view);
            }
        });
        this.f476c = (LinearLayout) findViewById(R.id.layout_invite_code);
        this.f476c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.b(view);
            }
        });
        this.f477d = (LinearLayout) findViewById(R.id.layout_mod_pwd);
        this.f477d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.c(view);
            }
        });
        this.f478e = (TextView) findViewById(R.id.tv_cache_size);
        this.f479f = (LinearLayout) findViewById(R.id.layout_clear_cache);
        this.f479f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.d(view);
            }
        });
        this.f480g = (TextView) findViewById(R.id.str_version_code);
        this.f481h = (LinearLayout) findViewById(R.id.layout_version_check);
        this.f481h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.e(view);
            }
        });
        this.f482i = (TextView) findViewById(R.id.tv_invite_code);
    }

    public /* synthetic */ void b(View view) {
        if (AppUser.getInstance() != null && AppUser.getInstance().getUser() != null) {
            if (TextUtils.isEmpty(AppUser.getInstance().getUser().getInvite_by_code())) {
                WriteInviteCodeActivity.a(this);
            } else {
                this.f482i.setText(AppUser.getInstance().getUser().getInvite_by_code());
            }
        }
    }

    public /* synthetic */ void c(View view) {
        ModifyPwdActivity.a(this);
    }

    public /* synthetic */ void d(View view) {
        N();
    }

    public /* synthetic */ void e(View view) {
        G();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            this.f478e.setText(Q());
            this.f480g.setText(String.format("V%s", e.f.a.d.n0.a(this)));
            if (!(AppUser.getInstance() == null || AppUser.getInstance().getUser() == null)) {
                if (!TextUtils.isEmpty(AppUser.getInstance().getUser().getInvite_by_code())) {
                    this.f482i.setText(AppUser.getInstance().getUser().getInvite_by_code());
                } else {
                    this.f482i.setText("");
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_setting;
    }

    public static void a(Context context) {
        s.a(context, SettingActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        R();
        d(getString(R.string.str_setting));
        v.a("BL_SETTING_PAGE");
    }

    public /* synthetic */ void a(View view) {
        WriteExchangeCodeActivity.a(this);
    }

    public /* synthetic */ void a(Dialog dialog) {
        p.a(dialog);
        m0.a(this, (int) R.string.str_clear_cached);
        this.f478e.setText(Q());
    }
}

package com.slzhibo.library.ui.activity.home;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.FastLoginEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.r;

/* loaded from: classes2.dex */
public class FastAuthLoginActivity extends BaseActivity {
    public ImageView n;
    public String o;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TextUtils.isEmpty(FastAuthLoginActivity.this.o)) {
                FastAuthLoginActivity.this.i0();
            } else {
                FastAuthLoginActivity.this.h0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<FastLoginEntity> {
        public b(boolean z) {
            super(z);
        }

        /* renamed from: a */
        public void accept(FastLoginEntity fastLoginEntity) {
            if (fastLoginEntity != null) {
                FastAuthLoginActivity.this.j(fastLoginEntity.accessToken);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            FastAuthLoginActivity.this.h0();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<FastLoginEntity> {
        public c(FastAuthLoginActivity fastAuthLoginActivity) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_fast_auth_login;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        findViewById(R$id.tv_auth_login).setOnClickListener(new a());
    }

    public final void h0() {
        j(R$string.fq_fast_auth_login_error_tips);
        finish();
    }

    public final void i0() {
        ApiRetrofit.getInstance().getApiService().authorizedLoginService(new RequestParams().getAuthorizedLoginParams(this.o)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b(false));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.o = getIntent().getStringExtra(ConstantUtils.LOGIN_ACCESS_TOKEN);
        String stringExtra = getIntent().getStringExtra(ConstantUtils.LOGIN_TYPE_LOGO);
        this.n = (ImageView) findViewById(R$id.iv_type_logo);
        if (!TextUtils.isEmpty(stringExtra)) {
            GlideUtils.loadAvatar(this.f3100c, this.n, stringExtra, R$drawable.fq_ic_login_sapgui);
        }
    }

    public final void j(String str) {
        if (e.b.a.b.a.a("com.livesdk.livebroadcast")) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.livesdk.livebroadcast", "com.livesdk.login.library.LoginActivity"));
                intent.putExtra(ConstantUtils.LOGIN_ACCESS_TOKEN, str);
                startActivity(intent);
                finish();
            } catch (Exception e2) {
                e2.printStackTrace();
                h0();
            }
        } else {
            h0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }
}

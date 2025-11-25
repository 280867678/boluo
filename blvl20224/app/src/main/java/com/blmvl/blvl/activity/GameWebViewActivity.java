package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.comod.baselib.view.floatball.floatball.FloatBallCfg;
import com.gyf.immersionbar.BarHide;
import e.f.a.d.l;
import e.f.a.d.s;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class GameWebViewActivity extends AppCompatActivity {

    /* renamed from: b  reason: collision with root package name */
    public WebView f291b;

    /* renamed from: c  reason: collision with root package name */
    public ProgressBar f292c;

    /* renamed from: d  reason: collision with root package name */
    public e.f.a.e.c.a f293d;

    /* loaded from: classes.dex */
    public class a extends e.f.a.e.c.d.b {
        public a(Drawable drawable) {
            super(drawable);
        }

        @Override // e.f.a.e.c.d.b
        public void a() {
            try {
                s.a(GameWebViewActivity.this, GameRechargeActivity.class);
                GameWebViewActivity.this.f293d.b();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.a.e.c.d.b {
        public b(Drawable drawable) {
            super(drawable);
        }

        @Override // e.f.a.e.c.d.b
        public void a() {
            if (GameWebViewActivity.this.f291b != null) {
                GameWebViewActivity.this.f291b.reload();
            }
            GameWebViewActivity.this.f293d.b();
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.f.a.e.c.d.b {
        public c(Drawable drawable) {
            super(drawable);
        }

        @Override // e.f.a.e.c.d.b
        public void a() {
            GameWebViewActivity.this.finish();
            GameWebViewActivity.this.f293d.b();
        }
    }

    /* loaded from: classes.dex */
    public class d extends WebViewClient {
        public d(GameWebViewActivity gameWebViewActivity) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class e extends WebChromeClient {
        public e() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            if (i2 == 100) {
                GameWebViewActivity.this.f292c.setVisibility(8);
            }
        }
    }

    public final void B() {
        FloatBallCfg floatBallCfg = new FloatBallCfg(l.a(this, 60.0f), e.f.a.e.c.f.a.a("ic_game_float_ball", this), FloatBallCfg.Gravity.RIGHT_BOTTOM);
        floatBallCfg.a(false);
        this.f293d = new e.f.a.e.c.a(this, floatBallCfg, new e.f.a.e.c.d.a(l.a(this, 180.0f), l.a(this, 60.0f)));
        z();
    }

    public final void C() {
        this.f291b = (WebView) findViewById(R.id.webView);
        this.f292c = (ProgressBar) findViewById(R.id.progressbar);
        this.f291b.getSettings().setJavaScriptEnabled(true);
        this.f291b.getSettings().setLoadWithOverviewMode(true);
        this.f291b.getSettings().setUseWideViewPort(true);
        this.f291b.getSettings().setDomStorageEnabled(true);
        this.f291b.getSettings().setSupportZoom(true);
        this.f291b.getSettings().setUseWideViewPort(true);
        this.f291b.getSettings().setLoadWithOverviewMode(true);
        this.f291b.getSettings().setDisplayZoomControls(false);
        this.f291b.getSettings().setAppCacheEnabled(false);
        this.f291b.getSettings().setAllowFileAccess(true);
        this.f291b.requestFocus();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f291b.getSettings().setMixedContentMode(0);
            this.f291b.getSettings().setMixedContentMode(2);
        }
        this.f291b.setWebViewClient(new d(this));
        this.f291b.setWebChromeClient(new e());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e.f.a.e.c.a aVar = this.f293d;
        if (aVar != null) {
            aVar.k();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        g b2 = g.b(this);
        b2.D();
        b2.a(BarHide.FLAG_HIDE_BAR);
        b2.c(R.color.black);
        b2.w();
        setContentView(R.layout.activity_game_webview);
        C();
        String stringExtra = getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f291b.loadUrl(stringExtra);
        }
        setRequestedOrientation(0);
        B();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e.f.a.e.c.a aVar = this.f293d;
        if (aVar != null) {
            aVar.f();
        }
    }

    public final void z() {
        a aVar = new a(e.f.a.e.c.f.a.a("btn_game_recharge", this));
        b bVar = new b(e.f.a.e.c.f.a.a("btn_game_refresh", this));
        this.f293d.a(aVar).a(bVar).a(new c(e.f.a.e.c.f.a.a("btn_game_back", this))).a();
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, GameWebViewActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}

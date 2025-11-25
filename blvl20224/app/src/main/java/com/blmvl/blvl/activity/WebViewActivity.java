package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.model.Progress;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.d.p0;
import e.f.a.d.t;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WebViewActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public ProgressBar f632b;

    /* renamed from: c  reason: collision with root package name */
    public WebView f633c;

    /* renamed from: d  reason: collision with root package name */
    public ValueCallback<Uri> f634d;

    /* renamed from: e  reason: collision with root package name */
    public ValueCallback<Uri[]> f635e;

    /* loaded from: classes.dex */
    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebViewActivity.this.d(webView.getTitle());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            t.a("H5----1---->" + str);
            try {
                if (str.startsWith("boluomncode://share")) {
                    MyQRCodeActivity.a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://person")) {
                    HomePageActivity.a(WebViewActivity.this, Integer.parseInt(str.substring(str.indexOf("uid") + 4)));
                    return true;
                } else if (str.startsWith("boluomncode://tag")) {
                    TagVideoActivity.a(WebViewActivity.this, str.substring(str.indexOf(Progress.TAG) + 4));
                    return true;
                } else if (str.startsWith("boluomncode://register")) {
                    RegisterLoginActivity.a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://pvv")) {
                    BuyMemberActivity.a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("boluomncode://elink")) {
                    p0.a(WebViewActivity.this, str.substring(str.indexOf("url") + 4));
                    return true;
                } else if (str.startsWith("boluomncode://uploadvideo")) {
                    u.a().a(WebViewActivity.this);
                    return true;
                } else if (str.startsWith("weixin://") || str.startsWith("alipays://") || str.startsWith("mailto://") || str.startsWith("tel://")) {
                    WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                } else {
                    webView.loadUrl(str);
                    return true;
                }
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            if (i2 == 100) {
                WebViewActivity.this.f632b.setVisibility(8);
            } else {
                WebViewActivity.this.f632b.setProgress(i2);
            }
        }

        @Override // android.webkit.WebChromeClient
        @RequiresApi(api = 21)
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, FileChooserParams fileChooserParams) {
            WebViewActivity.this.f635e = valueCallback;
            String[] acceptTypes = fileChooserParams.getAcceptTypes();
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            if (acceptTypes.length <= 0) {
                intent.setType("*/*");
            } else if (acceptTypes[0].contains(PictureConfig.IMAGE)) {
                intent.setType("image/*");
            } else if (acceptTypes[0].contains("video")) {
                intent.setType("video/*");
            } else {
                intent.setType("*/*");
            }
            WebViewActivity.this.startActivityForResult(intent, 200);
            return true;
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        if (Build.VERSION.SDK_INT >= 23) {
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(getResources().getColor(R.color.white));
            window.getDecorView().setSystemUiVisibility(8192);
        }
    }

    public boolean G() {
        WebView webView = this.f633c;
        return webView != null && webView.canGoBack();
    }

    @RequiresApi(api = 21)
    public final void b(int i2, Intent intent) {
        ValueCallback<Uri[]> valueCallback = this.f635e;
        if (valueCallback != null) {
            if (i2 != -1 || intent == null) {
                this.f635e.onReceiveValue(null);
            } else {
                valueCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i2, intent));
            }
            this.f635e = null;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    @RequiresApi(api = 21)
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 100) {
            a(i3, intent);
        } else if (i2 == 200) {
            b(i3, intent);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (G()) {
            this.f633c.goBack();
        } else {
            finish();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ViewGroup viewGroup;
        try {
            if (!(this.f633c == null || (viewGroup = (ViewGroup) this.f633c.getParent()) == null)) {
                viewGroup.removeView(this.f633c);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_webview;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("url");
        t.a("H5--->" + stringExtra);
        this.f632b = (ProgressBar) findViewById(R.id.progressbar);
        this.f633c = (WebView) findViewById(R.id.webView);
        this.f633c.getSettings().setJavaScriptEnabled(true);
        this.f633c.getSettings().setLoadWithOverviewMode(true);
        this.f633c.getSettings().setUseWideViewPort(true);
        this.f633c.getSettings().setDomStorageEnabled(true);
        this.f633c.getSettings().setSupportZoom(true);
        this.f633c.getSettings().setUseWideViewPort(true);
        this.f633c.getSettings().setLoadWithOverviewMode(true);
        this.f633c.getSettings().setDisplayZoomControls(false);
        this.f633c.getSettings().setAppCacheEnabled(false);
        this.f633c.getSettings().setAllowFileAccess(true);
        this.f633c.requestFocus();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f633c.getSettings().setMixedContentMode(0);
            this.f633c.getSettings().setMixedContentMode(2);
        }
        this.f633c.setWebViewClient(new a());
        this.f633c.setWebChromeClient(new b());
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f633c.loadUrl(stringExtra);
        }
        v.a("BL_WEB_VIEW_PAGE");
    }

    public final void a(int i2, Intent intent) {
        if (this.f634d != null) {
            if (i2 != -1 || intent == null) {
                this.f634d.onReceiveValue(null);
            } else {
                this.f634d.onReceiveValue(intent.getData());
            }
            this.f634d = null;
        }
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, WebViewActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}

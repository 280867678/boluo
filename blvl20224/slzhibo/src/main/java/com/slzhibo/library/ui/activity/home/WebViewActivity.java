package com.slzhibo.library.ui.activity.home;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;
import e.b.a.b.j;
import e.t.a.h.a.a.g0;
import f.a.q;
import f.a.r;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class WebViewActivity extends BaseActivity {
    public ProgressBar n;
    public FrameLayout o;
    public FrameLayout p;
    public ImageView q;
    public ImageView r;
    public TextView s;
    public Html5WebView t;
    public String u;
    public boolean v = false;
    public volatile boolean w = false;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.onBackPressed();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.k0();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<H5WebDataEntity> {
        public c() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                WebViewActivity.this.t.a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<H5WebDataEntity> {
        public d(WebViewActivity webViewActivity) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WebViewActivity.this.t != null) {
                WebViewActivity.this.t.clearHistory();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends Html5WebView.a {
        public f() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            WebViewActivity.this.n.setProgress(i2);
        }

        public /* synthetic */ f(WebViewActivity webViewActivity, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class g extends Html5WebView.b {
        public g() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewActivity.this.w) {
                WebViewActivity.this.j0();
                return;
            }
            WebViewActivity.this.w = false;
            WebViewActivity.this.k(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.w = false;
            WebViewActivity.this.k(1);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                WebViewActivity.this.j0();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.j0();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.Html5WebView.b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("pt://")) {
                try {
                    WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused) {
                    webView.loadUrl("https://www.potato.im/p/androids");
                }
                return false;
            } else if (Build.VERSION.SDK_INT >= 26) {
                return false;
            } else {
                webView.loadUrl(str);
                return true;
            }
        }

        public /* synthetic */ g(WebViewActivity webViewActivity, a aVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.j0();
            }
        }
    }

    public static /* synthetic */ void l(String str) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_web_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        findViewById(R$id.tv_btn_reload).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewActivity.this.a(view);
            }
        });
        this.q.setOnClickListener(new a());
        this.r.setOnClickListener(new b());
    }

    public final void h0() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(this.u)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c());
    }

    public final void i0() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.t = new Html5WebView(getApplicationContext());
        this.t.setLayoutParams(layoutParams);
        this.o.addView(this.t);
        this.t.setWebChromeClient(new f(this, null));
        this.t.setWebViewClient(new g(this, null));
        this.t.addJavascriptInterface(this, "messageHandlers");
        if (this.v) {
            this.t.getSettings().setLoadWithOverviewMode(false);
            this.t.getSettings().setUseWideViewPort(false);
            h0();
        } else {
            this.t.loadUrl(this.u);
        }
        this.t.setDownloadListener(new DownloadListener() { // from class: e.t.a.h.a.a.h0
            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.a(str, str2, str3, str4, j);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.v = getIntent().getBooleanExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, false);
        this.u = getIntent().getStringExtra("url");
        this.n = (ProgressBar) findViewById(R$id.pb);
        this.o = (FrameLayout) findViewById(R$id.fl_content_view);
        this.p = (FrameLayout) findViewById(R$id.fl_retry_view);
        this.q = (ImageView) findViewById(R$id.iv_page_back);
        this.r = (ImageView) findViewById(R$id.iv_page_refresh);
        this.s = (TextView) findViewById(R$id.tv_page_title);
        this.s.setText(getIntent().getStringExtra("title"));
        i0();
    }

    public /* synthetic */ void j(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "javascript:postData(" + str + ")";
            j.b(str2);
            Html5WebView html5WebView = this.t;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str2, g0.f11883a);
            }
        }
    }

    public final void j0() {
        this.w = true;
        k(3);
    }

    public final void k(int i2) {
        int i3 = 0;
        this.n.setVisibility(i2 == 1 ? 0 : 8);
        this.p.setVisibility(i2 == 3 ? 0 : 4);
        Html5WebView html5WebView = this.t;
        if (html5WebView != null) {
            if (i2 != 2) {
                i3 = 4;
            }
            html5WebView.setVisibility(i3);
        }
    }

    public final void k0() {
        Html5WebView html5WebView = this.t;
        if (html5WebView != null) {
            if (this.v) {
                h0();
            } else {
                html5WebView.loadUrl(this.u);
            }
            this.t.postDelayed(new e(), 1000L);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Html5WebView html5WebView = this.t;
        if (html5WebView == null || !html5WebView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.t.goBack();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Html5WebView html5WebView = this.t;
        if (html5WebView != null) {
            html5WebView.j();
            this.t = null;
        }
        super.onDestroy();
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.t;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.t;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    @RequiresApi(api = 19)
    @JavascriptInterface
    public void receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            char c2 = 65535;
            switch (string.hashCode()) {
                case -1354814997:
                    if (string.equals("common")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (string.equals("openPage")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (string.equals("hide")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (string.equals("click")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (string.equals(HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE)) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (string.equals("ready")) {
                        c2 = 0;
                        break;
                    }
                    break;
            }
            if (c2 != 0) {
                if (!(c2 == 1 || c2 == 2 || c2 == 3 || c2 != 4)) {
                    AppUtils.onSysWebView(this.f3100c, jSONObject2.getString("url"));
                }
            } else if (!TextUtils.isEmpty(jSONObject2.getString("type"))) {
                k(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    public /* synthetic */ void a(View view) {
        k0();
    }

    public /* synthetic */ void a(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    public void k(final String str) {
        this.t.post(new Runnable() { // from class: e.t.a.h.a.a.i0
            @Override // java.lang.Runnable
            public final void run() {
                WebViewActivity.this.j(str);
            }
        });
    }
}

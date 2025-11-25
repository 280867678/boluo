package com.slzhibo.library.ui.view.dialog;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.WebViewDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes2.dex */
public class WebViewDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ProgressBar f4541f;

    /* renamed from: g  reason: collision with root package name */
    public FrameLayout f4542g;

    /* renamed from: h  reason: collision with root package name */
    public FrameLayout f4543h;

    /* renamed from: i  reason: collision with root package name */
    public Html5WebView f4544i;
    public String j;
    public String k;
    public volatile boolean l = false;

    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnKeyListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i2 != 4 || WebViewDialog.this.f4544i == null || !WebViewDialog.this.f4544i.canGoBack()) {
                return false;
            }
            WebViewDialog.this.f4544i.goBack();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends Html5WebView.a {
        public b() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            WebViewDialog.this.f4541f.setProgress(i2);
        }

        public /* synthetic */ b(WebViewDialog webViewDialog, a aVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.k = bundle.getString("title");
        this.j = bundle.getString("url");
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f4614e;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_bottom_webview;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_btn_reload).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.r3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WebViewDialog.this.a(view2);
            }
        });
        Dialog dialog = this.f4612c;
        if (dialog != null) {
            dialog.setOnKeyListener(new a());
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        this.f4541f = (ProgressBar) view.findViewById(R$id.pb);
        this.f4542g = (FrameLayout) view.findViewById(R$id.fl_content_view);
        this.f4543h = (FrameLayout) view.findViewById(R$id.fl_retry_view);
        textView.setText(TextUtils.isEmpty(this.k) ? "" : this.k);
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            html5WebView.j();
            this.f4544i = null;
        }
        super.onDestroy();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    public final void r() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f4544i = new Html5WebView(this.mContext.getApplicationContext());
        this.f4544i.setLayoutParams(layoutParams);
        this.f4542g.addView(this.f4544i);
        this.f4544i.setWebChromeClient(new b(this, null));
        this.f4544i.setWebViewClient(new c());
        this.f4544i.setDownloadListener(new DownloadListener() { // from class: e.t.a.h.f.b.q3
            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewDialog.this.a(str, str2, str3, str4, j);
            }
        });
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.j);
        }
    }

    public final void t() {
        this.l = true;
        a(3);
    }

    /* loaded from: classes2.dex */
    public class c extends Html5WebView.b {
        public c() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewDialog.this.l) {
                WebViewDialog.this.t();
                return;
            }
            WebViewDialog.this.l = false;
            WebViewDialog.this.a(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewDialog.this.l = false;
            WebViewDialog.this.a(1);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                WebViewDialog.this.t();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewDialog.this.t();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.Html5WebView.b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("pt://")) {
                try {
                    WebViewDialog.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused) {
                    webView.loadUrl("https://www.potato.im/p/androids");
                }
                return false;
            } else if (!str.startsWith("http") || !str.startsWith("https")) {
                return true;
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    return false;
                }
                webView.loadUrl(str);
                return true;
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                WebViewDialog.this.t();
            }
        }
    }

    public static WebViewDialog a(String str, String str2) {
        Bundle bundle = new Bundle();
        WebViewDialog webViewDialog = new WebViewDialog();
        bundle.putString("title", str);
        bundle.putString("url", str2);
        webViewDialog.setArguments(bundle);
        return webViewDialog;
    }

    public /* synthetic */ void a(View view) {
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.j);
        }
    }

    public /* synthetic */ void a(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f4541f.setVisibility(i2 == 1 ? 0 : 8);
        this.f4543h.setVisibility(i2 == 3 ? 0 : 4);
        Html5WebView html5WebView = this.f4544i;
        if (html5WebView != null) {
            if (i2 != 2) {
                i3 = 4;
            }
            html5WebView.setVisibility(i3);
        }
    }
}

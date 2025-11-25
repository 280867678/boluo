package com.slzhibo.library.ui.activity.home;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
//import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.blankj.utilcode.util.LogUtils;
//import com.gen.mh.webapp_extensions.fragments.MainFragment;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONException;
import org.json.JSONObject;

public class WebViewActivity extends BaseActivity {
    private FrameLayout flContentView;
    private FrameLayout flRetryView;
    private boolean isFromService = false;
    private volatile boolean isLoadError = false;
    private ImageView ivPageBack;
    private ImageView ivPageRefresh;
    private ProgressBar mPb;
    private String mUrl;
    private Html5WebView mWebView;
    private TextView tvPageTitle;

    static /* synthetic */ void lambda$null$2(String str) {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_web_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.isFromService = getIntent().getBooleanExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, false);
        this.mUrl = getIntent().getStringExtra("url");
        this.mPb = (ProgressBar) findViewById(R.id.pb);
        this.flContentView = (FrameLayout) findViewById(R.id.fl_content_view);
        this.flRetryView = (FrameLayout) findViewById(R.id.fl_retry_view);
        this.ivPageBack = (ImageView) findViewById(R.id.iv_page_back);
        this.ivPageRefresh = (ImageView) findViewById(R.id.iv_page_refresh);
        this.tvPageTitle = (TextView) findViewById(R.id.tv_page_title);
        this.tvPageTitle.setText(getIntent().getStringExtra(ConstantUtils.WEB_VIEW_TITLE));
        initWebView();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R.id.tv_btn_reload).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$WebViewActivity$IAFotuSE3lr1qoaguylz5xzXquo */

            public final void onClick(View view) {
                WebViewActivity.this.lambda$initListener$0$WebViewActivity(view);
            }
        });
        this.ivPageBack.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.WebViewActivity.AnonymousClass1 */

            public void onClick(View view) {
                WebViewActivity.this.onBackPressed();
            }
        });
        this.ivPageRefresh.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.WebViewActivity.AnonymousClass2 */

            public void onClick(View view) {
                WebViewActivity.this.reloadUrl();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$WebViewActivity(View view) {
        reloadUrl();
    }

    private void initWebView() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mWebView = new Html5WebView(getApplicationContext());
        this.mWebView.setLayoutParams(layoutParams);
        this.flContentView.addView(this.mWebView);
        this.mWebView.setWebChromeClient(new Html5WebChromeClient());
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.addJavascriptInterface(this, "messageHandlers");
        if (this.isFromService) {
            this.mWebView.getSettings().setLoadWithOverviewMode(false);
            this.mWebView.getSettings().setUseWideViewPort(false);
            getContent();
        } else {
            this.mWebView.loadUrl(this.mUrl);
        }
        this.mWebView.setDownloadListener(new DownloadListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$WebViewActivity$QQCC7sdFxwqak7ly4mWJ9gV0lY */

            @Override // com.tencent.smtt.sdk.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.lambda$initWebView$1$WebViewActivity(str, str2, str3, str4, j);
            }
        });
    }

    public /* synthetic */ void lambda$initWebView$1$WebViewActivity(String str, String str2, String str3, String str4, long j) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getContent() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(this.mUrl)).map(new ServerResultFunction<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.activity.home.WebViewActivity.AnonymousClass4 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.activity.home.WebViewActivity.AnonymousClass3 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    WebViewActivity.this.mWebView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContentView(int i) {
        int i2 = 0;
        this.mPb.setVisibility(i == 1 ? View.VISIBLE : View.GONE);
        this.flRetryView.setVisibility(i == 3 ? View.VISIBLE : View.INVISIBLE);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void reloadUrl() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (this.isFromService) {
                getContent();
            } else {
                html5WebView.loadUrl(this.mUrl);
            }
            this.mWebView.postDelayed(new Runnable() {
                /* class com.slzhibo.library.ui.activity.home.WebViewActivity.AnonymousClass5 */

                public void run() {
                    if (WebViewActivity.this.mWebView != null) {
                        WebViewActivity.this.mWebView.clearHistory();
                    }
                }
            }, 1000);
        }
    }

    /* access modifiers changed from: private */
    public class Html5WebChromeClient extends Html5WebView.BaseWebChromeClient {
        private Html5WebChromeClient() {
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            WebViewActivity.this.mPb.setProgress(i);
        }
    }

    /* access modifiers changed from: private */
    public class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.isLoadError = false;
            WebViewActivity.this.initContentView(1);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient, com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient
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

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewActivity.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (WebViewActivity.this.isLoadError) {
                WebViewActivity.this.loadErrorView();
                return;
            }
            WebViewActivity.this.isLoadError = false;
            WebViewActivity.this.initContentView(2);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onResume();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v4.app.FragmentActivity
    public void onPause() {
        super.onPause();
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onPause();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.onWebViewDestroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView == null || !html5WebView.canGoBack()) {
            super.onBackPressed();
        } else {
            this.mWebView.goBack();
        }
    }

    @RequiresApi(api = 19)
    @JavascriptInterface
    public void receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            char c = 65535;
            switch (string.hashCode()) {
                case -1354814997:
                    if (string.equals("common")) {
                        c = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (string.equals("openPage")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (string.equals("hide")) {
                        c = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (string.equals("click")) {
                        c = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (string.equals("close")) {
                        c = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (string.equals("ready")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1 && c != 2 && c != 3) {
                    if (c == 4) {
                        AppUtils.onSysWebView(this.mContext, jSONObject2.getString("url"));
                    }
                }
            } else if (!TextUtils.isEmpty(jSONObject2.getString("type"))) {
                sendReadyJS(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    public void sendReadyJS(final String str) {
        this.mWebView.post(new Runnable() { // from class: com.slzhibo.library.ui.activity.home.-$$Lambda$WebViewActivity$eKSocOTTS8j_vPRYza78yI4kJh8
            @Override // java.lang.Runnable
            public final void run() {
                WebViewActivity.this.lambda$sendReadyJS$3$WebViewActivity(str);
            }
        });
    }

    public /* synthetic */ void lambda$sendReadyJS$3$WebViewActivity(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "javascript:" + "postData" + "(" + str + ")";
            LogUtils.i(str2);
            Html5WebView html5WebView = this.mWebView;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str2, $$Lambda$WebViewActivity$Pm3xNYvD0b1etr1VNlcUp_m0QqA.INSTANCE);
            }
        }
    }
}

package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
//import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.interfaces.WebViewJSCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import org.reactivestreams.Subscription;

public class ComponentsWebViewDialog extends BaseGeneralDialog {
    private final String JsMsgAcKeyUrl = "open_url";
    private final String JsMsgAcValueUrl = "url";
    private String anchorAppId;
    private String anchorOpenId;
    private ComponentsEntity componentsEntity;
    private double heightProportion = 1.0d;
    private volatile boolean isLoadError = false;
    private boolean isOneMinuteValidEnable = false;
    private boolean isSendRequest = false;
    private Disposable mDisposable;
    private String mUrl;
    private Html5WebView mWebView;
    private final Handler mainHandler;
    private String ratio;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private final WebViewJSCallback webViewJSCallback;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog
    public float getDimAmount() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog
    public boolean isDynamicSetWindowHeight() {
        return true;
    }

    public ComponentsWebViewDialog(@NonNull Context context, WebViewJSCallback webViewJSCallback2) {
        super(context);
        this.webViewJSCallback = webViewJSCallback2;
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog
    public int getLayoutRes() {
        return R.layout.fq_dialog_bottom_webview_game;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog
    public void initView() {
        this.mWebView = (Html5WebView) findViewById(R.id.web_view);
        this.tvLoadingFail = (TextView) findViewById(R.id.tv_loading_fail);
        this.tvLoading = (TextView) findViewById(R.id.tv_loading_view);
        initWebView();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog
    public void initListener() {
        this.mWebView.setOnTouchListener(new View.OnTouchListener() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass1 */

            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view.hasFocus()) {
                    return false;
                }
                view.requestFocus();
                return false;
            }
        });
        this.tvLoadingFail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass2 */

            public void onClick(View view) {
                ComponentsWebViewDialog componentsWebViewDialog = ComponentsWebViewDialog.this;
                componentsWebViewDialog.initSendRequest(componentsWebViewDialog.componentsEntity);
            }
        });
    }

    private void initWebView() {
        this.mWebView.setBackgroundColor(0);
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.addJavascriptInterface(this, "messageHandlers");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContentView(int i) {
        int i2 = 0;
        this.tvLoading.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.tvLoadingFail.setVisibility(i == 3 ? View.VISIBLE : View.INVISIBLE);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    public void showDialog(boolean z, String str, String str2, ComponentsEntity componentsEntity2) {
        this.isSendRequest = z;
        this.anchorOpenId = str;
        this.anchorAppId = str2;
        ComponentsEntity componentsEntity3 = this.componentsEntity;
        if (componentsEntity3 == null) {
            initSendRequest(componentsEntity2);
        } else if (!TextUtils.equals(componentsEntity3.id, componentsEntity2.id)) {
            initSendRequest(componentsEntity2);
        } else {
            this.componentsEntity = componentsEntity2;
            ComponentsEntity componentsEntity4 = this.componentsEntity;
            this.heightProportion = componentsEntity4 != null ? componentsEntity4.getHeightProportion() : 1.0d;
            ComponentsEntity componentsEntity5 = this.componentsEntity;
            String str3 = "";
            this.mUrl = componentsEntity5 != null ? componentsEntity5.targetUrl : str3;
            ComponentsEntity componentsEntity6 = this.componentsEntity;
            if (componentsEntity6 != null) {
                str3 = componentsEntity6.ratio;
            }
            this.ratio = str3;
            if (!this.isOneMinuteValidEnable) {
                initSendRequest(componentsEntity2);
            }
        }
        setWindowHeightByProportion(this.heightProportion);
        show();
    }

    public void onRelease() {
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.isOneMinuteValidEnable = false;
            this.mDisposable.dispose();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initSendRequest(ComponentsEntity componentsEntity2) {
        onRelease();
        this.componentsEntity = componentsEntity2;
        ComponentsEntity componentsEntity3 = this.componentsEntity;
        this.heightProportion = componentsEntity3 != null ? componentsEntity3.getHeightProportion() : 1.0d;
        ComponentsEntity componentsEntity4 = this.componentsEntity;
        String str = "";
        this.mUrl = componentsEntity4 != null ? componentsEntity4.targetUrl : str;
        ComponentsEntity componentsEntity5 = this.componentsEntity;
        if (componentsEntity5 != null) {
            str = componentsEntity5.ratio;
        }
        this.ratio = str;
        if (!this.isOneMinuteValidEnable) {
            sendRequest();
            showCountDown();
        }
    }

    /* access modifiers changed from: private */
    public class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            ComponentsWebViewDialog.this.isLoadError = false;
            if (ComponentsWebViewDialog.this.isSendRequest) {
                ComponentsWebViewDialog.this.initContentView(1);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient, com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("http") && !str.startsWith("https")) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                ComponentsWebViewDialog.this.isLoadError = true;
                ComponentsWebViewDialog.this.initContentView(3);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                ComponentsWebViewDialog.this.isLoadError = true;
                ComponentsWebViewDialog.this.initContentView(3);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!ComponentsWebViewDialog.this.isLoadError) {
                ComponentsWebViewDialog.this.initContentView(2);
            }
        }
    }

    @JavascriptInterface
    public double receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            if (string.equals("change_webview_frame")) {
                double d = jSONObject.getDouble("proportion");
                double d2 = ((double) this.mWidthPixels) / ((double) this.mHeightPixels);
                if (d < d2) {
                    d = d2;
                }
                this.mainHandler.post(new Runnable() {
                    /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass3 */

                    public void run() {
                        ComponentsWebViewDialog componentsWebViewDialog = ComponentsWebViewDialog.this;
                        componentsWebViewDialog.setWindowHeightByProportion(componentsWebViewDialog.heightProportion);
                    }
                });
                return d;
            } else if (TextUtils.equals(string, this.JsMsgAcKeyUrl)) {
                final String string2 = jSONObject.getString(this.JsMsgAcValueUrl);
                this.mainHandler.post(new Runnable() {
                    /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass4 */

                    public void run() {
                        ( ComponentsWebViewDialog.this).mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)));
                    }
                });
                return 0.0d;
            } else if (TextUtils.equals(string, "live_money_changed")) {
                this.mainHandler.post(new Runnable() {
                    /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass5 */

                    public void run() {
                        if (ComponentsWebViewDialog.this.webViewJSCallback != null) {
                            ComponentsWebViewDialog.this.webViewJSCallback.onLiveBalanceUpdate();
                        }
                    }
                });
                return 0.0d;
            } else if (!TextUtils.equals(string, "live_open_recharge")) {
                return 0.0d;
            } else {
                this.mainHandler.post(new Runnable() {
                    /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass6 */

                    public void run() {
                        ComponentsWebViewDialog.this.dismiss();
                        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                            SLLiveSDK.getSingleton().sdkCallbackListener.onLiveGameJSListener(( ComponentsWebViewDialog.this).mContext, "live_open_recharge");
                        }
                    }
                });
                return 0.0d;
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    private void sendRequest() {
        if (this.isSendRequest) {
            sendGameRequest();
            return;
        }
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.mUrl);
        }
    }

    private void sendGameRequest() {
        initContentView(1);
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(this.mContext, 273, new SLLiveSDK.OnCommonCallbackListener() {
                /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass7 */

                @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
                public void onDataSuccess(Context context, Object obj) {
                    if (obj instanceof String) {
                        ComponentsWebViewDialog.this.sendDataRequest((String) obj);
                    }
                }

                @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
                public void onDataFail(Throwable th, int i) {
                    ComponentsWebViewDialog.this.sendDataRequest(null);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendDataRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            initContentView(3);
            return;
        }
        this.mUrl = AppUtils.getComponentsGameWebUrl(this.componentsEntity, str, this.anchorOpenId, this.anchorAppId, this.ratio);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.mUrl);
        }
    }

    private void showCountDown() {
        this.mDisposable = Flowable.intervalRange(0, 61, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass10 */

            public void accept(Subscription subscription) throws Exception {
                ComponentsWebViewDialog.this.isOneMinuteValidEnable = true;
            }
        }).doOnNext(new Consumer<Long>() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass9 */

            public void accept(Long l) throws Exception {
            }
        }).doOnComplete(new Action() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsWebViewDialog.AnonymousClass8 */

            @Override // io.reactivex.functions.Action
            public void run() throws Exception {
                ComponentsWebViewDialog.this.isOneMinuteValidEnable = false;
            }
        }).subscribe();
    }
}

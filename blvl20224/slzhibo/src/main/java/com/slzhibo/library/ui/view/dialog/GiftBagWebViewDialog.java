package com.slzhibo.library.ui.view.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.db.ActivityBagDBEntity;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import e.b.a.b.j;
import e.t.a.h.f.b.b0;
import e.t.a.h.f.b.c0;
import e.t.a.i.h;
import f.a.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class GiftBagWebViewDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public Html5WebView f4137b;

    /* renamed from: c  reason: collision with root package name */
    public View f4138c;

    /* renamed from: d  reason: collision with root package name */
    public View f4139d;

    /* renamed from: e  reason: collision with root package name */
    public View f4140e;

    /* renamed from: f  reason: collision with root package name */
    public volatile boolean f4141f = false;

    /* renamed from: g  reason: collision with root package name */
    public String f4142g = "";

    /* renamed from: h  reason: collision with root package name */
    public ActivityListEntity f4143h;

    /* loaded from: classes2.dex */
    public class a implements View.OnTouchListener {
        public a(GiftBagWebViewDialog giftBagWebViewDialog) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GiftBagWebViewDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<ActivityListEntity> {
        public d(GiftBagWebViewDialog giftBagWebViewDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends Html5WebView.b {
        public e() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (GiftBagWebViewDialog.this.f4141f) {
                GiftBagWebViewDialog.this.t();
                return;
            }
            GiftBagWebViewDialog.this.f4141f = false;
            GiftBagWebViewDialog.this.a(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                GiftBagWebViewDialog.this.t();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.t();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.Html5WebView.b, com.tencent.smtt.sdk.WebViewClient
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

        public /* synthetic */ e(GiftBagWebViewDialog giftBagWebViewDialog, a aVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.t();
            }
        }
    }

    public static /* synthetic */ void f(String str) {
    }

    public static /* synthetic */ void g(String str) {
    }

    @RequiresApi(api = 19)
    public void e(final String str) {
        this.f4137b.post(new Runnable() { // from class: e.t.a.h.f.b.z
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.a(str);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4143h = (ActivityListEntity) bundle.getSerializable(ConstantUtils.RESULT_ITEM);
        ActivityListEntity activityListEntity = this.f4143h;
        this.f4142g = activityListEntity != null ? activityListEntity.urlLink : "";
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_bottom_webview_gift_bag;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        this.f4137b.setOnTouchListener(new a(this));
        view.findViewById(R$id.iv_close).setOnClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4137b = (Html5WebView) view.findViewById(R$id.web_view);
        this.f4138c = view.findViewById(R$id.ll_fail_content_view);
        this.f4139d = view.findViewById(R$id.tv_loading_view);
        this.f4140e = view.findViewById(R$id.ll_fail_loading_bg);
        a(1);
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        Html5WebView html5WebView = this.f4137b;
        if (html5WebView != null) {
            html5WebView.clearHistory();
            this.f4137b.destroy();
            this.f4137b = null;
        }
        super.onDestroy();
    }

    public final String q() {
        if (this.f4143h == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "ready");
        ArrayList arrayList = new ArrayList();
        List<ActivityBagDBEntity> e2 = h.e(this.f4143h.id);
        if (e2 != null && !e2.isEmpty()) {
            for (ActivityBagDBEntity activityBagDBEntity : e2) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.bagId)));
                hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.buyStatus)));
                arrayList.add(hashMap2);
            }
        }
        hashMap.put(CacheEntity.DATA, arrayList);
        return GsonUtils.toJson(hashMap);
    }

    public final void r() {
        this.f4137b.setBackgroundColor(0);
        this.f4137b.getSettings().setSupportZoom(false);
        this.f4137b.getSettings().setBuiltInZoomControls(false);
        this.f4137b.setWebViewClient(new e(this, null));
        this.f4137b.addJavascriptInterface(this, "messageHandlers");
        if (!TextUtils.isEmpty(this.f4142g)) {
            this.f4142g += "?time=" + System.currentTimeMillis();
            this.f4137b.loadUrl(this.f4142g);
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
                if (c2 != 1) {
                    if (c2 == 2) {
                        dismiss();
                    } else if (c2 == 3) {
                        h.a(this.f4143h, "1");
                    } else if (c2 == 4) {
                        AppUtils.onSysWebView(this.mContext, jSONObject2.getString("url"));
                    } else if (c2 == 5) {
                        SLLiveSDK.getSingleton().clickBannerReport(this.mContext, jSONObject2.getString("bagId"));
                    }
                } else if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
                    b(jSONObject2.getString("bagId"));
                }
            } else if (TextUtils.isEmpty(jSONObject2.getString("type"))) {
                e(q());
            } else {
                e(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public final void t() {
        this.f4141f = true;
        a(3);
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<ActivityListEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4145b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str) {
            super(context);
            this.f4145b = str;
        }

        @RequiresApi(api = 19)
        /* renamed from: a */
        public void accept(ActivityListEntity activityListEntity) {
            GiftBagWebViewDialog.this.dismissLoadingDialog();
            if (activityListEntity != null) {
                GiftBagWebViewDialog.this.c(this.f4145b, activityListEntity.repetition);
                h.a(GiftBagWebViewDialog.this.f4143h, this.f4145b, activityListEntity.repetition);
                GiftBagWebViewDialog.this.showToast(R$string.fq_buy_success_tips);
                GiftBagWebViewDialog.this.dismiss();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            GiftBagWebViewDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftBagWebViewDialog.this.showLoadingDialog(true, false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            GiftBagWebViewDialog.this.dismissLoadingDialog();
            if (i2 == 102001) {
                AppUtils.onRechargeListener(GiftBagWebViewDialog.this.mContext);
            }
        }
    }

    public /* synthetic */ void b(String str, String str2) {
        String str3 = "javascript:postData(" + a(str, str2) + ")";
        j.b(str3);
        Html5WebView html5WebView = this.f4137b;
        if (html5WebView != null) {
            html5WebView.evaluateJavascript(str3, c0.f12820a);
        }
    }

    @RequiresApi(api = 19)
    public void c(final String str, final String str2) {
        this.f4137b.post(new Runnable() { // from class: e.t.a.h.f.b.a0
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.b(str, str2);
            }
        });
    }

    public static GiftBagWebViewDialog a(ActivityListEntity activityListEntity) {
        Bundle bundle = new Bundle();
        GiftBagWebViewDialog giftBagWebViewDialog = new GiftBagWebViewDialog();
        bundle.putSerializable(ConstantUtils.RESULT_ITEM, activityListEntity);
        giftBagWebViewDialog.setArguments(bundle);
        return giftBagWebViewDialog;
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f4139d.setVisibility(i2 == 1 ? 0 : 4);
        this.f4138c.setVisibility(i2 == 3 ? 0 : 4);
        this.f4140e.setVisibility(i2 == 2 ? 4 : 0);
        Html5WebView html5WebView = this.f4137b;
        if (html5WebView != null) {
            if (i2 != 2) {
                i3 = 4;
            }
            html5WebView.setVisibility(i3);
        }
    }

    public final void b(String str) {
        ApiRetrofit.getInstance().getApiService().getGiftBagService(new RequestParams().getBagIdParams(str)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new c(this.mContext, str));
    }

    public /* synthetic */ void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "javascript:postData(" + str + ")";
            j.b(str2);
            Html5WebView html5WebView = this.f4137b;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str2, b0.f12810a);
            }
        }
    }

    public final String a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "common");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(str)));
        hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(str2)));
        hashMap.put(CacheEntity.DATA, hashMap2);
        return GsonUtils.toJson(hashMap);
    }
}

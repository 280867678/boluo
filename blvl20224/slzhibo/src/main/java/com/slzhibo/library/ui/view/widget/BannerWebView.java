package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.slzhibo.library.http.utils.EncryptUtil;

/* loaded from: classes2.dex */
public class BannerWebView extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public Html5WebView f4903b;

    public BannerWebView(@NonNull Context context) {
        this(context, null);
    }

    public final void a() {
        this.f4903b = new Html5WebView(getContext().getApplicationContext());
        this.f4903b.setBackgroundColor(0);
        this.f4903b.getSettings().setUseWideViewPort(true);
        this.f4903b.getSettings().setLoadWithOverviewMode(true);
        this.f4903b.getSettings().setBuiltInZoomControls(false);
        this.f4903b.getSettings().setSupportZoom(false);
        this.f4903b.getSettings().setDisplayZoomControls(false);
        this.f4903b.getSettings().setTextZoom(100);
        this.f4903b.setHorizontalScrollBarEnabled(false);
        this.f4903b.setVerticalScrollBarEnabled(false);
        this.f4903b.setTouchEnable(false);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f4903b.getSettings().setMixedContentMode(0);
        }
        addView(this.f4903b, new LayoutParams(-1, -1));
    }

    public boolean b() {
        Html5WebView html5WebView = this.f4903b;
        return html5WebView != null && html5WebView.i();
    }

    public void c() {
        Html5WebView html5WebView = this.f4903b;
        if (html5WebView != null) {
            html5WebView.loadDataWithBaseURL(null, "", "text/html", EncryptUtil.CHARSET, null);
            this.f4903b.clearHistory();
            removeView(this.f4903b);
            this.f4903b.destroy();
            this.f4903b = null;
        }
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BannerWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(String str) {
        Html5WebView html5WebView = this.f4903b;
        if (html5WebView != null) {
            html5WebView.loadUrl(str);
        }
    }
}

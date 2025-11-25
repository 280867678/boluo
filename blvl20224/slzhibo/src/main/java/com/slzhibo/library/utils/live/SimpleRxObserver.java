package com.slzhibo.library.utils.live;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.utils.AppUtils;
import e.b.a.b.s;
import f.a.r;
import f.a.y.b;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class SimpleRxObserver<T> implements r<T> {
    public WeakReference<Context> context;
    public boolean isToastErrorMsg;

    public SimpleRxObserver() {
        this.isToastErrorMsg = true;
    }

    public abstract void accept(T t);

    @Override // f.a.r
    public void onComplete() {
    }

    public void onError(int i2, String str) {
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        Context context;
        th.printStackTrace();
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            int code = apiException.getCode();
            onError(code, apiException.getMsg());
            if (AppUtils.isTokenInvalidErrorCode(code)) {
                WeakReference<Context> weakReference = this.context;
                if (weakReference != null && weakReference.get() != null && (context = this.context.get()) != null && (context instanceof FragmentActivity)) {
                    AppUtils.handlerTokenInvalid(context);
                }
            } else if (this.isToastErrorMsg && AppUtils.isToastAPIRequestErrorMsg(code, apiException.getMsg())) {
                s.a(apiException.getMsg());
            }
        }
    }

    @Override // f.a.r
    public void onNext(T t) {
        accept(t);
    }

    @Override // f.a.r
    public void onSubscribe(b bVar) {
    }

    public SimpleRxObserver(Context context) {
        this(context, true);
    }

    public SimpleRxObserver(Context context, boolean z) {
        this.isToastErrorMsg = true;
        this.context = new WeakReference<>(context);
        this.isToastErrorMsg = z;
    }

    public SimpleRxObserver(boolean z) {
        this.isToastErrorMsg = true;
        this.isToastErrorMsg = z;
    }
}

package com.slzhibo.library.utils.live;

import android.content.Context;
//import android.support.v4.app.FragmentActivity;
import androidx.fragment.app.FragmentActivity;

import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

public abstract class SimpleRxObserver<T> implements Observer<T> {
    private WeakReference<Context> context;
    private boolean isToastErrorMsg;

    public abstract void accept(T t);

    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    public void onError(int i, String str) {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
    }

    public SimpleRxObserver() {
        this.isToastErrorMsg = true;
    }

    public SimpleRxObserver(Context context2) {
        this(context2, true);
    }

    public SimpleRxObserver(Context context2, boolean z) {
        this.isToastErrorMsg = true;
        this.context = new WeakReference<>(context2);
        this.isToastErrorMsg = z;
    }

    public SimpleRxObserver(boolean z) {
        this.isToastErrorMsg = true;
        this.isToastErrorMsg = z;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        Context context2;
        th.printStackTrace();
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            int code = apiException.getCode();
            onError(code, apiException.getMsg());
            if (AppUtils.isTokenInvalidErrorCode(code)) {
                WeakReference<Context> weakReference = this.context;
                if (weakReference != null && weakReference.get() != null && (context2 = this.context.get()) != null && (context2 instanceof FragmentActivity)) {
                    AppUtils.handlerTokenInvalid(context2);
                }
            } else if (this.isToastErrorMsg && AppUtils.isToastAPIRequestErrorMsg(code, apiException.getMsg())) {
                ToastUtils.showShort(apiException.getMsg());
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        accept(t);
    }
}

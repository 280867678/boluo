package com.slzhibo.library.base;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.HttpRxObservable;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class BasePresenter<V> {
    protected CompositeDisposable baseCompositeDisposable;
    protected ApiService mApiService = ApiRetrofit.getInstance().getApiService();
    protected WeakReference<Context> mContextRef;
    protected WeakReference<V> mViewRef;

    public BasePresenter(Context context, V v) {
        if (this.baseCompositeDisposable == null) {
            this.baseCompositeDisposable = new CompositeDisposable();
        }
        attachView(context, v);
    }

    public void attachView(Context context, V v) {
        this.mContextRef = new WeakReference<>(context);
        this.mViewRef = new WeakReference<>(v);
    }

    public void detachView() {
        clearBaseCompositeDisposable();
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            weakReference.clear();
            this.mContextRef = null;
        }
        WeakReference<V> weakReference2 = this.mViewRef;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.mViewRef = null;
        }
    }

    public boolean isAttached() {
        WeakReference<V> weakReference = this.mViewRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V getView() {
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isViewNull() {
        return getView() == null;
    }

    public LifecycleProvider getLifecycleProvider() {
        V view = getView();
        if (view == null || !(view instanceof LifecycleProvider)) {
            return null;
        }
        return (LifecycleProvider) view;
    }

    public boolean isApiService() {
        return this.mApiService != null;
    }

    public void addMapSubscription(Observable observable, Observer observer) {
        if (isAttached()) {
            HttpRxObservable.getObservable(observable, getLifecycleProvider()).subscribe(observer);
        }
    }

    public void clearBaseCompositeDisposable() {
        if (this.baseCompositeDisposable == null) {
            this.baseCompositeDisposable = new CompositeDisposable();
        }
        this.baseCompositeDisposable.clear();
    }

    public void baseCompositeDisposableAdd(Disposable disposable) {
        if (this.baseCompositeDisposable == null) {
            this.baseCompositeDisposable = new CompositeDisposable();
        }
        if (disposable != null) {
            this.baseCompositeDisposable.add(disposable);
        }
    }
}

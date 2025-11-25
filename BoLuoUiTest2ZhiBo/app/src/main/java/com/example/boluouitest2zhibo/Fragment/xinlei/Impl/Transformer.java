package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import com.jess.arms.mvp.IView;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* loaded from: classes10.dex */
public class Transformer {
    private static final int NET_REQUEST_RETRY_COUNT_TWO = 2;
    private static Transformer instance;
    private CompositeDisposable mCompositeDisposable;

    public static Transformer getInstance() {
        if (instance == null) {
            instance = new Transformer();
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.common.Transformer$1 */
    /* loaded from: classes10.dex */
    public class C39711 implements ObservableTransformer {
        final /* synthetic */ boolean val$hasLoading;
        final /* synthetic */ int val$retryCount;
        final /* synthetic */ IView val$view;

        C39711(int i, boolean z, IView iView) {
            this.val$retryCount = i;
            this.val$hasLoading = z;
            this.val$view = iView;
        }

        @Override // io.reactivex.ObservableTransformer
        public ObservableSource apply(Observable observable) {
            Observable retryWhen = observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(this.val$retryCount, 2));
            final boolean z = this.val$hasLoading;
            final IView iView = this.val$view;
            Observable observeOn = retryWhen.doOnSubscribe(new Consumer() { // from class: com.seven.movie.common.-$$Lambda$Transformer$1$XWr0B-zU1aC0i43rYo8lZb714SU
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    try {
                        lambda$apply$0(z, iView, obj);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
            final boolean z2 = this.val$hasLoading;
            final IView iView2 = this.val$view;
            return observeOn.doFinally(new Action() { // from class: com.seven.movie.common.-$$Lambda$Transformer$1$_blFplKZOz48T3NHK-lNPQwR1Ak
                @Override // io.reactivex.functions.Action
                public final void run() {
                    try {
                        lambda$apply$1(z2, iView2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.seven.movie.common.Transformer.1.1
                public void accept(Disposable disposable) throws Exception {
                    Transformer.this.addDispose(disposable);
                }
            }).observeOn(AndroidSchedulers.mainThread());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public  /* synthetic */ void lambda$apply$0(boolean z, IView iView, Object obj) throws Exception {
            if (z && iView != null) {
                iView.showLoading();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public   /* synthetic */ void lambda$apply$1(boolean z, IView iView) throws Exception {
            if (z && iView != null) {
                iView.hideLoading();
            }
        }
    }

    public <T> ObservableTransformer<T, T> composeObserver(IView iView, String str, boolean z, int i) {
        return new C39711(i, z, iView);
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(IView iView) {
        return composeObserver(iView, "", true, 2);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return composeObserver(null, "", false, 2);
    }

    public void addDispose(Disposable disposable) {
        if (this.mCompositeDisposable == null) {
            this.mCompositeDisposable = new CompositeDisposable();
        }
        this.mCompositeDisposable.add(disposable);
    }

    public void unDispose() {
        CompositeDisposable compositeDisposable = this.mCompositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }
}


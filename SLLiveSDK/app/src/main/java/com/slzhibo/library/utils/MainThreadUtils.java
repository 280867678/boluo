package com.slzhibo.library.utils;

import android.annotation.SuppressLint;
import com.slzhibo.library.utils.MainThreadUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;

public class MainThreadUtils {

    public interface Action {
        void action();
    }

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final MainThreadUtils INSTANCE = new MainThreadUtils();
    }

    public static MainThreadUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @SuppressLint({"CheckResult"})
    public void executeOnMainThread(Action action) {
        Observable.just(true).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() {
            /* class com.slzhibo.library.utils.$$Lambda$MainThreadUtils$Y9CWo0dVt5bQstu2JIidbUCw */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                MainThreadUtils.lambda$executeOnMainThread$0(action, (Boolean) obj);
            }
        });
    }

    static /* synthetic */ void lambda$executeOnMainThread$0(Action action, Boolean bool) throws Exception {
        if (action != null) {
            action.action();
        }
    }
}

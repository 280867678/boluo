package com.slzhibo.library.ui.view.widget.rxbinding2.view;

//import android.support.annotation.CheckResult;
//import android.support.annotation.NonNull;
import android.view.View;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;

public final class RxView {
    @CheckResult
    @NonNull
    public static Observable<Object> clicks(@NonNull View view) {
        Preconditions.checkNotNull(view, "view == null");
        return new ViewClickObservable(view);
    }
}

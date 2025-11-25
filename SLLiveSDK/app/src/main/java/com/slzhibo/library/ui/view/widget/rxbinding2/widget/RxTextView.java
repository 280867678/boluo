package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

//import android.support.annotation.CheckResult;
//import android.support.annotation.NonNull;
import android.widget.TextView;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

import com.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;

public final class RxTextView {
    @CheckResult
    @NonNull
    public static InitialValueObservable<CharSequence> textChanges(@NonNull TextView textView) {
        Preconditions.checkNotNull(textView, "view == null");
        return new TextViewTextObservable(textView);
    }
}

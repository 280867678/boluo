package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener;

//import android.support.annotation.NonNull;
//import android.support.annotation.RestrictTo;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;

/* loaded from: classes3.dex */
public interface OnStateChangedListener {
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2);
}

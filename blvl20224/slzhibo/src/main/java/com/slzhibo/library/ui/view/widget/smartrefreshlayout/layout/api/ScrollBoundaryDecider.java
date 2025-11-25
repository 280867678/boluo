package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api;

import android.view.View;

/* loaded from: classes2.dex */
public interface ScrollBoundaryDecider {
    boolean canLoadMore(View view);

    boolean canRefresh(View view);
}

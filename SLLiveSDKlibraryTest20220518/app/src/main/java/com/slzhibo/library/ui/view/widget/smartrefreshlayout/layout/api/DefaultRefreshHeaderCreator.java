package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api;

import android.content.Context;

import androidx.annotation.NonNull;
//import android.support.annotation.NonNull;

public interface DefaultRefreshHeaderCreator {
    @NonNull
    RefreshHeader createRefreshHeader(@NonNull Context context, @NonNull RefreshLayout refreshLayout);
}

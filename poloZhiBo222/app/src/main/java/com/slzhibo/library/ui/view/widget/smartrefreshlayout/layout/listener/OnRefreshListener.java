package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener;

//import android.support.annotation.NonNull;
import androidx.annotation.NonNull;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;

public interface OnRefreshListener {
    void onRefresh(@NonNull RefreshLayout refreshLayout);
}

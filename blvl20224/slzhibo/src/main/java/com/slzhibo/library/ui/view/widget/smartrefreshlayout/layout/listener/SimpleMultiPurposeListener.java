package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener;

import android.support.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;

/* loaded from: classes2.dex */
public class SimpleMultiPurposeListener implements OnMultiPurposeListener {
    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onFooterFinish(RefreshFooter refreshFooter, boolean z) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onFooterMoving(RefreshFooter refreshFooter, boolean z, float f2, int i2, int i3, int i4) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onFooterReleased(RefreshFooter refreshFooter, int i2, int i3) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onFooterStartAnimator(RefreshFooter refreshFooter, int i2, int i3) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onHeaderFinish(RefreshHeader refreshHeader, boolean z) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onHeaderMoving(RefreshHeader refreshHeader, boolean z, float f2, int i2, int i3, int i4) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onHeaderReleased(RefreshHeader refreshHeader, int i2, int i3) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnMultiPurposeListener
    public void onHeaderStartAnimator(RefreshHeader refreshHeader, int i2, int i3) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
    }
}

package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;

/* loaded from: classes2.dex */
public interface OnMultiPurposeListener extends OnRefreshLoadMoreListener, OnStateChangedListener {
    void onFooterFinish(RefreshFooter refreshFooter, boolean z);

    void onFooterMoving(RefreshFooter refreshFooter, boolean z, float f2, int i2, int i3, int i4);

    void onFooterReleased(RefreshFooter refreshFooter, int i2, int i3);

    void onFooterStartAnimator(RefreshFooter refreshFooter, int i2, int i3);

    void onHeaderFinish(RefreshHeader refreshHeader, boolean z);

    void onHeaderMoving(RefreshHeader refreshHeader, boolean z, float f2, int i2, int i3, int i4);

    void onHeaderReleased(RefreshHeader refreshHeader, int i2, int i3);

    void onHeaderStartAnimator(RefreshHeader refreshHeader, int i2, int i3);
}

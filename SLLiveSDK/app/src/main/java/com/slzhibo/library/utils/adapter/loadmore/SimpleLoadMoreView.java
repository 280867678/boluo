package com.slzhibo.library.utils.adapter.loadmore;

//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;

import com.slzhibo.library.R;

public final class SimpleLoadMoreView extends LoadMoreView {
    @Override // com.slzhibo.library.utils.adapter.loadmore.LoadMoreView
    public int getLayoutId() {
        return R.layout.fq_brvah_quick_view_load_more;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.loadmore.LoadMoreView
    public int getLoadingViewId() {
        return R.id.load_more_loading_view;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.loadmore.LoadMoreView
    public int getLoadFailViewId() {
        return R.id.load_more_load_fail_view;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.loadmore.LoadMoreView
    public int getLoadEndViewId() {
        return R.id.load_more_load_end_view;
    }
}

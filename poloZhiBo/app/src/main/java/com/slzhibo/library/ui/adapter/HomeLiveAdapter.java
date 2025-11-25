package com.slzhibo.library.ui.adapter;

//import android.support.v4.app.Fragment;
import androidx.fragment.app.Fragment;

import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.HomeLiveAdapterUtils;

/* loaded from: classes2.dex */
public class HomeLiveAdapter extends BaseQuickAdapter<LiveEntity, BaseViewHolder> {
    public HomeLiveAdapter(int i) {
        super(i);
    }

    public HomeLiveAdapter(Fragment fragment, int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        HomeLiveAdapterUtils.convert(this.mContext, baseViewHolder, liveEntity);
    }
}

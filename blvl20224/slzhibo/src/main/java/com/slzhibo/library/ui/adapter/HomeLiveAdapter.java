package com.slzhibo.library.ui.adapter;

import android.support.v4.app.Fragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.k0.h;

/* loaded from: classes2.dex */
public class HomeLiveAdapter extends BaseQuickAdapter<LiveEntity, BaseViewHolder> {
    public HomeLiveAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        h.a(this.mContext, baseViewHolder, liveEntity);
    }

    public HomeLiveAdapter(Fragment fragment, int i2) {
        super(i2);
    }
}

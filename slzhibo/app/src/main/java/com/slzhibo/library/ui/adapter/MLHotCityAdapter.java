package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class MLHotCityAdapter extends BaseQuickAdapter<MLCityEntity, BaseViewHolder> {
    public MLHotCityAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLCityEntity mLCityEntity) {
        baseViewHolder.setText(R.id.tv_title, mLCityEntity.getShort_name());
    }
}

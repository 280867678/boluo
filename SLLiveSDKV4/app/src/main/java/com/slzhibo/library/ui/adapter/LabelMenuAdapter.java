package com.slzhibo.library.ui.adapter;

import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes3.dex */
public class LabelMenuAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {
    private int checkItemPosition;

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R$id.tv_menu_title, labelEntity.name);
        fillValue(adapterPosition, (TextView) baseViewHolder.getView(R$id.tv_menu_title));
    }

    private void fillValue(int i, TextView textView) {
        int i2 = this.checkItemPosition;
        if (i2 != -1) {
            textView.setSelected(i2 == i);
        }
    }
}

package com.slzhibo.library.ui.adapter;

import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class LabelMenuAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3486a;

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R$id.tv_menu_title, labelEntity.name);
        a(adapterPosition, (TextView) baseViewHolder.getView(R$id.tv_menu_title));
    }

    public final void a(int i2, TextView textView) {
        int i3 = this.f3486a;
        if (i3 != -1) {
            textView.setSelected(i3 == i2);
        }
    }
}

package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class ActionSheetDialogAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public ActionSheetDialogAdapter(@LayoutRes int i, @Nullable List<MenuEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_item_title);
        textView.setText(menuEntity.getMenuTitle());
        textView.setSelected(menuEntity.isSelected);
        if (menuEntity.getMenuType() == 5) {
            textView.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_private_msg_wave_bg));
        } else {
            textView.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, R$color.fq_color_transparent)));
        }
    }
}

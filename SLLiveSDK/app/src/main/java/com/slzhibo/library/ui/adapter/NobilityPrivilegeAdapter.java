package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.ColorDrawable;
//import android.support.v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R.id;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class NobilityPrivilegeAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public NobilityPrivilegeAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_item_bg);
        if (adapterPosition == getData().size()) {
            relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_bottom_corners_white_bg_2));
        } else {
            relativeLayout.setBackground(new ColorDrawable(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite)));
        }
        ((TextView) baseViewHolder.getView(R.id.tv_tips)).setText(menuEntity.menuTitle);
        ((ImageView) baseViewHolder.getView(R.id.iv_logo)).setImageResource(menuEntity.menuIcon);
    }
}

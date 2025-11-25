package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class WearCenterSpeakMedalListAdapter extends BaseQuickAdapter<MedalEntity, BaseViewHolder> {
    private final int pos = -1;

    public WearCenterSpeakMedalListAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MedalEntity medalEntity) {
        baseViewHolder.getView(R.id.rl_root).setSelected(this.pos == baseViewHolder.getAdapterPosition());
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_achieve_wear_speak_medal), medalEntity.markUrl, R.drawable.fq_ic_placeholder_avatar);
        baseViewHolder.setText(R.id.tv_medal_desc, medalEntity.desc).setText(R.id.tv_medal_endTime, getTimeStr(medalEntity));
    }

    private String getTimeStr(MedalEntity medalEntity) {
        if (TextUtils.isEmpty(medalEntity.getEndTimeStr())) {
            return this.mContext.getString(R.string.fq_achieve_get_achieve_forever_valid);
        }
        return this.mContext.getString(R.string.fq_achieve_wear_center_end_time_2, medalEntity.getEndTimeStr());
    }
}

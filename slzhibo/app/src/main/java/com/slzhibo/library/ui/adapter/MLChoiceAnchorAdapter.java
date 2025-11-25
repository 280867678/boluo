package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class MLChoiceAnchorAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    public MLChoiceAnchorAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        baseViewHolder.setText(R.id.tv_anchor_name, StringUtils.formatStrLen(mLAnchorEntity.anchorName, 4)).addOnClickListener(R.id.iv_avatar).addOnClickListener(R.id.tv_video_chat);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), mLAnchorEntity.videoCallAvatar, 14, R.drawable.fq_ic_placeholder_avatar);
    }
}

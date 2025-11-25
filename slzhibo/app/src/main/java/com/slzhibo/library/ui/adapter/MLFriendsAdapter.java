package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class MLFriendsAdapter extends BaseQuickAdapter<MLAnchorEntity, BaseViewHolder> {
    public MLFriendsAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MLAnchorEntity mLAnchorEntity) {
        baseViewHolder.setText(R.id.tv_anchor_name, StringUtils.formatStrLen(mLAnchorEntity.anchorName, 7)).setText(R.id.tv_desc, mLAnchorEntity.signature).setText(R.id.tv_price, AppUtils.formatDisplayPrice(mLAnchorEntity.videoCallUnitPrice, false)).addOnClickListener(R.id.iv_cover).addOnClickListener(R.id.tv_video_chat);
        AppUtils.initMLStatusView(this.mContext, (TextView) baseViewHolder.getView(R.id.tv_status), mLAnchorEntity.status);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_cover), mLAnchorEntity.videoCallAvatar, 14, R.drawable.fq_ic_placeholder);
    }
}

package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.SJProductEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class SJRankingAdapter extends BaseQuickAdapter<SJProductEntity, BaseViewHolder> {
    public SJRankingAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SJProductEntity sJProductEntity) {
        if (sJProductEntity == null || TextUtils.isEmpty(sJProductEntity.liveId)) {
            baseViewHolder.itemView.setVisibility(4);
            return;
        }
        baseViewHolder.itemView.setVisibility(0);
        ((LinearLayout) baseViewHolder.getView(R.id.ll_rank_playing)).setVisibility(sJProductEntity.hasLive() ? 0 : 8);
        ((TextView) baseViewHolder.getView(R.id.tv_rank_playing)).setText(this.mContext.getResources().getText(R.string.fq_hj_speaking));
        ((TextView) baseViewHolder.getView(R.id.tv_product_name)).setText(StringUtils.formatStrLen(sJProductEntity.productName, 7));
        ((TextView) baseViewHolder.getView(R.id.tv_product_number)).setText(StringUtils.formatStrLen(sJProductEntity.anchorName, 7));
        ((TextView) baseViewHolder.getView(R.id.tv_hot)).setText(this.mContext.getString(R.string.fq_sj_rank_hot_number, sJProductEntity.soldNum));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), sJProductEntity.productImage, R.drawable.fq_ic_sj_rank_none);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        ((TextView) baseViewHolder.getView(R.id.tv_num)).setText(sb.toString());
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_avatar_grade_bg);
        if (sJProductEntity.hasLive()) {
            relativeLayout.setBackgroundResource(R.drawable.fq_sj_rank_speak_bg);
        } else {
            relativeLayout.setBackgroundResource(0);
        }
    }
}

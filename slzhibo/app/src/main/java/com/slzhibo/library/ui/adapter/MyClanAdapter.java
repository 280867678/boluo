package com.slzhibo.library.ui.adapter;

import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class MyClanAdapter extends BaseQuickAdapter<MyClanEntity, BaseViewHolder> {
    private int liveStatus;

    public MyClanAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyClanEntity myClanEntity) {
        baseViewHolder.setText(R.id.tv_anchor_name, myClanEntity.anchorName).setText(R.id.tv_time, this.mContext.getString(R.string.fq_last_start_time, myClanEntity.formatLiveTime(), myClanEntity.getMaxPopularity())).setText(R.id.tv_status, getLiveStatusStr(myClanEntity)).setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, myClanEntity.liveStatus == 1 ? R.color.fq_colorRed : R.color.fq_text_gray));
    }

    private String getLiveStatusStr(MyClanEntity myClanEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_live_status_menu);
        int i = myClanEntity.liveStatus;
        if (i != 0) {
            return i != 1 ? "" : stringArray[1];
        }
        return stringArray[2];
    }

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public void setLiveStatus(int i) {
        this.liveStatus = i;
    }
}

package com.slzhibo.library.ui.adapter;

//import android.support.v4.content.ContextCompat;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.array;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class MyClanAdapter extends BaseQuickAdapter<MyClanEntity, BaseViewHolder> {
    public void setLiveStatus(int i) {
    }

    public MyClanAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyClanEntity myClanEntity) {
        baseViewHolder.setText(R.id.tv_anchor_name, myClanEntity.anchorName).setText(R.id.tv_time, this.mContext.getString(R.string.fq_last_start_time, myClanEntity.formatLiveTime(), myClanEntity.getMaxPopularity())).setText(R.id.tv_status, getLiveStatusStr(myClanEntity)).setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, myClanEntity.liveStatus == 1 ? R.color.fq_colorRed : R.color.fq_text_gray));
    }

    private String getLiveStatusStr(MyClanEntity myClanEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_live_status_menu);
        int i = myClanEntity.liveStatus;
        if (i == 0) {
            return stringArray[2];
        }
        if (i != 1) {
            return "";
        }
        return stringArray[1];
    }
}

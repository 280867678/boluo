package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class MyClanAdapter extends BaseQuickAdapter<MyClanEntity, BaseViewHolder> {
    public MyClanAdapter(int i2) {
        super(i2);
    }

    public void a(int i2) {
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyClanEntity myClanEntity) {
        baseViewHolder.setText(R$id.tv_anchor_name, myClanEntity.anchorName).setText(R$id.tv_time, this.mContext.getString(R$string.fq_last_start_time, myClanEntity.formatLiveTime(), myClanEntity.getMaxPopularity())).setText(R$id.tv_status, a(myClanEntity)).setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, myClanEntity.liveStatus == 1 ? R$color.fq_colorRed : R$color.fq_text_gray));
    }

    public final String a(MyClanEntity myClanEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_live_status_menu);
        int i2 = myClanEntity.liveStatus;
        if (i2 != 0) {
            return i2 != 1 ? "" : stringArray[1];
        }
        return stringArray[2];
    }
}

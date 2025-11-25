package com.slzhibo.library.ui.adapter;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.array;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class AppealHistoryAdapter extends BaseQuickAdapter<AppealHistoryEntity, BaseViewHolder> {
    public AppealHistoryAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AppealHistoryEntity appealHistoryEntity) {
        if (appealHistoryEntity != null) {
            baseViewHolder.setText(R.id.tv_nickname, appealHistoryEntity.getAnchorName()).setText(R.id.tv_award, appealHistoryEntity.getPrizeName()).setText(R.id.tv_status, getStatusStr(this.mContext, appealHistoryEntity.getAppealStatus())).setText(R.id.tv_time, DateUtils.formatSecondToDateFormat(appealHistoryEntity.getCreateTime(), "yyyy-MM-dd HH:mm"));
            baseViewHolder.setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, getStatusColorRes(appealHistoryEntity.getAppealStatus())));
        }
    }

    public static String getStatusStr(Context context, int i) {
        String[] stringArray = context.getResources().getStringArray(R.array.fq_appeal_status_tips);
        if (i == 1) {
            return stringArray[0];
        }
        if (i == 2) {
            return stringArray[1];
        }
        if (i == 3) {
            return stringArray[2];
        }
        if (i != 4) {
            return i != 5 ? "" : stringArray[4];
        }
        return stringArray[3];
    }

    @ColorRes
    public static int getStatusColorRes(int i) {
        if (i == 1) {
            return R.color.statusColorYellow;
        }
        if (i == 2) {
            return R.color.statusColorBlue;
        }
        if (i == 3) {
            return R.color.statusColorRed;
        }
        if (i == 4) {
            return R.color.statusColorGreen;
        }
        if (i != 5) {
            return R.color.statusColorGrey;
        }
        return R.color.statusColorGrey;
    }
}

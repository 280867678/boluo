package com.slzhibo.library.ui.adapter;

//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.array;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {
    private boolean isAwarded = true;

    public AwardsHistoryAdapter(boolean z, int i) {
        super(i);
        this.isAwarded = z;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        baseViewHolder.setText(R.id.tv_nickname, this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName()).setText(R.id.tv_award, this.isAwarded ? awardHistoryEntity.getPrizeName() : DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setText(R.id.tv_status, getStatusStr(awardHistoryEntity)).setText(R.id.tv_time, DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setGone(R.id.tv_time, this.isAwarded);
        baseViewHolder.setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(awardHistoryEntity)));
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private String getStatusStr(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_given_award_status);
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return stringArray[0];
        }
        if (c == 1) {
            return this.isAwarded ? stringArray[1] : this.mContext.getString(R.string.fq_ly_to_be_delivered);
        }
        if (c == 2) {
            return stringArray[2];
        }
        if (c != 3) {
            return "";
        }
        return stringArray[3];
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    private int getStatusColor(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return R.color.statusColorRed;
        }
        if (c == 1) {
            return R.color.statusColorYellow;
        }
        if (c == 2) {
            return R.color.statusColorGreen;
        }
        if (c != 3) {
            return R.color.fq_text_black;
        }
        return R.color.statusColorGrey;
    }
}

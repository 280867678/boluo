package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class AppealHistoryAdapter extends BaseQuickAdapter<AppealHistoryEntity, BaseViewHolder> {
    public AppealHistoryAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AppealHistoryEntity appealHistoryEntity) {
        if (appealHistoryEntity != null) {
            baseViewHolder.setText(R$id.tv_nickname, appealHistoryEntity.getAnchorName()).setText(R$id.tv_award, appealHistoryEntity.getPrizeName()).setText(R$id.tv_status, a(this.mContext, appealHistoryEntity.getAppealStatus())).setText(R$id.tv_time, i.a(appealHistoryEntity.getCreateTime(), "yyyy-MM-dd HH:mm"));
            baseViewHolder.setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, a(appealHistoryEntity.getAppealStatus())));
        }
    }

    public static String a(Context context, int i2) {
        String[] stringArray = context.getResources().getStringArray(R$array.fq_appeal_status_tips);
        if (i2 == 1) {
            return stringArray[0];
        }
        if (i2 == 2) {
            return stringArray[1];
        }
        if (i2 == 3) {
            return stringArray[2];
        }
        if (i2 != 4) {
            return i2 != 5 ? "" : stringArray[4];
        }
        return stringArray[3];
    }

    @ColorRes
    public static int a(int i2) {
        if (i2 == 1) {
            return R$color.statusColorYellow;
        }
        if (i2 == 2) {
            return R$color.statusColorBlue;
        }
        if (i2 == 3) {
            return R$color.statusColorRed;
        }
        if (i2 == 4) {
            return R$color.statusColorGreen;
        }
        if (i2 != 5) {
            return R$color.statusColorGrey;
        }
        return R$color.statusColorGrey;
    }
}

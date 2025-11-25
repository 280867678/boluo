package com.slzhibo.library.ui.adapter;

import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3465a;

    public AwardsHistoryAdapter(boolean z, int i2) {
        super(i2);
        this.f3465a = true;
        this.f3465a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        baseViewHolder.setText(R$id.tv_nickname, this.f3465a ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName()).setText(R$id.tv_award, this.f3465a ? awardHistoryEntity.getPrizeName() : i.a(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setText(R$id.tv_status, b(awardHistoryEntity)).setText(R$id.tv_time, i.a(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setGone(R$id.tv_time, this.f3465a);
        baseViewHolder.setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, a(awardHistoryEntity)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String b(AwardHistoryEntity awardHistoryEntity) {
        char c2;
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_given_award_status);
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return stringArray[0];
        }
        if (c2 == 1) {
            return this.f3465a ? stringArray[1] : this.mContext.getString(R$string.fq_ly_to_be_delivered);
        }
        if (c2 != 2) {
            return c2 != 3 ? "" : stringArray[3];
        }
        return stringArray[2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    public final int a(AwardHistoryEntity awardHistoryEntity) {
        char c2;
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return R$color.statusColorRed;
        }
        if (c2 == 1) {
            return R$color.statusColorYellow;
        }
        if (c2 == 2) {
            return R$color.statusColorGreen;
        }
        if (c2 != 3) {
            return R$color.fq_text_black;
        }
        return R$color.statusColorGrey;
    }
}

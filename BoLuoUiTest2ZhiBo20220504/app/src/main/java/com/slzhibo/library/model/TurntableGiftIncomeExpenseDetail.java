package com.slzhibo.library.model;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;

import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.NumberUtils;

import p067e.blankj.utilcode.util.TimeUtils;

/* loaded from: classes2.dex */
public class TurntableGiftIncomeExpenseDetail extends GiftIncomeExpenseDetail {
    private String formatPrice(String str) {
        return String.valueOf(NumberUtils.string2int(this.giftNum) * NumberUtils.string2int(str));
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String formatRecordTime(Context context, boolean z) {
        return z ? TimeUtils.m10214c(Long.parseLong(this.createTime) * 1000) : context.getString(R$string.fq_turntable_gift_income_tips_date, formatNickName(this.userName), TimeUtils.m10214c(Long.parseLong(this.createTime) * 1000));
    }

    @Override // com.slzhibo.library.model.GiftIncomeExpenseDetail, com.slzhibo.library.model.IncomeEntity
    public String getCount(boolean z) {
        return z ? formatPrice(this.price) : this.anchorIncomePrice;
    }

    @Override // com.slzhibo.library.model.GiftIncomeExpenseDetail, com.slzhibo.library.model.IncomeEntity
    public Spanned getFirstLine(Context context, boolean z) {
        return z ? getHtmlSpanned(context, R$string.fq_turntable_gift_expend_tips, formatNickName(this.anchorName), this.giftNum, this.giftName) : Html.fromHtml(this.giftName + "x" + this.giftNum);
    }
}

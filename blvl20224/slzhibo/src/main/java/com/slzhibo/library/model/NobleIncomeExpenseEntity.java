package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

/* loaded from: classes2.dex */
public class NobleIncomeExpenseEntity extends IncomeEntity {
    public static final String TYPE_OPEN = "1";
    public static final String TYPE_RENEW = "2";
    public String userName;
    public String openType = "";
    public String nobilityName = "";
    public String nobilityType = "";
    public String anchorName = "";
    public String createTime = "";

    private String formatNobleOpenType(Context context, String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 50 && str.equals("2")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("1")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return context.getString(R$string.fq_text_open);
        }
        if (c2 != 1) {
            return context.getString(R$string.fq_text_open);
        }
        return context.getString(R$string.fq_text_renew);
    }

    public String getAnchorIncomePrice() {
        return this.anchorIncomePrice;
    }

    public String getAnchorName() {
        return this.anchorName;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getCount(boolean z) {
        return z ? this.price : this.anchorIncomePrice;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public Spanned getFirstLine(Context context, boolean z) {
        return z ? getHtmlSpanned(context, R$string.fq_text_noble_expense, formatNobleOpenType(context, this.openType), this.nobilityName) : getHtmlSpanned(context, R$string.fq_text_noble_income, formatNickName(this.userName), formatNobleOpenType(context, this.openType), this.nobilityName);
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public int getIconImg() {
        return AppUtils.getNobilityBadgeDrawableRes(NumberUtils.string2int(this.nobilityType));
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getImgUrl() {
        return null;
    }

    public String getNobilityName() {
        return this.nobilityName;
    }

    public String getNobilityType() {
        return this.nobilityType;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getNobleExtraText(Context context, boolean z) {
        int i2 = R$string.fq_text_beneficiary;
        Object[] objArr = new Object[1];
        objArr[0] = z ? this.anchorName : this.userName;
        return context.getString(i2, objArr);
    }

    public String getOpenType() {
        return this.openType;
    }

    public String getPrice() {
        return this.price;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getRecordTime() {
        return this.createTime;
    }

    public String getUserName() {
        return this.userName;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public boolean hasNobleExtraText(boolean z) {
        return z && TextUtils.equals(this.openType, "1") && !TextUtils.isEmpty(this.anchorName);
    }

    public void setAnchorName(String str) {
        this.anchorName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setNobilityName(String str) {
        this.nobilityName = str;
    }

    public void setNobilityType(String str) {
        this.nobilityType = str;
    }

    public void setOpenType(String str) {
        this.openType = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }
}

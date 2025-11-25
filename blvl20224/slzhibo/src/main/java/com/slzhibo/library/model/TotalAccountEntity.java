package com.slzhibo.library.model;

/* loaded from: classes2.dex */
public class TotalAccountEntity {
    public int imgRes;
    public boolean isShowTotal;
    public int titleRes;
    public String totalAccount;
    public int type;

    public TotalAccountEntity(int i2, int i3, int i4, String str) {
        this.isShowTotal = true;
        this.type = i2;
        this.imgRes = i3;
        this.titleRes = i4;
        this.totalAccount = str;
    }

    public int getImgRes() {
        return this.imgRes;
    }

    public int getTitleRes() {
        return this.titleRes;
    }

    public String getTotalAccount() {
        return this.totalAccount;
    }

    public int getType() {
        return this.type;
    }

    public boolean isShowTotal() {
        return this.isShowTotal;
    }

    public void setShowTotal(boolean z) {
        this.isShowTotal = z;
    }

    public TotalAccountEntity(int i2, int i3, int i4, String str, boolean z) {
        this.isShowTotal = true;
        this.type = i2;
        this.imgRes = i3;
        this.titleRes = i4;
        this.totalAccount = str;
        this.isShowTotal = z;
    }
}

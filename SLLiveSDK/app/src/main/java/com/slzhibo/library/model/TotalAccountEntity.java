package com.slzhibo.library.model;

public class TotalAccountEntity {
    private final int imgRes;
    private boolean isShowTotal = true;
    private final int titleRes;
    private final String totalAccount;
    private final int type;

    public TotalAccountEntity(int i, int i2, int i3, String str) {
        this.type = i;
        this.imgRes = i2;
        this.titleRes = i3;
        this.totalAccount = str;
    }

    public TotalAccountEntity(int i, int i2, int i3, String str, boolean z) {
        this.type = i;
        this.imgRes = i2;
        this.titleRes = i3;
        this.totalAccount = str;
        this.isShowTotal = z;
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
}

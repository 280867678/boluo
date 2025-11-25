package com.blmvl.blvl.event;

import com.blmvl.blvl.bean.WithdrawAccountBean;

/* loaded from: classes.dex */
public class DelWithdrawAccountEvent {
    public WithdrawAccountBean mBean;

    public DelWithdrawAccountEvent(WithdrawAccountBean withdrawAccountBean) {
        this.mBean = withdrawAccountBean;
    }

    public WithdrawAccountBean getBean() {
        return this.mBean;
    }

    public void setBean(WithdrawAccountBean withdrawAccountBean) {
        this.mBean = withdrawAccountBean;
    }
}

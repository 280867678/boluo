package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import java.util.List;

/* loaded from: classes13.dex */
public class LiveDepositConfigResponse {
    private List<AmountListBean> amountList;
    private String cellphone;
    private String currencyName;
    private String customerServiceLink;
    private String defaultDepositWay;
    private int depositBalance;

    public String getCellphone() {
        return this.cellphone;
    }

    public void setCellphone(String str) {
        this.cellphone = str;
    }

    public String getCurrencyName() {
        return this.currencyName;
    }

    public void setCurrencyName(String str) {
        this.currencyName = str;
    }

    public String getCustomerServiceLink() {
        return this.customerServiceLink;
    }

    public void setCustomerServiceLink(String str) {
        this.customerServiceLink = str;
    }

    public String getDefaultDepositWay() {
        return this.defaultDepositWay;
    }

    public void setDefaultDepositWay(String str) {
        this.defaultDepositWay = str;
    }

    public int getDepositBalance() {
        return this.depositBalance;
    }

    public void setDepositBalance(int i) {
        this.depositBalance = i;
    }

    public List<AmountListBean> getAmountList() {
        return this.amountList;
    }

    public void setAmountList(List<AmountListBean> list) {
        this.amountList = list;
    }

    /* loaded from: classes13.dex */
    public static class AmountListBean {
        private int amount;
        private int coin;

        /* renamed from: id */
        private int f2364id;

        public int getAmount() {
            return this.amount;
        }

        public void setAmount(int i) {
            this.amount = i;
        }

        public int getCoin() {
            return this.coin;
        }

        public void setCoin(int i) {
            this.coin = i;
        }

        public int getId() {
            return this.f2364id;
        }

        public void setId(int i) {
            this.f2364id = i;
        }
    }
}


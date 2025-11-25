package com.slzhibo.library.model;

import com.slzhibo.library.http.bean.HttpResultPageModel;

public class ReceiveGiftRecordPageEntity {
    public HttpResultPageModel<ReceiveGiftRecordEntity> page;
    public GiftStatisticsEntity statis;

    public static class GiftStatisticsEntity {
        public long payMemberCount;
        public String totalPracticalPrice;
    }
}

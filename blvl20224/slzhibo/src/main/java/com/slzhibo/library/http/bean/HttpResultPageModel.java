package com.slzhibo.library.http.bean;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HttpResultPageModel<T> {
    public int adapterSpanPosition;
    public int pageNumber = 1;
    public int pageSize = 0;
    public int totalRowsCount = 0;
    public int totalPageCount = 1;
    public String totalPrice = "0";
    public String totalGold = "0";
    public List<T> dataList = new ArrayList();
    public boolean isHasBanner = false;

    public boolean isMorePage() {
        int i2;
        int i3 = this.totalPageCount;
        return i3 == 0 || (i2 = this.pageNumber) == 0 || i2 >= i3;
    }

    public boolean isNoEmptyData() {
        return this.totalRowsCount > 0;
    }

    public String toString() {
        return "HttpResultPageModel{dataList=" + this.dataList + '}';
    }
}

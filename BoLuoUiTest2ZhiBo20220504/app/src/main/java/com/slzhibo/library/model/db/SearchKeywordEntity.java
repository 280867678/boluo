package com.slzhibo.library.model.db;

/* renamed from: com.slzhibo.library.model.db.SearchKeywordEntity */
/* loaded from: classes2.dex */
public class SearchKeywordEntity extends BaseDBEntity {
    public String dataId;
    public long insertTime;
    public String keyword;

    public SearchKeywordEntity() {
    }

    public String getDataId() {
        return this.dataId;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setDataId(String str) {
        this.dataId = str;
    }

    public void setInsertTime(long j) {
        this.insertTime = j;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public SearchKeywordEntity(long j, String str) {
        this.insertTime = j;
        this.keyword = str;
    }
}

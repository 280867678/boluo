package com.slzhibo.library.model;

import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.r;

/* loaded from: classes2.dex */
public class RelationLastLiveEntity {
    public String createTime;
    public String relationStartLiveId;
    public String relationStartLiveTag;
    public String relationStartLiveTopic;

    public String getCreateTime() {
        return r.a(NumberUtils.string2long(this.createTime) * 1000, "yyyy-MM-dd HH:mm");
    }
}

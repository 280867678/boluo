package com.slzhibo.library.model.db;

import com.slzhibo.library.utils.DBUtils;

/* renamed from: com.slzhibo.library.model.db.MsgListEntity */
/* loaded from: classes2.dex */
public class MsgListEntity extends BaseDBEntity {
    public String appId;
    public String targetId;
    public String time;
    public String userId;

    public MsgDetailListEntity getLastMsgDetailListEntity() {
        return (MsgDetailListEntity) DBUtils.m1547b(MsgDetailListEntity.class, "time desc", "userId = ? and targetId = ?", this.userId, this.targetId);
    }
}

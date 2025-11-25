package com.iboluo.boluovl.db;


import androidx.core.app.NotificationCompat;
import androidx.transition.Transition;

import com.iboluo.boluovl.Property;
//import com.luck.picture.lib.model.LocalMediaLoader;
//import p522h.p523a.p528b.Property;

/* renamed from: com.iboluo.boluovl.db.UploadVideoTaskBeanDao$Properties */
/* loaded from: classes.dex */
public class UploadVideoTaskBeanDao$Properties {

    /* renamed from: Id */
    public static final Property f3957Id = new Property(0, Long.class, "id", true, "_id");
    public static final Property UserId = new Property(1, String.class, "userId", false, "USER_ID");
    public static final Property TaskId = new Property(2, Long.TYPE, "taskId", false, "TASK_ID");
    public static final Property Title = new Property(3, String.class, "title", false, "TITLE");
    public static final Property Tags = new Property(4, String.class, "tags", false, "TAGS");
    public static final Property LocalCoverUrl = new Property(5, String.class, "localCoverUrl", false, "LOCAL_COVER_URL");
    public static final Property CoverUrl = new Property(6, String.class, "CoverUrl", false, "COVER_URL");
    public static final Property LocalVideoUrl = new Property(7, String.class, "localVideoUrl", false, "LOCAL_VIDEO_URL");
    public static final Property VideoUrl = new Property(8, String.class, "videoUrl", false, "VIDEO_URL");
    public static final Property VideoPrice = new Property(9, Integer.TYPE, "videoPrice", false, "VIDEO_PRICE");
    public static final Property CoverHeight = new Property(10, Integer.TYPE, "coverHeight", false, "COVER_HEIGHT");
    public static final Property CoverWidth = new Property(11, Integer.TYPE, "coverWidth", false, "COVER_WIDTH");
    public static final Property Progress = new Property(12, Integer.TYPE, NotificationCompat.CATEGORY_PROGRESS, false, "PROGRESS");
    public static final Property AddTime = new Property(13, Long.TYPE, "addTime", false, "ADD_TIME");
    public static final Property Duration = new Property(14, Long.TYPE, "duration", false, "DURATION");
}

package com.blmvl.blvl.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.support.transition.Transition;
import android.support.v4.app.NotificationCompat;
import com.blmvl.blvl.bean.UploadVideoTaskBean;
import com.luck.picture.lib.model.LocalMediaLoader;
import e.c.a.d.b;
import h.a.b.a;
import h.a.b.f;
import h.a.b.h.c;

/* loaded from: classes.dex */
public class UploadVideoTaskBeanDao extends a<UploadVideoTaskBean, Long> {
    public static final String TABLENAME = "UPLOAD_VIDEO_TASK_BEAN";

    /* loaded from: classes.dex */
    public static class Properties {
        public static final f Id = new f(0, Long.class, Transition.MATCH_ID_STR, true, "_id");
        public static final f UserId = new f(1, String.class, "userId", false, "USER_ID");
        public static final f TaskId = new f(2, Long.TYPE, "taskId", false, "TASK_ID");
        public static final f Title = new f(3, String.class, "title", false, "TITLE");
        public static final f Tags = new f(4, String.class, "tags", false, "TAGS");
        public static final f LocalCoverUrl = new f(5, String.class, "localCoverUrl", false, "LOCAL_COVER_URL");
        public static final f CoverUrl = new f(6, String.class, "CoverUrl", false, "COVER_URL");
        public static final f LocalVideoUrl = new f(7, String.class, "localVideoUrl", false, "LOCAL_VIDEO_URL");
        public static final f VideoUrl = new f(8, String.class, "videoUrl", false, "VIDEO_URL");
        public static final f VideoPrice = new f(9, Integer.TYPE, "videoPrice", false, "VIDEO_PRICE");
        public static final f CoverHeight = new f(10, Integer.TYPE, "coverHeight", false, "COVER_HEIGHT");
        public static final f CoverWidth = new f(11, Integer.TYPE, "coverWidth", false, "COVER_WIDTH");
        public static final f Progress = new f(12, Integer.TYPE, NotificationCompat.CATEGORY_PROGRESS, false, "PROGRESS");
        public static final f AddTime = new f(13, Long.TYPE, "addTime", false, "ADD_TIME");
        public static final f Duration = new f(14, Long.TYPE, LocalMediaLoader.DURATION, false, "DURATION");
    }

    public UploadVideoTaskBeanDao(h.a.b.j.a aVar, b bVar) {
        super(aVar, bVar);
    }

    public static void b(h.a.b.h.a aVar, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"UPLOAD_VIDEO_TASK_BEAN\"");
        aVar.a(sb.toString());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // h.a.b.a
    public Long b(Cursor cursor, int i2) {
        int i3 = i2 + 0;
        if (cursor.isNull(i3)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i3));
    }

    public static void a(h.a.b.h.a aVar, boolean z) {
        String str = z ? "IF NOT EXISTS " : "";
        aVar.a("CREATE TABLE " + str + "\"UPLOAD_VIDEO_TASK_BEAN\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"USER_ID\" TEXT,\"TASK_ID\" INTEGER NOT NULL ,\"TITLE\" TEXT,\"TAGS\" TEXT,\"LOCAL_COVER_URL\" TEXT,\"COVER_URL\" TEXT,\"LOCAL_VIDEO_URL\" TEXT,\"VIDEO_URL\" TEXT,\"VIDEO_PRICE\" INTEGER NOT NULL ,\"COVER_HEIGHT\" INTEGER NOT NULL ,\"COVER_WIDTH\" INTEGER NOT NULL ,\"PROGRESS\" INTEGER NOT NULL ,\"ADD_TIME\" INTEGER NOT NULL ,\"DURATION\" INTEGER NOT NULL );");
        aVar.a("CREATE UNIQUE INDEX " + str + "IDX_UPLOAD_VIDEO_TASK_BEAN_TASK_ID ON \"UPLOAD_VIDEO_TASK_BEAN\" (\"TASK_ID\" ASC);");
    }

    /* renamed from: b */
    public boolean f(UploadVideoTaskBean uploadVideoTaskBean) {
        return uploadVideoTaskBean.getId() != null;
    }

    public final void a(c cVar, UploadVideoTaskBean uploadVideoTaskBean) {
        cVar.a();
        Long id = uploadVideoTaskBean.getId();
        if (id != null) {
            cVar.a(1, id.longValue());
        }
        String userId = uploadVideoTaskBean.getUserId();
        if (userId != null) {
            cVar.a(2, userId);
        }
        cVar.a(3, uploadVideoTaskBean.getTaskId());
        String title = uploadVideoTaskBean.getTitle();
        if (title != null) {
            cVar.a(4, title);
        }
        String tags = uploadVideoTaskBean.getTags();
        if (tags != null) {
            cVar.a(5, tags);
        }
        String localCoverUrl = uploadVideoTaskBean.getLocalCoverUrl();
        if (localCoverUrl != null) {
            cVar.a(6, localCoverUrl);
        }
        String coverUrl = uploadVideoTaskBean.getCoverUrl();
        if (coverUrl != null) {
            cVar.a(7, coverUrl);
        }
        String localVideoUrl = uploadVideoTaskBean.getLocalVideoUrl();
        if (localVideoUrl != null) {
            cVar.a(8, localVideoUrl);
        }
        String videoUrl = uploadVideoTaskBean.getVideoUrl();
        if (videoUrl != null) {
            cVar.a(9, videoUrl);
        }
        cVar.a(10, uploadVideoTaskBean.getVideoPrice());
        cVar.a(11, uploadVideoTaskBean.getCoverHeight());
        cVar.a(12, uploadVideoTaskBean.getCoverWidth());
        cVar.a(13, uploadVideoTaskBean.getProgress());
        cVar.a(14, uploadVideoTaskBean.getAddTime());
        cVar.a(15, uploadVideoTaskBean.getDuration());
    }

    public final void a(SQLiteStatement sQLiteStatement, UploadVideoTaskBean uploadVideoTaskBean) {
        sQLiteStatement.clearBindings();
        Long id = uploadVideoTaskBean.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String userId = uploadVideoTaskBean.getUserId();
        if (userId != null) {
            sQLiteStatement.bindString(2, userId);
        }
        sQLiteStatement.bindLong(3, uploadVideoTaskBean.getTaskId());
        String title = uploadVideoTaskBean.getTitle();
        if (title != null) {
            sQLiteStatement.bindString(4, title);
        }
        String tags = uploadVideoTaskBean.getTags();
        if (tags != null) {
            sQLiteStatement.bindString(5, tags);
        }
        String localCoverUrl = uploadVideoTaskBean.getLocalCoverUrl();
        if (localCoverUrl != null) {
            sQLiteStatement.bindString(6, localCoverUrl);
        }
        String coverUrl = uploadVideoTaskBean.getCoverUrl();
        if (coverUrl != null) {
            sQLiteStatement.bindString(7, coverUrl);
        }
        String localVideoUrl = uploadVideoTaskBean.getLocalVideoUrl();
        if (localVideoUrl != null) {
            sQLiteStatement.bindString(8, localVideoUrl);
        }
        String videoUrl = uploadVideoTaskBean.getVideoUrl();
        if (videoUrl != null) {
            sQLiteStatement.bindString(9, videoUrl);
        }
        sQLiteStatement.bindLong(10, uploadVideoTaskBean.getVideoPrice());
        sQLiteStatement.bindLong(11, uploadVideoTaskBean.getCoverHeight());
        sQLiteStatement.bindLong(12, uploadVideoTaskBean.getCoverWidth());
        sQLiteStatement.bindLong(13, uploadVideoTaskBean.getProgress());
        sQLiteStatement.bindLong(14, uploadVideoTaskBean.getAddTime());
        sQLiteStatement.bindLong(15, uploadVideoTaskBean.getDuration());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // h.a.b.a
    public UploadVideoTaskBean a(Cursor cursor, int i2) {
        int i3 = i2 + 0;
        Long valueOf = cursor.isNull(i3) ? null : Long.valueOf(cursor.getLong(i3));
        int i4 = i2 + 1;
        String string = cursor.isNull(i4) ? null : cursor.getString(i4);
        long j = cursor.getLong(i2 + 2);
        int i5 = i2 + 3;
        String string2 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i2 + 4;
        String string3 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i2 + 5;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i2 + 6;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i2 + 7;
        String string6 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i2 + 8;
        return new UploadVideoTaskBean(valueOf, string, j, string2, string3, string4, string5, string6, cursor.isNull(i10) ? null : cursor.getString(i10), cursor.getInt(i2 + 9), cursor.getInt(i2 + 10), cursor.getInt(i2 + 11), cursor.getInt(i2 + 12), cursor.getLong(i2 + 13), cursor.getLong(i2 + 14));
    }

    public final Long a(UploadVideoTaskBean uploadVideoTaskBean, long j) {
        uploadVideoTaskBean.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* renamed from: a */
    public Long d(UploadVideoTaskBean uploadVideoTaskBean) {
        if (uploadVideoTaskBean != null) {
            return uploadVideoTaskBean.getId();
        }
        return null;
    }
}

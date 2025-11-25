package com.slzhibo.library.ui.view.widget.svga.utils.log;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogUtils.kt */
public final class LogUtils {
    public static final LogUtils INSTANCE = new LogUtils();

    private LogUtils() {
    }

    public final void info(String str, String str2) {
        ILogger sVGALogger;
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (SVGALogger.INSTANCE.isLogEnabled() && (sVGALogger = SVGALogger.INSTANCE.getSVGALogger()) != null) {
            sVGALogger.info(str, str2);
        }
    }

    public final void debug(String str, String str2) {
        ILogger sVGALogger;
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (SVGALogger.INSTANCE.isLogEnabled() && (sVGALogger = SVGALogger.INSTANCE.getSVGALogger()) != null) {
            sVGALogger.debug(str, str2);
        }
    }

    public final void warn(String str, String str2) {
        ILogger sVGALogger;
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (SVGALogger.INSTANCE.isLogEnabled() && (sVGALogger = SVGALogger.INSTANCE.getSVGALogger()) != null) {
            sVGALogger.warn(str, str2);
        }
    }

    public final void error(String str, String str2) {
        ILogger sVGALogger;
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (SVGALogger.INSTANCE.isLogEnabled() && (sVGALogger = SVGALogger.INSTANCE.getSVGALogger()) != null) {
            sVGALogger.error(str, str2);
        }
    }

    public final void error(String str, String str2, Throwable th) {
        ILogger sVGALogger;
        Intrinsics.checkParameterIsNotNull(str, "tag");
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "error");
        if (SVGALogger.INSTANCE.isLogEnabled() && (sVGALogger = SVGALogger.INSTANCE.getSVGALogger()) != null) {
            sVGALogger.error(str, str2, th);
        }
    }
}

package com.slzhibo.library.ui.view.widget.svga.utils.log;

/* compiled from: ILogger.kt */
/* loaded from: classes3.dex */
public interface ILogger {
    void debug(String str, String str2);

    void error(String str, String str2);

    void error(String str, String str2, Throwable th);

    void info(String str, String str2);

    void warn(String str, String str2);
}

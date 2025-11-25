package com.slzhibo.library.ui.view.widget.svga.utils.log;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultLogCat.kt */
/* loaded from: classes3.dex */
public final class DefaultLogCat implements ILogger {
    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void info(String tag, String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Log.i(tag, msg);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void debug(String tag, String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Log.d(tag, msg);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void warn(String tag, String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Log.w(tag, msg);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void error(String tag, String msg) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Log.e(tag, msg);
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.utils.log.ILogger
    public void error(String tag, String msg, Throwable error) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(error, "error");
        Log.e(tag, msg, error);
    }
}

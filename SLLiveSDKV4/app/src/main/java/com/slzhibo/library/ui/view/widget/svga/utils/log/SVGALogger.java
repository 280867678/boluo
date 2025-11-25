package com.slzhibo.library.ui.view.widget.svga.utils.log;

/* compiled from: SVGALogger.kt */
/* loaded from: classes3.dex */
public final class SVGALogger {
    private static boolean isLogEnabled;
    public static final SVGALogger INSTANCE = new SVGALogger();
    private static ILogger mLogger = new DefaultLogCat();

    private SVGALogger() {
    }

    public final ILogger getSVGALogger() {
        return mLogger;
    }

    public final boolean isLogEnabled() {
        return isLogEnabled;
    }
}

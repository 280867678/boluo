package com.slzhibo.library.ui.view.widget.svga.utils.log;

/* compiled from: SVGALogger.kt */
public final class SVGALogger {
    public static final SVGALogger INSTANCE = new SVGALogger();
    private static boolean isLogEnabled;
    private static final ILogger mLogger = new DefaultLogCat();

    private SVGALogger() {
    }

    public final ILogger getSVGALogger() {
        return mLogger;
    }

    public final boolean isLogEnabled() {
        return isLogEnabled;
    }
}

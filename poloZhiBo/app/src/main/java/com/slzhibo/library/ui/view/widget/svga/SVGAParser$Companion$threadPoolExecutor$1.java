package com.slzhibo.library.ui.view.widget.svga;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SVGAParser.kt */
/* loaded from: classes3.dex */
final class SVGAParser$Companion$threadPoolExecutor$1 implements ThreadFactory {
    public static final SVGAParser$Companion$threadPoolExecutor$1 INSTANCE = new SVGAParser$Companion$threadPoolExecutor$1();

    SVGAParser$Companion$threadPoolExecutor$1() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger;
        StringBuilder sb = new StringBuilder();
        sb.append("SVGAParser-Thread-");
        atomicInteger = SVGAParser.threadNum;
        sb.append(atomicInteger.getAndIncrement());
        return new Thread(runnable, sb.toString());
    }
}

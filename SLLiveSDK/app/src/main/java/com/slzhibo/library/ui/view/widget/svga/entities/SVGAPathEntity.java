package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Path;
import android.support.media.ExifInterface;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.StringTokenizer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SVGAPathEntity.kt */
public final class SVGAPathEntity {
    private Path cachedPath;
    private final String replacedValue;

    public SVGAPathEntity(String str) {
        Intrinsics.checkParameterIsNotNull(str, "originValue");
        this.replacedValue = StringsKt__StringsKt.contains$default(str, ",", false, 2, null) ? StringsKt__StringsJVMKt.replace$default(str, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, null) : str;
    }

    public final void buildPath(Path path) {
        Intrinsics.checkParameterIsNotNull(path, "toPath");
        Path path2 = this.cachedPath;
        if (path2 != null) {
            path.set(path2);
            return;
        }
        Path path3 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            Intrinsics.checkExpressionValueIsNotNull(nextToken, "segment");
            if (!(nextToken.length() == 0)) {
                if (SVGAPathEntityKt.access$getVALID_METHODS$p().contains(nextToken)) {
                    if (Intrinsics.areEqual(nextToken, "Z") || Intrinsics.areEqual(nextToken, "z")) {
                        operate(path3, nextToken, new StringTokenizer("", ""));
                    }
                    str = nextToken;
                } else {
                    operate(path3, str, new StringTokenizer(nextToken, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.cachedPath = path3;
        path.set(path3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x012c  */
    private final void operate(Path path, String str, StringTokenizer stringTokenizer) {
        SVGAPoint sVGAPoint;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String nextToken = stringTokenizer.nextToken();
                Intrinsics.checkExpressionValueIsNotNull(nextToken, "s");
                if (!(nextToken.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(nextToken);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(nextToken);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(nextToken);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(nextToken);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(nextToken);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(nextToken);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        SVGAPoint sVGAPoint2 = new SVGAPoint(0.0f, 0.0f, 0.0f);
        if (Intrinsics.areEqual(str, "M")) {
            path.moveTo(f, f2);
            sVGAPoint2 = new SVGAPoint(f, f2, 0.0f);
        } else if (Intrinsics.areEqual(str, "m")) {
            path.rMoveTo(f, f2);
            sVGAPoint = new SVGAPoint(sVGAPoint2.getX() + f, sVGAPoint2.getY() + f2, 0.0f);
            if (!Intrinsics.areEqual(str, "L")) {
                path.lineTo(f, f2);
            } else if (Intrinsics.areEqual(str, "l")) {
                path.rLineTo(f, f2);
            }
            if (!Intrinsics.areEqual(str, "C")) {
                path.cubicTo(f, f2, f3, f4, f5, f6);
            } else if (Intrinsics.areEqual(str, "c")) {
                path.rCubicTo(f, f2, f3, f4, f5, f6);
            }
            if (!Intrinsics.areEqual(str, "Q")) {
                path.quadTo(f, f2, f3, f4);
            } else if (Intrinsics.areEqual(str, "q")) {
                path.rQuadTo(f, f2, f3, f4);
            }
            if (!Intrinsics.areEqual(str, "H")) {
                path.lineTo(f, sVGAPoint.getY());
            } else if (Intrinsics.areEqual(str, "h")) {
                path.rLineTo(f, 0.0f);
            }
            if (!Intrinsics.areEqual(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
                path.lineTo(sVGAPoint.getX(), f);
            } else if (Intrinsics.areEqual(str, "v")) {
                path.rLineTo(0.0f, f);
            }
            if (!Intrinsics.areEqual(str, "Z")) {
                path.close();
                return;
            } else if (Intrinsics.areEqual(str, "z")) {
                path.close();
                return;
            } else {
                return;
            }
        }
        sVGAPoint = sVGAPoint2;
        if (!Intrinsics.areEqual(str, "L")) {
        }
        if (!Intrinsics.areEqual(str, "C")) {
        }
        if (!Intrinsics.areEqual(str, "Q")) {
        }
        if (!Intrinsics.areEqual(str, "H")) {
        }
        if (!Intrinsics.areEqual(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
        }
        if (!Intrinsics.areEqual(str, "Z")) {
        }
    }
}

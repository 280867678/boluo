package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Path;
import android.support.media.ExifInterface;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGAPoint;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Set;
import java.util.StringTokenizer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SVGAPathEntity.kt */
/* loaded from: classes3.dex */
public final class SVGAPathEntity {
    private Path cachedPath;
    private final String replacedValue;

    public SVGAPathEntity(String originValue) {
        boolean contains$default;
        Intrinsics.checkParameterIsNotNull(originValue, "originValue");
        contains$default = StringsKt__StringsKt.contains$default(originValue, ",", false, 2, null);
        this.replacedValue = contains$default ? StringsKt__StringsJVMKt.replace$default(originValue, ",", ConstantUtils.PLACEHOLDER_STR_ONE, false, 4, null) : originValue;
    }

    public final void buildPath(Path toPath) {
        Set set;
        Intrinsics.checkParameterIsNotNull(toPath, "toPath");
        Path path = this.cachedPath;
        if (path != null) {
            toPath.set(path);
            return;
        }
        Path path2 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String segment = stringTokenizer.nextToken();
            Intrinsics.checkExpressionValueIsNotNull(segment, "segment");
            if (!(segment.length() == 0)) {
                set = SVGAPathEntityKt.VALID_METHODS;
                if (set.contains(segment)) {
                    if (Intrinsics.areEqual(segment, "Z") || Intrinsics.areEqual(segment, "z")) {
                        operate(path2, segment, new StringTokenizer("", ""));
                    }
                    str = segment;
                } else {
                    operate(path2, str, new StringTokenizer(segment, ConstantUtils.PLACEHOLDER_STR_ONE));
                }
            }
        }
        this.cachedPath = path2;
        toPath.set(path2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void operate(Path path, String str, StringTokenizer stringTokenizer) {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String s = stringTokenizer.nextToken();
                Intrinsics.checkExpressionValueIsNotNull(s, "s");
                if (!(s.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(s);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(s);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(s);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(s);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(s);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(s);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        SVGAPoint sVGAPoint = new SVGAPoint(0.0f, 0.0f, 0.0f);
        if (Intrinsics.areEqual(str, "M")) {
            path.moveTo(f, f2);
            sVGAPoint = new SVGAPoint(f, f2, 0.0f);
        } else if (Intrinsics.areEqual(str, "m")) {
            path.rMoveTo(f, f2);
            sVGAPoint = new SVGAPoint(sVGAPoint.getX() + f, sVGAPoint.getY() + f2, 0.0f);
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

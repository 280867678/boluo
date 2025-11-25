package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview;

import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
class PathParser {
    private static final String TAG = "PathParser";

    PathParser() {
    }

    static float[] copyOfRange(@NonNull float[] fArr, int i, int i2) {
        int i3 = i2 - i;
        int min = Math.min(i3, fArr.length - i);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, i, fArr2, 0, min);
        return fArr2;
    }

    public static List<Path> transformScale(float f, float f2, List<Path> list, List<String> list2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f2);
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT > 16) {
            for (Path path : list) {
                Path path2 = new Path();
                path.transform(matrix, path2);
                arrayList.add(path2);
            }
        } else {
            for (String str : list2) {
                Path path3 = new Path();
                PathDataNode[] createNodesFromPathData = createNodesFromPathData(str);
                transformScaleNodes(f, f2, createNodesFromPathData);
                PathDataNode.nodesToPath(createNodesFromPathData, path3);
                arrayList.add(path3);
            }
        }
        return arrayList;
    }

    private static void transformScaleNodes(float f, float f2, PathDataNode[] pathDataNodeArr) {
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            transformScaleCommand(f, f2, pathDataNode.type, pathDataNode.params);
        }
    }

    private static void transformScaleCommand(float f, float f2, char c, float[] fArr) {
        int i = 2;
        switch (c) {
            case 'A':
            case 'a':
                i = 7;
                break;
            case 'C':
            case 'c':
                i = 6;
                break;
            case 'H':
            case 'V':
            case 'h':
            case 'v':
                i = 1;
                break;
            case 'Q':
            case 'S':
            case 'q':
            case 's':
                i = 4;
                break;
        }
        for (int i2 = 0; i2 < fArr.length; i2 += i) {
            if (c != 'A') {
                if (c != 'C') {
                    if (c != 'H') {
                        if (c != 'Q') {
                            if (c != 'V') {
                                if (c != 'a') {
                                    if (c != 'c') {
                                        if (c != 'h') {
                                            if (c != 'q') {
                                                if (c != 'v') {
                                                    if (!(c == 'L' || c == 'M')) {
                                                        if (c != 'S') {
                                                            if (!(c == 'T' || c == 'l' || c == 'm')) {
                                                                if (c != 's') {
                                                                    if (c != 't') {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    fArr[i2] = fArr[i2] * f;
                                                    int i3 = i2 + 1;
                                                    fArr[i3] = fArr[i3] * f2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            fArr[i2] = fArr[i2] * f2;
                        }
                        fArr[i2] = fArr[i2] * f;
                        int i4 = i2 + 1;
                        fArr[i4] = fArr[i4] * f2;
                        int i5 = i2 + 2;
                        fArr[i5] = fArr[i5] * f;
                        int i6 = i2 + 3;
                        fArr[i6] = fArr[i6] * f2;
                    }
                    fArr[i2] = fArr[i2] * f;
                }
                fArr[i2] = fArr[i2] * f;
                int i7 = i2 + 1;
                fArr[i7] = fArr[i7] * f2;
                int i8 = i2 + 2;
                fArr[i8] = fArr[i8] * f;
                int i9 = i2 + 3;
                fArr[i9] = fArr[i9] * f2;
                int i10 = i2 + 4;
                fArr[i10] = fArr[i10] * f;
                int i11 = i2 + 5;
                fArr[i11] = fArr[i11] * f2;
            }
            fArr[i2] = fArr[i2] * f;
            int i12 = i2 + 1;
            fArr[i12] = fArr[i12] * f2;
            int i13 = i2 + 5;
            fArr[i13] = fArr[i13] * f;
            int i14 = i2 + 6;
            fArr[i14] = fArr[i14] * f2;
        }
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        PathDataNode[] createNodesFromPathData = createNodesFromPathData(str);
        if (createNodesFromPathData == null) {
            return null;
        }
        try {
            PathDataNode.nodesToPath(createNodesFromPathData, path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing " + str, e);
        }
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int nextStart = nextStart(str, i);
            String trim = str.substring(i2, nextStart).trim();
            if (trim.length() > 0) {
                addNode(arrayList, trim.charAt(0), getFloats(trim));
            }
            i = nextStart + 1;
            i2 = nextStart;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            addNode(arrayList, str.charAt(i2), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    private static int nextStart(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i;
            }
            i++;
        }
        return i;
    }

    private static void addNode(List<PathDataNode> list, char c, float[] fArr) {
        list.add(new PathDataNode(c, fArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes11.dex */
    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        private ExtractFloatResult() {
        }
    }

    private static float[] getFloats(String str) {
        int i = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i2 = 0;
            while (i < length) {
                extract(str, i, extractFloatResult);
                int i3 = extractFloatResult.mEndPosition;
                if (i < i3) {
                    i2++;
                    fArr[i2] = Float.parseFloat(str.substring(i, i3));
                }
                i = extractFloatResult.mEndWithNegOrDot ? i3 : i3 + 1;
            }
            return copyOfRange(fArr, 0, i2);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[LOOP:0: B:3:0x0007->B:22:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void extract(String r8, int r9, ExtractFloatResult r10) {
        /*
            r0 = 0
            r10.mEndWithNegOrDot = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0007:
            int r5 = r8.length()
            if (r1 >= r5) goto L_0x003d
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L_0x0035
            r6 = 69
            if (r5 == r6) goto L_0x0033
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L_0x0033
            switch(r5) {
                case 44: goto L_0x0035;
                case 45: goto L_0x002a;
                case 46: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0031
        L_0x0022:
            if (r3 != 0) goto L_0x0027
            r2 = 0
            r3 = 1
            goto L_0x0037
        L_0x0027:
            r10.mEndWithNegOrDot = r7
            goto L_0x0035
        L_0x002a:
            if (r1 == r9) goto L_0x0031
            if (r2 != 0) goto L_0x0031
            r10.mEndWithNegOrDot = r7
            goto L_0x0035
        L_0x0031:
            r2 = 0
            goto L_0x0037
        L_0x0033:
            r2 = 1
            goto L_0x0037
        L_0x0035:
            r2 = 0
            r4 = 1
        L_0x0037:
            if (r4 == 0) goto L_0x003a
            goto L_0x003d
        L_0x003a:
            int r1 = r1 + 1
            goto L_0x0007
        L_0x003d:
            r10.mEndPosition = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathParser.extract(java.lang.String, int, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathParser$ExtractFloatResult):void");
    }

    /* loaded from: classes11.dex */
    public static class PathDataNode {
        float[] params;
        char type;

        PathDataNode(char c, float[] fArr) {
            this.type = c;
            this.params = fArr;
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c = 'm';
            for (PathDataNode pathDataNode : pathDataNodeArr) {
                addCommand(path, fArr, c, pathDataNode.type, pathDataNode.params);
                c = pathDataNode.type;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void addCommand(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            char c3 = c2;
            float f7 = fArr[0];
            float f8 = fArr[1];
            float f9 = fArr[2];
            float f10 = fArr[3];
            float f11 = fArr[4];
            float f12 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f11, f12);
                    f7 = f11;
                    f9 = f7;
                    f8 = f12;
                    f10 = f8;
                    i = 2;
                    break;
            }
            float f13 = f11;
            float f14 = f12;
            int i3 = 0;
            char c4 = c;
            while (i3 < fArr2.length) {
                if (c3 != 'A') {
                    if (c3 == 'C') {
                        i2 = i3;
                        int i4 = i2 + 2;
                        int i5 = i2 + 3;
                        int i6 = i2 + 4;
                        int i7 = i2 + 5;
                        path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i4], fArr2[i5], fArr2[i6], fArr2[i7]);
                        f7 = fArr2[i6];
                        float f15 = fArr2[i7];
                        float f16 = fArr2[i4];
                        float f17 = fArr2[i5];
                        f8 = f15;
                        f10 = f17;
                        f9 = f16;
                    } else if (c3 == 'H') {
                        i2 = i3;
                        int i8 = i2 + 0;
                        path.lineTo(fArr2[i8], f8);
                        f7 = fArr2[i8];
                    } else if (c3 == 'Q') {
                        i2 = i3;
                        int i9 = i2 + 0;
                        int i10 = i2 + 1;
                        int i11 = i2 + 2;
                        int i12 = i2 + 3;
                        path.quadTo(fArr2[i9], fArr2[i10], fArr2[i11], fArr2[i12]);
                        float f18 = fArr2[i9];
                        float f19 = fArr2[i10];
                        f7 = fArr2[i11];
                        f8 = fArr2[i12];
                        f9 = f18;
                        f10 = f19;
                    } else if (c3 == 'V') {
                        i2 = i3;
                        int i13 = i2 + 0;
                        path.lineTo(f7, fArr2[i13]);
                        f8 = fArr2[i13];
                    } else if (c3 != 'a') {
                        if (c3 != 'c') {
                            if (c3 == 'h') {
                                int i14 = i3 + 0;
                                path.rLineTo(fArr2[i14], 0.0f);
                                f7 += fArr2[i14];
                            } else if (c3 != 'q') {
                                if (c3 == 'v') {
                                    int i15 = i3 + 0;
                                    path.rLineTo(0.0f, fArr2[i15]);
                                    f2 = fArr2[i15];
                                } else if (c3 == 'L') {
                                    int i16 = i3 + 0;
                                    int i17 = i3 + 1;
                                    path.lineTo(fArr2[i16], fArr2[i17]);
                                    f7 = fArr2[i16];
                                    f8 = fArr2[i17];
                                } else if (c3 == 'M') {
                                    int i18 = i3 + 0;
                                    f7 = fArr2[i18];
                                    int i19 = i3 + 1;
                                    f8 = fArr2[i19];
                                    if (i3 > 0) {
                                        path.lineTo(fArr2[i18], fArr2[i19]);
                                    } else {
                                        path.moveTo(fArr2[i18], fArr2[i19]);
                                        f14 = f8;
                                        f13 = f7;
                                    }
                                } else if (c3 == 'S') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f7 = (f7 * 2.0f) - f9;
                                        f8 = (f8 * 2.0f) - f10;
                                    }
                                    int i20 = i3 + 0;
                                    int i21 = i3 + 1;
                                    int i22 = i3 + 2;
                                    int i23 = i3 + 3;
                                    path.cubicTo(f7, f8, fArr2[i20], fArr2[i21], fArr2[i22], fArr2[i23]);
                                    f9 = fArr2[i20];
                                    f10 = fArr2[i21];
                                    f7 = fArr2[i22];
                                    f8 = fArr2[i23];
                                } else if (c3 == 'T') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f7 = (f7 * 2.0f) - f9;
                                        f8 = (f8 * 2.0f) - f10;
                                    }
                                    int i24 = i3 + 0;
                                    int i25 = i3 + 1;
                                    path.quadTo(f7, f8, fArr2[i24], fArr2[i25]);
                                    float f20 = fArr2[i24];
                                    float f21 = fArr2[i25];
                                    f10 = f8;
                                    f9 = f7;
                                    i2 = i3;
                                    f7 = f20;
                                    f8 = f21;
                                } else if (c3 == 'l') {
                                    int i26 = i3 + 0;
                                    int i27 = i3 + 1;
                                    path.rLineTo(fArr2[i26], fArr2[i27]);
                                    f7 += fArr2[i26];
                                    f2 = fArr2[i27];
                                } else if (c3 == 'm') {
                                    int i28 = i3 + 0;
                                    f7 += fArr2[i28];
                                    int i29 = i3 + 1;
                                    f8 += fArr2[i29];
                                    if (i3 > 0) {
                                        path.rLineTo(fArr2[i28], fArr2[i29]);
                                    } else {
                                        path.rMoveTo(fArr2[i28], fArr2[i29]);
                                        f14 = f8;
                                        f13 = f7;
                                    }
                                } else if (c3 == 's') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f4 = f7 - f9;
                                        f3 = f8 - f10;
                                    } else {
                                        f4 = 0.0f;
                                        f3 = 0.0f;
                                    }
                                    int i30 = i3 + 0;
                                    int i31 = i3 + 1;
                                    int i32 = i3 + 2;
                                    int i33 = i3 + 3;
                                    path.rCubicTo(f4, f3, fArr2[i30], fArr2[i31], fArr2[i32], fArr2[i33]);
                                    f9 = fArr2[i30] + f7;
                                    f10 = fArr2[i31] + f8;
                                    f7 += fArr2[i32];
                                    f = fArr2[i33];
                                } else if (c3 == 't') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f5 = f7 - f9;
                                        f6 = f8 - f10;
                                    } else {
                                        f6 = 0.0f;
                                        f5 = 0.0f;
                                    }
                                    int i34 = i3 + 0;
                                    int i35 = i3 + 1;
                                    path.rQuadTo(f5, f6, fArr2[i34], fArr2[i35]);
                                    f9 = f5 + f7;
                                    f10 = f6 + f8;
                                    f7 += fArr2[i34];
                                    f8 += fArr2[i35];
                                }
                                f8 += f2;
                            } else {
                                int i36 = i3 + 0;
                                int i37 = i3 + 1;
                                int i38 = i3 + 2;
                                int i39 = i3 + 3;
                                path.rQuadTo(fArr2[i36], fArr2[i37], fArr2[i38], fArr2[i39]);
                                f9 = fArr2[i36] + f7;
                                f10 = fArr2[i37] + f8;
                                f7 += fArr2[i38];
                                f = fArr2[i39];
                            }
                            i2 = i3;
                        } else {
                            int i40 = i3 + 2;
                            int i41 = i3 + 3;
                            int i42 = i3 + 4;
                            int i43 = i3 + 5;
                            path.rCubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i40], fArr2[i41], fArr2[i42], fArr2[i43]);
                            f9 = fArr2[i40] + f7;
                            f10 = fArr2[i41] + f8;
                            f7 += fArr2[i42];
                            f = fArr2[i43];
                        }
                        f8 += f;
                        i2 = i3;
                    } else {
                        int i44 = i3 + 5;
                        int i45 = i3 + 6;
                        i2 = i3;
                        drawArc(path, f7, f8, fArr2[i44] + f7, fArr2[i45] + f8, fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                        f7 += fArr2[i44];
                        f8 += fArr2[i45];
                    }
                    i3 = i2 + i;
                    c4 = c2;
                    c3 = c4;
                } else {
                    i2 = i3;
                    int i46 = i2 + 5;
                    int i47 = i2 + 6;
                    drawArc(path, f7, f8, fArr2[i46], fArr2[i47], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f7 = fArr2[i46];
                    f8 = fArr2[i47];
                }
                f10 = f8;
                f9 = f7;
                i3 = i2 + i;
                c4 = c2;
                c3 = c4;
            }
            fArr[0] = f7;
            fArr[1] = f8;
            fArr[2] = f9;
            fArr[3] = f10;
            fArr[4] = f13;
            fArr[5] = f14;
        }

        private static void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d3 = f;
            Double.isNaN(d3);
            double d4 = d3 * cos;
            double d5 = f2;
            Double.isNaN(d5);
            double d6 = f5;
            Double.isNaN(d6);
            double d7 = (d4 + (d5 * sin)) / d6;
            double d8 = -f;
            Double.isNaN(d8);
            Double.isNaN(d5);
            double d9 = f6;
            Double.isNaN(d9);
            double d10 = ((d8 * sin) + (d5 * cos)) / d9;
            double d11 = f3;
            Double.isNaN(d11);
            double d12 = f4;
            Double.isNaN(d12);
            Double.isNaN(d6);
            double d13 = ((d11 * cos) + (d12 * sin)) / d6;
            double d14 = -f3;
            Double.isNaN(d14);
            Double.isNaN(d12);
            Double.isNaN(d9);
            double d15 = ((d14 * sin) + (d12 * cos)) / d9;
            double d16 = d7 - d13;
            double d17 = d10 - d15;
            double d18 = (d7 + d13) / 2.0d;
            double d19 = (d10 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 != 0.0d) {
                double d21 = (1.0d / d20) - 0.25d;
                if (d21 < 0.0d) {
                    float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                    drawArc(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
                    return;
                }
                double sqrt2 = Math.sqrt(d21);
                double d22 = d16 * sqrt2;
                double d23 = sqrt2 * d17;
                if (z == z2) {
                    d2 = d18 - d23;
                    d = d19 + d22;
                } else {
                    d2 = d18 + d23;
                    d = d19 - d22;
                }
                double atan2 = Math.atan2(d10 - d, d7 - d2);
                double atan22 = Math.atan2(d15 - d, d13 - d2) - atan2;
                if (z2 != (atan22 >= 0.0d)) {
                    atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
                }
                Double.isNaN(d6);
                double d24 = d2 * d6;
                Double.isNaN(d9);
                double d25 = d * d9;
                arcToBezier(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d6, d9, d3, d5, radians, atan2, atan22);
            }
        }

        private static void arcToBezier(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int ceil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d7);
            double sin = Math.sin(d7);
            double cos2 = Math.cos(d8);
            double sin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * cos;
            double d13 = d4 * sin;
            double d14 = (d12 * sin2) - (d13 * cos2);
            double d15 = d11 * sin;
            double d16 = d4 * cos;
            double d17 = (sin2 * d15) + (cos2 * d16);
            double d18 = ceil;
            Double.isNaN(d18);
            double d19 = d9 / d18;
            double d20 = d5;
            double d21 = d6;
            int i = 0;
            double d22 = d8;
            while (i < ceil) {
                double d23 = d22 + d19;
                double sin3 = Math.sin(d23);
                double cos3 = Math.cos(d23);
                double d24 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                double d25 = d2 + (d10 * sin * cos3) + (d16 * sin3);
                double d26 = (d12 * sin3) - (d13 * cos3);
                double d27 = (sin3 * d15) + (cos3 * d16);
                double d28 = d23 - d22;
                double tan = Math.tan(d28 / 2.0d);
                double sin4 = (Math.sin(d28) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d20 + (d14 * sin4)), (float) (d21 + (d17 * sin4)), (float) (d24 - (sin4 * d26)), (float) (d25 - (sin4 * d27)), (float) d24, (float) d25);
                i++;
                d19 = d19;
                ceil = ceil;
                sin = sin;
                d21 = d25;
                d15 = d15;
                d22 = d23;
                d17 = d27;
                d14 = d26;
                cos = cos;
                d10 = d3;
                d20 = d24;
            }
        }
    }
}

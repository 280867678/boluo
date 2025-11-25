package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview;

import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Build;
import android.support.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PathParser {
    public static final String TAG = "PathParser";

    /* loaded from: classes2.dex */
    public static class ExtractFloatResult {
        public int mEndPosition;
        public boolean mEndWithNegOrDot;

        public ExtractFloatResult() {
        }
    }

    /* loaded from: classes2.dex */
    public static class PathDataNode {
        public float[] params;
        public char type;

        public PathDataNode(char c2, float[] fArr) {
            this.type = c2;
            this.params = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void addCommand(Path path, float[] fArr, char c2, char c3, float[] fArr2) {
            int i2;
            int i3;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            char c4 = c3;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[2];
            float f11 = fArr[3];
            float f12 = fArr[4];
            float f13 = fArr[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i2 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i2 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f12, f13);
                    f8 = f12;
                    f10 = f8;
                    f9 = f13;
                    f11 = f9;
                    i2 = 2;
                    break;
            }
            float f14 = f12;
            float f15 = f13;
            int i4 = 0;
            char c5 = c2;
            while (i4 < fArr2.length) {
                if (c4 != 'A') {
                    if (c4 == 'C') {
                        i3 = i4;
                        int i5 = i3 + 2;
                        int i6 = i3 + 3;
                        int i7 = i3 + 4;
                        int i8 = i3 + 5;
                        path.cubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i5], fArr2[i6], fArr2[i7], fArr2[i8]);
                        f8 = fArr2[i7];
                        float f16 = fArr2[i8];
                        float f17 = fArr2[i5];
                        float f18 = fArr2[i6];
                        f9 = f16;
                        f11 = f18;
                        f10 = f17;
                    } else if (c4 == 'H') {
                        i3 = i4;
                        int i9 = i3 + 0;
                        path.lineTo(fArr2[i9], f9);
                        f8 = fArr2[i9];
                    } else if (c4 == 'Q') {
                        i3 = i4;
                        int i10 = i3 + 0;
                        int i11 = i3 + 1;
                        int i12 = i3 + 2;
                        int i13 = i3 + 3;
                        path.quadTo(fArr2[i10], fArr2[i11], fArr2[i12], fArr2[i13]);
                        float f19 = fArr2[i10];
                        float f20 = fArr2[i11];
                        f8 = fArr2[i12];
                        f9 = fArr2[i13];
                        f10 = f19;
                        f11 = f20;
                    } else if (c4 == 'V') {
                        i3 = i4;
                        int i14 = i3 + 0;
                        path.lineTo(f8, fArr2[i14]);
                        f9 = fArr2[i14];
                    } else if (c4 != 'a') {
                        if (c4 != 'c') {
                            if (c4 == 'h') {
                                int i15 = i4 + 0;
                                path.rLineTo(fArr2[i15], 0.0f);
                                f8 += fArr2[i15];
                            } else if (c4 != 'q') {
                                if (c4 == 'v') {
                                    int i16 = i4 + 0;
                                    path.rLineTo(0.0f, fArr2[i16]);
                                    f3 = fArr2[i16];
                                } else if (c4 == 'L') {
                                    int i17 = i4 + 0;
                                    int i18 = i4 + 1;
                                    path.lineTo(fArr2[i17], fArr2[i18]);
                                    f8 = fArr2[i17];
                                    f9 = fArr2[i18];
                                } else if (c4 == 'M') {
                                    int i19 = i4 + 0;
                                    f8 = fArr2[i19];
                                    int i20 = i4 + 1;
                                    f9 = fArr2[i20];
                                    if (i4 > 0) {
                                        path.lineTo(fArr2[i19], fArr2[i20]);
                                    } else {
                                        path.moveTo(fArr2[i19], fArr2[i20]);
                                        f15 = f9;
                                        f14 = f8;
                                    }
                                } else if (c4 == 'S') {
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f8 = (f8 * 2.0f) - f10;
                                        f9 = (f9 * 2.0f) - f11;
                                    }
                                    int i21 = i4 + 0;
                                    int i22 = i4 + 1;
                                    int i23 = i4 + 2;
                                    int i24 = i4 + 3;
                                    path.cubicTo(f8, f9, fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                                    f10 = fArr2[i21];
                                    f11 = fArr2[i22];
                                    f8 = fArr2[i23];
                                    f9 = fArr2[i24];
                                } else if (c4 == 'T') {
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f8 = (f8 * 2.0f) - f10;
                                        f9 = (f9 * 2.0f) - f11;
                                    }
                                    int i25 = i4 + 0;
                                    int i26 = i4 + 1;
                                    path.quadTo(f8, f9, fArr2[i25], fArr2[i26]);
                                    float f21 = fArr2[i25];
                                    float f22 = fArr2[i26];
                                    f11 = f9;
                                    f10 = f8;
                                    i3 = i4;
                                    f8 = f21;
                                    f9 = f22;
                                } else if (c4 == 'l') {
                                    int i27 = i4 + 0;
                                    int i28 = i4 + 1;
                                    path.rLineTo(fArr2[i27], fArr2[i28]);
                                    f8 += fArr2[i27];
                                    f3 = fArr2[i28];
                                } else if (c4 == 'm') {
                                    int i29 = i4 + 0;
                                    f8 += fArr2[i29];
                                    int i30 = i4 + 1;
                                    f9 += fArr2[i30];
                                    if (i4 > 0) {
                                        path.rLineTo(fArr2[i29], fArr2[i30]);
                                    } else {
                                        path.rMoveTo(fArr2[i29], fArr2[i30]);
                                        f15 = f9;
                                        f14 = f8;
                                    }
                                } else if (c4 == 's') {
                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                        f5 = f8 - f10;
                                        f4 = f9 - f11;
                                    } else {
                                        f5 = 0.0f;
                                        f4 = 0.0f;
                                    }
                                    int i31 = i4 + 0;
                                    int i32 = i4 + 1;
                                    int i33 = i4 + 2;
                                    int i34 = i4 + 3;
                                    path.rCubicTo(f5, f4, fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f10 = fArr2[i31] + f8;
                                    f11 = fArr2[i32] + f9;
                                    f8 += fArr2[i33];
                                    f2 = fArr2[i34];
                                } else if (c4 == 't') {
                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                        f6 = f8 - f10;
                                        f7 = f9 - f11;
                                    } else {
                                        f7 = 0.0f;
                                        f6 = 0.0f;
                                    }
                                    int i35 = i4 + 0;
                                    int i36 = i4 + 1;
                                    path.rQuadTo(f6, f7, fArr2[i35], fArr2[i36]);
                                    f10 = f6 + f8;
                                    f11 = f7 + f9;
                                    f8 += fArr2[i35];
                                    f9 += fArr2[i36];
                                }
                                f9 += f3;
                            } else {
                                int i37 = i4 + 0;
                                int i38 = i4 + 1;
                                int i39 = i4 + 2;
                                int i40 = i4 + 3;
                                path.rQuadTo(fArr2[i37], fArr2[i38], fArr2[i39], fArr2[i40]);
                                f10 = fArr2[i37] + f8;
                                f11 = fArr2[i38] + f9;
                                f8 += fArr2[i39];
                                f2 = fArr2[i40];
                            }
                            i3 = i4;
                        } else {
                            int i41 = i4 + 2;
                            int i42 = i4 + 3;
                            int i43 = i4 + 4;
                            int i44 = i4 + 5;
                            path.rCubicTo(fArr2[i4 + 0], fArr2[i4 + 1], fArr2[i41], fArr2[i42], fArr2[i43], fArr2[i44]);
                            f10 = fArr2[i41] + f8;
                            f11 = fArr2[i42] + f9;
                            f8 += fArr2[i43];
                            f2 = fArr2[i44];
                        }
                        f9 += f2;
                        i3 = i4;
                    } else {
                        int i45 = i4 + 5;
                        int i46 = i4 + 6;
                        i3 = i4;
                        drawArc(path, f8, f9, fArr2[i45] + f8, fArr2[i46] + f9, fArr2[i4 + 0], fArr2[i4 + 1], fArr2[i4 + 2], fArr2[i4 + 3] != 0.0f, fArr2[i4 + 4] != 0.0f);
                        f8 += fArr2[i45];
                        f9 += fArr2[i46];
                    }
                    i4 = i3 + i2;
                    c5 = c3;
                    c4 = c5;
                } else {
                    i3 = i4;
                    int i47 = i3 + 5;
                    int i48 = i3 + 6;
                    drawArc(path, f8, f9, fArr2[i47], fArr2[i48], fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                    f8 = fArr2[i47];
                    f9 = fArr2[i48];
                }
                f11 = f9;
                f10 = f8;
                i4 = i3 + i2;
                c5 = c3;
                c4 = c5;
            }
            fArr[0] = f8;
            fArr[1] = f9;
            fArr[2] = f10;
            fArr[3] = f11;
            fArr[4] = f14;
            fArr[5] = f15;
        }

        public static void arcToBezier(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
            double d11 = d4;
            int ceil = (int) Math.ceil(Math.abs((d10 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d8);
            double sin = Math.sin(d8);
            double cos2 = Math.cos(d9);
            double sin2 = Math.sin(d9);
            double d12 = -d11;
            double d13 = d12 * cos;
            double d14 = d5 * sin;
            double d15 = (d13 * sin2) - (d14 * cos2);
            double d16 = d12 * sin;
            double d17 = d5 * cos;
            double d18 = (sin2 * d16) + (cos2 * d17);
            double d19 = ceil;
            Double.isNaN(d19);
            double d20 = d10 / d19;
            double d21 = d6;
            double d22 = d7;
            int i2 = 0;
            double d23 = d9;
            while (i2 < ceil) {
                double d24 = d23 + d20;
                double sin3 = Math.sin(d24);
                double cos3 = Math.cos(d24);
                double d25 = (d2 + ((d11 * cos) * cos3)) - (d14 * sin3);
                double d26 = d3 + (d11 * sin * cos3) + (d17 * sin3);
                double d27 = (d13 * sin3) - (d14 * cos3);
                double d28 = (sin3 * d16) + (cos3 * d17);
                double d29 = d24 - d23;
                double tan = Math.tan(d29 / 2.0d);
                double sin4 = (Math.sin(d29) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d21 + (d15 * sin4)), (float) (d22 + (d18 * sin4)), (float) (d25 - (sin4 * d27)), (float) (d26 - (sin4 * d28)), (float) d25, (float) d26);
                i2++;
                d20 = d20;
                ceil = ceil;
                sin = sin;
                d22 = d26;
                d16 = d16;
                d23 = d24;
                d18 = d28;
                d15 = d27;
                cos = cos;
                d11 = d4;
                d21 = d25;
            }
        }

        public static void drawArc(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2) {
            double d2;
            double d3;
            double radians = Math.toRadians(f8);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d4 = f2;
            Double.isNaN(d4);
            double d5 = d4 * cos;
            double d6 = f3;
            Double.isNaN(d6);
            double d7 = f6;
            Double.isNaN(d7);
            double d8 = (d5 + (d6 * sin)) / d7;
            double d9 = -f2;
            Double.isNaN(d9);
            Double.isNaN(d6);
            double d10 = f7;
            Double.isNaN(d10);
            double d11 = ((d9 * sin) + (d6 * cos)) / d10;
            double d12 = f4;
            Double.isNaN(d12);
            double d13 = f5;
            Double.isNaN(d13);
            Double.isNaN(d7);
            double d14 = ((d12 * cos) + (d13 * sin)) / d7;
            double d15 = -f4;
            Double.isNaN(d15);
            Double.isNaN(d13);
            Double.isNaN(d10);
            double d16 = ((d15 * sin) + (d13 * cos)) / d10;
            double d17 = d8 - d14;
            double d18 = d11 - d16;
            double d19 = (d8 + d14) / 2.0d;
            double d20 = (d11 + d16) / 2.0d;
            double d21 = (d17 * d17) + (d18 * d18);
            if (d21 != 0.0d) {
                double d22 = (1.0d / d21) - 0.25d;
                if (d22 < 0.0d) {
                    float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
                    drawArc(path, f2, f3, f4, f5, f6 * sqrt, f7 * sqrt, f8, z, z2);
                    return;
                }
                double sqrt2 = Math.sqrt(d22);
                double d23 = d17 * sqrt2;
                double d24 = sqrt2 * d18;
                if (z == z2) {
                    d3 = d19 - d24;
                    d2 = d20 + d23;
                } else {
                    d3 = d19 + d24;
                    d2 = d20 - d23;
                }
                double atan2 = Math.atan2(d11 - d2, d8 - d3);
                double atan22 = Math.atan2(d16 - d2, d14 - d3) - atan2;
                if (z2 != (atan22 >= 0.0d)) {
                    atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
                }
                Double.isNaN(d7);
                double d25 = d3 * d7;
                Double.isNaN(d10);
                double d26 = d2 * d10;
                arcToBezier(path, (d25 * cos) - (d26 * sin), (d25 * sin) + (d26 * cos), d7, d10, d4, d6, radians, atan2, atan22);
            }
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c2 = 'm';
            for (PathDataNode pathDataNode : pathDataNodeArr) {
                addCommand(path, fArr, c2, pathDataNode.type, pathDataNode.params);
                c2 = pathDataNode.type;
            }
        }
    }

    public static void addNode(List<PathDataNode> list, char c2, float[] fArr) {
        list.add(new PathDataNode(c2, fArr));
    }

    public static float[] copyOfRange(@NonNull float[] fArr, int i2, int i3) {
        int i4 = i3 - i2;
        int min = Math.min(i4, fArr.length - i2);
        float[] fArr2 = new float[i4];
        System.arraycopy(fArr, i2, fArr2, 0, min);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        while (i2 < str.length()) {
            int nextStart = nextStart(str, i2);
            String trim = str.substring(i3, nextStart).trim();
            if (trim.length() > 0) {
                addNode(arrayList, trim.charAt(0), getFloats(trim));
            }
            i2 = nextStart + 1;
            i3 = nextStart;
        }
        if (i2 - i3 == 1 && i3 < str.length()) {
            addNode(arrayList, str.charAt(i3), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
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
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing " + str, e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[LOOP:0: B:3:0x0007->B:22:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void extract(String r8, int r9, ExtractFloatResult r10) {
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

    public static float[] getFloats(String str) {
        int i2 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i3 = 0;
            while (i2 < length) {
                extract(str, i2, extractFloatResult);
                int i4 = extractFloatResult.mEndPosition;
                if (i2 < i4) {
                    i3++;
                    fArr[i3] = Float.parseFloat(str.substring(i2, i4));
                }
                i2 = extractFloatResult.mEndWithNegOrDot ? i4 : i4 + 1;
            }
            return copyOfRange(fArr, 0, i3);
        } catch (NumberFormatException e2) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e2);
        }
    }

    public static int nextStart(String str, int i2) {
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i2;
            }
            i2++;
        }
        return i2;
    }

    public static List<Path> transformScale(float f2, float f3, List<Path> list, List<String> list2) {
        Matrix matrix = new Matrix();
        matrix.setScale(f2, f3);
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
                transformScaleNodes(f2, f3, createNodesFromPathData);
                PathDataNode.nodesToPath(createNodesFromPathData, path3);
                arrayList.add(path3);
            }
        }
        return arrayList;
    }

    public static void transformScaleCommand(float f2, float f3, char c2, float[] fArr) {
        int i2 = 2;
        switch (c2) {
            case 'A':
            case 'a':
                i2 = 7;
                break;
            case 'C':
            case 'c':
                i2 = 6;
                break;
            case 'H':
            case 'V':
            case 'h':
            case 'v':
                i2 = 1;
                break;
            case 'Q':
            case 'S':
            case 'q':
            case 's':
                i2 = 4;
                break;
        }
        for (int i3 = 0; i3 < fArr.length; i3 += i2) {
            if (c2 != 'A') {
                if (c2 != 'C') {
                    if (c2 != 'H') {
                        if (c2 != 'Q') {
                            if (c2 != 'V') {
                                if (c2 != 'a') {
                                    if (c2 != 'c') {
                                        if (c2 != 'h') {
                                            if (c2 != 'q') {
                                                if (c2 != 'v') {
                                                    if (!(c2 == 'L' || c2 == 'M')) {
                                                        if (c2 != 'S') {
                                                            if (!(c2 == 'T' || c2 == 'l' || c2 == 'm')) {
                                                                if (c2 != 's') {
                                                                    if (c2 != 't') {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    fArr[i3] = fArr[i3] * f2;
                                                    int i4 = i3 + 1;
                                                    fArr[i4] = fArr[i4] * f3;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            fArr[i3] = fArr[i3] * f3;
                        }
                        fArr[i3] = fArr[i3] * f2;
                        int i5 = i3 + 1;
                        fArr[i5] = fArr[i5] * f3;
                        int i6 = i3 + 2;
                        fArr[i6] = fArr[i6] * f2;
                        int i7 = i3 + 3;
                        fArr[i7] = fArr[i7] * f3;
                    }
                    fArr[i3] = fArr[i3] * f2;
                }
                fArr[i3] = fArr[i3] * f2;
                int i8 = i3 + 1;
                fArr[i8] = fArr[i8] * f3;
                int i9 = i3 + 2;
                fArr[i9] = fArr[i9] * f2;
                int i10 = i3 + 3;
                fArr[i10] = fArr[i10] * f3;
                int i11 = i3 + 4;
                fArr[i11] = fArr[i11] * f2;
                int i12 = i3 + 5;
                fArr[i12] = fArr[i12] * f3;
            }
            fArr[i3] = fArr[i3] * f2;
            int i13 = i3 + 1;
            fArr[i13] = fArr[i13] * f3;
            int i14 = i3 + 5;
            fArr[i14] = fArr[i14] * f2;
            int i15 = i3 + 6;
            fArr[i15] = fArr[i15] * f3;
        }
    }

    public static void transformScaleNodes(float f2, float f3, PathDataNode[] pathDataNodeArr) {
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            transformScaleCommand(f2, f3, pathDataNode.type, pathDataNode.params);
        }
    }
}

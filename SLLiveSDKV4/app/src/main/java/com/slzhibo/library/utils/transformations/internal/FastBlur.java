package com.slzhibo.library.utils.transformations.internal;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import java.lang.reflect.Array;

/* loaded from: classes3.dex */
public class FastBlur {
    public static Bitmap blur(Bitmap bitmap, int i, boolean z) {
        int[] iArr;
        int i2 = i;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i2 < 1) {
            return null;
        }
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i3 = width * height;
        int[] iArr2 = new int[i3];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i4 = width - 1;
        int i5 = height - 1;
        int i6 = i2 + i2 + 1;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[i3];
        int[] iArr6 = new int[Math.max(width, height)];
        int i7 = (i6 + 1) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr7 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr7[i10] = i10 / i8;
        }
        int[][] iArr8 = (int[][]) Array.newInstance(int.class, i6, 3);
        int i11 = i2 + 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            copy = copy;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = -i2; i24 <= i2; i24++) {
                i5 = i5;
                height = height;
                int i25 = iArr2[i12 + Math.min(i4, Math.max(i24, 0))];
                int[] iArr9 = iArr8[i24 + i2];
                iArr9[0] = (i25 & 16711680) >> 16;
                iArr9[1] = (i25 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr9[2] = i25 & 255;
                int abs = i11 - Math.abs(i24);
                i15 += iArr9[0] * abs;
                i16 += iArr9[1] * abs;
                i17 += iArr9[2] * abs;
                if (i24 > 0) {
                    i21 += iArr9[0];
                    i22 += iArr9[1];
                    i23 += iArr9[2];
                } else {
                    i18 += iArr9[0];
                    i19 += iArr9[1];
                    i20 += iArr9[2];
                }
            }
            i5 = i5;
            height = height;
            int i26 = i2;
            int i27 = 0;
            while (i27 < width) {
                iArr3[i12] = iArr7[i15];
                iArr4[i12] = iArr7[i16];
                iArr5[i12] = iArr7[i17];
                int i28 = i15 - i18;
                int i29 = i16 - i19;
                int i30 = i17 - i20;
                int[] iArr10 = iArr8[((i26 - i2) + i6) % i6];
                int i31 = i18 - iArr10[0];
                int i32 = i19 - iArr10[1];
                int i33 = i20 - iArr10[2];
                if (i14 == 0) {
                    iArr = iArr7;
                    iArr6[i27] = Math.min(i27 + i2 + 1, i4);
                } else {
                    iArr = iArr7;
                }
                int i34 = iArr2[i13 + iArr6[i27]];
                iArr10[0] = (i34 & 16711680) >> 16;
                iArr10[1] = (i34 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr10[2] = i34 & 255;
                int i35 = i21 + iArr10[0];
                int i36 = i22 + iArr10[1];
                int i37 = i23 + iArr10[2];
                i15 = i28 + i35;
                i16 = i29 + i36;
                i17 = i30 + i37;
                i26 = (i26 + 1) % i6;
                int[] iArr11 = iArr8[i26 % i6];
                i18 = i31 + iArr11[0];
                i19 = i32 + iArr11[1];
                i20 = i33 + iArr11[2];
                i21 = i35 - iArr11[0];
                i22 = i36 - iArr11[1];
                i23 = i37 - iArr11[2];
                i12++;
                i27++;
                iArr7 = iArr;
            }
            i13 += width;
        }
        Bitmap bitmap2 = copy;
        int i38 = i5;
        int i39 = height;
        int[] iArr12 = iArr7;
        int i40 = 0;
        while (i40 < width) {
            int i41 = -i2;
            int i42 = i41 * width;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            while (i41 <= i2) {
                iArr6 = iArr6;
                int max = Math.max(0, i42) + i40;
                int[] iArr13 = iArr8[i41 + i2];
                iArr13[0] = iArr3[max];
                iArr13[1] = iArr4[max];
                iArr13[2] = iArr5[max];
                int abs2 = i11 - Math.abs(i41);
                i43 += iArr3[max] * abs2;
                i44 += iArr4[max] * abs2;
                i45 += iArr5[max] * abs2;
                if (i41 > 0) {
                    i49 += iArr13[0];
                    i50 += iArr13[1];
                    i51 += iArr13[2];
                } else {
                    i46 += iArr13[0];
                    i47 += iArr13[1];
                    i48 += iArr13[2];
                }
                int i52 = i38;
                if (i41 < i52) {
                    i42 += width;
                }
                i41++;
                i38 = i52;
            }
            int[] iArr14 = iArr6;
            int i53 = i38;
            int i54 = i40;
            int i55 = i50;
            int i56 = i51;
            int i57 = 0;
            int i58 = i2;
            int i59 = i49;
            int i60 = i48;
            int i61 = i47;
            int i62 = i46;
            int i63 = i45;
            int i64 = i44;
            int i65 = i43;
            int i66 = i39;
            while (i57 < i66) {
                iArr2[i54] = (iArr2[i54] & (-16777216)) | (iArr12[i65] << 16) | (iArr12[i64] << 8) | iArr12[i63];
                int i67 = i65 - i62;
                int i68 = i64 - i61;
                int i69 = i63 - i60;
                int[] iArr15 = iArr8[((i58 - i2) + i6) % i6];
                int i70 = i62 - iArr15[0];
                int i71 = i61 - iArr15[1];
                int i72 = i60 - iArr15[2];
                if (i40 == 0) {
                    iArr14[i57] = Math.min(i57 + i11, i53) * width;
                }
                int i73 = iArr14[i57] + i40;
                iArr15[0] = iArr3[i73];
                iArr15[1] = iArr4[i73];
                iArr15[2] = iArr5[i73];
                int i74 = i59 + iArr15[0];
                int i75 = i55 + iArr15[1];
                int i76 = i56 + iArr15[2];
                i65 = i67 + i74;
                i64 = i68 + i75;
                i63 = i69 + i76;
                i58 = (i58 + 1) % i6;
                int[] iArr16 = iArr8[i58];
                i62 = i70 + iArr16[0];
                i61 = i71 + iArr16[1];
                i60 = i72 + iArr16[2];
                i59 = i74 - iArr16[0];
                i55 = i75 - iArr16[1];
                i56 = i76 - iArr16[2];
                i54 += width;
                i57++;
                i2 = i;
            }
            i40++;
            i2 = i;
            i38 = i53;
            i39 = i66;
            iArr6 = iArr14;
        }
        bitmap2.setPixels(iArr2, 0, width, 0, 0, width, i39);
        return bitmap2;
    }
}

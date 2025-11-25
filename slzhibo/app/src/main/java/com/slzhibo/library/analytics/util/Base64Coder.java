package com.slzhibo.library.analytics.util;

import com.seven.movie.common.utils.IOUtils;
import java.nio.charset.StandardCharsets;
import kotlin.UByte;

/* loaded from: classes6.dex */
public class Base64Coder {
    public static final String CHARSET_UTF8 = "UTF-8";
    private static char[] map1 = new char[64];
    private static byte[] map2 = new byte[128];

    static {
        int i = 0;
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            i++;
            map1[i] = c;
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            i++;
            map1[i] = c2;
        }
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            i++;
            map1[i] = c3;
        }
        char[] cArr = map1;
        cArr[i] = '+';
        cArr[i + 1] = IOUtils.DIR_SEPARATOR_UNIX;
        int i2 = 0;
        while (true) {
            byte[] bArr = map2;
            if (i2 < bArr.length) {
                bArr[i2] = -1;
                i2++;
            }
        }
        for (int i3 = 0; i3 < 64; i3++) {
            map2[map1[i3]] = (byte) i3;
        }
    }

    public static String encodeString(String str) {
        return new String(encode(str.getBytes(StandardCharsets.UTF_8)));
    }

    public static char[] encode(byte[] bArr) {
        return encode(bArr, bArr.length);
    }

    public static char[] encode(byte[] bArr, int i) {
        int i2;
        int i3;
        int i4;
        int i5 = ((i * 4) + 2) / 3;
        char[] cArr = new char[((i + 2) / 3) * 4];
        int i6 = 0;
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int i9 = bArr[i6] & UByte.MAX_VALUE;
            if (i8 < i) {
                i2 = i8 + 1;
                i3 = bArr[i8] & UByte.MAX_VALUE;
            } else {
                i2 = i8;
                i3 = 0;
            }
            if (i2 < i) {
                i6 = i2 + 1;
                i4 = bArr[i2] & UByte.MAX_VALUE;
            } else {
                i6 = i2;
                i4 = 0;
            }
            int i10 = i9 >>> 2;
            int i11 = ((i9 & 3) << 4) | (i3 >>> 4);
            int i12 = ((i3 & 15) << 2) | (i4 >>> 6);
            int i13 = i4 & 63;
            int i14 = i7 + 1;
            char[] cArr2 = map1;
            cArr[i7] = cArr2[i10];
            int i15 = i14 + 1;
            cArr[i14] = cArr2[i11];
            char c = '=';
            cArr[i15] = i15 < i5 ? cArr2[i12] : '=';
            int i16 = i15 + 1;
            if (i16 < i5) {
                c = map1[i13];
            }
            cArr[i16] = c;
            i7 = i16 + 1;
        }
        return cArr;
    }

    public static String decodeString(String str) {
        return new String(decode(str));
    }

    public static byte[] decode(String str) {
        return decode(str.toCharArray());
    }

    public static byte[] decode(char[] cArr) {
        char c;
        int i;
        int length = cArr.length;
        if (length % 4 == 0) {
            while (length > 0 && cArr[length - 1] == '=') {
                length--;
            }
            int i2 = (length * 3) / 4;
            byte[] bArr = new byte[i2];
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = i3 + 1;
                char c2 = cArr[i3];
                int i6 = i5 + 1;
                char c3 = cArr[i5];
                char c4 = 'A';
                if (i6 < length) {
                    i3 = i6 + 1;
                    c = cArr[i6];
                } else {
                    i3 = i6;
                    c = 'A';
                }
                if (i3 < length) {
                    i3++;
                    c4 = cArr[i3];
                }
                if (c2 > 127 || c3 > 127 || c > 127 || c4 > 127) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                byte[] bArr2 = map2;
                byte b = bArr2[c2];
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c];
                byte b4 = bArr2[c4];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                int i7 = (b << 2) | (b2 >>> 4);
                int i8 = ((b2 & 15) << 4) | (b3 >>> 2);
                int i9 = ((b3 & 3) << 6) | b4;
                int i10 = i4 + 1;
                bArr[i4] = (byte) i7;
                if (i10 < i2) {
                    i = i10 + 1;
                    bArr[i10] = (byte) i8;
                } else {
                    i = i10;
                }
                if (i < i2) {
                    i4 = i + 1;
                    bArr[i] = (byte) i9;
                } else {
                    i4 = i;
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }
}

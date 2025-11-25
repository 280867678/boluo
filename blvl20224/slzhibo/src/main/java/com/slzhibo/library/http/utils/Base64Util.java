package com.slzhibo.library.http.utils;

import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.cos.xml.s3.Base64Codec;
import com.tencent.qcloud.core.util.IOUtils;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes2.dex */
public class Base64Util {
    public static final char[] base64EncodeChars = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};
    public static byte[] base64DecodeChars = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, 57, 58, 59, 60, Base64Codec.PAD, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, JceStruct.STRUCT_END, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, PublicSuffixDatabase.EXCEPTION_MARKER, 34, 35, 36, 37, 38, 39, MaterialProgressDrawable.CIRCLE_DIAMETER, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
        if (r1 != (-1)) goto L_0x007d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
        r0.write(r1 | ((r4 & 3) << 6));
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] decode(String r7, String r8) throws Exception {
        /*
            byte[] r7 = r7.getBytes(r8)
            int r8 = r7.length
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>(r8)
            r1 = 0
        L_0x000b:
            if (r1 >= r8) goto L_0x0087
        L_0x000d:
            byte[] r2 = com.slzhibo.library.http.utils.Base64Util.base64DecodeChars
            int r3 = r1 + 1
            r1 = r7[r1]
            r1 = r2[r1]
            r2 = -1
            if (r3 >= r8) goto L_0x001d
            if (r1 == r2) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r1 = r3
            goto L_0x000d
        L_0x001d:
            if (r1 != r2) goto L_0x0021
            goto L_0x0087
        L_0x0021:
            byte[] r4 = com.slzhibo.library.http.utils.Base64Util.base64DecodeChars
            int r5 = r3 + 1
            r3 = r7[r3]
            r3 = r4[r3]
            if (r5 >= r8) goto L_0x0030
            if (r3 == r2) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r3 = r5
            goto L_0x0021
        L_0x0030:
            if (r3 != r2) goto L_0x0033
            goto L_0x0087
        L_0x0033:
            int r1 = r1 << 2
            r4 = r3 & 48
            int r4 = r4 >>> 4
            r1 = r1 | r4
            r0.write(r1)
        L_0x003d:
            int r1 = r5 + 1
            r4 = r7[r5]
            r5 = 61
            if (r4 != r5) goto L_0x004a
            byte[] r7 = r0.toByteArray()
            return r7
        L_0x004a:
            byte[] r6 = com.slzhibo.library.http.utils.Base64Util.base64DecodeChars
            r4 = r6[r4]
            if (r1 >= r8) goto L_0x0055
            if (r4 == r2) goto L_0x0053
            goto L_0x0055
        L_0x0053:
            r5 = r1
            goto L_0x003d
        L_0x0055:
            if (r4 != r2) goto L_0x0058
            goto L_0x0087
        L_0x0058:
            r3 = r3 & 15
            int r3 = r3 << 4
            r6 = r4 & 60
            int r6 = r6 >>> 2
            r3 = r3 | r6
            r0.write(r3)
        L_0x0064:
            int r3 = r1 + 1
            r1 = r7[r1]
            if (r1 != r5) goto L_0x006f
            byte[] r7 = r0.toByteArray()
            return r7
        L_0x006f:
            byte[] r6 = com.slzhibo.library.http.utils.Base64Util.base64DecodeChars
            r1 = r6[r1]
            if (r3 >= r8) goto L_0x007a
            if (r1 == r2) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r1 = r3
            goto L_0x0064
        L_0x007a:
            if (r1 != r2) goto L_0x007d
            goto L_0x0087
        L_0x007d:
            r2 = r4 & 3
            int r2 = r2 << 6
            r1 = r1 | r2
            r0.write(r1)
            r1 = r3
            goto L_0x000b
        L_0x0087:
            byte[] r7 = r0.toByteArray()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.http.utils.Base64Util.decode(java.lang.String, java.lang.String):byte[]");
    }

    public static String encode(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            int i3 = i2 + 1;
            int i4 = bArr[i2] & Constants.UNKNOWN;
            if (i3 == length) {
                sb.append(base64EncodeChars[i4 >>> 2]);
                sb.append(base64EncodeChars[(i4 & 3) << 4]);
                sb.append("==");
                break;
            }
            int i5 = i3 + 1;
            int i6 = bArr[i3] & Constants.UNKNOWN;
            if (i5 == length) {
                sb.append(base64EncodeChars[i4 >>> 2]);
                sb.append(base64EncodeChars[((i4 & 3) << 4) | ((i6 & 240) >>> 4)]);
                sb.append(base64EncodeChars[(i6 & 15) << 2]);
                sb.append("=");
                break;
            }
            i2 = i5 + 1;
            int i7 = bArr[i5] & Constants.UNKNOWN;
            sb.append(base64EncodeChars[i4 >>> 2]);
            sb.append(base64EncodeChars[((i4 & 3) << 4) | ((i6 & 240) >>> 4)]);
            sb.append(base64EncodeChars[((i6 & 15) << 2) | ((i7 & Opcodes.CHECKCAST) >>> 6)]);
            sb.append(base64EncodeChars[i7 & 63]);
        }
        return sb.toString();
    }
}

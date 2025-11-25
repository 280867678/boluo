package com.slzhibo.library.http.utils;

import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayOutputStream;

public class Base64Util {
    private static final byte[] base64DecodeChars = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
    private static final char[] base64EncodeChars = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    private Base64Util() {
    }

    public static String encode(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            int i3 = bArr[i] & 255;
            if (i2 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[(i3 & 3) << 4]);
                sb.append("==");
                break;
            }
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 255;
            if (i4 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >>> 4)]);
                sb.append(base64EncodeChars[(i5 & 15) << 2]);
                sb.append(SimpleComparison.EQUAL_TO_OPERATION);
                break;
            }
            int i6 = i4 + 1;
            int i7 = bArr[i4] & 255;
            sb.append(base64EncodeChars[i3 >>> 2]);
            sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >>> 4)]);
            sb.append(base64EncodeChars[((i5 & 15) << 2) | ((i7 & 192) >>> 6)]);
            sb.append(base64EncodeChars[i7 & 63]);
            i = i6;
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007d A[LOOP:0: B:1:0x000b->B:32:0x007d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0087 A[EDGE_INSN: B:37:0x0087->B:33:0x0087 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0087 A[EDGE_INSN: B:38:0x0087->B:33:0x0087 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0087 A[EDGE_INSN: B:40:0x0087->B:33:0x0087 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0087 A[EDGE_INSN: B:41:0x0087->B:33:0x0087 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0021 A[LOOP:2: B:7:0x0021->B:10:0x002e, LOOP_START, PHI: r3 
      PHI: (r3v1 int) = (r3v0 int), (r3v8 int) binds: [B:6:0x001d, B:10:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public static byte[] decode(String str, String str2) throws Exception {
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte[] bytes = str.getBytes(str2);
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i = 0;
        while (i < length) {
            while (true) {
                int i2 = i + 1;
                b2 = base64DecodeChars[bytes[i]];
                if (i2 < length && b2 == -1) {
                    i = i2;
                } else if (b2 != -1) {
                    break;
                } else {
                    while (true) {
                        int i3 = i2 + 1;
                        b3 = base64DecodeChars[bytes[i2]];
                        if (i3 < length && b3 == -1) {
                            i2 = i3;
                        } else if (b3 != -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write((b2 << 2) | ((b3 & 48) >>> 4));
                            while (true) {
                                int i4 = i3 + 1;
                                byte b6 = bytes[i3];
                                if (b6 == 61) {
                                    return byteArrayOutputStream.toByteArray();
                                }
                                b4 = base64DecodeChars[b6];
                                if (i4 < length && b4 == -1) {
                                    i3 = i4;
                                } else if (b4 != -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(((b3 & 15) << 4) | ((b4 & 60) >>> 2));
                                    while (true) {
                                        int i5 = i4 + 1;
                                        byte b7 = bytes[i4];
                                        if (b7 == 61) {
                                            return byteArrayOutputStream.toByteArray();
                                        }
                                        b5 = base64DecodeChars[b7];
                                        if (i5 < length && b5 == -1) {
                                            i4 = i5;
                                        } else if (b5 != -1) {
                                            break;
                                        } else {
                                            byteArrayOutputStream.write(b5 | ((b4 & 3) << 6));
                                            i = i5;
                                        }
                                    }
                                    if (b5 != -1) {
                                    }
                                }
                            }
                            if (b4 != -1) {
                            }
                        }
                    }
                    if (b3 != -1) {
                    }
                }
            }
            if (b2 != -1) {
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}

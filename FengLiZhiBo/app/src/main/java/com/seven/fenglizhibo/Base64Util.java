package com.seven.fenglizhibo;
import android.util.Base64;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
public class Base64Util {


    public static void main(String[] args) throws Exception{
        String data="[]";
        String base=encode(data.getBytes());
        System.out.print("加密后数据："+base);

        System.out.print("解密后数据："+new String(decode(base,"GBK")));

    }















    public static char[] base64EncodeChars = new char[]{
            'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
            'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
            'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd',
            'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n',
            'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x',
            'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', '+', '/' };
    public static final byte[] base64DecodeChars = new byte[]{
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, 62, -1, -1, -1, 63, 52, 53,
            54, 55, 56, 57, 58, 59, 60, 61, -1, -1,
            -1, -1, -1, -1, -1, 0, 1, 2, 3, 4,
            5, 6, 7, 8, 9, 10, 11, 12, 13, 14,
            15, 16, 17, 18, 19, 20, 21, 22, 23, 24,
            25, -1, -1, -1, -1, -1, -1, 26, 27, 28,
            29, 30, 31, 32, 33, 34, 35, 36, 37, 38,
            39, 40, 41, 42, 43, 44, 45, 46, 47, 48,
            49, 50, 51, -1, -1, -1, -1, -1 };


    /**
     * 加密
     * @param arg7
     * @param arg8
     * @return
     * @throws Exception
     */
    public static byte[] decode(String arg7, String arg8) throws Exception {

        return Base64.decode(arg7, Base64.DEFAULT);


//        int v4;
//        int v5;
//        int v3;
//        byte[] v7 = arg7.getBytes(arg8);
//        int v8 = v7.length;
//        ByteArrayOutputStream v0 = new ByteArrayOutputStream(v8);
//        int v1 = 0;
//        while(true) {
//            if(v1 < v8) {
//                int v2 = 0xff;
//                while(true) {
//                    v3 = v1 + 1;
//                    v1 = Base64Util.base64DecodeChars[v7[v1]];
//
//                    if(v3 < v8) {
//                        if(v1 != v2) {
//                        }
//                        else {
//                            v1 = v3;
//                            continue;
//                        }
//                    }
//
//                    break;
//                }
//
//                if(v1 == v2) {
//                    return v0.toByteArray();
//                }
//
//                while(true) {
//                    v5 = v3 + 1;
//                    v3 = Base64Util.base64DecodeChars[v7[v3]];
//                    if(v5 < v8) {
//                        if(v3 != v2) {
//                        }
//                        else {
//                            v3 = v5;
//                            continue;
//                        }
//                    }
//
//                    break;
//                }
//
//                if(v3 == v2) {
//                    return v0.toByteArray();
//                }
//
//                v0.write(v1 << 2 | (v3 & 0x30) >>> 4);
//                while(true) {
//                    v1 = v5 + 1;
//                    v4 = v7[v5];
//                    v5 = 61;
//                    if(v4 == v5) {
//                        v0.toByteArray();
//                    }
//
//                    v4 = Base64Util.base64DecodeChars[v4];
//                    if(v1 < v8) {
//                        if(v4 != v2) {
//                        }
//                        else {
//                            v5 = v1;
//                            continue;
//                        }
//                    }
//
//                    break;
//                }
//
//                if(v4 == v2) {
//                    return v0.toByteArray();
//                }
//
//                v0.write((v3 & 15) << 4 | (v4 & 60) >>> 2);
//
//
//                while(true) {
//
//                    v3 = v1 + 1;
//                    v1 = v7[v1];
//                    if(v1 == v5) {
//                        return v0.toByteArray();
//                    }
//
//                    v1 = Base64Util.base64DecodeChars[v1];
//                    if(v3 < v8) {
//                        if(v1 != v2) {
//                        }
//                        else {
//                            v1 = v3;
//                            continue;
//                        }
//                    }
//
//                    break;
//                }
//
//                if(v1 == v2) {
//                    return v0.toByteArray();
//                }
//
//                v0.write(v1 | (v4 & 3) << 6);
//                v1 = v3;
//                continue;
//            }
//
//            return v0.toByteArray();
//        }

//     label_58:
//         return v0.toByteArray();
//     label_75:
//         return v0.toByteArray();
//





























//        byte[] arrayOfByte = paramString1.getBytes(paramString2);
//        int i = arrayOfByte.length;
//        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
//        int j = 0;
//        while (j < i) {
//          byte b1;
//          byte b2;
//          int k;
//          for (k = j;; k = j) {
//            byte[] arrayOfByte1 = base64DecodeChars;
//            j = k + 1;
//            b1 = arrayOfByte1[arrayOfByte[k]];
//            if (j >= i || b1 != -1)
//              break;
//          }
//          k = j;
//          if (b1 == -1)
//            break;
//          while (true) {
//            byte[] arrayOfByte1 = base64DecodeChars;
//            j = k + 1;
//            b2 = arrayOfByte1[arrayOfByte[k]];
//            if (j >= i || b2 != -1)
//              break;
//            k = j;
//          }
//          if (b2 == -1)
//            break;
//          byteArrayOutputStream.write(b1 << 2 | (b2 & 0x30) >>> 4);
//          for (k = j;; k = j) {
//            j = k + 1;
//            k = arrayOfByte[k];
//            if (k == 61)
//              return byteArrayOutputStream.toByteArray();
//            b1 = base64DecodeChars[k];
//            if (j >= i || b1 != -1)
//              break;
//          }
//          if (b1 == -1)
//            break;
//          byteArrayOutputStream.write((b2 & 0xF) << 4 | (b1 & 0x3C) >>> 2);
//          for (k = j;; k = j) {
//            j = k + 1;
//            k = arrayOfByte[k];
//            if (k == 61)
//              return byteArrayOutputStream.toByteArray();
//            k = base64DecodeChars[k];
//            if (j >= i || k != -1)
//              break;
//          }
//          if (k == -1)
//            break;
//          byteArrayOutputStream.write(k | (b1 & 0x3) << 6);
//        }
//        return byteArrayOutputStream.toByteArray();
    }







































    /**
     * 解密
     * @param bArr
     * @return
     */
    public static String encode(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            int i3 = bArr[i] & 0xff;
            if (i2 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[(i3 & 3) << 4]);
                sb.append("==");
                break;
            }
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 0xff;
            if (i4 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & 240) >>> 4)]);
                sb.append(base64EncodeChars[(i5 & 15) << 2]);
                sb.append("=");
                break;
            }
            int i6 = i4 + 1;
            int i7 = bArr[i4] & 0xff;
            sb.append(base64EncodeChars[i3 >>> 2]);
            sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & 240) >>> 4)]);
            sb.append(base64EncodeChars[((i5 & 15) << 2) | ((i7 & 192) >>> 6)]);
            sb.append(base64EncodeChars[i7 & 63]);
            i = i6;
        }
        return sb.toString();
    }









}

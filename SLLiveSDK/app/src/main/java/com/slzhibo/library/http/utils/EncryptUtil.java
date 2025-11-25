package com.slzhibo.library.http.utils;

import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class EncryptUtil {
    public static final String CHARSET = "utf-8";
    private static final String iv = "01234567";

    private EncryptUtil() {
    }

    public static String DESEncrypt(String str, String str2) throws Exception {
        return encode(str, str2);
    }

    public static String DESDecrypt(String str, String str2) throws Exception {
        return decode(str, str2);
    }

    public static String RSAEncrypt(String str, String str2) throws Exception {
        return encodeToString(encrypt(str2.getBytes(CHARSET), getPublicKey(str), 2048, 11, "RSA/ECB/PKCS1Padding"));
    }

    public static String RSADecrypt(String str, String str2) throws Exception {
        return new String(decrypt(decode(str2), getPraivateKey(str), 2048, 11, "RSA/ECB/PKCS1Padding"), CHARSET);
    }

    private static String encode(String str, String str2) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("desede/CBC/PKCS5Padding");
        instance.init(1, generateSecret, new IvParameterSpec(iv.getBytes()));
        return encodeToString(instance.doFinal(str2.getBytes(CHARSET)));
    }

    private static String decode(String str, String str2) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("desede/CBC/PKCS5Padding");
        instance.init(2, generateSecret, new IvParameterSpec(iv.getBytes()));
        return new String(instance.doFinal(decode(str2)), CHARSET);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0047 A[SYNTHETIC, Splitter:B:26:0x0047] */
    private static byte[] decrypt(byte[] bArr, PrivateKey privateKey, int i, int i2, String str) throws Exception {
        Throwable th;
        Exception e;
        int i3 = i / 8;
        int i4 = i3 - i2;
        int length = bArr.length / i3;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            Cipher instance = Cipher.getInstance(str);
            instance.init(2, privateKey);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(length * i4);
            for (int i5 = 0; i5 < bArr.length; i5 += i3) {
                try {
                    int length2 = bArr.length - i5;
                    if (length2 > i3) {
                        length2 = i3;
                    }
                    byteArrayOutputStream2.write(instance.doFinal(bArr, i5, length2));
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        throw new Exception("DEENCRYPT ERROR:", e);
                    } catch (Throwable th2) {
                        th = th2;
                        if (byteArrayOutputStream != null) {
                        }
                        try {
                            throw th;
                        } catch (Throwable throwable) {
                            throwable.printStackTrace();
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                }
            }
            byteArrayOutputStream2.flush();
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Exception unused2) {
            }
            return byteArray;
        } catch (Exception e3) {
            e = e3;
            throw new Exception("DEENCRYPT ERROR:", e);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x004d A[SYNTHETIC, Splitter:B:29:0x004d] */
    private static byte[] encrypt(byte[] bArr, PublicKey publicKey, int i, int i2, String str) throws Exception {
        Throwable th;
        Exception e;
        int i3 = i / 8;
        int i4 = i3 - i2;
        int length = bArr.length / i4;
        if (bArr.length % i4 != 0) {
            length++;
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            Cipher instance = Cipher.getInstance(str);
            instance.init(1, publicKey);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(length * i3);
            for (int i5 = 0; i5 < bArr.length; i5 += i4) {
                try {
                    int length2 = bArr.length - i5;
                    if (length2 > i4) {
                        length2 = i4;
                    }
                    byteArrayOutputStream2.write(instance.doFinal(bArr, i5, length2));
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        throw new Exception("ENCRYPT ERROR:", e);
                    } catch (Throwable th2) {
                        th = th2;
                        if (byteArrayOutputStream != null) {
                        }
                        try {
                            throw th;
                        } catch (Throwable throwable) {
                            throwable.printStackTrace();
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable throwable) {
                        throwable.printStackTrace();
                    }
                }
            }
            byteArrayOutputStream2.flush();
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Exception unused2) {
            }
            return byteArray;
        } catch (Exception e3) {
            e = e3;
            throw new Exception("ENCRYPT ERROR:", e);
        }
    }

    private static PrivateKey getPraivateKey(String str) throws Exception {
        return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(decode(str)));
    }

    private static PublicKey getPublicKey(String str) throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode(str)));
    }

    private static String encodeToString(byte[] bArr) {
        return Base64Util.encode(bArr);
    }

    private static byte[] decode(String str) throws Exception {
        return Base64Util.decode(str, "GBK");
    }
}

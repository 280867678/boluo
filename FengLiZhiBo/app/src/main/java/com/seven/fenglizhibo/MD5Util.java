package com.seven.fenglizhibo;




import java.security.MessageDigest;

/* renamed from: e.f.a.d.w */
public class MD5Util {

    /* renamed from: a */
    public static char[] f13196a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m15777a(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(bytes);
            byte[] digest = instance.digest();
            int length = digest.length;
            char[] cArr = new char[(length * 2)];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr[i] = f13196a[(b >>> 4) & 15];
                i = i2 + 1;
                cArr[i2] = f13196a[b & 15];
            }
            return new String(cArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}


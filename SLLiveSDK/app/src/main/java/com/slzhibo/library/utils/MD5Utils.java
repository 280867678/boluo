package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class MD5Utils {
    public static String getMd5(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(bArr);
            return StringUtils.bytesToHex(instance.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getMd5(String str) {
        return getMd5(str.getBytes());
    }

    private static byte[] md5(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.reset();
            instance.update(str.getBytes(StandardCharsets.UTF_8));
            return instance.digest();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String toHex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                sb.append("0");
            }
            sb.append(Long.toString((long) (bArr[i] & 255), 16));
        }
        return sb.toString();
    }

    public static String hash(String str) {
        try {
            if (TextUtils.isEmpty(toHex(md5(str)))) {
                return str;
            }
            return new String(toHex(md5(str)).getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}

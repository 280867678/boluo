package com.slzhibo.library.utils;

//package com.slzhibo.library.utils;

import android.text.TextUtils;
//import com.flurry.android.Constants;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.security.MessageDigest;

import kotlin.UByte;

/* renamed from: e.t.a.i.q */
/* loaded from: classes2.dex */
public class MD5Utils {
    /* renamed from: a */
    public static String m1144a(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
            instance.update(bArr);
            return C5970b0.m1620a(instance.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m1142b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & UByte.MAX_VALUE) < 16) {
                sb.append("0");
            }
            sb.append(Long.toString(bArr[i] & UByte.MAX_VALUE, 16));
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static byte[] m1141c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
            instance.reset();
            instance.update(str.getBytes("UTF-8"));
            return instance.digest();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m1145a(String str) {
        return m1144a(str.getBytes());
    }

    /* renamed from: b */
    public static String m1143b(String str) {
        try {
            return TextUtils.isEmpty(m1142b(m1141c(str))) ? str : new String(m1142b(m1141c(str)).getBytes("UTF-8"), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}


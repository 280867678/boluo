package com.slzhibo.library.utils;

//package p067e.slzhibo.library.utils;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.p001v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
//import com.flurry.android.Constants;
//import com.slzhibo.library.utils.ConstantUtils;
//import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import kotlin.UByte;

/* compiled from: StringUtils.java */
/* renamed from: e.t.a.i.b0 */
/* loaded from: classes2.dex */
public class C5970b0 {
    /* renamed from: a */
    public static String m1626a(int i) {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghigklmnopkrstuvwxyzABCDEFGHIGKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m1619b(String str) {
        return str.replaceAll(" ", "").replaceAll("-", "");
    }

    /* renamed from: c */
    public static List<String> m1617c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (str.contains(",")) {
            for (String str2 : TextUtils.split(str, ",")) {
                arrayList.add(str2);
            }
        } else {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: d */
    public static String m1616d(String str) throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        GZIPInputStream gZIPInputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes("ISO-8859-1"));
                try {
                    GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr = new byte[256];
                        while (true) {
                            int read = gZIPInputStream2.read(bArr);
                            if (read >= 0) {
                                byteArrayOutputStream.write(bArr, 0, read);
                            } else {
                                String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                                byteArrayOutputStream.close();
                                gZIPInputStream2.close();
                                byteArrayInputStream.close();
                                return byteArrayOutputStream2;
                            }
                        }
                    } catch (Exception unused) {
                        gZIPInputStream = gZIPInputStream2;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        gZIPInputStream = gZIPInputStream2;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused3) {
                byteArrayInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (Exception unused4) {
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
        }
        return "FUCK::::::";
    }

    /* renamed from: b */
    public static String m1618b(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & UByte.MAX_VALUE) < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(bArr[i] & UByte.MAX_VALUE));
        }
        return sb.toString().toLowerCase();
    }

    /* renamed from: a */
    public static String m1620a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m1622a(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() <= i) {
            return str;
        }
        String substring = str.substring(0, i);
        return substring + "...";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
//    public static String m1624a(File file) {
//        StringBuffer stringBuffer;
//        Exception e;
//        char[] cArr = new char[0];
//        int i;
//        FileInputStream fileInputStream = null;
//        byte[] digest = new byte[0];
//        FileInputStream fileInputStream2 = null;
//        fileInputStream2 = null;
//        fileInputStream2 = null;
//        try {
//            try {
//                try {
//                    cArr = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
//                    fileInputStream = new FileInputStream(file);
//                } catch (Throwable th) {
//                    th = th;
//                }
//                try {
//                    try {
//                        MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
//                        MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
//                        instance.update(map);
//                        digest = instance.digest();
//                        stringBuffer = new StringBuffer(digest.length * 2);
//                    } catch (Exception e2) {
//                        e = e2;
//                        stringBuffer = null;
//                    }
//                    try {
//                        int length = digest.length;
//                        for (byte b : digest) {
//                            char c = cArr[(b & 240) >> 4];
//                            char c2 = cArr[(b & 15) == 1 ? 1 : 0];
//                            stringBuffer.append(c);
//                            stringBuffer.append(c2);
//                        }
//                        fileInputStream.close();
//                        fileInputStream2 = length;
//                    } catch (Exception e3) {
//                        e = e3;
//                        fileInputStream2 = fileInputStream;
//                        e.printStackTrace();
//                        if (fileInputStream2 != null) {
//                            fileInputStream2.close();
//                            fileInputStream2 = fileInputStream2;
//                        }
//                        if (stringBuffer == null) {
//                        }
//                    }
//                } catch (Throwable th2) {
//                    th = th2;
//                    fileInputStream2 = fileInputStream;
//                    if (fileInputStream2 != null) {
//                        try {
//                            fileInputStream2.close();
//                        } catch (Exception e4) {
//                            e4.printStackTrace();
//                        }
//                    }
//                    throw th;
//                }
//            } catch (Exception e5) {
//                e = e5;
//                stringBuffer = null;
//            }
//        } catch (Exception e6) {
//            e6.printStackTrace();
//        }
//        return stringBuffer == null ? stringBuffer.toString() : "";
//    }
//
//    /* renamed from: a */
//    public static String m1623a(String str) throws IOException {
//        GZIPOutputStream gZIPOutputStream;
//        ByteArrayOutputStream byteArrayOutputStream;
//        Throwable th;
//        if (TextUtils.isEmpty(str)) {
//            return str;
//        }
//        try {
//            byteArrayOutputStream = new ByteArrayOutputStream();
//            try {
//                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
//            } catch (Exception unused) {
//                gZIPOutputStream = null;
//            } catch (Throwable th2) {
//                th = th2;
//                gZIPOutputStream = null;
//            }
//        } catch (Exception unused2) {
//            byteArrayOutputStream = null;
//            gZIPOutputStream = null;
//        } catch (Throwable th3) {
//            th = th3;
//            byteArrayOutputStream = null;
//            gZIPOutputStream = null;
//        }
//        try {
//            gZIPOutputStream.write(str.getBytes());
//            gZIPOutputStream.close();
//            String byteArrayOutputStream2 = byteArrayOutputStream.toString("ISO-8859-1");
//            gZIPOutputStream.close();
//            byteArrayOutputStream.close();
//            return byteArrayOutputStream2;
//        } catch (Exception unused3) {
//            if (gZIPOutputStream != null) {
//                gZIPOutputStream.close();
//            }
//            if (byteArrayOutputStream != null) {
//                byteArrayOutputStream.close();
//            }
//            return str;
//        } catch (Throwable th4) {
//            th = th4;
//            if (gZIPOutputStream != null) {
//                gZIPOutputStream.close();
//            }
//            if (byteArrayOutputStream != null) {
//                byteArrayOutputStream.close();
//            }
//            throw th;
//        }
//    }
//
//    /* renamed from: a */
//    public static SpannableString m1625a(Context context, String str, String str2, @ColorRes int i) {
//        SpannableString spannableString = new SpannableString(str);
//        try {
//            Matcher matcher = Pattern.compile(str2).matcher(str);
//            while (matcher.find()) {
//                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), matcher.start(), matcher.end(), 33);
//            }
//        } catch (Exception unused) {
//        }
//        return spannableString;
//    }

    /* renamed from: a */
    public static String m1621a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append(str);
            sb.append(",");
        }
        return sb.length() == 0 ? "" : sb.substring(0, sb.length() - 1);
    }
}


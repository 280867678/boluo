package com.slzhibo.library.utils;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class StringUtils {
    public static String getRandomString(int i) {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("abcdefghigklmnopkrstuvwxyzABCDEFGHIGKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return sb.toString();
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String formatStrLen(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() <= i) {
            return str;
        }
        String substring = str.substring(0, i);
        return substring + "...";
    }

    public static String formatPhoneRemoveSpaces(String str) {
        return str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "").replaceAll("-", "");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00aa, code lost:
        r12 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00ab, code lost:
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00ad, code lost:
        r12 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00ae, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ba, code lost:
        r1.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x00aa A[ExcHandler: all (th java.lang.Throwable), Splitter:B:3:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c4 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ca A[SYNTHETIC, Splitter:B:31:0x00ca] */
    public static String getFileMD5(File file) throws Throwable {
        StringBuffer stringBuffer = null;
        Exception e;
        FileInputStream fileInputStream = null;
        try {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                MappedByteBuffer map = fileInputStream2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0, file.length());
                MessageDigest instance = MessageDigest.getInstance("MD5");
                instance.update(map);
                byte[] digest = instance.digest();
                stringBuffer = new StringBuffer(digest.length * 2);
                for (byte b2 : digest) {
                    char c = cArr[(b2 & 240) >> 4];
                    char c2 = cArr[b2 & 15];
                    stringBuffer.append(c);
                    stringBuffer.append(c2);
                }
                try {
                    fileInputStream2.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = fileInputStream2;
                try {
                    e.printStackTrace();
                    if (fileInputStream != null) {
                    }
                    if (stringBuffer == null) {
                    }
                } catch (Throwable th) {
                    Throwable th2 = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
            }
        } catch (Exception e5) {
            e = e5;
            stringBuffer = null;
            e.printStackTrace();
            if (fileInputStream != null) {
            }
            if (stringBuffer == null) {
            }
        }
        if (stringBuffer == null) {
            return stringBuffer.toString();
        }
        return "";
    }

    public static String toHexString(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(bArr[i] & 255));
        }
        return sb.toString().toLowerCase();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004a  */
    public static String compress(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(str.getBytes());
                    gZIPOutputStream.close();
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("ISO-8859-1");
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream2;
                } catch (Exception unused) {
                    if (gZIPOutputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    if (gZIPOutputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                gZIPOutputStream = null;
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                return str;
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream = null;
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Exception unused3) {
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
            if (gZIPOutputStream != null) {
            }
            if (byteArrayOutputStream != null) {
            }
            return str;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
            if (gZIPOutputStream != null) {
            }
            if (byteArrayOutputStream != null) {
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x006a  */
    public static String uncompress(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        GZIPInputStream gZIPInputStream;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        GZIPInputStream gZIPInputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes(StandardCharsets.ISO_8859_1));
            } catch (Exception unused) {
                byteArrayInputStream = null;
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                byteArrayInputStream = null;
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                throw th;
            }
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            } catch (Exception unused2) {
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                return str;
            } catch (Throwable th3) {
                th = th3;
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                throw th;
            }
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int read = gZIPInputStream.read(bArr);
                    if (read >= 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                        byteArrayOutputStream.close();
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        return byteArrayOutputStream2;
                    }
                }
            } catch (Exception unused3) {
                gZIPInputStream2 = gZIPInputStream;
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                return str;
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream2 = gZIPInputStream;
                if (byteArrayOutputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                if (byteArrayInputStream != null) {
                }
                throw th;
            }
        } catch (Exception unused4) {
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (gZIPInputStream2 != null) {
                gZIPInputStream2.close();
            }
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            return str;
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            byteArrayInputStream = null;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (gZIPInputStream2 != null) {
                gZIPInputStream2.close();
            }
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            throw th;
        }
    }

    public static SpannableString getHighLightText(Context context, String str, String str2, @ColorRes int i) {
        SpannableString spannableString = new SpannableString(str);
        try {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i)), matcher.start(), matcher.end(), 33);
            }
        } catch (Exception unused) {
        }
        return spannableString;
    }

    public static String getCommaSpliceStrByList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append(str);
            sb.append(",");
        }
        if (sb.length() == 0) {
            return "";
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static List<String> getListByCommaSplit(String str) {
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
}

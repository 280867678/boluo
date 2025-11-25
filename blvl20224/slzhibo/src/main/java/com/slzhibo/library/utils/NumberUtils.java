package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.slzhibo.library.SLLiveSDK;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Random;

/* loaded from: classes2.dex */
public class NumberUtils {
    public static String CovertFloat(String str) {
        if (!str.contains(InstructionFileId.DOT)) {
            return str;
        }
        String substring = str.substring(str.length() - 1);
        if (substring.equals("0")) {
            return CovertFloat(str.substring(0, str.length() - 1));
        }
        return substring.equals(InstructionFileId.DOT) ? str.substring(0, str.length() - 1) : str;
    }

    public static double add(double d2, double d3) {
        return new BigDecimal(Double.toString(d2)).add(new BigDecimal(Double.toString(d3))).doubleValue();
    }

    public static long calculateLength(CharSequence charSequence) {
        double d2 = 0.0d;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            char charAt = charSequence.charAt(i2);
            d2 += (charAt <= 0 || charAt >= 127) ? 1.0d : 0.5d;
        }
        return Math.round(d2);
    }

    public static String doubleFormat(double d2) {
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(false);
        return instance.format(d2);
    }

    public static int dp2px(float f2) {
        return (int) ((f2 * SLLiveSDK.getSingleton().getApplication().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String formatDoubleNumberToString(double d2, String str, RoundingMode roundingMode) {
        if (TextUtils.isEmpty(str)) {
            str = "###0.00";
        }
        if (roundingMode == null) {
            roundingMode = RoundingMode.HALF_UP;
        }
        DecimalFormat decimalFormat = new DecimalFormat(str);
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setRoundingMode(roundingMode);
        return decimalFormat.format(d2);
    }

    public static String formatDoubleStr(double d2) {
        return new DecimalFormat("#.00").format(d2);
    }

    public static int formatMillisecond(int i2) {
        return i2 * 1000;
    }

    public static String formatStarNum(long j, boolean z) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j > 10000000) {
            double d2 = j;
            Double.isNaN(d2);
            double d3 = d2 / 1.0E7d;
            DecimalFormat decimalFormat = new DecimalFormat("###0.0");
            if (z) {
                decimalFormat = new DecimalFormat("###0.00");
            }
            decimalFormat.setGroupingUsed(false);
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            return decimalFormat.format(d3) + "千万";
        } else if (j < 10000) {
            return "0";
        } else {
            double d4 = j;
            Double.isNaN(d4);
            double d5 = d4 / 10000.0d;
            DecimalFormat decimalFormat2 = new DecimalFormat("###0.0");
            if (z) {
                decimalFormat2 = new DecimalFormat("###0.00");
            }
            decimalFormat2.setGroupingUsed(false);
            decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
            return CovertFloat(decimalFormat2.format(d5)) + "万";
        }
    }

    public static String formatThreeNumStr(String str) {
        return formatThreeNumStr(string2long(str));
    }

    public static int getIntRandom(int i2) {
        return new Random().nextInt(i2);
    }

    public static String getLimitLengthString(String str, int i2, String str2) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("GBK");
        if (bytes.length <= i2) {
            return str;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (bytes[i4] < 0) {
                i3++;
            }
        }
        if (i3 % 2 == 0) {
            return new String(bytes, 0, i2, "GBK") + str2;
        }
        return new String(bytes, 0, i2 - 1, "GBK") + str2;
    }

    public static int getRandom(int i2, int i3) {
        int abs = Math.abs(i3 - i2);
        if (i2 > i3) {
            i2 = i3;
        }
        return i2 + new Random(System.currentTimeMillis()).nextInt(abs);
    }

    public static double mul(double d2, double d3) {
        return new BigDecimal(Double.toString(d2)).multiply(new BigDecimal(Double.toString(d3))).doubleValue();
    }

    public static String secondsFormat(long j) {
        if (j <= 0) {
            return "";
        }
        int ceil = (int) Math.ceil(((float) j) / 60.0f);
        if (ceil < 60) {
            return ceil + "分钟";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = ceil / 60;
        int i3 = ceil % 60;
        if (i2 < 24) {
            sb.append(i2);
            sb.append("小时");
            if (i3 > 0) {
                sb.append(i3);
                sb.append("分钟");
            }
            return sb.toString();
        }
        int i4 = i2 / 24;
        int i5 = i2 % 24;
        sb.append(i4);
        sb.append("天");
        if (i5 > 0) {
            sb.append(i5);
            sb.append("小时");
        }
        if (i3 > 0) {
            sb.append(i3);
            sb.append("分钟");
        }
        return sb.toString();
    }

    public static double string2Double(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static int string2int(String str) {
        return string2int(str, 0);
    }

    public static long string2long(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static double sub(double d2, double d3) {
        return new BigDecimal(Double.toString(d2)).subtract(new BigDecimal(Double.toString(d3))).doubleValue();
    }

    public static String formatThreeNumStr(long j) {
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(true);
        return instance.format(j);
    }

    public static int string2int(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    public static long string2long(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return j;
        }
    }

    public static String formatThreeNumStr(double d2) {
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(true);
        return instance.format(d2);
    }

    public static String formatStarNum(long j, boolean z, boolean z2) {
        if (j >= 10000) {
            return formatStarNum(j, z);
        }
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(z2);
        if (j > 0 && z) {
            instance.setMinimumFractionDigits(2);
        }
        return instance.format(j);
    }
}

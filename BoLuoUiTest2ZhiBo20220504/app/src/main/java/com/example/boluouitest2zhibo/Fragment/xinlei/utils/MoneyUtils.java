package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/* loaded from: classes10.dex */
public class MoneyUtils {
    private static final String BILLION_UNIT = "b";
    private static final String KILO_UNIT = "k";
    private static final String MILLIONS_UNIT = "m";
    private static final Double KILO = Double.valueOf(1000.0d);
    private static final Double MILLIONS = Double.valueOf(1000000.0d);
    private static final Double BILLION = Double.valueOf(1.0E8d);

    public static String getRealMoney(int i) {
        return i == 0 ? "0.00" : new DecimalFormat("#.00").format(i);
    }

    public static String getRealMoney(double d) {
        return String.format("%.2f", Double.valueOf(d));
    }

    public static String getRealMoneyCent(long j) {
        double d = j;
        Double.isNaN(d);
        return getRealMoney(d / 100.0d);
    }

    public static String getRealMoneyCent(double d) {
        return getRealMoney(d / 100.0d);
    }

    public static String getIntAndDoubleMoney(double d) {
        if (d == 0.0d) {
            return "0.00";
        }
        if (d % 1.0d != 0.0d) {
            return new DecimalFormat("#.00").format(d);
        }
        return ((int) d) + "";
    }

    public static String getIntegerMoney(double d) {
        if (d == 0.0d) {
            return "0";
        }
        if (d % 1.0d != 0.0d) {
            return new DecimalFormat("#").format(d);
        }
        return ((int) d) + "";
    }

    public static String getRealMoneyCorner(long j) {
        if (j % 100 == 0) {
            return getIntegerMoney(j / 100);
        }
        double d = j;
        Double.isNaN(d);
        return getScore(d / 100.0d);
    }

    public static String getRealMoneyCorner(double d) {
        if (d % 100.0d == 0.0d) {
            return getIntegerMoney(d / 100.0d);
        }
        return getScore(d / 100.0d);
    }

    public static String getScore(double d) {
        return d == 0.0d ? "0.0" : String.format("%.1f", Double.valueOf(d));
    }

    public static String getRealIntMoney(double d) {
        return d == 0.0d ? "0" : new DecimalFormat("#").format(d);
    }

    public static int getRealMoney(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getIntMoney(int i) {
        return i / 100;
    }

    public static long getStringToIntMoney(String str) {
        if (str.contains(".") && str.endsWith(".")) {
            str = str.substring(0, str.length() - 1);
        }
        try {
            return new BigDecimal(str).multiply(BigDecimal.valueOf(100L)).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long getStringToLongMoney(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static double getStringToDoubleMoney(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static String amountConversion(double d) {
        String.valueOf(d);
        if (d < KILO.doubleValue()) {
            return getRealMoney(d);
        }
        if (d >= KILO.doubleValue() && d < MILLIONS.doubleValue()) {
            double doubleValue = d / KILO.doubleValue();
            KILO.doubleValue();
            double doubleValue2 = formatNumber(doubleValue, 2, false).doubleValue();
            return zeroFill(doubleValue2) + KILO_UNIT;
        } else if (d >= MILLIONS.doubleValue() && d < BILLION.doubleValue()) {
            double doubleValue3 = d / MILLIONS.doubleValue();
            MILLIONS.doubleValue();
            double doubleValue4 = formatNumber(doubleValue3, 2, false).doubleValue();
            return zeroFill(doubleValue4) + "m";
        } else if (d < BILLION.doubleValue()) {
            return zeroFill(d);
        } else {
            double doubleValue5 = d / BILLION.doubleValue();
            BILLION.doubleValue();
            double doubleValue6 = formatNumber(doubleValue5, 2, false).doubleValue();
            return zeroFill(doubleValue6) + BILLION_UNIT;
        }
    }

    public static String getGoodsNum(int i) {
        if (i < 10000) {
            return String.valueOf(i);
        }
        int i2 = i / 1000;
        StringBuilder sb = new StringBuilder();
        double d = i;
        Double.isNaN(d);
        sb.append(getScore(d / 10000.0d));
        sb.append("w");
        return sb.toString();
    }

    public static Double formatNumber(double d, int i, boolean z) {
        BigDecimal bigDecimal = new BigDecimal(d);
        if (z) {
            return Double.valueOf(bigDecimal.setScale(i, RoundingMode.HALF_UP).doubleValue());
        }
        return Double.valueOf(bigDecimal.setScale(i, RoundingMode.DOWN).doubleValue());
    }

    public static String formatNumberBig2(double d) {
        return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Integer.toString(1)), 2, 1).toString();
    }

    public static Double formatFourNumber(double d) {
        return formatNumber(d, 4, true);
    }

    public static Double formatNumber(double d, int i) {
        return Double.valueOf(new BigDecimal(d).setScale(i, RoundingMode.UP).doubleValue());
    }

    public static Double formatTwoUpNumber(double d) {
        return Double.valueOf(new BigDecimal(d).setScale(2, RoundingMode.UP).doubleValue());
    }

    public static Double formatTwoDownNumber(double d) {
        return Double.valueOf(new BigDecimal(d).setScale(2, RoundingMode.DOWN).doubleValue());
    }

    public static String zeroFill(double d) {
        String valueOf = String.valueOf(d);
        if (valueOf.indexOf(".") < 0) {
            return valueOf + ".00";
        } else if (valueOf.substring(valueOf.indexOf(".") + 1).length() >= 2) {
            return valueOf;
        } else {
            return valueOf + "0";
        }
    }

    public static String keepNumDigits(Double d, int i) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(i);
        decimalFormat.setMinimumFractionDigits(i);
        decimalFormat.setGroupingSize(0);
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        return decimalFormat.format(d);
    }

    public static String getRewardMoney(double d) {
        if (d < 100000.0d) {
            return String.valueOf((int) d);
        }
        return keepNumDigits(Double.valueOf(d / 10000.0d), 1) + "w";
    }

    public static Double sub(double d, double d2) {
        return Double.valueOf(new BigDecimal(Double.toString(d)).subtract(new BigDecimal(Double.toString(d2))).doubleValue());
    }

    public static Double div(double d, double d2) {
        return Double.valueOf(new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), 10, 1).doubleValue());
    }

    public static Double floatToDouble(Float f) {
        return Double.valueOf(Double.parseDouble(f.floatValue() + ""));
    }
}


package com.example.boluouitest2zhibo.Fragment.xinlei.utils;


import android.text.TextUtils;

import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;


/* loaded from: classes10.dex */
public class TimesUtils {
    public static boolean isTimeWithIn(long j, long j2, long j3) {
        return j >= j2 && j <= j3;
    }

    public static boolean isTimeWithIn(int i, int i2) {
        String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
        return isTimeWithIn(System.currentTimeMillis(), getTime(format + "-" + i), getTime(format + "-" + i2) + DateUtils.ONE_HOUR_MILLIONS);
    }

    public static long getTime(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        try {
            Date parse = simpleDateFormat.parse(str);
            Calendar instance = Calendar.getInstance();
            instance.setTime(parse);
            return instance.getTimeInMillis();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static boolean isThisYear(long j) {
        return isThisTime(j, "yyyy");
    }

    public static boolean isThisTime(long j, String str) {
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public static String getHMSTime(long j, String str) {
        return new SimpleDateFormat(str).format(Long.valueOf(j));
    }

    public static String commentTime(long j) {
        if (!isThisYear(j)) {
            return getHMSTime(j, "yyyy-MM-dd");
        }
        return getHMSTime(j, DateUtils.C_DATE_PATTON_DATE_CHINA_10);
    }

    public static long getHMSTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).parse(str).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String getHMSTime(long j) {
        return new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT).format(Long.valueOf(j));
    }

    public static String getYMDTime(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    public static String getEastEightTime(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    public static long getEastEightTimeZone(String str) {
        String str2 = TimeUtils.getHLWTime(System.currentTimeMillis()) + ConstantUtils.PLACEHOLDER_STR_ONE + str + ":00:00";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
        try {
            return simpleDateFormat.parse(str2).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String getMiniteToTime(long j) {
        String str;
        String str2;
        long j2 = j * 1000;
        long j3 = j2 / DateUtils.ONE_HOUR_MILLIONS;
        long j4 = j2 - (DateUtils.ONE_HOUR_MILLIONS * j3);
        long j5 = j4 / 60000;
        long j6 = (j4 - (60000 * j5)) / 1000;
        if (j3 < 10) {
            str = "0" + j3 + ":";
        } else {
            str = j3 + ":";
        }
        if (j5 < 10) {
            str2 = str + "0" + j5 + ":";
        } else {
            str2 = str + j5 + ":";
        }
        if (j6 < 10) {
            return str2 + "0" + j6;
        }
        return str2 + j6;
    }

    public static List<String> getMiniteToTimes(long j) {
        ArrayList arrayList = new ArrayList();
        long j2 = j / DateUtils.ONE_DAY_MILLIONS;
        long j3 = j - (DateUtils.ONE_DAY_MILLIONS * j2);
        long j4 = j3 / DateUtils.ONE_HOUR_MILLIONS;
        long j5 = j3 - (DateUtils.ONE_HOUR_MILLIONS * j4);
        long j6 = j5 / 60000;
        long j7 = (j5 - (60000 * j6)) / 1000;
        if (j2 < 10) {
            arrayList.add("0" + j2);
        } else {
            arrayList.add(j2 + "");
        }
        if (j4 < 10) {
            arrayList.add("0" + j4);
        } else {
            arrayList.add(j4 + "");
        }
        if (j6 < 10) {
            arrayList.add("0" + j6);
        } else {
            arrayList.add(j6 + "");
        }
        if (j7 < 10) {
            arrayList.add("0" + j7);
        } else {
            arrayList.add(j7 + "");
        }
        return arrayList;
    }

    public static List<Integer> getMiniteToTimesInt(long j) {
        ArrayList arrayList = new ArrayList();
        int i = (int) (j / DateUtils.ONE_DAY_MILLIONS);
        long j2 = j - (86400000 * i);
        int i2 = (int) (j2 / DateUtils.ONE_HOUR_MILLIONS);
        long j3 = j2 - (3600000 * i2);
        int i3 = (int) (j3 / 60000);
        arrayList.add(Integer.valueOf(i));
        arrayList.add(Integer.valueOf(i2));
        arrayList.add(Integer.valueOf(i3));
        arrayList.add(Integer.valueOf((int) ((j3 - (60000 * i3)) / 1000)));
        return arrayList;
    }

    public static int differentDays(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        int i = instance.get(6);
        int i2 = instance2.get(6);
        int i3 = instance.get(1);
        int i4 = instance2.get(1);
        if (i3 == i4) {
            return i2 - i;
        }
        int i5 = 0;
        while (i3 < i4) {
            i5 = ((i3 % 4 != 0 || i3 % 100 == 0) && i3 % 400 != 0) ? i5 + 365 : i5 + 366;
            i3++;
        }
        return i5 + (i2 - i);
    }

    public static Date getNextMonday(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(7);
        int i2 = 1;
        if (i != 1) {
            i2 = 9 - i;
        }
        instance.add(5, i2);
        return instance.getTime();
    }

    public static String getNextMonday(long j) {
        return getHMSTime(getNextMonday(new Date(j)).getTime(), "YYYY-MM-dd");
    }

    public static String getWeekOfDate(Date date) {
        String[] strArr = {"日", "一", "二", "三", "四", "五", "六"};
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT+8:00"), Locale.CHINESE);
        instance.setTime(date);
        int i = instance.get(7) - 1;
        if (i < 0) {
            i = 0;
        }
        return strArr[i];
    }

    public static String getWeekOfDate(long j) {
        return getWeekOfDate(new Date(j));
    }

    public static List<Integer> getYears() {
        ArrayList arrayList = new ArrayList();
        int currentYear = getCurrentYear();
        if (2000 != currentYear) {
            for (int i = 0; i <= currentYear - 2000; i++) {
                arrayList.add(Integer.valueOf(2000 + i));
            }
        } else {
            arrayList.add(2000);
        }
        return arrayList;
    }

    public static List<Integer> getMonths(int i) {
        ArrayList arrayList = new ArrayList();
        int currentYear = getCurrentYear();
        int currentMonth = getCurrentMonth();
        if (i != currentYear) {
            currentMonth = 12;
        }
        int i2 = 0;
        while (i2 < currentMonth) {
            i2++;
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    public static List<Integer> getDays(int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        boolean isLeapYear = TimeUtils.isLeapYear(i);
        int currentYear = getCurrentYear();
        int currentMonth = getCurrentMonth();
        int currentDay = getCurrentDay();
        switch (i2) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                i3 = 31;
                break;
            case 2:
                if (!isLeapYear) {
                    i3 = 28;
                    break;
                } else {
                    i3 = 29;
                    break;
                }
            case 4:
            case 6:
            case 9:
            case 11:
            default:
                i3 = 30;
                break;
        }
        if (currentYear == i && currentMonth == i2) {
            i3 = currentDay;
        }
        int i4 = 0;
        while (i4 < i3) {
            i4++;
            arrayList.add(Integer.valueOf(i4));
        }
        return arrayList;
    }

    public static int getCurrentYear() {
        try {
            return Integer.parseInt(getHMSTime(System.currentTimeMillis() - DateUtils.ONE_DAY_MILLIONS, "yyyy"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getCurrentMonth() {
        try {
            return Integer.parseInt(getHMSTime(System.currentTimeMillis() - DateUtils.ONE_DAY_MILLIONS, "MM"));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getCurrentDay() {
        try {
            return Integer.parseInt(getHMSTime(System.currentTimeMillis() - DateUtils.ONE_DAY_MILLIONS, "dd"));
        } catch (Exception unused) {
            return 0;
        }
    }
}


package com.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import com.blankj.utilcode.util.TimeUtils;
//import com.slzhibo.library.R$array;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

public class DateUtils {
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final StringBuilder mFormatBuilder = new StringBuilder();
    private static final Formatter mFormatter = new Formatter(mFormatBuilder, Locale.getDefault());

    public static String stringForTime(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        mFormatBuilder.setLength(0);
        if (j5 > 0) {
            return mFormatter.format("%d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString();
        }
        return mFormatter.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static String millisecond2TimeMinute(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        mFormatBuilder.setLength(0);
        if (j5 > 0) {
            return mFormatter.format("%d'%02d'%02d'", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString();
        }
        return mFormatter.format("%02d'%02d'", Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static String secondToMinutesString(long j) {
        mFormatBuilder.setLength(0);
        return mFormatter.format("%02d:%02d", Long.valueOf(j / 60), Long.valueOf(j % 60)).toString();
    }

    public static String secondToString(long j) {
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        long j4 = j / 3600;
        mFormatBuilder.setLength(0);
        if (j4 > 0) {
            return mFormatter.format("%d:%02d:%02d", Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)).toString();
        }
        return mFormatter.format("%02d:%02d", Long.valueOf(j3), Long.valueOf(j2)).toString();
    }

    public static String getStartLiveTime(String str) {
        long string2long = NumberUtils.string2long(str) * 1000;
        if (string2long == 0) {
            return "";
        }
        return new SimpleDateFormat(DATE_TIME_FORMAT).format(new Date(string2long));
    }

    public static String getCurrentDateTime(String str) {
        return new SimpleDateFormat(str).format(new Date());
    }

    public static String dateToString(Date date, String str) {
        return new SimpleDateFormat(str).format(date);
    }

    public static Date addDay(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(5, i);
        return instance.getTime();
    }

    public static long getDayByMinusDate(Object obj, Object obj2) {
        Date chgObject = chgObject(obj);
        Date chgObject2 = chgObject(obj2);
        return (chgObject2.getTime() - chgObject.getTime()) / 86400000;
    }

    public static Date chgObject(Object obj) {
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            return stringToDate((String) obj);
        }
        return new Date();
    }

    public static Date stringToDate(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat(DATE_FORMAT).parse(str);
        } catch (ParseException unused) {
            return stringToDate(str, "yyyyMMdd");
        }
    }

    public static Date stringToDate(String str, String str2) {
        Date date = new Date();
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return date;
        }
    }

    public static String getClearTime(String str) {
        Calendar instance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATE_TIME_FORMAT);
        instance.add(13, NumberUtils.string2int(str));
        return simpleDateFormat.format(instance.getTime());
    }

    public static String getShortTime(long j) {
        if (j == 0) {
            return "";
        }
        Date date = new Date(j);
        Date date2 = new Date();
        long time = date2.getTime() - date.getTime();
        int calculateDayStatus = calculateDayStatus(date, new Date());
        if (time <= 600000) {
            return SystemUtils.getResString(R.string.fq_just_now);
        }
        if (time < 3600000) {
            return (time / 60000) + SystemUtils.getResString(R.string.fq_minute_ago);
        } else if (calculateDayStatus == 0) {
            return (time / 3600000) + SystemUtils.getResString(R.string.fq_hour_ago);
        } else if (calculateDayStatus == -1) {
            return (time / 3600000) + SystemUtils.getResString(R.string.fq_hour_ago);
        } else if (!isSameYear(date, date2) || calculateDayStatus >= -1) {
            return DateFormat.format("yyyy-MM-dd", date).toString();
        } else {
            return (time / 86400000) + SystemUtils.getResString(R.string.fq_day_ago);
        }
    }

    public static String getLaveMinuteTimeSpan(long j) {
        String str;
        long j2 = j / TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
        long j3 = (j % TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC) / 3600;
        long j4 = (j % 3600) / 60;
        long j5 = j % 60;
        if (j2 > 0) {
            str = j2 + "天";
        } else if (j3 > 0) {
            str = j3 + "小时";
        } else if (j4 > 0) {
            str = j4 + "分钟";
        } else {
            str = j5 + "秒";
        }
        return "剩余" + str;
    }

    public static boolean isSameYear(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(1);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return i == instance2.get(1);
    }

    public static int calculateDayStatus(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i = instance.get(6);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return i - instance2.get(6);
    }

    public static Date formatStr2Date(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str2 == null || str2.equals("")) {
            str2 = "yyyy-MM-dd HH:mm:ss";
        }
        return getSimpleDateFormat(str2).parse(str, new ParsePosition(0));
    }

    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat getSimpleDateFormat(String str) {
        if (str == null) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return new SimpleDateFormat(str);
    }

    public static Calendar getCalendarFormat(String str) {
        Date formatStr2Date = formatStr2Date(str, "yyyy-MM-dd");
        Calendar instance = Calendar.getInstance();
        instance.setTime(formatStr2Date);
        return instance;
    }

    public static String getFriendlyTimeSpanByNow(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM月dd日 HH:mm");
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        String[] stringArray = context.getResources().getStringArray(R.array.fq_date_time_format_tips);
        if (j >= timeInMillis) {
            return String.format(stringArray[0], Long.valueOf(j));
        } else if (j >= timeInMillis - 86400000) {
            return String.format(stringArray[1], Long.valueOf(j));
        } else {
            int i = (j > (timeInMillis - 172800000) ? 1 : (j == (timeInMillis - 172800000) ? 0 : -1));
            if (i >= 0) {
                return String.format(stringArray[2], Long.valueOf(j));
            } else if (i < 0 && j >= timeInMillis - 1471228928) {
                return simpleDateFormat.format(new Date(j));
            } else {
                return String.format(stringArray[3], Long.valueOf(j));
            }
        }
    }

    public static String getFriendlyTimeSpanByNow_2(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        String[] stringArray = context.getResources().getStringArray(R.array.fq_date_time_format_label_tips);
        if (j >= timeInMillis) {
            return stringArray[0];
        }
        if (j >= timeInMillis - 86400000) {
            return stringArray[1];
        }
        if (isSameYear(new Date(timeInMillis), new Date(j))) {
            return new SimpleDateFormat("MM月dd日").format(new Date(j));
        }
        return simpleDateFormat.format(new Date(j));
    }

    public static String formatSecondToDateFormat(long j, String str) {
        return formatMillisecondToDateFormat(j * 1000, str);
    }

    public static String formatSecondToDateFormat(String str, String str2) {
        return formatSecondToDateFormat(NumberUtils.string2long(str), str2);
    }

    public static String formatMillisecondToDateFormat(long j, String str) {
        return TimeUtils.millis2String(j, new SimpleDateFormat(str));
    }

    public static String getTimeStrFromLongSecond(String str, String str2) {
        return formatSecondToDateFormat(str, str2);
    }
}

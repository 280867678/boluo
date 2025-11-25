package com.slzhibo.library.ui.interfaces;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Message;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.one.tomato.entity.Ad;
import com.one.tomato.thirdpart.tomatolive.C0066;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.thirdpart.video.controller.C0067;
import com.one.tomato.thirdpart.video.controller.VideoDownloadController;
import com.one.tomato.thirdpart.video.player.C0068;
import com.one.tomato.thirdpart.video.widget.C0069;
import com.one.tomato.ui.income.IncomeActivity;
import com.one.tomato.ui.income.IncomeAndCashActivity;
import com.one.tomato.ui.income.IncomeCenterActivity;
import com.one.tomato.ui.income.IncomeListFragment;
import com.one.tomato.ui.income.InspectRecordActivity;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.slzhibo.library.ui.interfaces.۠ۤۡۥ  reason: contains not printable characters */
/* loaded from: classes2.dex */
public class C0079 {

    /* renamed from: short  reason: not valid java name */
    private static final short[] f102short = {1125, 2445};

    /* renamed from: ۥۦۧۤ  reason: contains not printable characters */
    public static boolean f103;

    /* renamed from: ۟۟ۡۡۥ  reason: not valid java name and contains not printable characters */
    public static String m2751() {
        if (C0066.m937() > 0) {
            return "ۥ۠ۥ";
        }
        return null;
    }

    /* renamed from: ۟۟ۡۦۨ  reason: not valid java name and contains not printable characters */
    public static String m2752() {
        if (m2780() >= 0) {
            return "view_vertical_line";
        }
        return null;
    }

    /* renamed from: ۟۟ۢۡۡ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m2753(Object obj, boolean z) {
        if (m2780() > 0) {
            return ((StringBuilder) obj).append(z);
        }
        return null;
    }

    /* renamed from: ۟۟ۢۦۨ  reason: not valid java name and contains not printable characters */
    public static String m2754() {
        if (C0066.m937() > 0) {
            return "ۦۤ";
        }
        return null;
    }

    /* renamed from: ۣ۟۟ۢۧ  reason: not valid java name and contains not printable characters */
    public static void m2755(Object obj, boolean z) {
        if (C0068.m1385() <= 0) {
            IncomeActivity.access$setEmptyViewState((IncomeActivity) obj, z);
        }
    }

    /* renamed from: ۣ۟۟ۡۧ  reason: not valid java name and contains not printable characters */
    public static String m2756() {
        if (C0067.m1235() <= 0) {
            return "ۢ۠۠";
        }
        return null;
    }

    /* renamed from: ۟۟ۥ۠ۨ  reason: not valid java name and contains not printable characters */
    public static String m2757() {
        if (C0067.m1235() < 0) {
            return "ۣۢ۟";
        }
        return null;
    }

    /* renamed from: ۟۟ۥۣۡ  reason: not valid java name and contains not printable characters */
    public static String m2758() {
        if (m2780() >= 0) {
            return "ۢ۠ۤ";
        }
        return null;
    }

    /* renamed from: ۟۟ۥۤۧ  reason: not valid java name and contains not printable characters */
    public static String m2759() {
        if (C0067.m1235() < 0) {
            return "ۣۥۣ";
        }
        return null;
    }

    /* renamed from: ۟۟ۦۢۨ  reason: not valid java name and contains not printable characters */
    public static void m2760(Object obj, int i) {
        if (C0067.m1235() < 0) {
            ((ProgressBar) obj).setSecondaryProgress(i);
        }
    }

    /* renamed from: ۟۟ۦۣۧ  reason: not valid java name and contains not printable characters */
    public static int m2761(Object obj) {
        if (m2780() >= 0) {
            return ((SeekBar) obj).getMax();
        }
        return 0;
    }

    /* renamed from: ۟۟ۦۧ  reason: not valid java name and contains not printable characters */
    public static StringBuilder m2762(Object obj, Object obj2) {
        if (C0067.m1235() < 0) {
            return ((StringBuilder) obj).append(obj2);
        }
        return null;
    }

    /* renamed from: ۟۟ۦۧۡ  reason: not valid java name and contains not printable characters */
    public static void m2763(Object obj, Object obj2) {
        if (m2780() >= 0) {
            ((LinearLayout) obj).setOnClickListener((View.OnClickListener) obj2);
        }
        if (C0067.m1235() >= 0) {
            System.out.println(Long.valueOf(C0069.m1608("N8ip")));
        }
    }

    /* renamed from: ۟۟ۧۦۥ  reason: not valid java name and contains not printable characters */
    public static String m2764() {
        if (C0068.m1385() <= 0) {
            return "ۣۢ۠";
        }
        return null;
    }

    /* renamed from: ۟۠۟ۡۨ  reason: not valid java name and contains not printable characters */
    public static String m2765() {
        if (C0067.m1235() <= 0) {
            return "ۣۤ۟";
        }
        return null;
    }

    /* renamed from: ۣ۟۠۟ۧ  reason: not valid java name and contains not printable characters */
    public static String m2766() {
        if (C0068.m1385() < 0) {
            return "ۡۦۥ";
        }
        return null;
    }

    /* renamed from: ۟۠ۡ۠ۡ  reason: not valid java name and contains not printable characters */
    public static String m2767() {
        if (C0066.m937() >= 0) {
            return "۟ۢۡ";
        }
        return null;
    }

    /* renamed from: ۟۠ۢ۠۟  reason: not valid java name and contains not printable characters */
    public static String m2768() {
        if (C0068.m1385() < 0) {
            return "ۤۤۤ";
        }
        return null;
    }

    /* renamed from: ۟۠ۥۣ۟  reason: not valid java name and contains not printable characters */
    public static String m2769() {
        if (C0068.m1385() < 0) {
            return "ۥۣۧ";
        }
        return null;
    }

    /* renamed from: ۟۠ۥۧ۠  reason: not valid java name and contains not printable characters */
    public static String m2770() {
        if (m2780() > 0) {
            return "ۥۥ۟";
        }
        return null;
    }

    /* renamed from: ۟۠ۨ۠۟  reason: not valid java name and contains not printable characters */
    public static String m2771() {
        if (m2780() > 0) {
            return "ۡۤ۠";
        }
        return null;
    }

    /* renamed from: ۟۠ۨۤۢ  reason: not valid java name and contains not printable characters */
    public static String m2772() {
        if (C0066.m937() > 0) {
            return "ۣۢۨ";
        }
        return null;
    }

    /* renamed from: ۟۠ۨۧۧ  reason: not valid java name and contains not printable characters */
    public static String m2773() {
        if (C0067.m1235() < 0) {
            return "۟ۨۥ";
        }
        return null;
    }

    /* renamed from: ۣۣ۟ۡ۠  reason: not valid java name and contains not printable characters */
    public static int m2774(Object obj, int i) {
        if (C0066.m937() > 0) {
            return ((String) obj).indexOf(i);
        }
        return 0;
    }

    /* renamed from: ۟ۡۡۡۦ  reason: not valid java name and contains not printable characters */
    public static String m2775() {
        if (C0068.m1385() < 0) {
            return "ۥ۠ۤ";
        }
        return null;
    }

    /* renamed from: ۟ۡۢۢۡ  reason: not valid java name and contains not printable characters */
    public static String m2776() {
        if (m2780() > 0) {
            return "， json = ";
        }
        return null;
    }

    /* renamed from: ۟ۡۢۦۣ  reason: not valid java name and contains not printable characters */
    public static String m2777() {
        if (C0068.m1385() < 0) {
            return "ۢۨ";
        }
        return null;
    }

    /* renamed from: ۟ۡۢۦۦ  reason: not valid java name and contains not printable characters */
    public static String m2778() {
        if (m2780() > 0) {
            return "点击跳转小程序H5游戏：是否是横屏 = ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۡۧۧ  reason: not valid java name and contains not printable characters */
    public static String m2779() {
        if (C0067.m1235() <= 0) {
            return "true";
        }
        return null;
    }

    /* renamed from: ۟ۡۤۨۢ  reason: not valid java name and contains not printable characters */
    public static int m2780() {
        return 1752518 ^ C0068.m1372((Object) "ۥ۟ۨ");
    }

    /* renamed from: ۟ۡۥۢۢ  reason: not valid java name and contains not printable characters */
    public static ValueAnimator m2781(Object obj, Object obj2) {
        if (m2780() >= 0) {
            return ValueAnimator.ofObject((TypeEvaluator) obj, (Object[]) obj2);
        }
        return null;
    }

    /* renamed from: ۟ۡۦۢۧ  reason: not valid java name and contains not printable characters */
    public static String m2782() {
        if (C0067.m1235() <= 0) {
            return "۟ۦۨ";
        }
        return null;
    }

    /* renamed from: ۟ۡۧۦ  reason: not valid java name and contains not printable characters */
    public static String m2783() {
        if (C0068.m1385() <= 0) {
            return "ۢ۟";
        }
        return null;
    }

    /* renamed from: ۟ۡۧۨ۟  reason: not valid java name and contains not printable characters */
    public static void m2784(Object obj, Object obj2) {
        if (m2780() > 0) {
            ((LinearLayout) obj).startAnimation((Animation) obj2);
        }
        if (C0067.m1235() >= 0) {
            System.out.println(Double.parseDouble(C0067.m1130("cprk6zMpsBnD")));
        }
    }

    /* renamed from: ۟ۡۨ۠ۥ  reason: not valid java name and contains not printable characters */
    public static String m2785() {
        if (C0068.m1385() <= 0) {
            return "statusBarHidden";
        }
        return null;
    }

    /* renamed from: ۟ۡۨۤ۠  reason: not valid java name and contains not printable characters */
    public static int m2786(Object obj) {
        if (C0066.m937() >= 0) {
            return ((Message) obj).what;
        }
        return 0;
    }

    /* renamed from: ۟ۡۨۤۥ  reason: not valid java name and contains not printable characters */
    public static String m2787() {
        if (C0068.m1385() <= 0) {
            return "ۣۢۨ";
        }
        return null;
    }

    /* renamed from: ۟ۢ۟ۢۨ  reason: not valid java name and contains not printable characters */
    public static String m2788() {
        if (C0066.m937() >= 0) {
            return "۟ۨ۟";
        }
        return null;
    }

    /* renamed from: ۟ۢ۠۟ۡ  reason: not valid java name and contains not printable characters */
    public static String m2789() {
        if (C0067.m1235() <= 0) {
            return "ۣۤۡ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۢۢ۟  reason: not valid java name and contains not printable characters */
    public static String m2790() {
        if (m2780() >= 0) {
            return "ۧۨ۟";
        }
        return null;
    }

    /* renamed from: ۟ۢۢ۠ۢ  reason: not valid java name and contains not printable characters */
    public static String m2791(Object obj, int i, int i2, int i3) {
        if (C0066.m937() >= 0) {
            return C0067.m1122((short[]) obj, i, i2, i3);
        }
        return null;
    }

    /* renamed from: ۣ۟ۢۢۨ  reason: not valid java name and contains not printable characters */
    public static String m2792() {
        if (m2780() > 0) {
            return "ۧۨۤ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۢۦۦ  reason: not valid java name and contains not printable characters */
    public static String m2793() {
        if (C0066.m937() >= 0) {
            return "tomato";
        }
        return null;
    }

    /* renamed from: ۟ۢۤ۠ۤ  reason: not valid java name and contains not printable characters */
    public static IncomeListFragment m2794(int i) {
        if (C0067.m1235() <= 0) {
            return IncomeListFragment.getInstance(i);
        }
        return null;
    }

    /* renamed from: ۟ۢۤۢ  reason: not valid java name and contains not printable characters */
    public static String m2795() {
        if (C0068.m1385() <= 0) {
            return "ۥ۠۟";
        }
        return null;
    }

    /* renamed from: ۟ۢۤۨۥ  reason: not valid java name and contains not printable characters */
    public static String m2796() {
        if (C0066.m937() > 0) {
            return "ۨ۟ۦ";
        }
        return null;
    }

    /* renamed from: ۟ۢۥۣۤ  reason: not valid java name and contains not printable characters */
    public static String m2797() {
        if (C0068.m1385() <= 0) {
            return "۟ۤۨ";
        }
        return null;
    }

    /* renamed from: ۟ۢۥۥۥ  reason: not valid java name and contains not printable characters */
    public static String m2798() {
        if (C0066.m937() > 0) {
            return "ۨۤۡ";
        }
        return null;
    }

    /* renamed from: ۟ۢۦۥۨ  reason: not valid java name and contains not printable characters */
    public static String m2799() {
        if (C0066.m937() > 0) {
            return "ۦۧۤ";
        }
        return null;
    }

    /* renamed from: ۟ۢۦۧ۠  reason: not valid java name and contains not printable characters */
    public static boolean m2800(Object obj) {
        if (C0068.m1385() <= 0) {
            return ((Iterator) obj).hasNext();
        }
        return false;
    }

    /* renamed from: ۟ۢۧۢۥ  reason: not valid java name and contains not printable characters */
    public static String m2801() {
        if (m2780() >= 0) {
            return "ۥۦۧ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۢۨ۟  reason: not valid java name and contains not printable characters */
    public static void m2802(Object obj, Object obj2) {
        if (C0068.m1385() < 0) {
            ((InspectRecordActivity.Companion) obj).startActivity((Context) obj2);
        }
    }

    /* renamed from: ۟ۢۨۧ۟  reason: not valid java name and contains not printable characters */
    public static String m2803() {
        if (C0067.m1235() <= 0) {
            return "۠ۦۤ";
        }
        return null;
    }

    /* renamed from: ۣ۟۟۟ۧ  reason: not valid java name and contains not printable characters */
    public static String m2804() {
        if (C0066.m937() > 0) {
            return "ۥۡۢ";
        }
        return null;
    }

    /* renamed from: ۣ۟۟ۤ۟  reason: not valid java name and contains not printable characters */
    public static String m2805() {
        if (m2780() >= 0) {
            return "ۦ۠ۨ";
        }
        return null;
    }

    /* renamed from: ۣ۟۟ۨۡ  reason: not valid java name and contains not printable characters */
    public static void m2806(Object obj) {
        if (C0066.m937() >= 0) {
            ((ValueAnimator) obj).start();
        }
        if (C0067.m1235() >= 0) {
            System.out.println(Double.parseDouble(C0066.m938("gMYvrFZMYpRgkyhrN1vWL")));
        }
    }

    /* renamed from: ۣ۟ۡۡۨ  reason: not valid java name and contains not printable characters */
    public static String m2807() {
        if (C0066.m937() > 0) {
            return "ۢۢ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۡۤۡ  reason: not valid java name and contains not printable characters */
    public static int m2808(Object obj) {
        if (C0067.m1235() <= 0) {
            return ((SeekBar) obj).getProgress();
        }
        return 0;
    }

    /* renamed from: ۣۣ۟ۥۥ  reason: not valid java name and contains not printable characters */
    public static String m2809() {
        if (m2780() >= 0) {
            return "ۥۨۨ";
        }
        return null;
    }

    /* renamed from: ۣۣ۟ۤۡ  reason: not valid java name and contains not printable characters */
    public static String m2810() {
        if (C0067.m1235() <= 0) {
            return "۟۟ۡ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۦۡۢ  reason: not valid java name and contains not printable characters */
    public static String m2811() {
        if (C0067.m1235() < 0) {
            return "ۤۧ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۦۤ  reason: not valid java name and contains not printable characters */
    public static String m2812() {
        if (C0066.m937() >= 0) {
            return "ۣۨ۟";
        }
        return null;
    }

    /* renamed from: ۣ۟ۨۥۦ  reason: not valid java name and contains not printable characters */
    public static String m2813(Object obj, int i, int i2, int i3) {
        if (C0068.m1385() <= 0) {
            return C0068.m1322((short[]) obj, i, i2, i3);
        }
        return null;
    }

    /* renamed from: ۟ۤ۟۠ۡ  reason: not valid java name and contains not printable characters */
    public static String m2814() {
        if (C0066.m937() >= 0) {
            return "ۦۨ";
        }
        return null;
    }

    /* renamed from: ۟ۤ۠ۢۢ  reason: not valid java name and contains not printable characters */
    public static String m2815() {
        if (C0067.m1235() <= 0) {
            return "۟ۦۧ";
        }
        return null;
    }

    /* renamed from: ۟ۤۡۨۨ  reason: not valid java name and contains not printable characters */
    public static String m2816() {
        if (C0068.m1385() <= 0) {
            return "ۢۨۡ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۤۨۤ  reason: not valid java name and contains not printable characters */
    public static void m2817(Object obj) {
        if (m2780() > 0) {
            ((Dialog) obj).show();
        }
    }

    /* renamed from: ۟ۤۧ۟ۤ  reason: not valid java name and contains not printable characters */
    public static String m2818() {
        if (C0066.m937() >= 0) {
            return "۠ۢۦ";
        }
        return null;
    }

    /* renamed from: ۟ۤۨۡ۠  reason: not valid java name and contains not printable characters */
    public static Serializable m2819(Object obj, Object obj2) {
        if (C0068.m1385() <= 0) {
            return ((Bundle) obj).getSerializable((String) obj2);
        }
        return null;
    }

    /* renamed from: ۟ۤۨۦۨ  reason: not valid java name and contains not printable characters */
    public static void m2820(Object obj, int i, float f) {
        if (m2780() > 0) {
            ((TextView) obj).setTextSize(i, f);
        }
        if (m2780() <= 0) {
            System.out.println(Double.valueOf(C0067.m1130("GVAHGPtjDMAeQ8fUm")));
        }
    }

    /* renamed from: ۟ۤۨۨۧ  reason: not valid java name and contains not printable characters */
    public static String m2821() {
        if (C0067.m1235() < 0) {
            return "۠ۨ۠";
        }
        return null;
    }

    /* renamed from: ۟ۥ۟۠ۦ  reason: not valid java name and contains not printable characters */
    public static String m2822() {
        if (C0067.m1235() <= 0) {
            return "ۣ۟۟";
        }
        return null;
    }

    /* renamed from: ۟ۥ۠ۡۦ  reason: not valid java name and contains not printable characters */
    public static String m2823() {
        if (C0066.m937() >= 0) {
            return "ۣۢۡ";
        }
        return null;
    }

    /* renamed from: ۟ۥۣۡ۠  reason: not valid java name and contains not printable characters */
    public static String m2824() {
        if (m2780() >= 0) {
            return "ۦۨۧ";
        }
        return null;
    }

    /* renamed from: ۟ۥۣۢۢ  reason: not valid java name and contains not printable characters */
    public static String m2825() {
        if (C0066.m937() >= 0) {
            return "۠ۤۧ";
        }
        return null;
    }

    /* renamed from: ۟ۥۧۥۥ  reason: not valid java name and contains not printable characters */
    public static String m2826() {
        if (C0067.m1235() <= 0) {
            return "۠۟ۦ";
        }
        return null;
    }

    /* renamed from: ۟ۥۨۥۨ  reason: not valid java name and contains not printable characters */
    public static String m2827() {
        if (m2780() > 0) {
            return "ۣۡۦ";
        }
        return null;
    }

    /* renamed from: ۟ۦۣ۟  reason: not valid java name and contains not printable characters */
    public static String m2828() {
        if (m2780() >= 0) {
            return "ۢ۠";
        }
        return null;
    }

    /* renamed from: ۟ۦ۟ۤ  reason: not valid java name and contains not printable characters */
    public static String m2829() {
        if (m2780() > 0) {
            return "ۡۧ۠";
        }
        return null;
    }

    /* renamed from: ۟ۦ۠ۡ۟  reason: not valid java name and contains not printable characters */
    public static int m2830(Object obj) {
        if (m2780() > 0) {
            return ((LinearLayout) obj).getVisibility();
        }
        return 0;
    }

    /* renamed from: ۟ۦ۠ۥۥ  reason: not valid java name and contains not printable characters */
    public static void m2831(Object obj, Object obj2) {
        if (C0068.m1385() <= 0) {
            ((ImageView) obj).setOnClickListener((View.OnClickListener) obj2);
        }
        if (C0069.m1578() >= 0) {
            System.out.println(Double.valueOf(C0068.m1287("wRN1fNCcxvHxHsTYyNVXRlM")));
        }
    }

    /* renamed from: ۟ۦۢ۠ۢ  reason: not valid java name and contains not printable characters */
    public static String m2832() {
        if (C0068.m1385() <= 0) {
            return "ۦۧۦ";
        }
        return null;
    }

    /* renamed from: ۟ۦۢۢ۟  reason: not valid java name and contains not printable characters */
    public static String m2833() {
        if (m2780() > 0) {
            return "ۣ۠ۦ";
        }
        return null;
    }

    /* renamed from: ۟ۦۣ۟۟  reason: not valid java name and contains not printable characters */
    public static String m2834() {
        if (C0066.m937() > 0) {
            return "۠ۧ";
        }
        return null;
    }

    /* renamed from: ۟ۦۧ۠ۥ  reason: not valid java name and contains not printable characters */
    public static String m2835() {
        if (C0066.m937() >= 0) {
            return "۠ۧۡ";
        }
        return null;
    }

    /* renamed from: ۟ۦۨ۠  reason: not valid java name and contains not printable characters */
    public static String m2836() {
        if (C0067.m1235() < 0) {
            return "ۦۣۤ";
        }
        return null;
    }

    /* renamed from: ۟ۦۨۢۢ  reason: not valid java name and contains not printable characters */
    public static String m2837() {
        if (C0068.m1385() <= 0) {
            return "ۤۥۦ";
        }
        return null;
    }

    /* renamed from: ۟ۦۨۥ۠  reason: not valid java name and contains not printable characters */
    public static String m2838() {
        if (C0066.m937() > 0) {
            return "ۣ۠ۧ";
        }
        return null;
    }

    /* renamed from: ۟ۦۨۦۥ  reason: not valid java name and contains not printable characters */
    public static String m2839() {
        if (C0067.m1235() <= 0) {
            return "ۣۢ۠";
        }
        return null;
    }

    /* renamed from: ۟ۦۨۦۦ  reason: not valid java name and contains not printable characters */
    public static Context m2840(Object obj) {
        if (C0066.m937() > 0) {
            return IncomeCenterActivity.access$getMContext$p((IncomeCenterActivity) obj);
        }
        return null;
    }

    /* renamed from: ۣ۟ۧ۟ۡ  reason: not valid java name and contains not printable characters */
    public static String m2841() {
        if (m2780() > 0) {
            return "ۣ۠ۢ";
        }
        return null;
    }

    /* renamed from: ۟ۧ۠ۦۧ  reason: not valid java name and contains not printable characters */
    public static String m2842() {
        if (C0066.m937() >= 0) {
            return "小程序js传递过来的数据 ： ";
        }
        return null;
    }

    /* renamed from: ۣ۟ۧۡۧ  reason: not valid java name and contains not printable characters */
    public static String m2843() {
        if (m2780() >= 0) {
            return "ۥۣۤ";
        }
        return null;
    }

    /* renamed from: ۟ۧۢ۟ۦ  reason: not valid java name and contains not printable characters */
    public static String m2844() {
        if (C0068.m1385() < 0) {
            return "۠ۧ۟";
        }
        return null;
    }

    /* renamed from: ۣ۟ۧۢۡ  reason: not valid java name and contains not printable characters */
    public static void m2845(Object obj, Object obj2) {
        if (C0066.m937() > 0) {
            ((ValueAnimator) obj).addUpdateListener((ValueAnimator.AnimatorUpdateListener) obj2);
        }
    }

    /* renamed from: ۟ۧۤۤۤ  reason: not valid java name and contains not printable characters */
    public static String m2846() {
        if (C0067.m1235() <= 0) {
            return "ۣۧۦ";
        }
        return null;
    }

    /* renamed from: ۟ۧۥۥ۟  reason: not valid java name and contains not printable characters */
    public static void m2847(Object obj, int i) {
        if (m2780() > 0) {
            ((TextView) obj).setBackgroundResource(i);
        }
        if (C0069.m1578() >= 0) {
            System.out.println(Integer.decode(C0066.m938("VUel4PnTHSTQNUSTaM2aGcOUN")));
        }
    }

    /* renamed from: ۟ۧۥۨ  reason: not valid java name and contains not printable characters */
    public static int m2848(Object obj) {
        if (m2780() >= 0) {
            return ((ArrayList) obj).size();
        }
        return 0;
    }

    /* renamed from: ۟ۧۦۤۨ  reason: not valid java name and contains not printable characters */
    public static void m2849(Object obj, Object obj2) {
        if (C0067.m1235() < 0) {
            ((EditText) obj).addTextChangedListener((TextWatcher) obj2);
        }
    }

    /* renamed from: ۟ۧۧ۟۟  reason: not valid java name and contains not printable characters */
    public static String m2850() {
        if (C0066.m937() >= 0) {
            return "ۣۧۨ";
        }
        return null;
    }

    /* renamed from: ۟ۧۧۡۦ  reason: not valid java name and contains not printable characters */
    public static short[] m2851() {
        if (C0066.m937() > 0) {
            return f102short;
        }
        return null;
    }

    /* renamed from: ۟ۧۧۥۨ  reason: not valid java name and contains not printable characters */
    public static void m2852(Object obj, int i) {
        if (C0068.m1385() <= 0) {
            ((VideoDownloadController) obj).setPlayState(i);
        }
    }

    /* renamed from: ۠۟ۢۢ  reason: not valid java name and contains not printable characters */
    public static String m2853() {
        if (C0068.m1385() < 0) {
            return "ۣۣۦ";
        }
        return null;
    }

    /* renamed from: ۠۠۠  reason: not valid java name and contains not printable characters */
    public static String m2854() {
        if (C0067.m1235() < 0) {
            return "ۦۦۥ";
        }
        return null;
    }

    /* renamed from: ۠ۡۢۥ  reason: not valid java name and contains not printable characters */
    public static String m2855() {
        if (m2780() >= 0) {
            return "ۨۨ";
        }
        return null;
    }

    /* renamed from: ۣ۠۟۠  reason: not valid java name and contains not printable characters */
    public static String m2856() {
        if (C0066.m937() > 0) {
            return "ۢۤۧ";
        }
        return null;
    }

    /* renamed from: ۣ۠۠ۡ  reason: not valid java name and contains not printable characters */
    public static String m2857() {
        if (C0066.m937() > 0) {
            return "ۣۣۧ";
        }
        return null;
    }

    /* renamed from: ۣ۠ۡۨ  reason: not valid java name and contains not printable characters */
    public static String m2858() {
        if (C0066.m937() > 0) {
            return "ۨۢۡ";
        }
        return null;
    }

    /* renamed from: ۠ۤ۟  reason: not valid java name and contains not printable characters */
    public static String m2859() {
        if (m2780() > 0) {
            return "success";
        }
        return null;
    }

    /* renamed from: ۠ۤ۠ۨ  reason: not valid java name and contains not printable characters */
    public static String m2860() {
        if (m2780() > 0) {
            return "ۦۨ۠";
        }
        return null;
    }

    /* renamed from: ۠ۥۥۨ  reason: not valid java name and contains not printable characters */
    public static String m2861() {
        if (C0067.m1235() < 0) {
            return "۠۠ۥ";
        }
        return null;
    }

    /* renamed from: ۠ۥۦ  reason: not valid java name and contains not printable characters */
    public static String m2862() {
        if (C0067.m1235() <= 0) {
            return "ۥ";
        }
        return null;
    }

    /* renamed from: ۠ۦۣۤ  reason: not valid java name and contains not printable characters */
    public static String m2863() {
        if (C0066.m937() >= 0) {
            return "۠ۢۧ";
        }
        return null;
    }

    /* renamed from: ۠ۧۤ  reason: not valid java name and contains not printable characters */
    public static String m2864() {
        if (m2780() > 0) {
            return "۠۠ۨ";
        }
        return null;
    }

    /* renamed from: ۠ۨۧ۟  reason: not valid java name and contains not printable characters */
    public static String m2865() {
        if (m2780() > 0) {
            return "ۡۡۡ";
        }
        return null;
    }

    /* renamed from: ۡ۟ۤۤ  reason: not valid java name and contains not printable characters */
    public static String m2866(Object obj) {
        if (C0068.m1385() < 0) {
            return ((String) obj).trim();
        }
        return null;
    }

    /* renamed from: ۡ۠ۥۤ  reason: not valid java name and contains not printable characters */
    public static String m2867() {
        if (C0067.m1235() < 0) {
            return "ۦۨۨ";
        }
        return null;
    }

    /* renamed from: ۡۡۥۨ  reason: not valid java name and contains not printable characters */
    public static String m2868() {
        if (m2780() > 0) {
            return "ۧۤ";
        }
        return null;
    }

    /* renamed from: ۣۣۡۨ  reason: not valid java name and contains not printable characters */
    public static String m2869() {
        if (C0066.m937() > 0) {
            return "ۤۡۡ";
        }
        return null;
    }

    /* renamed from: ۣۡۦۦ  reason: not valid java name and contains not printable characters */
    public static String m2870(Object obj, Object obj2) {
        if (C0066.m937() >= 0) {
            return URLEncoder.encode((String) obj, (String) obj2);
        }
        return null;
    }

    /* renamed from: ۡۤۦۣ  reason: not valid java name and contains not printable characters */
    public static String m2871() {
        if (m2780() >= 0) {
            return "ۨۢ۟";
        }
        return null;
    }

    /* renamed from: ۡۥ۟ۢ  reason: not valid java name and contains not printable characters */
    public static String m2872() {
        if (m2780() > 0) {
            return "ۢۥۡ";
        }
        return null;
    }

    /* renamed from: ۡۥ۠ۤ  reason: not valid java name and contains not printable characters */
    public static String m2873() {
        if (m2780() >= 0) {
            return "ۧۢۥ";
        }
        return null;
    }

    /* renamed from: ۡۧ۠ۨ  reason: not valid java name and contains not printable characters */
    public static String m2874() {
        if (m2780() >= 0) {
            return "ۣۡۦ";
        }
        return null;
    }

    /* renamed from: ۡۨۢۦ  reason: not valid java name and contains not printable characters */
    public static String m2875() {
        if (C0068.m1385() <= 0) {
            return "۟ۧ۟";
        }
        return null;
    }

    /* renamed from: ۡۨۥ۟  reason: not valid java name and contains not printable characters */
    public static String m2876() {
        if (C0066.m937() > 0) {
            return "ۣۣۧ";
        }
        return null;
    }

    /* renamed from: ۡۨۨۨ  reason: not valid java name and contains not printable characters */
    public static String m2877() {
        if (m2780() >= 0) {
            return "tv_purse_tip";
        }
        return null;
    }

    /* renamed from: ۢ۟ۢ  reason: not valid java name and contains not printable characters */
    public static float m2878(Object obj) {
        if (m2780() > 0) {
            return ((MotionEvent) obj).getX();
        }
        return 0.0f;
    }

    /* renamed from: ۢ۟ۥۦ  reason: not valid java name and contains not printable characters */
    public static void m2879(Object obj, Object obj2) {
        if (m2780() > 0) {
            ((TomatoLiveSDKUtils) obj).loadOperationActivityDialog((Context) obj2);
        }
    }

    /* renamed from: ۢ۟ۧ۟  reason: not valid java name and contains not printable characters */
    public static String m2880() {
        if (C0067.m1235() <= 0) {
            return "ۦۤۦ";
        }
        return null;
    }

    /* renamed from: ۣۢ۠ۡ  reason: not valid java name and contains not printable characters */
    public static String m2881() {
        if (C0068.m1385() < 0) {
            return "ۦۢۢ";
        }
        return null;
    }

    /* renamed from: ۢ۠ۢۧ  reason: not valid java name and contains not printable characters */
    public static String m2882(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }

    /* renamed from: ۢ۠ۦۢ  reason: not valid java name and contains not printable characters */
    public static String m2883() {
        if (C0068.m1385() <= 0) {
            return "ۧۤۥ";
        }
        return null;
    }

    /* renamed from: ۢ۠ۦۥ  reason: not valid java name and contains not printable characters */
    public static String m2884() {
        if (C0067.m1235() <= 0) {
            return "ۣ۠ۦ";
        }
        return null;
    }

    /* renamed from: ۢۡ۠ۧ  reason: not valid java name and contains not printable characters */
    public static String m2885() {
        if (C0067.m1235() <= 0) {
            return "ۤۡۦ";
        }
        return null;
    }

    /* renamed from: ۢۤۧ۠  reason: not valid java name and contains not printable characters */
    public static void m2886(Object obj, int i) {
        if (C0068.m1385() < 0) {
            ((TextView) obj).setTextColor(i);
        }
    }

    /* renamed from: ۢۥۣۡ  reason: not valid java name and contains not printable characters */
    public static String m2887() {
        if (C0066.m937() >= 0) {
            return "ۡۦ";
        }
        return null;
    }

    /* renamed from: ۢۥۥ  reason: not valid java name and contains not printable characters */
    public static void m2888(Object obj, int i) {
        if (C0066.m937() > 0) {
            IncomeAndCashActivity.startActivity((Context) obj, i);
        }
        if (C0068.m1385() >= 0) {
            System.out.println(Double.parseDouble(m2913("AQ09j9")));
        }
    }

    /* renamed from: ۢۦ۟ۧ  reason: not valid java name and contains not printable characters */
    public static String m2889() {
        if (C0068.m1385() <= 0) {
            return "ۡ۟ۨ";
        }
        return null;
    }

    /* renamed from: ۢۦۥۡ  reason: not valid java name and contains not printable characters */
    public static String m2890() {
        if (C0066.m937() >= 0) {
            return "ۢۡۡ";
        }
        return null;
    }

    /* renamed from: ۢۧۥ  reason: not valid java name and contains not printable characters */
    public static String m2891() {
        if (C0067.m1235() <= 0) {
            return "ۡ۠ۤ";
        }
        return null;
    }

    /* renamed from: ۢۨ۠۠  reason: not valid java name and contains not printable characters */
    public static String m2892() {
        if (C0067.m1235() < 0) {
            return "ۢۢۤ";
        }
        return null;
    }

    /* renamed from: ۣۣۡۧ  reason: not valid java name and contains not printable characters */
    public static String m2893() {
        if (C0066.m937() > 0) {
            return "۠ۦ۠";
        }
        return null;
    }

    /* renamed from: ۣۤۢ۠  reason: not valid java name and contains not printable characters */
    public static String m2894() {
        if (C0067.m1235() < 0) {
            return "ۥۡۦ";
        }
        return null;
    }

    /* renamed from: ۣۥۧۦ  reason: not valid java name and contains not printable characters */
    public static String m2895() {
        if (C0066.m937() > 0) {
            return "ۣۤ۟";
        }
        return null;
    }

    /* renamed from: ۣۦۦ۠  reason: not valid java name and contains not printable characters */
    public static String m2896() {
        if (C0067.m1235() < 0) {
            return "ۢۦۥ";
        }
        return null;
    }

    /* renamed from: ۣۦۧۧ  reason: not valid java name and contains not printable characters */
    public static String m2897() {
        if (C0068.m1385() <= 0) {
            return "ۣۡۥ";
        }
        return null;
    }

    /* renamed from: ۣۧ۠۠  reason: not valid java name and contains not printable characters */
    public static Intent m2898(Object obj, Object obj2, boolean z) {
        if (C0067.m1235() < 0) {
            return ((Intent) obj).putExtra((String) obj2, z);
        }
        return null;
    }

    /* renamed from: ۣۣۨ۟  reason: not valid java name and contains not printable characters */
    public static int m2899(Object obj) {
        if (C0068.m1385() < 0) {
            return C0068.m1372(obj);
        }
        return 0;
    }

    /* renamed from: ۣۤ۟ۦ  reason: not valid java name and contains not printable characters */
    public static StringBuffer m2900(Object obj, Object obj2) {
        if (C0066.m937() > 0) {
            return ((StringBuffer) obj).append((String) obj2);
        }
        return null;
    }

    /* renamed from: ۤۡۨ۠  reason: not valid java name and contains not printable characters */
    public static String m2901() {
        if (C0068.m1385() < 0) {
            return "ۦ۠۟";
        }
        return null;
    }

    /* renamed from: ۣۤۤۦ  reason: not valid java name and contains not printable characters */
    public static String m2902() {
        if (C0067.m1235() < 0) {
            return "ۥ۟ۦ";
        }
        return null;
    }

    /* renamed from: ۤۤۧۧ  reason: not valid java name and contains not printable characters */
    public static String m2903() {
        if (C0067.m1235() < 0) {
            return "ۥ۠ۧ";
        }
        return null;
    }

    /* renamed from: ۤۦ۟ۨ  reason: not valid java name and contains not printable characters */
    public static Boolean m2904(boolean z) {
        if (C0068.m1385() < 0) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* renamed from: ۤۦۣۥ  reason: not valid java name and contains not printable characters */
    public static String m2905() {
        if (C0067.m1235() < 0) {
            return "ۡۤ۟";
        }
        return null;
    }

    /* renamed from: ۤۧۥۤ  reason: not valid java name and contains not printable characters */
    public static String m2906() {
        if (m2780() > 0) {
            return "ۧۦۥ";
        }
        return null;
    }

    /* renamed from: ۤۨۦۨ  reason: not valid java name and contains not printable characters */
    public static String m2907() {
        if (C0068.m1385() <= 0) {
            return "ۣۤۤ";
        }
        return null;
    }

    /* renamed from: ۥ۟ۢۨ  reason: contains not printable characters */
    public static String m2908() {
        if (C0067.m1235() <= 0) {
            return Ad.TYPE_START;
        }
        return null;
    }

    /* renamed from: ۥۡ  reason: contains not printable characters */
    public static String m2909() {
        if (C0068.m1385() < 0) {
            return "ۢۢ۟";
        }
        return null;
    }

    /* renamed from: ۥۡۥۡ  reason: contains not printable characters */
    public static String m2910(Object obj) {
        if (C0066.m937() >= 0) {
            return ((Class) obj).getName();
        }
        return null;
    }

    /* renamed from: ۥۡۦۥ  reason: contains not printable characters */
    public static String m2911() {
        if (C0066.m937() >= 0) {
            return IncomeActivity.access$getINTENT_ACCOUNT_TYPE$cp();
        }
        return null;
    }

    /* renamed from: ۥۣۥۢ  reason: contains not printable characters */
    public static String m2912() {
        if (C0068.m1385() < 0) {
            return "ۤۤۡ";
        }
        return null;
    }

    /* renamed from: ۥۤۢۧ  reason: contains not printable characters */
    public static String m2913(String str) {
        String str2 = C0068.m1297();
        String str3 = C0068.m1297();
        for (int i = 0; i < 15; i++) {
            str2 = m2939(m2900(m2900(new StringBuffer(), str2), C0067.m1248(i)));
            str3 = m2939(C0069.m1650(m2900(new StringBuffer(), str3), ((int) (C0067.m1175() * 10)) ^ i));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(C0067.m1212(str) / 2);
        for (int i2 = 0; i2 < C0067.m1212(str); i2 += 2) {
            C0068.m1462(byteArrayOutputStream, (m2774(str2, C0067.m1093(str, i2)) << 4) | m2774(str2, C0067.m1093(str, i2 + 1)));
        }
        byte[] bArr = C0068.m1378(byteArrayOutputStream);
        String str4 = m2791(m2851(), 1752642 ^ m2899(C0067.m1161()), 1746818 ^ m2899(C0068.m1409()), m2899(m2874()) ^ 1747712);
        while (C0067.m1212(str4) > 0) {
            str4 = C0068.m1297();
            if (C0067.m1212(str4) == 0) {
                str4 = m2813(m2851(), 1752679 ^ m2899(m2801()), 1751492 ^ m2899(C0069.m1663()), m2899(C0069.m1512()) ^ 1756137);
            }
        }
        int i3 = C0067.m1212(str4);
        int i4 = C0067.m1212(str3);
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) (bArr[i5] ^ C0067.m1093(str3, i5 % i4));
        }
        for (int i6 = 0; i6 < bArr.length; i6 = C0067.m1212(C0068.m1297()) + 1) {
        }
        return new String(bArr);
    }

    /* renamed from: ۥۥ۟ۨ  reason: contains not printable characters */
    public static String m2914() {
        if (C0067.m1235() <= 0) {
            return "ۡۡ۟";
        }
        return null;
    }

    /* renamed from: ۥۦ۟ۨ  reason: contains not printable characters */
    public static Object m2915(Object obj, int i) {
        if (m2780() >= 0) {
            return ((List) obj).get(i);
        }
        return null;
    }

    /* renamed from: ۥۦۡ۟  reason: contains not printable characters */
    public static String m2916() {
        if (m2780() > 0) {
            return "ۡ۠ۡ";
        }
        return null;
    }

    /* renamed from: ۥۦۣۡ  reason: contains not printable characters */
    public static int m2917(Object obj) {
        if (C0068.m1385() <= 0) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* renamed from: ۥۨۢۦ  reason: contains not printable characters */
    public static JSONArray m2918(Object obj, Object obj2) {
        if (C0066.m937() >= 0) {
            return ((JSONArray) obj).put(obj2);
        }
        return null;
    }

    /* renamed from: ۦ۠۠  reason: contains not printable characters */
    public static String m2919() {
        if (m2780() >= 0) {
            return "ۢۤ۠";
        }
        return null;
    }

    /* renamed from: ۦۣ۠۠  reason: contains not printable characters */
    public static String m2920() {
        if (C0067.m1235() <= 0) {
            return "ۢۦ";
        }
        return null;
    }

    /* renamed from: ۦ۠ۦۣ  reason: contains not printable characters */
    public static String m2921() {
        if (C0067.m1235() <= 0) {
            return "ۨۦ";
        }
        return null;
    }

    /* renamed from: ۦۡۧۦ  reason: contains not printable characters */
    public static String m2922() {
        if (C0068.m1385() < 0) {
            return "width";
        }
        return null;
    }

    /* renamed from: ۦۢۨۢ  reason: contains not printable characters */
    public static String m2923() {
        if (m2780() >= 0) {
            return "ۢۥۣ";
        }
        return null;
    }

    /* renamed from: ۦۣۣۨ  reason: contains not printable characters */
    public static String m2924() {
        if (C0068.m1385() <= 0) {
            return "۠ۥۡ";
        }
        return null;
    }

    /* renamed from: ۦۣۤ۠  reason: contains not printable characters */
    public static String m2925() {
        if (C0068.m1385() <= 0) {
            return "传递给直播的游戏数据：null";
        }
        return null;
    }

    /* renamed from: ۦۥۧۧ  reason: contains not printable characters */
    public static String m2926() {
        if (C0068.m1385() < 0) {
            return "ۤۥۨ";
        }
        return null;
    }

    /* renamed from: ۦۥۨۥ  reason: contains not printable characters */
    public static StringBuilder m2927(Object obj, double d) {
        if (C0068.m1385() <= 0) {
            return ((StringBuilder) obj).append(d);
        }
        return null;
    }

    /* renamed from: ۧ۟  reason: not valid java name and contains not printable characters */
    public static String m2928() {
        if (C0068.m1385() <= 0) {
            return "ۧۤۦ";
        }
        return null;
    }

    /* renamed from: ۧۡ۟ۢ  reason: not valid java name and contains not printable characters */
    public static String m2929() {
        if (C0068.m1385() <= 0) {
            return "۠ۦۥ";
        }
        return null;
    }

    /* renamed from: ۣۧۡۢ  reason: not valid java name and contains not printable characters */
    public static String m2930() {
        if (C0066.m937() > 0) {
            return "ۣۣۥ";
        }
        return null;
    }

    /* renamed from: ۣۧۤۢ  reason: not valid java name and contains not printable characters */
    public static String m2931() {
        if (C0066.m937() > 0) {
            return "۠ۧۢ";
        }
        return null;
    }

    /* renamed from: ۧۥۡۦ  reason: not valid java name and contains not printable characters */
    public static String m2932() {
        if (C0066.m937() > 0) {
            return "ۣۡ۟";
        }
        return null;
    }

    /* renamed from: ۧۧۨۦ  reason: not valid java name and contains not printable characters */
    public static String m2933(Object obj) {
        if (C0066.m937() >= 0) {
            return ((IncomeActivity.Companion) obj).getINTENT_ACCOUNT_TYPE();
        }
        return null;
    }

    /* renamed from: ۧۨۢۦ  reason: not valid java name and contains not printable characters */
    public static Double m2934(double d) {
        if (C0067.m1235() <= 0) {
            return Double.valueOf(d);
        }
        return null;
    }

    /* renamed from: ۨ۟ۦ۠  reason: not valid java name and contains not printable characters */
    public static String m2935() {
        if (C0066.m937() >= 0) {
            return "ۢۦۤ";
        }
        return null;
    }

    /* renamed from: ۨ۟ۧۨ  reason: not valid java name and contains not printable characters */
    public static String m2936() {
        if (C0068.m1385() <= 0) {
            return "ۤۢۢ";
        }
        return null;
    }

    /* renamed from: ۨ۠ۢ۟  reason: not valid java name and contains not printable characters */
    public static void m2937(Object obj) {
        if (C0066.m937() >= 0) {
            ((TomatoLiveSDKUtils) obj).updateGameChannel();
        }
        if (C0066.m937() <= 0) {
            System.out.println(Integer.parseInt(C0068.m1287("oNwUHKkC6YzMUqyQ")));
        }
    }

    /* renamed from: ۨۡۨۦ  reason: not valid java name and contains not printable characters */
    public static float m2938(Object obj) {
        if (C0068.m1385() <= 0) {
            return ((PointF) obj).x;
        }
        return 0.0f;
    }

    /* renamed from: ۣۣۨۢ  reason: not valid java name and contains not printable characters */
    public static String m2939(Object obj) {
        if (m2780() >= 0) {
            return ((StringBuffer) obj).toString();
        }
        return null;
    }

    /* renamed from: ۨۢۧ۟  reason: not valid java name and contains not printable characters */
    public static String m2940() {
        if (C0067.m1235() <= 0) {
            return "ۣ۟ۡ";
        }
        return null;
    }

    /* renamed from: ۣۨۦۡ  reason: not valid java name and contains not printable characters */
    public static String m2941() {
        if (C0066.m937() >= 0) {
            return "ۣۢۡ";
        }
        return null;
    }

    /* renamed from: ۣۨۧ  reason: not valid java name and contains not printable characters */
    public static String m2942() {
        if (C0068.m1385() < 0) {
            return "type";
        }
        return null;
    }

    /* renamed from: ۨۥۦۦ  reason: not valid java name and contains not printable characters */
    public static String m2943() {
        if (C0068.m1385() <= 0) {
            return "ۥۧ";
        }
        return null;
    }

    /* renamed from: ۨۦ۠ۦ  reason: not valid java name and contains not printable characters */
    public static String m2944(Object obj) {
        if (C0067.m1235() <= 0) {
            return ((JSONArray) obj).toString();
        }
        return null;
    }

    /* renamed from: ۨۦۦ۟  reason: not valid java name and contains not printable characters */
    public static boolean m2945(Object obj) {
        if (C0066.m937() >= 0) {
            return ((Activity) obj).isDestroyed();
        }
        return false;
    }

    /* renamed from: ۣۨۨ۠  reason: not valid java name and contains not printable characters */
    public static String m2946() {
        if (C0066.m937() > 0) {
            return "ۦۤ۠";
        }
        return null;
    }

    /* renamed from: ۨۨۥۣ  reason: not valid java name and contains not printable characters */
    public static String m2947() {
        if (m2780() > 0) {
            return "۠ۤ۟";
        }
        return null;
    }
}

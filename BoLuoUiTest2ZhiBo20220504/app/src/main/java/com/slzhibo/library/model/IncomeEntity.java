package com.slzhibo.library.model;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;

import java.io.Serializable;

import p067e.blankj.utilcode.util.TimeUtils;
import p067e.slzhibo.library.download.GiftDownLoadManager;
import p067e.slzhibo.library.utils.C5970b0;

/* loaded from: classes2.dex */
public abstract class IncomeEntity implements Serializable {
    public String anchorIncomePrice = "0";
    public String price = "0";

    public String formatNickName(String str) {
        return C5970b0.m1622a(str, 5);
    }

    public String formatRecordTime(Context context, boolean z) {
        return TimeUtils.m10214c(Long.parseLong(getRecordTime()) * 1000);
    }

    public abstract String getCount(boolean z);

    public abstract Spanned getFirstLine(Context context, boolean z);

    public Spanned getHtmlSpanned(String str) {
        return Html.fromHtml(str);
    }

    public abstract int getIconImg();

    public abstract String getImgUrl();

    public String getLocalIcon(String str, int i) {
        return i == 1 ? GiftDownLoadManager.m4388g().m4397c(str) : "";
    }

    public String getNobleExtraText(Context context, boolean z) {
        return "";
    }

    public String getPropExtraText(Context context, boolean z) {
        return "";
    }

    public abstract String getRecordTime();

    public boolean hasNobleExtraText(boolean z) {
        return false;
    }

    public Spanned getHtmlSpanned(Context context, int i, Object... objArr) {
        return Html.fromHtml(context.getString(i, objArr));
    }
}

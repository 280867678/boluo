package com.slzhibo.library.model;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import e.b.a.b.r;
import e.t.a.f.k;
import e.t.a.i.b0;
import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class IncomeEntity implements Serializable {
    public String anchorIncomePrice = "0";
    public String price = "0";

    public String formatNickName(String str) {
        return b0.a(str, 5);
    }

    public String formatRecordTime(Context context, boolean z) {
        return r.c(Long.parseLong(getRecordTime()) * 1000);
    }

    public abstract String getCount(boolean z);

    public abstract Spanned getFirstLine(Context context, boolean z);

    public Spanned getHtmlSpanned(String str) {
        return Html.fromHtml(str);
    }

    public abstract int getIconImg();

    public abstract String getImgUrl();

    public String getLocalIcon(String str, int i2) {
        return i2 == 1 ? k.g().c(str) : "";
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

    public Spanned getHtmlSpanned(Context context, int i2, Object... objArr) {
        return Html.fromHtml(context.getString(i2, objArr));
    }
}

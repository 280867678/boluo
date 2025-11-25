package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import e.t.a.h.f.k.u.e.c.a.b;

/* loaded from: classes2.dex */
public class SimplePagerTitleView extends TextView implements b {

    /* renamed from: b  reason: collision with root package name */
    public int f5306b;

    /* renamed from: c  reason: collision with root package name */
    public int f5307c;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        a(context);
    }

    public void a(int i2, int i3, float f2, boolean z) {
    }

    public final void a(Context context) {
        setGravity(17);
        int a2 = e.t.a.h.f.k.u.e.b.a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public void b(int i2, int i3) {
        setTextColor(this.f5306b);
    }

    public void b(int i2, int i3, float f2, boolean z) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentLeft() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            str = "";
            for (String str2 : getText().toString().split("\\n")) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentRight() {
        String str;
        String[] split;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            str = "";
            for (String str2 : getText().toString().split("\\n")) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f5307c;
    }

    public int getSelectedColor() {
        return this.f5306b;
    }

    public void setNormalColor(int i2) {
        this.f5307c = i2;
    }

    public void setSelectedColor(int i2) {
        this.f5306b = i2;
    }

    public void a(int i2, int i3) {
        setTextColor(this.f5307c);
    }
}

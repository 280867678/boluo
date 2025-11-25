package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

/* loaded from: classes2.dex */
public class UserGradeView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3976b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3977c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3978d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3979e;

    public UserGradeView(Context context) {
        this(context, null);
    }

    private void setTextViewDrawable(@DrawableRes int i2) {
        this.f3977c.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.f3976b, i2), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public final void a() {
        RelativeLayout.inflate(this.f3976b, R$layout.fq_layout_user_grade, this);
        this.f3977c = (TextView) findViewById(R$id.tv_grade);
        AppUtils.formatTvNumTypeface(this.f3976b, this.f3977c, "");
    }

    public UserGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3978d = false;
        this.f3979e = false;
        this.f3976b = context;
        a();
    }

    public void a(String str) {
        a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    public void a(String str, boolean z) {
        this.f3978d = z;
        a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    public void a(int i2) {
        this.f3977c.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(this.f3978d, i2));
        setTextViewDrawable(AppUtils.getUserGradeIconResource(this.f3979e, i2));
        this.f3977c.setText(String.valueOf(i2));
    }
}

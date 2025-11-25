package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

/* loaded from: classes2.dex */
public class AnchorGradeView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public final Context f3671b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3672c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3673d;

    public AnchorGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3671b = context;
        a();
    }

    public final void a() {
        RelativeLayout.inflate(this.f3671b, R$layout.fq_layout_anchor_grade, this);
        this.f3672c = (TextView) findViewById(R$id.tv_grade);
        this.f3673d = (ImageView) findViewById(R$id.iv_grade);
        AppUtils.formatTvNumTypeface(this.f3671b, this.f3672c, "");
    }

    public void a(String str) {
        a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    public void a(int i2) {
        switch (AppUtils.getAnchorGradeInterval(i2)) {
            case 1:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_1);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_1);
                return;
            case 2:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_2);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_2);
                return;
            case 3:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_3);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_3);
                return;
            case 4:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_4);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_4);
                return;
            case 5:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_5);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_5);
                return;
            case 6:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_6);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_6);
                return;
            default:
                this.f3672c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_1);
                this.f3672c.setText(String.valueOf(i2));
                this.f3673d.setImageResource(R$drawable.fq_ic_grade_anchor_1);
                return;
        }
    }
}

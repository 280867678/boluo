package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;

/* loaded from: classes2.dex */
public class UserNickNameGradeView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3980b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3981c;

    /* renamed from: d  reason: collision with root package name */
    public UserGradeView f3982d;

    /* renamed from: e  reason: collision with root package name */
    public AnchorGradeView f3983e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f3984f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f3985g;

    public UserNickNameGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3980b = context;
        a();
    }

    public final void a() {
        LinearLayout.inflate(this.f3980b, R$layout.fq_layout_user_nickname_grade, this);
        this.f3981c = (TextView) findViewById(R$id.tv_nick_name);
        this.f3982d = (UserGradeView) findViewById(R$id.grade_view);
        this.f3983e = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f3984f = (ImageView) findViewById(R$id.iv_gender);
        this.f3985g = (ImageView) findViewById(R$id.iv_badge);
    }

    public void b(String str, @ColorRes int i2, String str2, String str3, int i3) {
        this.f3981c.setTextColor(ContextCompat.getColor(this.f3980b, i2));
        this.f3985g.setVisibility(AppUtils.isNobilityUser(i3) ? 0 : 8);
        this.f3985g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i3));
        b(str, str2, str3);
    }

    public void b(String str, String str2, String str3) {
        this.f3982d.setVisibility(0);
        this.f3983e.setVisibility(8);
        this.f3981c.setText(AppUtils.formatUserNickName(str));
        if (AppUtils.getGenderRes(str2) != -1) {
            this.f3984f.setImageResource(AppUtils.getGenderRes(str2));
        }
        this.f3982d.a(str3);
    }

    public void a(String str, @ColorRes int i2, String str2, String str3) {
        b(str, i2, str2, str3, -1);
    }

    public void a(String str, @ColorRes int i2, String str2, String str3, int i3) {
        this.f3981c.setTextColor(ContextCompat.getColor(this.f3980b, i2));
        this.f3985g.setVisibility(AppUtils.isNobilityUser(i3) ? 0 : 8);
        this.f3985g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i3));
        a(str, str2, str3);
    }

    public void a(String str, String str2, String str3) {
        this.f3982d.setVisibility(8);
        this.f3983e.setVisibility(0);
        this.f3981c.setText(AppUtils.formatUserNickName(str));
        if (AppUtils.getGenderRes(str2) != -1) {
            this.f3984f.setImageResource(AppUtils.getGenderRes(str2));
        }
        this.f3983e.a(str3);
    }

    public void a(SpannableString spannableString, String str, String str2, int i2) {
        int i3 = 8;
        this.f3982d.setVisibility(8);
        ImageView imageView = this.f3985g;
        if (AppUtils.isNobilityUser(i2)) {
            i3 = 0;
        }
        imageView.setVisibility(i3);
        this.f3985g.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(i2));
        this.f3983e.setVisibility(0);
        this.f3981c.setText(spannableString);
        if (AppUtils.getGenderRes(str) != -1) {
            this.f3984f.setImageResource(AppUtils.getGenderRes(str));
        }
        this.f3983e.a(str2);
    }
}

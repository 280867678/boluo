package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;

/* loaded from: classes2.dex */
public class NobilityOpenHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4788b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4789c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4790d;

    public NobilityOpenHeadView(Context context) {
        super(context);
        a(context);
    }

    public final int a(int i2) {
        switch (i2) {
            case 1:
                return 5;
            case 2:
            case 3:
                return 6;
            case 4:
                return 8;
            case 5:
                return 9;
            case 6:
                return 10;
            case 7:
                return 14;
            default:
                return 5;
        }
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_nobility_open, this);
        this.f4788b = (ImageView) findViewById(R$id.iv_badge);
        this.f4789c = (TextView) findViewById(R$id.tv_badge_name);
        this.f4790d = (TextView) findViewById(R$id.tv_privilege_count);
    }

    @ColorRes
    public final int b(int i2) {
        switch (i2) {
            case 1:
                return R$color.fq_nobility_badge_1;
            case 2:
                return R$color.fq_nobility_badge_2;
            case 3:
                return R$color.fq_nobility_badge_3;
            case 4:
                return R$color.fq_nobility_badge_4;
            case 5:
                return R$color.fq_nobility_badge_5;
            case 6:
                return R$color.fq_nobility_badge_6;
            case 7:
                return R$color.fq_nobility_badge_7;
            default:
                return R$color.fq_nobility_badge_1;
        }
    }

    public void c(int i2) {
        this.f4788b.setImageResource(AppUtils.getNobilityBadgeDrawableRes(i2));
        this.f4789c.setText(getContext().getString(R$string.fq_nobility_open_badge_name, AppUtils.getNobilityBadgeName(getContext(), i2)));
        this.f4789c.setTextColor(ContextCompat.getColor(getContext(), b(i2)));
        this.f4790d.setText(getContext().getString(R$string.fq_nobility_open_privilege_count, String.valueOf(a(i2))));
    }

    public NobilityOpenHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}

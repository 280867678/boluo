package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.picker.ImageSet;

/* loaded from: classes2.dex */
public class NobilityOpenTopNoticeView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3930b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3931c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3932d;

    /* renamed from: e  reason: collision with root package name */
    public Context f3933e;

    public NobilityOpenTopNoticeView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f3933e = context;
        LinearLayout.inflate(context, R$layout.fq_layout_nobility_open_top_notice, this);
        this.f3930b = (ImageView) findViewById(R$id.iv_badge_left);
        this.f3931c = (ImageView) findViewById(R$id.iv_badge_right);
        this.f3932d = (TextView) findViewById(R$id.tv_notice_tips);
    }

    @DrawableRes
    public final int b(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_open_roll_1_right;
            case 2:
                return R$drawable.fq_ic_nobility_open_roll_2_right;
            case 3:
                return R$drawable.fq_ic_nobility_open_roll_3_right;
            case 4:
                return R$drawable.fq_ic_nobility_open_roll_4_right;
            case 5:
                return R$drawable.fq_ic_nobility_open_roll_5_right;
            case 6:
                return R$drawable.fq_ic_nobility_open_roll_6_right;
            case 7:
                return R$drawable.fq_ic_nobility_open_roll_7_right;
            default:
                return R$drawable.fq_ic_nobility_open_roll_1_right;
        }
    }

    @DrawableRes
    public final int c(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_shape_nobility_open_notice_bg_1;
            case 2:
                return R$drawable.fq_shape_nobility_open_notice_bg_2;
            case 3:
                return R$drawable.fq_shape_nobility_open_notice_bg_3;
            case 4:
                return R$drawable.fq_shape_nobility_open_notice_bg_4;
            case 5:
                return R$drawable.fq_shape_nobility_open_notice_bg_5;
            case 6:
                return R$drawable.fq_shape_nobility_open_notice_bg_6;
            case 7:
                return R$drawable.fq_shape_nobility_open_notice_bg_7;
            default:
                return R$drawable.fq_shape_nobility_open_notice_bg_1;
        }
    }

    public NobilityOpenTopNoticeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(SocketMessageEvent.ResultData resultData, String str) {
        int i2 = resultData.nobilityType;
        this.f3930b.setImageResource(a(i2));
        this.f3931c.setImageResource(b(i2));
        this.f3932d.setBackgroundResource(c(i2));
        String nobilityBadgeName = AppUtils.getNobilityBadgeName(this.f3933e, i2);
        String string = TextUtils.equals(resultData.type, "2") ? this.f3933e.getString(R$string.fq_nobility_renewal, nobilityBadgeName) : this.f3933e.getString(R$string.fq_nobility_opened, nobilityBadgeName);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.userName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.anchorName);
        if (i2 == 7) {
            this.f3932d.setTextColor(ContextCompat.getColor(this.f3933e, R$color.fq_nobility_badge_7_open_tips));
            if (TextUtils.equals(resultData.forwardLiveId, ImageSet.ID_ALL_MEDIA)) {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_2_3, formatUserNickName, string)));
            } else if (TextUtils.equals(resultData.forwardLiveId, str)) {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_2_2, formatUserNickName, string)));
            } else {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_2, formatUserNickName, formatUserNickName2, string)));
            }
        } else {
            this.f3932d.setTextColor(ContextCompat.getColor(this.f3933e, R$color.fq_text_white_color));
            if (TextUtils.equals(resultData.forwardLiveId, ImageSet.ID_ALL_MEDIA)) {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_1_3, formatUserNickName, string)));
            } else if (TextUtils.equals(resultData.forwardLiveId, str)) {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_1_2, formatUserNickName, string)));
            } else {
                this.f3932d.setText(Html.fromHtml(this.f3933e.getString(R$string.fq_nobility_open_notice_tips_1, formatUserNickName, formatUserNickName2, string)));
            }
        }
    }

    @DrawableRes
    public final int a(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_open_roll_1_left;
            case 2:
                return R$drawable.fq_ic_nobility_open_roll_2_left;
            case 3:
                return R$drawable.fq_ic_nobility_open_roll_3_left;
            case 4:
                return R$drawable.fq_ic_nobility_open_roll_4_left;
            case 5:
                return R$drawable.fq_ic_nobility_open_roll_5_left;
            case 6:
                return R$drawable.fq_ic_nobility_open_roll_6_left;
            case 7:
                return R$drawable.fq_ic_nobility_open_roll_7_left;
            default:
                return R$drawable.fq_ic_nobility_open_roll_1_left;
        }
    }
}

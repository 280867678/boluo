package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class RecyclerIncomeEmptyView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4696b;

    /* renamed from: c  reason: collision with root package name */
    public int f4697c;

    /* renamed from: d  reason: collision with root package name */
    public Context f4698d;

    public RecyclerIncomeEmptyView(Context context) {
        this(context, null, 0);
    }

    private String getEmptyText() {
        int i2 = this.f4697c;
        if (i2 == 32) {
            return this.f4698d.getString(R$string.fq_text_list_empty_income);
        }
        if (i2 == 33) {
            return this.f4698d.getString(R$string.fq_text_list_empty_top);
        }
        if (i2 == 45) {
            return this.f4698d.getString(R$string.fq_lottery_not_record);
        }
        if (i2 == 46) {
            return this.f4698d.getString(R$string.fq_no_popular_card);
        }
        if (i2 == 49) {
            return this.f4698d.getString(R$string.fq_msg_empty_tips);
        }
        if (i2 == 50) {
            return this.f4698d.getString(R$string.fq_pay_audience_list_empty_tips);
        }
        if (i2 == 100) {
            return this.f4698d.getString(R$string.fq_lottery_not_record);
        }
        switch (i2) {
            case 35:
                return this.f4698d.getString(R$string.fq_text_list_empty_house_manager);
            case 36:
                return this.f4698d.getString(R$string.fq_text_list_empty_banned_setting);
            case 37:
                return this.f4698d.getString(R$string.fq_text_list_empty_consume);
            case 38:
                return this.f4698d.getString(R$string.fq_text_list_empty_top);
            case 39:
                return this.f4698d.getString(R$string.fq_text_list_empty_watch_record);
            case 40:
                return this.f4698d.getString(R$string.fq_gift_empty_prompt);
            case 41:
                return this.f4698d.getString(R$string.fq_car_list_empty_tips);
            case 42:
                return this.f4698d.getString(R$string.fq_text_list_empty_waiting);
            default:
                switch (i2) {
                    case 53:
                        return this.f4698d.getString(R$string.fq_hd_given_award_history_empty);
                    case 54:
                        return this.f4698d.getString(R$string.fq_hd_award_history_empty);
                    case 55:
                        return this.f4698d.getString(R$string.fq_hd_appeal_history_empty);
                    default:
                        switch (i2) {
                            case 64:
                                return this.f4698d.getString(R$string.fq_yx_business_income_empty_tips);
                            case 65:
                                return this.f4698d.getString(R$string.fq_hj_no_video_tips);
                            case 66:
                                return this.f4698d.getString(R$string.fq_hj_buy_product_empty_tips);
                            default:
                                return this.f4698d.getString(R$string.fq_text_list_empty);
                        }
                }
        }
    }

    @ColorRes
    private int getTextColor() {
        int i2 = this.f4697c;
        if (i2 == 45) {
            return R$color.fq_lottery_empty_record;
        }
        return (i2 == 40 || i2 == 38) ? R$color.fq_gray66 : R$color.fq_text_gray;
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_income, this);
        this.f4696b = (TextView) findViewById(R$id.tv_empty_text);
        this.f4696b.setText(getEmptyText());
        this.f4696b.setTextColor(ContextCompat.getColor(this.f4698d, getTextColor()));
        b();
    }

    public final void b() {
        Drawable drawable;
        int i2 = this.f4697c;
        if (i2 == 45) {
            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_lottery_record);
        } else if (i2 == 46) {
            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_popular_card_default);
        } else if (i2 == 49) {
            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_private_msg);
        } else if (i2 == 50) {
            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_user_list_record);
        } else if (i2 != 100) {
            switch (i2) {
                case 32:
                case 37:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_income);
                    break;
                case 33:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_top);
                    break;
                case 34:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_head);
                    break;
                case 35:
                case 36:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_head);
                    break;
                case 38:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_top_gray_2);
                    break;
                case 39:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_watch_record);
                    break;
                case 40:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_gift_record);
                    break;
                case 41:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_car_record);
                    break;
                case 42:
                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_top);
                    break;
                default:
                    switch (i2) {
                        case 53:
                        case 54:
                        case 55:
                            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_user_list_history);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_yx_income_empty);
                                    break;
                                case 65:
                                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_hj_default_video);
                                    break;
                                case 66:
                                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_hj_default_shopping);
                                    break;
                                default:
                                    drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_income);
                                    break;
                            }
                    }
            }
        } else {
            drawable = ContextCompat.getDrawable(this.f4698d, R$drawable.fq_ic_empty_watch_record);
        }
        this.f4696b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }

    public RecyclerIncomeEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public RecyclerIncomeEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public RecyclerIncomeEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public RecyclerIncomeEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.f4698d = context;
        this.f4697c = i3;
        a();
    }
}

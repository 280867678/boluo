package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.b.a.b.r;

/* loaded from: classes2.dex */
public class IncomeDetailAdapter extends BaseQuickAdapter<IncomeEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3483a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3484b;

    public IncomeDetailAdapter(int i2, int i3, boolean z) {
        super(i2);
        this.f3484b = false;
        this.f3483a = i3;
        this.f3484b = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, IncomeEntity incomeEntity) {
        int i2;
        Context context;
        int i3;
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_reward_tips, incomeEntity.getFirstLine(this.mContext, this.f3484b)).setText(R$id.tv_reward_time, a(incomeEntity)).setText(R$id.tv_count, a(incomeEntity.getCount(this.f3484b)));
        int i4 = R$id.tv_reward_tips;
        if (this.f3484b || (i3 = this.f3483a) == 4 || i3 == 5 || i3 == 9) {
            context = this.mContext;
            i2 = R$color.fq_text_black;
        } else {
            context = this.mContext;
            i2 = R$color.fq_colorPrimary;
        }
        text.setTextColor(i4, ContextCompat.getColor(context, i2));
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_logo);
        int i5 = this.f3483a;
        if (i5 == 1 || i5 == 6) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_gift_default);
        } else if (i5 == 3) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_placeholder_avatar);
        } else if (i5 == 2) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i5 == 5) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i5 == 8) {
            if (this.f3484b) {
                GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
            } else {
                imageView.setImageResource(incomeEntity.getIconImg());
            }
        } else if (i5 == 9) {
            GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_placeholder_avatar);
        } else {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_beneficiary);
        if (incomeEntity.hasNobleExtraText(this.f3484b)) {
            textView.setVisibility(0);
            textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.f3484b));
            return;
        }
        textView.setVisibility(8);
    }

    public final String a(String str) {
        String str2;
        String str3 = "+";
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            StringBuilder sb = new StringBuilder();
            if (this.f3484b) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            } else {
                sb.append(str3);
                sb.append(0);
            }
            return sb.toString();
        }
        if (this.f3483a != 7) {
            str2 = AppUtils.formatDisplayPrice(str, true);
        } else if (this.f3484b) {
            str2 = str;
        } else {
            str2 = str + this.mContext.getString(R$string.fq_popularity);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3484b) {
            str3 = "-";
        }
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    public final String a(IncomeEntity incomeEntity) {
        if (this.f3483a != 8 || !(incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
            int i2 = this.f3483a;
            if (i2 == 6 || i2 == 4 || i2 == 9) {
                return incomeEntity.formatRecordTime(this.mContext, this.f3484b);
            }
            return r.c(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000);
        }
        StringBuilder sb = new StringBuilder();
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
        if (TextUtils.equals(paidLiveIncomeExpenseEntity.getChargeType(), "1")) {
            sb.append(this.mContext.getResources().getStringArray(R$array.fq_charge_type_menu)[1]);
            sb.append("  ");
        }
        if (this.f3484b) {
            sb.append(r.a(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000, "MM-dd HH:mm"));
        } else {
            sb.append(r.a(NumberUtils.string2long(paidLiveIncomeExpenseEntity.getBeginTime()) * 1000, "MM-dd HH:mm"));
        }
        return sb.toString();
    }
}

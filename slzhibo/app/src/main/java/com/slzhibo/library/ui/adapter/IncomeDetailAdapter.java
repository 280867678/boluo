package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

/* loaded from: classes10.dex */
public class IncomeDetailAdapter extends BaseQuickAdapter<IncomeEntity, BaseViewHolder> {
    private boolean isExpend;
    private int type;

    public IncomeDetailAdapter(int i, int i2) {
        super(i);
        this.isExpend = false;
        this.type = i2;
    }

    public IncomeDetailAdapter(int i, int i2, boolean z) {
        super(i);
        this.isExpend = false;
        this.type = i2;
        this.isExpend = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, IncomeEntity incomeEntity) {
        int i;
        Context context;
        int i2;
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_reward_tips, incomeEntity.getFirstLine(this.mContext, this.isExpend)).setText(R.id.tv_reward_time, getTimeStr(incomeEntity)).setText(R.id.tv_count, formatCount(incomeEntity.getCount(this.isExpend)));
        int i3 = R.id.tv_reward_tips;
        if (this.isExpend || (i2 = this.type) == 4 || i2 == 5 || i2 == 9 || i2 == 10) {
            context = this.mContext;
            i = R.color.fq_text_black;
        } else {
            context = this.mContext;
            i = R.color.fq_colorRed;
        }
        text.setTextColor(i3, ContextCompat.getColor(context, i));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_logo);
        int i4 = this.type;
        if (i4 == 1 || i4 == 6) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_gift_default);
        } else if (i4 == 3) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
        } else if (i4 == 2) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 == 5) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 == 8) {
            if (this.isExpend) {
                GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
            } else {
                imageView.setImageResource(incomeEntity.getIconImg());
            }
        } else if (i4 == 9) {
            GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
        } else if (i4 == 10) {
            GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(this.isExpend), R.drawable.fq_ic_placeholder_avatar);
        } else {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_beneficiary);
        if (incomeEntity.hasNobleExtraText(this.isExpend)) {
            textView.setVisibility(0);
            textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
            return;
        }
        textView.setVisibility(8);
    }

    private String formatCount(String str) {
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        String str3 = Marker.ANY_NON_NULL_MARKER;
        if (isEmpty || TextUtils.equals(str, "0")) {
            StringBuilder sb = new StringBuilder();
            if (this.isExpend) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            } else {
                sb.append(str3);
                sb.append(0);
            }
            return sb.toString();
        }
        if (this.type != 7) {
            str2 = AppUtils.formatDisplayPrice(str, true);
        } else if (this.isExpend) {
            str2 = str;
        } else {
            str2 = str + this.mContext.getString(R.string.fq_popularity);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.isExpend) {
            str3 = HelpFormatter.DEFAULT_OPT_PREFIX;
        }
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    private String getTimeStr(IncomeEntity incomeEntity) {
        if (this.type != 8 || !(incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
            int i = this.type;
            if (i == 6 || i == 4 || i == 9 || i == 10) {
                return incomeEntity.formatRecordTime(this.mContext, this.isExpend);
            }
            return TimeUtils.millis2String(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000);
        }
        StringBuilder sb = new StringBuilder();
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
        if (TextUtils.equals(paidLiveIncomeExpenseEntity.getChargeType(), "1")) {
            sb.append(this.mContext.getResources().getStringArray(R.array.fq_charge_type_menu)[1]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_TWO);
        }
        if (this.isExpend) {
            sb.append(TimeUtils.millis2String(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000, DateUtils.C_DATE_PATTON_DATE_CHINA_11));
        } else {
            sb.append(TimeUtils.millis2String(NumberUtils.string2long(paidLiveIncomeExpenseEntity.getBeginTime()) * 1000, DateUtils.C_DATE_PATTON_DATE_CHINA_11));
        }
        return sb.toString();
    }
}

package com.slzhibo.library.ui.adapter;

//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.Spanned;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.R.array;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;

public class NobilityOpenRecordAdapter extends BaseQuickAdapter<NobilityOpenRecordEntity, BaseViewHolder> {
    public NobilityOpenRecordAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        baseViewHolder.setText(R.id.tv_list_time, getOpenTime(nobilityOpenRecordEntity.createTime, "MM月dd日 HH:mm")).setText(R.id.tv_open_title, getOpenTitleSpanned(nobilityOpenRecordEntity)).setText(R.id.tv_buy_user, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_buy_user, nobilityOpenRecordEntity.userName))).setText(R.id.tv_open_time, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_time, getOpenTime(nobilityOpenRecordEntity.createTime)))).setText(R.id.tv_open_price, getOpenPrice(nobilityOpenRecordEntity)).setText(R.id.tv_open_status, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_status, getOpenStatusStr(nobilityOpenRecordEntity.nobilityStatus)))).setTextColor(R.id.tv_open_status, ContextCompat.getColor(this.mContext, getOpenStatusColorRes(nobilityOpenRecordEntity.nobilityStatus))).setText(R.id.tv_rebate_gold, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_virtual_back, getPriceStr(nobilityOpenRecordEntity.rebatePrice))));
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    private int getOpenStatusColorRes(String str) {
        char c;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return R.color.fq_nobility_open_status_green;
        }
        if (c == 1 || c == 2) {
            return R.color.fq_nobility_open_status_red;
        }
        return R.color.fq_text_black;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private String getOpenStatusStr(String str) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_open_status_tips);
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return stringArray[0];
        }
        if (c == 1) {
            return stringArray[1];
        }
        if (c != 2) {
            return "";
        }
        return stringArray[2];
    }

    private Spanned getOpenTitleSpanned(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        if (nobilityOpenRecordEntity.isRenew()) {
            return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_name_tips_2, nobilityOpenRecordEntity.nobilityName));
        }
        return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_name_tips_1, nobilityOpenRecordEntity.nobilityName));
    }

    private Spanned getOpenPrice(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_price, AppUtils.getLiveMoneyUnitStr(this.mContext) + AppUtils.formatDisplayPrice(nobilityOpenRecordEntity.openPrice, true)));
    }

    private String getPriceStr(String str) {
        return AppUtils.formatDisplayPrice(str, true) + AppUtils.getNobilityGoldUnitStr(this.mContext);
    }

    private String getOpenTime(String str) {
        return TimeUtils.millis2String(NumberUtils.string2long(str) * 1000);
    }

    private String getOpenTime(String str, String str2) {
        return TimeUtils.millis2String(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}

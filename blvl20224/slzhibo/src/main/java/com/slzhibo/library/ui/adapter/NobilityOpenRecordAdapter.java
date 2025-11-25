package com.slzhibo.library.ui.adapter;

import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.Spanned;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.b.a.b.r;
import java.text.SimpleDateFormat;

/* loaded from: classes2.dex */
public class NobilityOpenRecordAdapter extends BaseQuickAdapter<NobilityOpenRecordEntity, BaseViewHolder> {
    public NobilityOpenRecordAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        baseViewHolder.setText(R$id.tv_list_time, a(nobilityOpenRecordEntity.createTime, "MM月dd日 HH:mm")).setText(R$id.tv_open_title, b(nobilityOpenRecordEntity)).setText(R$id.tv_buy_user, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_buy_user, nobilityOpenRecordEntity.userName))).setText(R$id.tv_open_time, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_time, c(nobilityOpenRecordEntity.createTime)))).setText(R$id.tv_open_price, a(nobilityOpenRecordEntity)).setText(R$id.tv_open_status, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_status, b(nobilityOpenRecordEntity.nobilityStatus)))).setTextColor(R$id.tv_open_status, ContextCompat.getColor(this.mContext, a(nobilityOpenRecordEntity.nobilityStatus))).setText(R$id.tv_rebate_gold, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_virtual_back, d(nobilityOpenRecordEntity.rebatePrice))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String b(String str) {
        char c2;
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_open_status_tips);
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return stringArray[0];
        }
        if (c2 != 1) {
            return c2 != 2 ? "" : stringArray[2];
        }
        return stringArray[1];
    }

    public final String c(String str) {
        return r.c(NumberUtils.string2long(str) * 1000);
    }

    public final String d(String str) {
        return AppUtils.formatDisplayPrice(str, true) + AppUtils.getNobilityGoldUnitStr(this.mContext);
    }

    public final Spanned b(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        return nobilityOpenRecordEntity.isRenew() ? Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_name_tips_2, nobilityOpenRecordEntity.nobilityName)) : Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_name_tips_1, nobilityOpenRecordEntity.nobilityName));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    public final int a(String str) {
        char c2;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return R$color.fq_nobility_open_status_green;
        }
        if (c2 == 1 || c2 == 2) {
            return R$color.fq_nobility_open_status_red;
        }
        return R$color.fq_text_black;
    }

    public final Spanned a(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        return Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_price, AppUtils.getLiveMoneyUnitStr(this.mContext) + AppUtils.formatDisplayPrice(nobilityOpenRecordEntity.openPrice, true)));
    }

    public final String a(String str, String str2) {
        return r.a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}

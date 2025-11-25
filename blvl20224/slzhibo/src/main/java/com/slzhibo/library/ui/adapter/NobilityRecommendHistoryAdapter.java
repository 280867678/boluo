package com.slzhibo.library.ui.adapter;

import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.b.a.b.r;
import java.text.SimpleDateFormat;

/* loaded from: classes2.dex */
public class NobilityRecommendHistoryAdapter extends BaseQuickAdapter<NobilityRecommendHistoryEntity, BaseViewHolder> {
    public NobilityRecommendHistoryAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        baseViewHolder.setText(R$id.tv_list_time, a(nobilityRecommendHistoryEntity.createTime, "MM月dd日 HH:mm")).setText(R$id.tv_anchor, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_anchor, nobilityRecommendHistoryEntity.anchorName))).setText(R$id.tv_date, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_time, a(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd")))).setText(R$id.tv_time, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_time_interval, b(nobilityRecommendHistoryEntity)))).setText(R$id.tv_type, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_type, c(nobilityRecommendHistoryEntity)))).setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, b(nobilityRecommendHistoryEntity.status))).setText(R$id.tv_status, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_status, a(nobilityRecommendHistoryEntity))));
    }

    @ColorRes
    public final int b(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 50 && str.equals("2")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("1")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return R$color.fq_nobility_open_status_green;
        }
        if (c2 != 1) {
            return R$color.fq_nobility_open_status_red;
        }
        return R$color.fq_nobility_open_status_red;
    }

    public final String c(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_recommend_history_type);
        return nobilityRecommendHistoryEntity.isAnonymous() ? stringArray[0] : stringArray[1];
    }

    public final String b(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        return a(a(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd HH:mm")) + "-" + a(a(nobilityRecommendHistoryEntity.endTime, "yyyy-MM-dd HH:mm"));
    }

    public final String a(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_recommend_history_status);
        return TextUtils.equals(nobilityRecommendHistoryEntity.status, "1") ? stringArray[0] : stringArray[1];
    }

    public final String a(String str, String str2) {
        return r.a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }

    public final String a(String str) {
        try {
            return str.substring(11, str.length());
        } catch (Exception unused) {
            return str;
        }
    }
}

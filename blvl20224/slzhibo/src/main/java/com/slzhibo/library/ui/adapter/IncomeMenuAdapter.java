package com.slzhibo.library.ui.adapter;

import android.text.Html;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class IncomeMenuAdapter extends BaseQuickAdapter<TotalAccountEntity, BaseViewHolder> {
    public IncomeMenuAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TotalAccountEntity totalAccountEntity) {
        baseViewHolder.setText(R$id.tv_type, totalAccountEntity.getTitleRes()).setText(R$id.tv_total, Html.fromHtml(this.mContext.getString(R$string.fq_income_total, a(totalAccountEntity)))).setImageResource(R$id.iv_logo, totalAccountEntity.getImgRes()).setVisible(R$id.tv_total, totalAccountEntity.isShowTotal());
    }

    public final String a(TotalAccountEntity totalAccountEntity) {
        if (totalAccountEntity.getType() == 7) {
            return totalAccountEntity.getTotalAccount();
        }
        return AppUtils.formatDisplayPrice(totalAccountEntity.getTotalAccount(), true);
    }
}

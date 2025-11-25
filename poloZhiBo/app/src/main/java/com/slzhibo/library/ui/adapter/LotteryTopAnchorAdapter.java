package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class LotteryTopAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public LotteryTopAnchorAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        String sb2 = sb.toString();
        baseViewHolder.setText(R$id.tv_anchor_name, isShowView(anchorEntity) ? AppUtils.formatUserNickName(anchorEntity.nickname) : "").setText(R$id.tv_anchor_price, isShowView(anchorEntity) ? NumberUtils.formatThreeNumStr(String.valueOf(anchorEntity.count)) : "").setVisible(R$id.v_divider, isShowView(anchorEntity));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_top_number);
        Context context = this.mContext;
        if (!isShowView(anchorEntity)) {
            sb2 = "";
        }
        AppUtils.formatTvNumTypeface(context, textView, sb2);
    }

    private boolean isShowView(AnchorEntity anchorEntity) {
        return !TextUtils.isEmpty(anchorEntity.nickname);
    }
}

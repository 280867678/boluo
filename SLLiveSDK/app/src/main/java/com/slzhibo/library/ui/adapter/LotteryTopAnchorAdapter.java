package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryTopAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public LotteryTopAnchorAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        String str;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        String sb2 = sb.toString();
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_anchor_name, isShowView(anchorEntity) ? AppUtils.formatUserNickName(anchorEntity.nickname) : "");
        int i = R.id.tv_anchor_price;
        if (isShowView(anchorEntity)) {
            str = NumberUtils.formatThreeNumStr(String.valueOf(anchorEntity.count));
        } else {
            str = "";
        }
        text.setText(i, str).setVisible(R.id.v_divider, isShowView(anchorEntity));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_top_number);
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

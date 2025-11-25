package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;
import com.slzhibo.library.utils.AppUtils;

public class MarqueeLotteryNoticeView extends MarqueeFactory<LinearLayout, LotteryLuckReportEntity> {
    private final LayoutInflater inflater;
    private final Context mContext;

    public MarqueeLotteryNoticeView(Context context) {
        super(context);
        this.mContext = context;
        this.inflater = LayoutInflater.from(context);
    }

    /* access modifiers changed from: protected */
    public LinearLayout generateMarqueeItemView(LotteryLuckReportEntity lotteryLuckReportEntity) {
        LinearLayout linearLayout = (LinearLayout) this.inflater.inflate(R.layout.fq_layout_lottery_marqueen_notice_view, (ViewGroup) null);
        String formatUserNickName = AppUtils.formatUserNickName(lotteryLuckReportEntity.userName);
        ((TextView) linearLayout.findViewById(R.id.tv_notice_tips)).setText(Html.fromHtml(this.mContext.getString(R.string.fq_lottery_notice_tips, formatUserNickName, String.valueOf(lotteryLuckReportEntity.drawWay), lotteryLuckReportEntity.propName)));
        return linearLayout;
    }
}

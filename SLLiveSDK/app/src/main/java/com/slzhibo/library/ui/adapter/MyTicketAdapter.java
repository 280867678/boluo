package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {
    private boolean isGetRecord;

    public MyTicketAdapter(int i, boolean z) {
        super(i);
        this.isGetRecord = z;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        String str;
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_title, myTicketEntity.content).setText(R.id.tv_date, DateUtils.getTimeStrFromLongSecond(myTicketEntity.createTime, "yyyy-MM-dd HH:mm:ss"));
        int i = R.id.tv_count;
        if (this.isGetRecord) {
            str = this.mContext.getString(R.string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum));
        } else {
            str = this.mContext.getString(R.string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum));
        }
        text.setText(i, str);
    }

    public void setGetRecord(boolean z) {
        this.isGetRecord = z;
    }
}

package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes10.dex */
public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {
    private boolean isGetRecord;

    public MyTicketAdapter(int i, boolean z) {
        super(i);
        this.isGetRecord = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        baseViewHolder.setText(R.id.tv_title, myTicketEntity.content).setText(R.id.tv_date, DateUtils.getTimeStrFromLongSecond(myTicketEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT)).setText(R.id.tv_count, this.isGetRecord ? this.mContext.getString(R.string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum)) : this.mContext.getString(R.string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum)));
    }

    public boolean isGetRecord() {
        return this.isGetRecord;
    }

    public void setGetRecord(boolean z) {
        this.isGetRecord = z;
    }
}

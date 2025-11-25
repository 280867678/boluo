package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class MyTicketAdapter extends BaseQuickAdapter<MyTicketEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3492a;

    public MyTicketAdapter(int i2, boolean z) {
        super(i2);
        this.f3492a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyTicketEntity myTicketEntity) {
        baseViewHolder.setText(R$id.tv_title, myTicketEntity.content).setText(R$id.tv_date, i.c(myTicketEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setText(R$id.tv_count, this.f3492a ? this.mContext.getString(R$string.fq_ticket_add_tips, String.valueOf(myTicketEntity.lotteryTicketNum)) : this.mContext.getString(R$string.fq_ticket_sub_tips, String.valueOf(myTicketEntity.lotteryTicketNum)));
    }

    public void a(boolean z) {
        this.f3492a = z;
    }
}

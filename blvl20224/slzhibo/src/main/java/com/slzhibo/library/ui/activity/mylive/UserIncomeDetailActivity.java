package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.r;
import e.t.a.e.a;

/* loaded from: classes2.dex */
public class UserIncomeDetailActivity extends BaseActivity {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public PaidLiveIncomeExpenseEntity w;

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_user_income_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_income_detail_tips);
        this.n = (TextView) findViewById(R$id.tv_start_live_time);
        this.o = (TextView) findViewById(R$id.tv_end_live_time);
        this.p = (TextView) findViewById(R$id.tv_live_id);
        this.q = (TextView) findViewById(R$id.tv_live_title);
        this.r = (TextView) findViewById(R$id.tv_watch_count);
        this.s = (TextView) findViewById(R$id.tv_ticket);
        this.t = (TextView) findViewById(R$id.tv_live_times);
        this.u = (TextView) findViewById(R$id.tv_max_popularity);
        this.v = (TextView) findViewById(R$id.tv_price);
        this.w = (PaidLiveIncomeExpenseEntity) getIntent().getSerializableExtra(ConstantUtils.RESULT_ITEM);
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = this.w;
        if (paidLiveIncomeExpenseEntity != null) {
            String formatDisplayPrice = AppUtils.formatDisplayPrice(paidLiveIncomeExpenseEntity.getTicketPracticalPrice(), true);
            this.v.setText(formatDisplayPrice);
            this.n.setText(Html.fromHtml(getString(R$string.fq_income_detail_start_live_time_tips, new Object[]{r.c(NumberUtils.string2long(this.w.getBeginTime()) * 1000)})));
            this.o.setText(Html.fromHtml(getString(R$string.fq_income_detail_end_live_time_tips, new Object[]{r.c(NumberUtils.string2long(this.w.getEndTime()) * 1000)})));
            this.p.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_id_tips, new Object[]{this.w.getLiveCount()})));
            this.q.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_title_tips, new Object[]{this.w.getTopic()})));
            this.r.setText(Html.fromHtml(getString(R$string.fq_income_detail_watch_count_tips, new Object[]{this.w.getWatchMemberCount()})));
            this.s.setText(Html.fromHtml(getString(R$string.fq_income_detail_ticket_tips, new Object[]{formatDisplayPrice})));
            this.t.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_time_tips, new Object[]{this.w.getLiveTime()})));
            this.u.setText(Html.fromHtml(getString(R$string.fq_income_detail_max_popularity_tips, new Object[]{this.w.getMaxPopularity()})));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public a z() {
        return null;
    }
}

package com.slzhibo.library.ui.adapter;

//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryRecordAdapter extends BaseQuickAdapter<LotteryRecordEntity, BaseViewHolder> {
    public LotteryRecordAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity != null) {
            baseViewHolder.setText(R.id.tv_lottery_tips, getTitleTips(lotteryRecordEntity)).setText(R.id.tv_lottery_date, DateUtils.getTimeStrFromLongSecond(lotteryRecordEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setVisible(R.id.recycle_prize, lotteryRecordEntity.isLuckFlag()).setVisible(R.id.tv_not_won, !lotteryRecordEntity.isLuckFlag());
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(false, R.layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryRecordEntity.getPropList());
        }
    }

    private String getTitleTips(LotteryRecordEntity lotteryRecordEntity) {
        if (!lotteryRecordEntity.isLuckFlag()) {
            return this.mContext.getString(lotteryRecordEntity.isGeneralRoulette() ? R.string.fq_lottery_general_roulette : R.string.fq_lottery_luxury_roulette);
        } else if (lotteryRecordEntity.isGeneralRoulette()) {
            return this.mContext.getString(R.string.fq_lottery_general_roulette_tips, lotteryRecordEntity.drawTimes);
        } else {
            return this.mContext.getString(R.string.fq_lottery_luxury_roulette_tips, lotteryRecordEntity.drawTimes);
        }
    }
}

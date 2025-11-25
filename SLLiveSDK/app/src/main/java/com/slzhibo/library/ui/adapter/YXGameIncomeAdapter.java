package com.slzhibo.library.ui.adapter;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.TextView;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
//import org.slf4j.Marker;

public class YXGameIncomeAdapter extends BaseQuickAdapter<GameEntity, BaseViewHolder> {
    private boolean isClanIncome = false;

    public YXGameIncomeAdapter(int i, boolean z) {
        super(i);
        this.isClanIncome = z;
    }

    /* access modifiers changed from: protected */
    @SuppressLint("WrongConstant")
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        int i = 0;
        baseViewHolder.setText(R.id.tv_user_name, gameEntity.userName).setText(R.id.tv_title_1, getViewTitle_1(gameEntity)).setText(R.id.tv_day_income, this.mContext.getString(R.string.fq_yx_day_income, AppUtils.formatDisplayPrice(gameEntity.costPrice, false))).setText(R.id.tv_income_amount, getIncomeAmount(gameEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_game_icon), gameEntity.gameImgUrl, 10);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_title_2);
        if (!this.isClanIncome) {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.isClanIncome) {
            textView.setText(gameEntity.gameName);
        }
    }

    private String getViewTitle_1(GameEntity gameEntity) {
        if (!this.isClanIncome) {
            return gameEntity.gameName;
        }
        return this.mContext.getString(R.string.fq_yx_promote_anchor, gameEntity.anchorName);
    }

    private String getIncomeAmount(GameEntity gameEntity) {
        String str = gameEntity.anchorIncomePrice;
        if (this.isClanIncome) {
            str = gameEntity.clanAdminIncomePrice;
        }
        return "+" + AppUtils.formatDisplayPrice(str, false);
    }
}

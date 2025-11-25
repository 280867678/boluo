package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class YXGameIncomeAdapter extends BaseQuickAdapter<GameEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3531a;

    public YXGameIncomeAdapter(int i2, boolean z) {
        super(i2);
        this.f3531a = false;
        this.f3531a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, GameEntity gameEntity) {
        int i2 = 0;
        baseViewHolder.setText(R$id.tv_user_name, gameEntity.userName).setText(R$id.tv_title_1, b(gameEntity)).setText(R$id.tv_day_income, this.mContext.getString(R$string.fq_yx_day_income, AppUtils.formatDisplayPrice(gameEntity.costPrice, false))).setText(R$id.tv_income_amount, a(gameEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_game_icon), gameEntity.gameImgUrl, 10);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_title_2);
        if (!this.f3531a) {
            i2 = 8;
        }
        textView.setVisibility(i2);
        if (this.f3531a) {
            textView.setText(gameEntity.gameName);
        }
    }

    public final String b(GameEntity gameEntity) {
        return this.f3531a ? this.mContext.getString(R$string.fq_yx_promote_anchor, gameEntity.anchorName) : gameEntity.gameName;
    }

    public final String a(GameEntity gameEntity) {
        String str = gameEntity.anchorIncomePrice;
        if (this.f3531a) {
            str = gameEntity.clanAdminIncomePrice;
        }
        return "+" + AppUtils.formatDisplayPrice(str, false);
    }
}

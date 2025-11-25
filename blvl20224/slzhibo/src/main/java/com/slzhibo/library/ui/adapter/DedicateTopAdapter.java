package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class DedicateTopAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3468a;

    public DedicateTopAdapter(int i2) {
        super(i2);
        this.f3468a = false;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        Drawable drawable;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
        int i2 = 0;
        baseViewHolder.setText(R$id.tv_income, this.mContext.getString(R$string.fq_sl_money_reward, anchorEntity.expend)).setBackgroundRes(R$id.fl_avatar_bg, a(adapterPosition)).setImageResource(R$id.iv_brand, b(adapterPosition)).setVisible(R$id.iv_brand, d(adapterPosition)).setVisible(R$id.tv_num, true ^ d(adapterPosition)).setVisible(R$id.ll_mystery_bg, isRankHideBoolean).setVisible(R$id.tv_me, isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()));
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, this.f3468a ? R$drawable.fq_shape_nobility_stealth_top_bg_2 : R$drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R$color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_avatar);
        if (isRankHideBoolean) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(R$id.user_nickname);
        if (isRankHideBoolean) {
            i2 = 8;
        }
        userNickNameGradeView.setVisibility(i2);
        userNickNameGradeView.b(anchorEntity.nickname, this.f3468a ? R$color.fq_colorWhite : R$color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
        AppUtils.formatTvNumTypeface(this.mContext, (TextView) baseViewHolder.getView(R$id.tv_num), c(adapterPosition));
    }

    public final int b(int i2) {
        if (i2 == 0) {
            return R$drawable.fq_ic_top_brand_no_1;
        }
        if (i2 == 1) {
            return R$drawable.fq_ic_top_brand_no_2;
        }
        if (i2 != 2) {
            return R$drawable.fq_ic_top_brand_no_3;
        }
        return R$drawable.fq_ic_top_brand_no_3;
    }

    public final String c(int i2) {
        if (i2 >= 3) {
            return "" + (i2 + 1);
        }
        return "" + i2;
    }

    public final boolean d(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2;
    }

    public DedicateTopAdapter(int i2, boolean z) {
        super(i2);
        this.f3468a = false;
        this.f3468a = z;
    }

    public final int a(int i2) {
        if (i2 == 0) {
            return R$drawable.fq_shape_top_tag_gold_circle;
        }
        if (i2 == 1) {
            return R$drawable.fq_shape_top_tag_silver_circle;
        }
        if (i2 != 2) {
            return R$drawable.fq_shape_top_tag_gray_circle;
        }
        return R$drawable.fq_shape_top_tag_copper_circle;
    }
}

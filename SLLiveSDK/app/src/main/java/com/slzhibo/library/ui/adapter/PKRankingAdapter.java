package com.slzhibo.library.ui.adapter;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class PKRankingAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {
    public PKRankingAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    @SuppressLint("WrongConstant")
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        Drawable drawable;
        if (anchorEntity == null) {
            baseViewHolder.itemView.setVisibility(View.INVISIBLE);
            return;
        }
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        String sb2 = sb.toString();
        boolean isRankHideBoolean = anchorEntity.isRankHideBoolean();
        int i = 0;
        boolean z = isRankHideBoolean && TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId());
        baseViewHolder.itemView.setVisibility(View.VISIBLE);
        baseViewHolder.setText(R.id.tv_diamond, getDiamondStr(anchorEntity)).setText(R.id.tv_num, sb2).setVisible(R.id.ll_mystery_bg, isRankHideBoolean).setVisible(R.id.tv_me, z);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_content_bg);
        if (isRankHideBoolean) {
            drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_nobility_stealth_top_bg);
        } else {
            drawable = new ColorDrawable(ContextCompat.getColor(this.mContext, R.color.fq_color_transparent));
        }
        linearLayout.setBackground(drawable);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_user_nickname_bg);
        UserNickNameGradeView userNickNameGradeView = (UserNickNameGradeView) baseViewHolder.getView(R.id.user_nickname);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_guard);
        if (isRankHideBoolean) {
            imageView.setImageResource(R.drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.mContext, imageView, anchorEntity.avatar);
        }
        linearLayout2.setVisibility(!isRankHideBoolean ? View.VISIBLE : View.GONE);
        if (!AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType))) {
            i = 8;
        }
        imageView2.setVisibility(i);
        imageView2.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) ? R.drawable.fq_ic_live_msg_year_guard_big : R.drawable.fq_ic_live_msg_mouth_guard_big);
        userNickNameGradeView.initData(anchorEntity.name, R.color.fq_colorBlack, anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
    }

    private String getDiamondStr(AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            return "";
        }
        String str = anchorEntity.fp;
        return this.mContext.getString(R.string.fq_sl_money_reward, str);
    }
}

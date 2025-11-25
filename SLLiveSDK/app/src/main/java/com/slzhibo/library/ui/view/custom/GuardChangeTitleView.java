package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
//import android.support.annotation.Nullable;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.utils.AppUtils;

public class GuardChangeTitleView extends RelativeLayout {
    private GuardItemEntity guardItemEntity;
    private ImageView ivArrow;
    private ImageView ivLabel;
    private Context mContext;
    private TextView tvMoney;
    private TextView tvTitle;

    public GuardChangeTitleView(Context context) {
        super(context);
        initView(context);
    }

    public GuardChangeTitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        RelativeLayout.inflate(context, R.layout.fq_layout_guard_change_title_view, this);
        this.mContext = context;
        this.ivLabel = (ImageView) findViewById(R.id.iv_label);
        this.ivArrow = (ImageView) findViewById(R.id.iv_arrow);
        this.tvTitle = (TextView) findViewById(R.id.tv_guard_title);
        this.tvMoney = (TextView) findViewById(R.id.tv_guard_money);
    }

    public void initData(GuardItemEntity guardItemEntity2, String str) {
        this.guardItemEntity = guardItemEntity2;
        if (guardItemEntity2 != null) {
            this.guardItemEntity.anchorId = str;
            this.ivLabel.setVisibility(TextUtils.equals(guardItemEntity2.type, "1") ? View.VISIBLE : View.INVISIBLE);
            this.tvTitle.setText(guardItemEntity2.name);
            AppUtils.formatTvNumTypeface(this.mContext, this.tvMoney, AppUtils.formatDisplayPrice(guardItemEntity2.price, false));
            Drawable drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_guard_year_label);
            TextView textView = this.tvTitle;
            if (!TextUtils.equals(guardItemEntity2.type, "3")) {
                drawable = null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void showArrow(boolean z) {
        this.ivArrow.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
    }

    public GuardItemEntity getGuardItemEntity() {
        return this.guardItemEntity;
    }

    public boolean isSelected() {
        return this.ivArrow.getVisibility() == View.VISIBLE;
    }
}

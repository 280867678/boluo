package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
//import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.ui.presenter.AppealDetailPresenter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.ui.view.iview.IAppealInfoView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;

public class AppealDetailActivity extends BaseActivity<AppealDetailPresenter> implements IAppealInfoView {
    private int appealStatus;
    private String mAppealId;
    private final ImageView[] mImageView = new ImageView[3];
    private TextView mTvPlaceHolderTip;

    private boolean isShowCancelBtn(int i) {
        return i == 1 || i == 2;
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealInfoView
    public void onGetAppealInfoFailure(int i, String str) {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public AppealDetailPresenter createPresenter() {
        return new AppealDetailPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_appeal_detail;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        this.mAppealId = intent.getStringExtra(ConstantUtils.RESULT_ID);
        this.appealStatus = intent.getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        if (isShowCancelBtn(this.appealStatus)) {
            setActivityRightTitle(R.string.fq_hd_appeal_detail, R.string.fq_hd_cancel_appeal, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AppealDetailActivity$vyRYbP3mnHPKQcFiYQDFVwD_dw */

                public final void onClick(View view) {
                    AppealDetailActivity.this.lambda$initView$1$AppealDetailActivity(view);
                }
            });
        } else {
            setActivityTitle(R.string.fq_hd_appeal_detail);
        }
        findViewById(R.id.et_appeal_content).setVisibility(View.GONE);
        findViewById(R.id.tv_current_max_length).setVisibility(View.GONE);
        findViewById(R.id.tv_appeal_tip).setVisibility(View.GONE);
        findViewById(R.id.tv_submit_appeal).setVisibility(View.GONE);
        this.mTvPlaceHolderTip = (TextView) findViewById(R.id.tv_placeholder_tip);
        this.mTvPlaceHolderTip.setVisibility(View.VISIBLE);
        this.mImageView[0] = (ImageView) findViewById(R.id.iv_appeal_img0);
        this.mImageView[0].setImageResource(R.drawable.fq_hd_ic_no_img_placeholder);
        this.mImageView[1] = (ImageView) findViewById(R.id.iv_appeal_img1);
        this.mImageView[2] = (ImageView) findViewById(R.id.iv_appeal_img2);
        sendRequest();
    }

    public /* synthetic */ void lambda$initView$1$AppealDetailActivity(View view) {
        BaseDialogBuilder baseDialogBuilder = new BaseDialogBuilder();
        baseDialogBuilder.setTitleRes(R.string.fq_hd_cancel_appeal);
        baseDialogBuilder.setContentRes(R.string.fq_hd_cancel_appeal_content);
        baseDialogBuilder.setPositiveBtnRes(R.string.fq_hd_sure_submit);
        baseDialogBuilder.setPositiveBtnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AppealDetailActivity$8ndFu90W8MbZjtuUcSoFZO6FGyE */

            public final void onClick(View view) {
                AppealDetailActivity.this.lambda$null$0$AppealDetailActivity(view);
            }
        });
        baseDialogBuilder.build().show(getSupportFragmentManager());
    }

    public /* synthetic */ void lambda$null$0$AppealDetailActivity(View view) {
        ((AppealDetailPresenter) this.mPresenter).cancelAppeal(this.mAppealId);
    }

    private void sendRequest() {
        ((AppealDetailPresenter) this.mPresenter).getAppealInfo(this.mStateView, this.mAppealId, true);
    }

    private String getDrawTypeText(String str) {
        if ("1".equals(str)) {
            return getString(R.string.fq_hd_gift_lottery);
        }
        return getString(R.string.fq_hd_gift_lottery);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealInfoView
    public void onGetAppealInfoSuccess(AppealInfoEntity appealInfoEntity) {
        ((TextView) findViewById(R.id.tv_prize_name)).setText(appealInfoEntity.getPrizeName());
        ((TextView) findViewById(R.id.tv_live_name)).setText(appealInfoEntity.getLiveId());
        ((TextView) findViewById(R.id.tv_winning_time)).setText(DateUtils.getTimeStrFromLongSecond(appealInfoEntity.getWinningTime(), "yyyy-MM-dd HH:mm"));
        ((TextView) findViewById(R.id.tv_live_draw_type)).setText(getDrawTypeText(appealInfoEntity.getLiveDrawType()));
        ((TextView) findViewById(R.id.tv_user_name)).setText(getString(R.string.fq_hd_name_id, appealInfoEntity.getAnchorName(), appealInfoEntity.getAnchorOpenId()));
        TextView textView = (TextView) findViewById(R.id.tv_appeal_status);
        textView.setText(AppealHistoryAdapter.getStatusStr(this.mContext, appealInfoEntity.getAppealStatus()));
        textView.setTextColor(ContextCompat.getColor(this.mContext, AppealHistoryAdapter.getStatusColorRes(appealInfoEntity.getAppealStatus())));
        ((TextView) findViewById(R.id.tv_appeal_desc)).setText(appealInfoEntity.getAppealDesc());
        if (hasImage(appealInfoEntity)) {
            this.mTvPlaceHolderTip.setVisibility(View.GONE);
        }
        if (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) findViewById(R.id.iv_appeal_img0), appealInfoEntity.getImage1(), 4);
        }
        if (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) findViewById(R.id.iv_appeal_img1), appealInfoEntity.getImage2(), 4);
        }
        if (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) findViewById(R.id.iv_appeal_img2), appealInfoEntity.getImage3(), 4);
        }
    }

    private boolean hasImage(AppealInfoEntity appealInfoEntity) {
        return (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) || (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) || (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty());
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealInfoView
    public void onCancelAppealSuccess() {
        showToast(R.string.fq_hd_cancel_appeal_success);
        finish();
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealInfoView
    public void onCancelAppealFailure() {
        showToast(R.string.fq_hd_cancel_appeal_failure);
    }

    @Override
    public void onResultError(int i) {

    }
}

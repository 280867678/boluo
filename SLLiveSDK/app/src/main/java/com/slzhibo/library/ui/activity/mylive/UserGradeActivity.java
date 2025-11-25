package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.presenter.UserGradePresenter;
import com.slzhibo.library.ui.view.iview.IUserGradeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.text.NumberFormat;

public class UserGradeActivity extends BaseActivity<UserGradePresenter> implements IUserGradeView {
    private ImageView ivAvatar;
    private ImageView ivGrade;
    private ProgressBar progressBar;
    private LinearLayout rlGradeBg;
    private TextView tvExperience;
    private TextView tvGrade;
    private TextView tvLv;
    private TextView tvNickName;
    private TextView tvPercentage;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public UserGradePresenter createPresenter() {
        return new UserGradePresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_user_grade;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live_user_grade);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.ivGrade = (ImageView) findViewById(R.id.iv_grade);
        this.tvNickName = (TextView) findViewById(R.id.tv_nick_name);
        this.tvGrade = (TextView) findViewById(R.id.tv_grade);
        this.tvExperience = (TextView) findViewById(R.id.tv_experience);
        this.tvLv = (TextView) findViewById(R.id.tv_lv);
        this.tvPercentage = (TextView) findViewById(R.id.tv_percentage);
        this.rlGradeBg = (LinearLayout) findViewById(R.id.rl_grade_bg);
        this.progressBar = (ProgressBar) findViewById(R.id.progressBar);
        ((TextView) findViewById(R.id.tv_send_gift_tips)).setText(getString(R.string.fq_my_live_send_gift_tips, AppUtils.getLiveMoneyUnitStr(this.mContext)));
        ((UserGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.UserGradeActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                ((UserGradePresenter) ( UserGradeActivity.this).mPresenter).getData(( UserGradeActivity.this).mStateView, true);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.iview.IUserGradeView
    public void onDataSuccess(UserEntity userEntity) {
        GlideUtils.loadAvatar(this.mContext, this.ivAvatar, userEntity.avatar, R.drawable.fq_ic_placeholder_avatar_white);
        this.tvNickName.setText(userEntity.name);
        this.tvExperience.setText(Html.fromHtml(getExperienceTips(userEntity)));
        this.tvLv.setText(String.format(getString(R.string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        this.progressBar.setMax(NumberUtils.string2int(userEntity.nextGradeExp, 100));
        this.progressBar.setProgress(NumberUtils.string2int(userEntity.exp, 1));
        initUserGrade(NumberUtils.string2int(AppUtils.formatExpGrade(userEntity.expGrade)));
        if (isMaxGrade(userEntity)) {
            this.tvPercentage.setText("∞");
            return;
        }
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(1);
        double string2Double = NumberUtils.string2Double(userEntity.exp) / NumberUtils.string2Double(userEntity.nextGradeExp);
        if (Double.isNaN(string2Double) || Double.isInfinite(string2Double)) {
            this.tvPercentage.setText("0%");
        } else if (this.progressBar.getProgress() >= this.progressBar.getMax()) {
            this.tvPercentage.setText("100%");
        } else {
            this.tvPercentage.setText(percentInstance.format(string2Double));
        }
    }

    private void initUserGrade(int i) {
        AppUtils.formatTvNumTypeface(this.mContext, this.tvGrade, "");
        this.tvGrade.setText(String.valueOf(i));
        this.rlGradeBg.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(false, i));
        this.ivGrade.setImageResource(AppUtils.getUserGradeIconResource(false, i));
    }

    private String getExperienceTips(UserEntity userEntity) {
        int string2int = NumberUtils.string2int(userEntity.nextGradeExp, 0) - NumberUtils.string2int(userEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        if (isMaxGrade(userEntity)) {
            return getString(R.string.fq_my_live_grade_current_experience_tips, String.valueOf(userEntity.exp));
        }
        return getString(R.string.fq_my_live_grade_experience_tips, String.valueOf(string2int), String.valueOf(getNextExpGrade(userEntity.expGrade)));
    }

    private int getExpGrade(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    private int getNextExpGrade(String str) {
        int expGrade = getExpGrade(str) + 1;
        if (expGrade > 120) {
            return 120;
        }
        return expGrade;
    }

    private boolean isMaxGrade(UserEntity userEntity) {
        return getExpGrade(userEntity.expGrade) >= 120;
    }

    @Override
    public void onResultError(int i) {

    }
}

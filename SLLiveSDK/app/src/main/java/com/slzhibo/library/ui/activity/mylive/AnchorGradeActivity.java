package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
//import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.color;
import com.slzhibo.library.R;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.presenter.AnchorGradePresenter;
import com.slzhibo.library.ui.view.custom.AnchorGradeView;
import com.slzhibo.library.ui.view.iview.IAnchorGradeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;

public class AnchorGradeActivity extends BaseActivity<AnchorGradePresenter> implements IAnchorGradeView {
    private AnchorGradeView currentGradeView;
    private ImageView ivAvatar;
    private AnchorGradeView nextGradeView;
    private TextView tvCurrentLv;
    private TextView tvExperience;
    private TextView tvNextLv;
    private TextView tvNickName;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public AnchorGradePresenter createPresenter() {
        return new AnchorGradePresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_anchor_grade;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live_anchor_grade);
        this.tvNickName = (TextView) findViewById(R.id.tv_nick_name);
        this.tvExperience = (TextView) findViewById(R.id.tv_experience);
        this.tvCurrentLv = (TextView) findViewById(R.id.tv_current_lv);
        this.tvNextLv = (TextView) findViewById(R.id.tv_next_lv);
        this.ivAvatar = (ImageView) findViewById(R.id.iv_avatar);
        this.currentGradeView = (AnchorGradeView) findViewById(R.id.current_grade_view);
        this.nextGradeView = (AnchorGradeView) findViewById(R.id.next_grade_view);
        ((AnchorGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AnchorGradeActivity$YLANt_dh1uBWSGOsU5MH5AVis04 */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                AnchorGradeActivity.this.lambda$initListener$0$AnchorGradeActivity();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$AnchorGradeActivity() {
        ((AnchorGradePresenter) this.mPresenter).getData(this.mStateView, true);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorGradeView
    public void onDataSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            Context context = this.mContext;
            GlideUtils.loadAvatar(context, this.ivAvatar, anchorEntity.avatar, 6, ContextCompat.getColor(context, R.color.fq_colorWhite));
            this.tvNickName.setText(anchorEntity.nickname);
            this.tvExperience.setText(getExperienceTips(anchorEntity));
            this.tvCurrentLv.setText(getCurrentLv(anchorEntity));
            this.tvNextLv.setText(getNextLv(anchorEntity));
            if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
                this.nextGradeView.setVisibility(View.INVISIBLE);
                this.currentGradeView.initUserGrade(getExpGrade(String.valueOf(30)));
            } else {
                this.nextGradeView.setVisibility(View.VISIBLE);
                this.currentGradeView.initUserGrade(getExpGrade(anchorEntity.expGrade));
            }
            this.nextGradeView.initUserGrade(getNextExpGrade(anchorEntity.expGrade));
        }
    }

    private int getExpGrade(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    private int getNextExpGrade(String str) {
        int expGrade = getExpGrade(str) + 1;
        if (expGrade > 30) {
            return 30;
        }
        return expGrade;
    }

    private String getCurrentLv(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return getString(R.string.fq_my_live_grade_current_exp, String.valueOf(30), AppUtils.formatExp(anchorEntity.exp));
        }
        return getString(R.string.fq_my_live_grade_current_exp, AppUtils.formatExpGrade(anchorEntity.expGrade), AppUtils.formatExp(anchorEntity.exp));
    }

    private String getNextLv(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return "";
        }
        String valueOf = String.valueOf(getNextExpGrade(anchorEntity.expGrade));
        return getString(R.string.fq_my_live_grade_current_exp, valueOf, AppUtils.formatExp(anchorEntity.nextGradeExp));
    }

    private String getExperienceTips(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return getString(R.string.fq_my_live_grade_current_next_exp_tips, String.valueOf(anchorEntity.exp));
        }
        int string2int = NumberUtils.string2int(anchorEntity.nextGradeExp, 0) - NumberUtils.string2int(anchorEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return getString(R.string.fq_my_live_grade_next_exp_tips, String.valueOf(string2int), String.valueOf(getNextExpGrade(anchorEntity.expGrade)));
    }

    @Override
    public void onResultError(int i) {

    }
}

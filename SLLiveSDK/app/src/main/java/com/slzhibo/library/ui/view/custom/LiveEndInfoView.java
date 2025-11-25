package com.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
//import android.support.annotation.Nullable;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.SystemUtils;

public class LiveEndInfoView extends RelativeLayout implements View.OnClickListener {
    private AnchorEntity anchorEntity;
    private final Context mContext;
    private ImageView mHeadImg;
    private LiveEndClickListener mLiveEndClickListener;
    private TextView mTvAttention;
    private TextView mTvId;
    private TextView mTvLastEndTime;
    private TextView mTvLiveTime;
    private TextView mTvWatchNum;
    private TextView tvHomepage;
    private TextView tvLivePre;
    private UserNickNameGradeView userNickNameGradeView;

    public interface LiveEndClickListener {
        void onAttentionClick(View view);

        void onGoHomeClick();

        void onNavBackClick();
    }

    public LiveEndInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    @SuppressLint("WrongConstant")
    private void initView() {
        int i = 0;
        setPadding(0, (int) SystemUtils.dp2px(26.0f), 0, 0);
        setBackground(new ColorDrawable(Color.parseColor("#B3000000")));
        RelativeLayout.inflate(this.mContext, R.layout.fq_live_end_cover, this);
        this.mHeadImg = (ImageView) findViewById(R.id.iv_anchor_head);
        this.userNickNameGradeView = (UserNickNameGradeView) findViewById(R.id.user_nickname);
        this.mTvId = (TextView) findViewById(R.id.tv_anchor_id);
        this.mTvAttention = (TextView) findViewById(R.id.tv_attention_anchor);
        this.mTvLastEndTime = (TextView) findViewById(R.id.tv_live_end_tips);
        this.mTvWatchNum = (TextView) findViewById(R.id.tv_personal);
        this.mTvLiveTime = (TextView) findViewById(R.id.tv_time);
        this.tvLivePre = (TextView) findViewById(R.id.tv_live_pre);
        this.tvHomepage = (TextView) findViewById(R.id.tv_homepage);
        this.mTvAttention.setOnClickListener(this);
        this.tvHomepage.setOnClickListener(this);
        findViewById(R.id.tv_home).setOnClickListener(this);
        findViewById(R.id.iv_end_back).setOnClickListener(this);
        TextView textView = this.tvHomepage;
        if (!SysConfigInfoManager.getInstance().isEnableAnchorHomepage()) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void initData(LiveEndEntity liveEndEntity) {
        int i;
        Context context;
        if (liveEndEntity != null) {
            this.anchorEntity = new AnchorEntity();
            AnchorEntity anchorEntity2 = this.anchorEntity;
            anchorEntity2.userId = liveEndEntity.userId;
            anchorEntity2.avatar = liveEndEntity.avatar;
            anchorEntity2.nickname = liveEndEntity.nickname;
            anchorEntity2.sex = liveEndEntity.sex;
            anchorEntity2.expGrade = liveEndEntity.expGrade;
            anchorEntity2.role = liveEndEntity.role;
            anchorEntity2.guardType = liveEndEntity.guardType;
            anchorEntity2.nobilityType = liveEndEntity.nobilityType;
            anchorEntity2.openId = liveEndEntity.openId;
            anchorEntity2.appId = liveEndEntity.appId;
            this.userNickNameGradeView.initAnchorData(liveEndEntity.nickname, R.color.fq_colorWhite, liveEndEntity.sex, liveEndEntity.expGrade, liveEndEntity.nobilityType);
            setHeadImg(liveEndEntity.avatar);
            setTvLastEndTime(liveEndEntity.startTime);
            setTvWatchNum(TextUtils.isEmpty(liveEndEntity.maxPopularity) ? "0" : AppUtils.formatOnlineUserCount(liveEndEntity.maxPopularity));
            setTvLiveTime(liveEndEntity.startTime, liveEndEntity.endTime);
            setTvId(liveEndEntity.liveId);
            TextView textView = this.mTvAttention;
            if (liveEndEntity.isAttention()) {
                context = this.mContext;
                i = R.string.fq_home_btn_attention_yes;
            } else {
                context = this.mContext;
                i = R.string.fq_home_attention;
            }
            textView.setText(context.getString(i));
            this.mTvAttention.setSelected(liveEndEntity.isAttention());
            if (!TextUtils.isEmpty(liveEndEntity.herald)) {
                this.tvLivePre.setVisibility(View.VISIBLE);
                this.tvLivePre.setText(this.mContext.getString(R.string.fq_anchor_live_end_pre_notice_tips, DateUtils.getShortTime(NumberUtils.string2long(liveEndEntity.publishTime) * 1000), liveEndEntity.herald));
                return;
            }
            this.tvLivePre.setVisibility(View.GONE);
        }
    }

    private void setTvId(String str) {
        this.mTvId.setText(this.mContext.getString(R.string.fq_live_room_id, str));
    }

    private void setTvLastEndTime(String str) {
        String startLiveTime = DateUtils.getStartLiveTime(str);
        this.mTvLastEndTime.setText(this.mContext.getString(R.string.fq_last_live_state_time, startLiveTime));
    }

    private void setTvWatchNum(String str) {
        this.mTvWatchNum.setText(str);
    }

    private void setTvLiveTime(String str, String str2) {
        long string2long = NumberUtils.string2long(str2) - NumberUtils.string2long(str);
        String stringForTime = DateUtils.stringForTime(1000 * string2long);
        if (string2long < 0) {
            stringForTime = "00:00";
        }
        this.mTvLiveTime.setText(stringForTime);
    }

    public void setTvAttentionText(boolean z) {
        this.mTvAttention.setText(this.mContext.getString(z ? R.string.fq_home_btn_attention_yes : R.string.fq_home_attention));
        this.mTvAttention.setSelected(z);
    }

    private void setHeadImg(String str) {
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.mHeadImg, str, 6, ContextCompat.getColor(context, R.color.fq_colorWhite));
    }

    public void setLiveEndClickListener(LiveEndClickListener liveEndClickListener) {
        this.mLiveEndClickListener = liveEndClickListener;
    }

    public void onClick(View view) {
        LiveEndClickListener liveEndClickListener;
        LiveEndClickListener liveEndClickListener2;
        LiveEndClickListener liveEndClickListener3;
        int id = view.getId();
        if (id == R.id.tv_home && (liveEndClickListener3 = this.mLiveEndClickListener) != null) {
            liveEndClickListener3.onNavBackClick();
        }
        if (id == R.id.iv_end_back && (liveEndClickListener2 = this.mLiveEndClickListener) != null) {
            liveEndClickListener2.onGoHomeClick();
        }
        if (id == R.id.tv_attention_anchor && (liveEndClickListener = this.mLiveEndClickListener) != null) {
            liveEndClickListener.onAttentionClick(view);
        }
        if (id == R.id.tv_homepage) {
            AppUtils.onUserHomepageListener(this.mContext, this.anchorEntity);
        }
    }
}

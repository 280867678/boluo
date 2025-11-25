package com.blmvl.blvl.videoplayer;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.TooltipCompatHandler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.RechargeCoinDialogFragment;
import com.blmvl.blvl.event.CurSelectVideoIdEvent;
import com.blmvl.blvl.videoplayer.HVideoPlayer;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.ResizableImageView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import e.c.a.f.m0;
import e.c.a.i.a;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.c.a.k.x;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.q0;
import e.f.a.d.t;
import h.a.a.c;
import java.util.HashMap;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class HVideoPlayer extends StandardGSYVideoPlayer implements View.OnClickListener {
    public boolean isSubmited = false;
    public TextView mBtnGoInvite;
    public CustomTextView mBtnPayCoin;
    public TextView mBtnRechargeVip;
    public int mCurSeconds;
    public int mCurVideoDuration;
    public ImageView mImgSeekBack;
    public ImageView mImgSeekTo;
    public ImageView mImgStatus;
    public ResizableImageView mImgThumb;
    public LinearLayout mLayoutCoinVideoHint;
    public LinearLayout mLayoutRunOutHint;
    public FrameLayout mLayoutWatchVideoHint;
    public RelativeLayout mSurfaceContainer;
    public CustomTextView mTvCoinNum;
    public VideoBean mVideoBean;

    public HVideoPlayer(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buyVideoByCoin() {
        VideoBean videoBean = this.mVideoBean;
        if (videoBean != null) {
            d.b(videoBean.getId(), new a() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.3
                @Override // e.c.a.i.a
                public void onError() {
                    super.onError();
                }

                @Override // e.c.a.i.a
                public void onException(int i2, String str) {
                    super.onException(i2, str);
                    if (i2 == 1008) {
                        try {
                            new RechargeCoinDialogFragment().show(((AppCompatActivity) HVideoPlayer.this.getContext()).getSupportFragmentManager(), String.valueOf(HVideoPlayer.this.mVideoBean.getId()));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        m0.c(HVideoPlayer.this.getContext(), str);
                    }
                }

                @Override // e.c.a.i.a
                public void onNetworkError() {
                    super.onNetworkError();
                }

                @Override // e.c.a.i.a
                public void onSuccess(String str, String str2, boolean z, boolean z2) {
                    super.onSuccess(str, str2, z, z2);
                    c.d().a(new CurSelectVideoIdEvent(HVideoPlayer.this.mVideoBean.getId()));
                    m0.c(HVideoPlayer.this.getContext(), HVideoPlayer.this.getContext().getString(R.string.str_buy_success));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buyVideoByTicket() {
        VideoBean videoBean = this.mVideoBean;
        if (videoBean != null) {
            d.q(videoBean.getId(), new a() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.2
                @Override // e.c.a.i.a
                public void onException(int i2, String str) {
                    super.onException(i2, str);
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            m0.c(HVideoPlayer.this.getContext(), str);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }

                @Override // e.c.a.i.a
                public void onSuccess(String str, String str2, boolean z, boolean z2) {
                    super.onSuccess(str, str2, z, z2);
                    try {
                        c.d().a(new CurSelectVideoIdEvent(HVideoPlayer.this.mVideoBean.getId()));
                        m0.c(HVideoPlayer.this.getContext(), HVideoPlayer.this.getContext().getString(R.string.str_buy_success));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }

    private void hideAllHintView() {
        this.mLayoutWatchVideoHint.setVisibility(8);
        this.mLayoutCoinVideoHint.setVisibility(8);
        this.mLayoutRunOutHint.setVisibility(8);
    }

    private void hideThumbView() {
        if (this.mImgThumb.getVisibility() == 0) {
            setViewShowState(this.mImgThumb, 8);
        }
    }

    private void initAction() {
        try {
            this.mImgStatus.setOnClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void initSuperView() {
        this.mTitleTextView = (TextView) findViewById(R.id.title);
        this.mBackButton = (ImageView) findViewById(R.id.back);
        this.mCurrentTimeTextView = (TextView) findViewById(R.id.current);
        this.mProgressBar = (SeekBar) findViewById(R.id.progress);
        this.mTotalTimeTextView = (TextView) findViewById(R.id.total);
        this.mLockScreen = (ImageView) findViewById(R.id.lock_screen);
        this.mLoadingProgressBar = findViewById(R.id.loading);
        this.mBottomProgressBar = (ProgressBar) findViewById(R.id.bottom_progressbar);
        if (isIfCurrentIsFullscreen()) {
            this.mTitleTextView.setVisibility(0);
        } else {
            this.mTitleTextView.setVisibility(8);
        }
    }

    private void initViews() {
        initSuperView();
        this.mSurfaceContainer = (RelativeLayout) findViewById(R.id.surface_container);
        this.mImgStatus = (ImageView) findViewById(R.id.img_status);
        this.mFullscreenButton = (ImageView) findViewById(R.id.fullscreen);
        this.mImgThumb = (ResizableImageView) findViewById(R.id.img_thumb);
        this.mLayoutWatchVideoHint = (FrameLayout) findViewById(R.id.layout_watch_video_hint);
        this.mLayoutCoinVideoHint = (LinearLayout) findViewById(R.id.layout_coin_video_hint);
        this.mLayoutRunOutHint = (LinearLayout) findViewById(R.id.layout_run_out_hint);
        this.mTvCoinNum = (CustomTextView) findViewById(R.id.tv_coin_num);
        this.mBtnGoInvite = (TextView) findViewById(R.id.btn_go_invite);
        this.mBtnRechargeVip = (TextView) findViewById(R.id.btn_recharge_vip);
        this.mBtnGoInvite.setOnClickListener(this);
        this.mBtnRechargeVip.setOnClickListener(this);
        this.mLayoutCoinVideoHint.setPadding(n.a(getContext(), 12), n.a(getContext(), 12), n.a(getContext(), 12), n.a(getContext(), 12));
        this.mLayoutRunOutHint.setPadding(n.a(getContext(), 12), n.a(getContext(), 12), n.a(getContext(), 12), n.a(getContext(), 12));
        this.mBtnPayCoin = (CustomTextView) findViewById(R.id.btn_pay_coin);
        this.mBtnPayCoin.setOnClickListener(this);
        this.mImgSeekBack = (ImageView) findViewById(R.id.img_seek_back);
        this.mImgSeekTo = (ImageView) findViewById(R.id.img_seek_to);
        this.mImgSeekBack.setOnClickListener(this);
        this.mImgSeekTo.setOnClickListener(this);
        if (isIfCurrentIsFullscreen()) {
            this.mImgSeekBack.setVisibility(0);
            this.mImgSeekTo.setVisibility(0);
            return;
        }
        this.mImgSeekBack.setVisibility(8);
        this.mImgSeekTo.setVisibility(8);
    }

    private void showBuyDialog() {
        if (this.mVideoBean != null) {
            e.c.a.f.m0 m0Var = new e.c.a.f.m0(getContext(), this.mVideoBean);
            m0Var.a(new m0.a() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.1
                @Override // e.c.a.f.m0.a
                public void onBuyTicket() {
                    HVideoPlayer.this.buyVideoByTicket();
                }

                @Override // e.c.a.f.m0.a
                public void onConfirmBuy() {
                    HVideoPlayer.this.buyVideoByCoin();
                }
            });
            m.a(getContext(), m0Var);
        }
    }

    private void showCoinVideoHintView() {
        this.mLayoutWatchVideoHint.setVisibility(0);
        this.mLayoutCoinVideoHint.setVisibility(0);
        this.mLayoutRunOutHint.setVisibility(8);
    }

    private void showRunOutView() {
        this.mLayoutWatchVideoHint.setVisibility(0);
        this.mLayoutCoinVideoHint.setVisibility(8);
        this.mLayoutRunOutHint.setVisibility(0);
    }

    private void showThumbView() {
        if (this.mImgThumb.getVisibility() != 0) {
            setViewShowState(this.mImgThumb, 0);
        }
    }

    private void startPlayVideo(VideoBean videoBean) {
        try {
            if (!TextUtils.isEmpty(videoBean.getPlay_url())) {
                setUp(videoBean.getPlay_url(), true, q0.a(videoBean.getTitle()));
                startPlayLogic();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void subWatchLog() {
        try {
            if (this.mVideoBean == null) {
                return;
            }
            if (this.mVideoBean.getUser() == null || AppUser.getInstance().getUser() == null || this.mVideoBean.getUser().getUid() != AppUser.getInstance().getUser().getUid()) {
                HashMap hashMap = new HashMap();
                hashMap.put(String.valueOf(this.mVideoBean.getId()), Integer.valueOf(this.mCurSeconds));
                b0.D().l(JSON.toJSONString(hashMap));
                x.b().a(this.mVideoBean);
            }
        } catch (Exception e2) {
            try {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    private void updateStartImg() {
        try {
            if (!(this.mCurrentState == 2 || this.mCurrentState == 0 || this.mCurrentState == 1 || this.mCurrentState == 3)) {
                this.mImgStatus.setImageResource(R.drawable.icon_video_play);
            }
            this.mImgStatus.setImageResource(R.drawable.icon_video_pause);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(int i2, int i3, int i4, int i5) {
        try {
            this.mCurSeconds = i4 / 1000;
            this.mCurVideoDuration = i5 / 1000;
            this.mProgressBar.setProgress(i2);
            this.mProgressBar.setSecondaryProgress(i3);
            if (this.mCurSeconds > 0 && !this.isSubmited) {
                this.isSubmited = true;
                subWatchLog();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToClear() {
        super.changeUiToClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToCompleteClear() {
        super.changeUiToCompleteClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingBufferingClear() {
        super.changeUiToPlayingBufferingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPrepareingClear() {
        super.changeUiToPrepareingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.view_h_video_player;
    }

    public ImageView getLockView() {
        return this.mLockScreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        super.hideAllWidget();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        try {
            initViews();
            initAction();
            setGSYVideoProgressListener(new e.s.a.f.d() { // from class: e.c.a.l.a
                @Override // e.s.a.f.d
                public final void a(int i2, int i3, int i4, int i5) {
                    HVideoPlayer.this.a(i2, i3, i4, i5);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.img_status) {
            clickStartIcon();
        } else if (view.getId() == R.id.back) {
            if (!isIfCurrentIsFullscreen()) {
                ((Activity) getContext()).finish();
            }
        } else if (view.getId() == R.id.btn_go_invite) {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                MyQRCodeActivity.a(getContext());
            }
        } else if (view.getId() == R.id.btn_recharge_vip) {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                BuyMemberActivity.a(getContext());
            }
        } else if (view.getId() == R.id.btn_pay_coin) {
            try {
                if (isIfCurrentIsFullscreen()) {
                    onBackFullscreen();
                } else {
                    showBuyDialog();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.img_seek_back) {
            if (this.mCurrentState == 2) {
                getGSYVideoManager().seekTo(Math.max(getGSYVideoManager().getCurrentPosition() - TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS, 0L));
            }
        } else if (view.getId() == R.id.img_seek_to && this.mCurrentState == 2) {
            getGSYVideoManager().seekTo(Math.min(getGSYVideoManager().getCurrentPosition() + TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS, getGSYVideoManager().getDuration()));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void onClickUiToggle() {
        if (isIfCurrentIsFullscreen()) {
            super.onClickUiToggle();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, e.s.a.i.d.b.c
    public void onSurfaceUpdated(Surface surface) {
        super.onSurfaceUpdated(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        super.release();
        this.isSubmited = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i2) {
        try {
            super.resolveUIState(i2);
            if (i2 == 0) {
                t.a("----------CURRENT_STATE_NORMAL-------");
                changeUiToNormal();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i2 == 1) {
                t.a("----------CURRENT_STATE_PREPAREING-------");
                changeUiToPreparingShow();
                showThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i2 == 2) {
                t.a("----------CURRENT_STATE_PLAYING-------");
                changeUiToPlayingShow();
                hideThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i2 == 3) {
                t.a("----CURRENT_STATE_PLAYING_BUFFERING_START----");
                changeUiToPlayingBufferingShow();
                hideThumbView();
            } else if (i2 == 5) {
                t.a("----------CURRENT_STATE_PAUSE-------");
                changeUiToPauseShow();
                hideThumbView();
                cancelDismissControlViewTimer();
            } else if (i2 == 6) {
                t.a("----------CURRENT_STATE_AUTO_COMPLETE-------");
                changeUiToCompleteShow();
                showThumbView();
                cancelDismissControlViewTimer();
                if (isIfCurrentIsFullscreen()) {
                    backFromFull(getContext());
                }
            } else if (i2 == 7) {
                t.a("----------CURRENT_STATE_ERROR-------");
                try {
                    showThumbView();
                    changeUiToError();
                    e.f.a.d.m0.c(getContext(), getContext().getString(R.string.str_play_fail_hint));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            updateStartImg();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
        startPlayVideo(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVideoData(VideoBean r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L_0x000d
            r5.isSubmited = r2     // Catch: Exception -> 0x0082
            r5.setUp(r0, r1, r0)     // Catch: Exception -> 0x0082
            r5.mCurSeconds = r2     // Catch: Exception -> 0x0082
        L_0x000d:
            r5.mVideoBean = r6     // Catch: Exception -> 0x0082
            r5.hideAllHintView()     // Catch: Exception -> 0x0082
            android.content.Context r0 = r5.getContext()     // Catch: Exception -> 0x0082
            java.lang.String r3 = r6.getCover_thumb_url()     // Catch: Exception -> 0x0082
            java.lang.String r3 = e.f.a.d.q0.a(r3)     // Catch: Exception -> 0x0082
            com.comod.baselib.view.ResizableImageView r4 = r5.mImgThumb     // Catch: Exception -> 0x0082
            e.c.a.k.s.c(r0, r3, r4)     // Catch: Exception -> 0x0082
            int r0 = r6.getCoins()     // Catch: Exception -> 0x0082
            if (r0 <= 0) goto L_0x006e
            int r0 = r6.getIs_pay()     // Catch: Exception -> 0x0082
            if (r0 == r1) goto L_0x0068
            com.blmvl.blvl.bean.UserBean r0 = r6.getUser()     // Catch: Exception -> 0x0082
            int r0 = r0.getUid()     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.AppUser r3 = com.blmvl.blvl.bean.AppUser.getInstance()     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.UserBean r3 = r3.getUser()     // Catch: Exception -> 0x0082
            int r3 = r3.getUid()     // Catch: Exception -> 0x0082
            if (r0 != r3) goto L_0x0046
            goto L_0x0068
        L_0x0046:
            r5.showCoinVideoHintView()     // Catch: Exception -> 0x0082
            com.comod.baselib.view.CustomTextView r6 = r5.mTvCoinNum     // Catch: Exception -> 0x0082
            java.lang.String r7 = "该视频需要花费%s%s"
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.VideoBean r3 = r5.mVideoBean     // Catch: Exception -> 0x0082
            int r3 = r3.getCoins()     // Catch: Exception -> 0x0082
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: Exception -> 0x0082
            r0[r2] = r3     // Catch: Exception -> 0x0082
            java.lang.String r2 = "鑽石"
            r0[r1] = r2     // Catch: Exception -> 0x0082
            java.lang.String r7 = java.lang.String.format(r7, r0)     // Catch: Exception -> 0x0082
            r6.setText(r7)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x0068:
            if (r7 == 0) goto L_0x0086
            r5.startPlayVideo(r6)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x006e:
            e.c.a.k.x r0 = e.c.a.k.x.b()     // Catch: Exception -> 0x0082
            boolean r0 = r0.b(r6)     // Catch: Exception -> 0x0082
            if (r0 == 0) goto L_0x007e
            if (r7 == 0) goto L_0x0086
            r5.startPlayVideo(r6)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x007e:
            r5.showRunOutView()     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x0082:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blmvl.blvl.videoplayer.HVideoPlayer.setVideoData(com.blmvl.blvl.bean.VideoBean, boolean):void");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i2) {
        super.setViewShowState(view, i2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void startDismissControlViewTimer() {
        if (isIfCurrentIsFullscreen()) {
            super.startDismissControlViewTimer();
        }
    }

    public HVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public HVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

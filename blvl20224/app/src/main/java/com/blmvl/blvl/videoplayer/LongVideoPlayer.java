package com.blmvl.blvl.videoplayer;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.comod.baselib.view.ResizableImageView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import e.c.a.k.s;
import e.f.a.d.m0;
import e.f.a.d.t;
import e.q.c.a;
import e.s.a.f.d;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class LongVideoPlayer extends StandardGSYVideoPlayer implements View.OnClickListener {
    public Context mContext;
    public int mCurSeconds;
    public int mCurVideoDuration;
    public ImageView mImgStatus;
    public ResizableImageView mImgThumb;
    public LinearLayout mLayoutComment;
    public RelativeLayout mSurfaceContainer;
    public VideoBean mVideoBean;

    public LongVideoPlayer(Context context) {
        super(context);
        this.mContext = context;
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
    }

    private void initViews() {
        initSuperView();
        this.mSurfaceContainer = (RelativeLayout) findViewById(R.id.surface_container);
        this.mImgStatus = (ImageView) findViewById(R.id.img_status);
        this.mFullscreenButton = (ImageView) findViewById(R.id.fullscreen);
        this.mImgThumb = (ResizableImageView) findViewById(R.id.img_thumb);
        this.mLayoutComment = (LinearLayout) findViewById(R.id.layout_comment);
        this.mLayoutComment.setOnClickListener(this);
    }

    private void showCommentDialog() {
        try {
            if (this.mVideoBean != null) {
                VideoCommentDialog videoCommentDialog = new VideoCommentDialog(getContext(), this.mVideoBean);
                a.C0114a aVar = new a.C0114a(getContext());
                aVar.a((Boolean) false);
                aVar.a(videoCommentDialog);
                videoCommentDialog.o();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void showThumbView() {
        if (this.mImgThumb.getVisibility() != 0) {
            setViewShowState(this.mImgThumb, 0);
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
        return R.layout.view_video_player_detail;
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
            setGSYVideoProgressListener(new d() { // from class: e.c.a.l.b
                @Override // e.s.a.f.d
                public final void a(int i2, int i3, int i4, int i5) {
                    LongVideoPlayer.this.a(i2, i3, i4, i5);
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
        } else if (view.getId() != R.id.layout_comment) {
        } else {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                showCommentDialog();
            }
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
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i2) {
        try {
            super.resolveUIState(i2);
            if (i2 == 0) {
                changeUiToNormal();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i2 == 1) {
                changeUiToPreparingShow();
                showThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i2 == 2) {
                changeUiToPlayingShow();
                hideThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i2 == 3) {
                changeUiToPlayingBufferingShow();
                showThumbView();
                t.a("-----CURRENT_STATE_PLAYING_BUFFERING_START------");
            } else if (i2 == 5) {
                changeUiToPauseShow();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i2 == 6) {
                changeUiToCompleteShow();
                showThumbView();
                cancelDismissControlViewTimer();
                t.a("-----CURRENT_STATE_AUTO_COMPLETE------");
            } else if (i2 == 7) {
                try {
                    showThumbView();
                    changeUiToError();
                    m0.c(getContext(), getContext().getString(R.string.str_play_fail_hint));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            updateStartImg();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void setSimpleView() {
        this.mLayoutComment.setVisibility(8);
        this.mImgThumb.setVisibility(8);
        this.mFullscreenButton.setVisibility(8);
    }

    public void setVideoData(VideoBean videoBean) {
        try {
            this.mVideoBean = videoBean;
            s.a(getContext(), e.c.a.k.t.a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.mImgThumb);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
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

    public LongVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public LongVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

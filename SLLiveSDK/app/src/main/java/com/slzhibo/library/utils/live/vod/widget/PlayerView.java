package com.slzhibo.library.utils.live.vod.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
//import android.support.v4.content.ContextCompat;
//import android.support.v4.media.session.PlaybackStateCompat;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.ui.adapter.VodReportTypeAdapter;
import com.slzhibo.library.ui.view.dialog.StreamResolutionDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.vod.adapter.StreamSelectAdapter;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.utils.NetworkUtils;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import java.util.ArrayList;
import java.util.List;
//import org.slf4j.Marker;

public class PlayerView {
    private static final int MESSAGE_HIDE_CENTER_BOX = 4;
    private static final int MESSAGE_RESTART_PLAY = 5;
    private static final int MESSAGE_SEEK_NEW_POSITION = 3;
    private static final int MESSAGE_SHOW_PROGRESS = 1;
    public static final int MODE_PREVIEW = 0;
    public static final int MODE_RELEASE = 1;
    private final AudioManager audioManager;
    private final int autoConnectTime = 5000;
    private boolean bgState;
    private float brightness;
    private final SeekBar brightnessController;
    private int currentPosition;
    private int currentSelect;
    private int currentShowType = 0;
    private String currentUrl;
    private long duration;
    private final int initHeight;
    private final boolean isAutoReConnect;
    private boolean isDragging;
    private boolean isErrorStop;
    private boolean isGNetWork;
    private boolean isHasSwitchStream;
    private boolean isPlay;
    private boolean isPortrait;
    private boolean isShowControlPanel;
    private final ImageView ivBigPlayer;
    private final ImageView ivInfo;
    private final ImageView ivSmallplayer;
    private final ImageView iv_back;
    private final ImageView iv_rotation;
    private final ImageView iv_trumb;
    private final List<HJProductUrlEntity> listVideos = new ArrayList();
    private final View ll_bottombar;
    private final View ll_topbar;
    private final Activity mActivity;
    private VodReportTypeAdapter mAdapter;
    private final Context mContext;
    private Handler mHandler;
    private final int mMaxVolume;
    private OnPlayVodListener mOnPlayVodListener;
    private final SeekBar.OnSeekBarChangeListener mSeekListener;
    private final int mode;
    private long newPosition = -1;
    private final SeekBar.OnSeekBarChangeListener onBrightnessControllerChangeListener;
    private final View.OnClickListener onClickListener;
    private IMediaPlayer.OnInfoListener onInfoListener;
    private final SeekBar.OnSeekBarChangeListener onVolumeControllerChangeListener;
    private final OrientationEventListener orientationEventListener;
    private final LayoutQuery query;
    private String reportTypeCode;
    private final RelativeLayout rl_box;
    private final RecyclerView rvReport;
    private final RecyclerView rvStreamSelect;
    private final int screenWidthPixels;
    private final View settingsContainer;
    private int status = 330;
    private StreamResolutionDialog streamResolutionDialog;
    private final StreamSelectAdapter streamSelectAdapter;
    private final RelativeLayout streamSelectView;
    private final View submitRoot;
    private final TextView tvBottomTitle;
    private final TextView tvResolutionName;
    private final TextView tvSubmit;
    private final SeekBar videoPlaySeekBar;
    private IjkVideoView videoView;
    private int volume;
    private final SeekBar volumeController;

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showReportUI() {
        hideStatusUI();
        this.submitRoot.setVisibility(View.VISIBLE);
    }

    public void setBrightness(int i) {
        WindowManager.LayoutParams attributes = this.mActivity.getWindow().getAttributes();
        if (this.brightness < 0.0f) {
            this.brightness = this.mActivity.getWindow().getAttributes().screenBrightness;
            float f = this.brightness;
            if (f <= 0.0f) {
                this.brightness = 0.5f;
            } else if (f < 0.01f) {
                this.brightness = 0.01f;
            }
        }
        if (i < 1) {
            i = 1;
        }
        if (i > 100) {
            i = 100;
        }
        attributes.screenBrightness = (((float) i) * 1.0f) / 100.0f;
        float f2 = attributes.screenBrightness;
        if (f2 > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f2 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        this.mActivity.getWindow().setAttributes(attributes);
    }

    public PlayerView(Activity activity, View view, int i) {
        boolean z = true;
        this.isGNetWork = true;
        this.isErrorStop = true;
        this.isPortrait = true;
        this.isAutoReConnect = true;
        this.mHandler = new Handler(Looper.getMainLooper()) {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass1 */

            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    long syncProgress = PlayerView.this.syncProgress();
                    if (!PlayerView.this.isDragging && PlayerView.this.status != 336) {
                        sendMessageDelayed(obtainMessage(1), 1000 - (syncProgress % 1000));
                        PlayerView.this.updatePausePlay();
                    }
                } else if (i != 3) {
                    if (i == 4) {
                        PlayerView.this.query.id(R.id.app_video_volume_box).gone();
                        PlayerView.this.query.id(R.id.app_video_brightness_box).gone();
                        PlayerView.this.query.id(R.id.app_video_fastForward_box).gone();
                    } else if (i == 5) {
                        PlayerView.this.status = 331;
                        PlayerView.this.startPlay();
                        PlayerView.this.updatePausePlay();
                    }
                } else if (PlayerView.this.newPosition >= 0) {
                    PlayerView.this.videoView.seekTo((int) PlayerView.this.newPosition);
                    PlayerView.this.newPosition = -1;
                }
            }
        };
        this.onClickListener = new View.OnClickListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass2 */

            @SuppressLint({"SourceLockedOrientationActivity"})
            public void onClick(View view) {
                if (view.getId() == R.id.app_video_menu) {
                    PlayerView.this.showMenu();
                } else if (view.getId() == R.id.app_video_stream) {
                    if (PlayerView.this.isPreViewMode()) {
                        PlayerView.this.streamResolutionDialog.showPopupWindow(PlayerView.this.tvResolutionName);
                    } else {
                        PlayerView.this.showStreamSelectView();
                    }
                } else if (view.getId() == R.id.ijk_iv_rotation) {
                    PlayerView.this.toggleFullScreen();
                } else if (view.getId() == R.id.app_video_play || view.getId() == R.id.play_icon) {
                    if (PlayerView.this.isPlay) {
                        PlayerView.this.ivSmallplayer.setImageResource(R.drawable.fq_hj_icon_player_play_small);
                        PlayerView.this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_play);
                        PlayerView.this.pausePlay();
                        PlayerView.this.hideStatusUI();
                        PlayerView.this.isPlay = false;
                        return;
                    }
                    PlayerView.this.isPlay = true;
                    PlayerView.this.ivSmallplayer.setImageResource(R.drawable.fq_hj_simple_player_icon_media_pause);
                    PlayerView.this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_pause_big);
                    PlayerView.this.startPlay();
                    if (PlayerView.this.videoView.isPlaying()) {
                        PlayerView.this.status = PlayStateParams.STATE_PREPARING;
                        PlayerView.this.hideStatusUI();
                    }
                } else if (view.getId() == R.id.app_video_finish) {
                    if (!PlayerView.this.isPortrait) {
                        PlayerView.this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    } else {
                        PlayerView.this.mActivity.finish();
                    }
                } else if (view.getId() == R.id.app_video_netTie_icon) {
                    PlayerView.this.isGNetWork = false;
                    PlayerView.this.hideStatusUI();
                    PlayerView.this.startPlay();
                    PlayerView.this.updatePausePlay();
                } else if (view.getId() == R.id.tv_submit_top) {
                    PlayerView.this.showReportUI();
                }
            }
        };
        this.mSeekListener = new SeekBar.OnSeekBarChangeListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass3 */

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (i == 1000) {
                    PlayerView.this.mHandler.removeMessages(1);
                }
                if (PlayerView.this.mOnPlayVodListener != null) {
                    PlayerView.this.mOnPlayVodListener.onProgressChange(i);
                }
                if (z) {
                    String generateTime = PlayerView.this.generateTime((long) ((int) ((((double) (PlayerView.this.getDuration() * ((long) i))) * 1.0d) / 1000.0d)));
                    PlayerView.this.query.id(R.id.app_video_currentTime).text(generateTime);
                    PlayerView.this.query.id(R.id.app_video_currentTime_full).text(generateTime);
                    PlayerView.this.query.id(R.id.app_video_currentTime_left).text(generateTime);
                }
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                PlayerView.this.isDragging = true;
                PlayerView.this.mHandler.removeMessages(1);
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                PlayerView.this.videoView.seekTo((int) ((((double) (PlayerView.this.getDuration() * ((long) seekBar.getProgress()))) * 1.0d) / 1000.0d));
                PlayerView.this.mHandler.removeMessages(1);
                PlayerView.this.isDragging = false;
                PlayerView.this.mHandler.sendEmptyMessageDelayed(1, 1000);
            }
        };
        this.onBrightnessControllerChangeListener = new SeekBar.OnSeekBarChangeListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass4 */

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                PlayerView.this.setBrightness(i);
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                PlayerView.this.brightness = -1.0f;
            }
        };
        this.onVolumeControllerChangeListener = new SeekBar.OnSeekBarChangeListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass5 */

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    int i2 = (int) (((double) (PlayerView.this.mMaxVolume * i)) * 0.01d);
                    if (i2 > PlayerView.this.mMaxVolume) {
                        i2 = PlayerView.this.mMaxVolume;
                    } else if (i2 < 0) {
                        i2 = 0;
                    }
                    PlayerView.this.audioManager.setStreamVolume(3, i2, 0);
                }
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                PlayerView.this.volume = -1;
            }
        };
        this.mActivity = activity;
        this.mContext = activity;
        this.mode = i;
        this.rl_box = (RelativeLayout) view.findViewById(R.id.app_video_box);
        try {
            IjkMediaPlayer.loadLibrariesOnce(null);
            IjkMediaPlayer.native_profileBegin("libfqplayer.so");
            this.videoView = new IjkVideoView(this.mActivity);
            this.rl_box.addView(this.videoView, 0, new RelativeLayout.LayoutParams(-1, -1));
        } catch (Throwable unused) {
        }
        this.screenWidthPixels = this.mContext.getResources().getDisplayMetrics().widthPixels;
        this.audioManager = (AudioManager) this.mContext.getSystemService(Context.AUDIO_SERVICE);
        this.mMaxVolume = this.audioManager.getStreamMaxVolume(3);
        this.query = new LayoutQuery(this.mActivity, view);
        this.settingsContainer = view.findViewById(R.id.simple_player_settings_container);
        this.settingsContainer.setVisibility(View.GONE);
        this.volumeController = (SeekBar) view.findViewById(R.id.simple_player_volume_controller);
        this.volumeController.setMax(100);
        this.volumeController.setOnSeekBarChangeListener(this.onVolumeControllerChangeListener);
        this.brightnessController = (SeekBar) view.findViewById(R.id.simple_player_brightness_controller);
        this.brightnessController.setMax(100);
        try {
            WindowManager.LayoutParams attributes = this.mActivity.getWindow().getAttributes();
            attributes.screenBrightness = (((float) Settings.System.getInt(this.mContext.getContentResolver(), "screen_brightness")) * 1.0f) / 255.0f;
            this.mActivity.getWindow().setAttributes(attributes);
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
        this.brightnessController.setOnSeekBarChangeListener(this.onBrightnessControllerChangeListener);
        this.streamSelectView = (RelativeLayout) view.findViewById(R.id.simple_player_select_stream_container);
        this.rvStreamSelect = (RecyclerView) view.findViewById(R.id.simple_player_select_streams_list);
        this.ll_topbar = view.findViewById(R.id.app_video_top_box);
        this.ll_bottombar = view.findViewById(R.id.ll_bottom_bar);
        this.iv_trumb = (ImageView) view.findViewById(R.id.iv_trumb);
        this.iv_back = (ImageView) view.findViewById(R.id.app_video_finish);
        this.ivInfo = (ImageView) view.findViewById(R.id.app_video_menu);
        this.ivSmallplayer = (ImageView) view.findViewById(R.id.app_video_play);
        this.ivSmallplayer.setVisibility(View.GONE);
        this.ivBigPlayer = (ImageView) view.findViewById(R.id.play_icon);
        this.iv_rotation = (ImageView) view.findViewById(R.id.ijk_iv_rotation);
        this.tvResolutionName = (TextView) view.findViewById(R.id.app_video_stream);
        this.videoPlaySeekBar = (SeekBar) view.findViewById(R.id.app_video_seekBar);
        this.tvBottomTitle = (TextView) view.findViewById(R.id.app_video_title_bottom);
        view.findViewById(R.id.tv_submit_top).setOnClickListener(this.onClickListener);
        this.query.id(R.id.ll_more_bg).gone();
        this.submitRoot = view.findViewById(R.id.rl_report);
        this.submitRoot.setVisibility(View.GONE);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit_report);
        this.videoPlaySeekBar.setMax(1000);
        this.videoPlaySeekBar.setOnSeekBarChangeListener(this.mSeekListener);
        this.ivSmallplayer.setOnClickListener(this.onClickListener);
        this.ivBigPlayer.setOnClickListener(this.onClickListener);
        this.iv_rotation.setOnClickListener(this.onClickListener);
        this.tvResolutionName.setOnClickListener(this.onClickListener);
        this.iv_back.setOnClickListener(this.onClickListener);
        this.ivInfo.setOnClickListener(this.onClickListener);
        this.query.id(R.id.app_video_netTie_icon).clicked(this.onClickListener);
        this.query.id(R.id.app_video_title).gone();
        this.videoView.setOnInfoListener(new IMediaPlayer.OnInfoListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass6 */

            @Override // com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
                PlayerView.this.statusChange(i);
                if (PlayerView.this.onInfoListener == null) {
                    return true;
                }
                PlayerView.this.onInfoListener.onInfo(iMediaPlayer, i, i2);
                return true;
            }
        });
        this.streamSelectAdapter = new StreamSelectAdapter(R.layout.fq_hj_simple_player_list_item);
        this.rvStreamSelect.setAdapter(this.streamSelectAdapter);
        this.rvStreamSelect.setLayoutManager(new LinearLayoutManager(this.mActivity, RecyclerView.VERTICAL, false));
        this.rvStreamSelect.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_color_transparent));
        this.streamSelectAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass7 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PlayerView.this.hideStreamSelectView();
                if (PlayerView.this.currentSelect != i) {
                    PlayerView.this.currentSelect = i;
                    PlayerView.this.switchStream(i);
                    for (int i2 = 0; i2 < PlayerView.this.listVideos.size(); i2++) {
                        ((HJProductUrlEntity) PlayerView.this.listVideos.get(i2)).select = i2 == i;
                    }
                    PlayerView.this.streamSelectAdapter.notifyDataSetChanged();
                    PlayerView.this.isPlay = true;
                    PlayerView.this.startPlay();
                }
            }
        });
        final GestureDetector gestureDetector = new GestureDetector(this.mContext, new PlayerGestureListener());
        this.rl_box.setClickable(true);
        this.rl_box.setOnTouchListener(new View.OnTouchListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass8 */

            public boolean onTouch(View view, MotionEvent motionEvent) {
                motionEvent.getAction();
                if (gestureDetector.onTouchEvent(motionEvent)) {
                    return true;
                }
                if ((motionEvent.getAction() & 255) != 1) {
                    return false;
                }
                PlayerView.this.endGesture();
                return false;
            }
        });
        this.orientationEventListener = new OrientationEventListener(this.mActivity) {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass9 */

            public void onOrientationChanged(int i) {
                if ((i < 0 || i > 30) && i < 330 && (i < 150 || i > 210)) {
                    if (((i >= 90 && i <= 120) || (i >= 240 && i <= 300)) && !PlayerView.this.isPortrait) {
                        PlayerView.this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
                        PlayerView.this.orientationEventListener.disable();
                    }
                } else if (PlayerView.this.isPortrait) {
                    PlayerView.this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
                    PlayerView.this.orientationEventListener.disable();
                }
            }
        };
        this.isPortrait = getScreenOrientation() == 1 && z;
        this.initHeight = this.rl_box.getLayoutParams().height;
        hideAll();
        this.query.id(R.id.iv_trumb).visible();
        this.rvReport = (RecyclerView) view.findViewById(R.id.ry_report_content);
        if (isPreViewMode()) {
            this.iv_rotation.setVisibility(View.GONE);
            this.ll_topbar.setVisibility(View.GONE);
            this.query.id(R.id.app_video_currentTime_full).gone();
            this.query.id(R.id.app_video_endTime_full).gone();
            this.query.id(R.id.app_video_lift).visible();
            this.streamResolutionDialog = new StreamResolutionDialog(this.mContext);
            this.streamResolutionDialog.setPopupGravity(48).setOffsetY(-20);
            this.streamResolutionDialog.setOnSpinnerItemClickListener(new StreamResolutionDialog.OnSpinnerItemClickListener() {
                /* class com.slzhibo.library.utils.live.vod.widget.$$Lambda$PlayerView$T0bCqUVlyCoKKUBazDJ09QS3qY0 */

                @Override // com.slzhibo.library.ui.view.dialog.StreamResolutionDialog.OnSpinnerItemClickListener
                public final void onItemClick(int i) {
                    PlayerView.this.lambda$new$0$PlayerView(i);
                }
            });
            this.tvResolutionName.setVisibility(View.VISIBLE);
        } else {
            this.tvResolutionName.setVisibility(View.GONE);
            this.iv_rotation.setVisibility(View.VISIBLE);
            this.ll_topbar.setVisibility(View.VISIBLE);
            this.query.id(R.id.app_video_currentTime_full).visible();
            this.query.id(R.id.app_video_endTime_full).visible();
            this.query.id(R.id.app_video_lift).gone();
        }
        initAdapter();
    }

    public PlayerView setBottomTitle(String str) {
        this.tvBottomTitle.setVisibility(View.VISIBLE);
        this.tvBottomTitle.setText(str);
        return this;
    }

    /* access modifiers changed from: private */
    /* renamed from: changeStream */
    public void lambda$new$0$PlayerView(int i) {
        if (this.currentSelect != i) {
            this.currentSelect = i;
            switchStream(i);
            for (int i2 = 0; i2 < this.listVideos.size(); i2++) {
                this.listVideos.get(i2).select = i2 == i;
            }
            StreamResolutionDialog streamResolutionDialog2 = this.streamResolutionDialog;
            if (streamResolutionDialog2 != null) {
                streamResolutionDialog2.notifyAdapter();
            }
            StreamSelectAdapter streamSelectAdapter2 = this.streamSelectAdapter;
            if (streamSelectAdapter2 != null) {
                streamSelectAdapter2.notifyDataSetChanged();
            }
            startPlay();
        }
    }

    private void initAdapter() {
        this.mAdapter = new VodReportTypeAdapter(R.layout.fq_hj_item_report_type);
        this.rvReport.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.rvReport.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.rvReport);
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.$$Lambda$PlayerView$2tSDw3IWKQB0rJLQT1X0gIEmXOE */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PlayerView.this.lambda$initAdapter$1$PlayerView(baseQuickAdapter, view, i);
            }
        });
        this.tvSubmit.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass10 */

            public void onClick(View view) {
                if (PlayerView.this.tvSubmit.isSelected()) {
                    PlayerView.this.mOnPlayVodListener.onSubmitReport(view, PlayerView.this.reportTypeCode);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initAdapter$1$PlayerView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ReportTypeEntity reportTypeEntity = (ReportTypeEntity) baseQuickAdapter.getItem(i);
        if (reportTypeEntity != null && this.tvSubmit.isEnabled()) {
            this.reportTypeCode = reportTypeEntity.code;
            this.mAdapter.setSelectedPosition(i);
            this.tvSubmit.setSelected(true);
        }
    }

    public void setReportData(List<ReportTypeEntity> list) {
        this.mAdapter.setNewData(list);
    }

    public PlayerView onPause() {
        this.bgState = !this.videoView.isPlaying();
        getCurrentPosition();
        this.videoView.onPause();
        return this;
    }

    public PlayerView onResume() {
        this.videoView.onResume();
        this.videoView.seekTo(this.currentPosition);
        if (this.bgState != false) {
            pausePlay();
        }
        return this;
    }

    public PlayerView onDestroy() {
        this.orientationEventListener.disable();
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler = null;
        this.videoView.stopPlayback();
        return this;
    }

    public PlayerView onConfigurationChanged(Configuration configuration) {
        boolean z = configuration.orientation == 1;
        this.isPortrait = z;
        doOnConfigurationChanged(this.isPortrait);
        return this;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public boolean onBackPressed() {
        if (getScreenOrientation() != 0) {
            return false;
        }
        this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        return true;
    }

    public PlayerView showThumbnail(OnPlayVodListener onPlayVodListener) {
        ImageView imageView;
        this.mOnPlayVodListener = onPlayVodListener;
        OnPlayVodListener onPlayVodListener2 = this.mOnPlayVodListener;
        if (!(onPlayVodListener2 == null || (imageView = this.iv_trumb) == null)) {
            onPlayVodListener2.onShowThumbnail(imageView);
        }
        return this;
    }

    public PlayerView setScaleType(int i) {
        this.currentShowType = i;
        this.videoView.setAspectRatio(this.currentShowType);
        return this;
    }

    public PlayerView setPlaySource(String str) {
        this.currentUrl = str;
        if (this.videoView.isPlaying()) {
            getCurrentPosition();
            this.videoView.release(false);
        }
        this.isHasSwitchStream = true;
        return this;
    }

    public PlayerView setPlaySource(List<HJProductUrlEntity> list) {
        StreamResolutionDialog streamResolutionDialog2;
        if (isPreViewMode() && (streamResolutionDialog2 = this.streamResolutionDialog) != null) {
            streamResolutionDialog2.updateAdapter(list);
        }
        this.listVideos.clear();
        if (list != null && list.size() > 0) {
            this.listVideos.addAll(list);
            switchStream(0);
        }
        this.streamSelectAdapter.setNewData(this.listVideos);
        return this;
    }

    public PlayerView startPlay() {
        hideStatusUI();
        this.query.id(R.id.app_video_loading).visible();
        if (!TextUtils.isEmpty(this.currentUrl)) {
            if (this.isHasSwitchStream || this.status == 331) {
                this.videoView.setRender(2);
                this.videoView.setVideoPath(this.currentUrl);
                this.videoView.seekTo(this.currentPosition);
                this.isHasSwitchStream = false;
            }
            this.videoView.start();
        } else {
            this.status = 331;
            this.isPlay = false;
            updatePausePlay();
            OnPlayVodListener onPlayVodListener = this.mOnPlayVodListener;
            if (onPlayVodListener != null) {
                onPlayVodListener.onLineUrlError();
                this.query.id(R.id.app_video_loading).gone();
            }
        }
        return this;
    }

    public PlayerView setTitle(String str) {
        this.query.id(R.id.app_video_title).text(str);
        return this;
    }

    public PlayerView switchStream(int i) {
        if (this.listVideos.size() > i) {
            this.tvResolutionName.setText(this.listVideos.get(i).getStreamName());
            this.currentUrl = this.listVideos.get(i).addr;
            this.listVideos.get(i).select = true;
            if (this.videoView.isPlaying()) {
                getCurrentPosition();
                this.videoView.release(false);
            }
            this.isHasSwitchStream = true;
        }
        return this;
    }

    public PlayerView pausePlay() {
        this.status = PlayStateParams.STATE_PAUSED;
        getCurrentPosition();
        this.videoView.pause();
        return this;
    }

    public PlayerView stopPlay() {
        this.isPlay = false;
        updatePausePlay();
        this.query.id(R.id.app_video_loading).gone();
        this.videoView.stopPlayback();
        this.isErrorStop = true;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(5);
        }
        return this;
    }

    public PlayerView seekTo(int i) {
        this.videoView.seekTo(i);
        return this;
    }

    public int getCurrentPosition() {
        this.currentPosition = this.videoView.getCurrentPosition();
        return this.currentPosition;
    }

    public long getDuration() {
        this.duration = (long) this.videoView.getDuration();
        return this.duration;
    }

    @SuppressLint("WrongConstant")
    public PlayerView operatorPanel() {
        this.isShowControlPanel = !this.isShowControlPanel;
        int i = 8;
        this.settingsContainer.setVisibility(View.GONE);
        this.streamSelectView.setVisibility(View.GONE);
        this.submitRoot.setVisibility(View.GONE);
        if (this.isShowControlPanel) {
            View view = this.ll_topbar;
            if (!isPreViewMode()) {
                i = 0;
            }
            view.setVisibility(i);
            this.ll_bottombar.setVisibility(View.VISIBLE);
            this.query.id(R.id.app_video_process_panel).visible();
            this.ivBigPlayer.setVisibility(View.VISIBLE);
            updatePausePlay();
            this.mHandler.sendEmptyMessage(1);
        } else {
            this.ll_topbar.setVisibility(View.GONE);
            this.ll_bottombar.setVisibility(View.GONE);
            StreamResolutionDialog streamResolutionDialog2 = this.streamResolutionDialog;
            if (streamResolutionDialog2 != null) {
                streamResolutionDialog2.dismiss();
            }
            if (!this.isPlay) {
                this.ivBigPlayer.setVisibility(View.VISIBLE);
            } else {
                this.ivBigPlayer.setVisibility(View.GONE);
            }
        }
        return this;
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public PlayerView toggleFullScreen() {
        if (getScreenOrientation() == 0) {
            this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        } else {
            this.mActivity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        }
        updateFullScreenButton();
        return this;
    }

    public PlayerView showMenu() {
        this.ivBigPlayer.setVisibility(View.GONE);
        this.volumeController.setProgress((this.audioManager.getStreamVolume(3) * 100) / this.mMaxVolume);
        this.brightnessController.setProgress((int) (this.mActivity.getWindow().getAttributes().screenBrightness * 100.0f));
        this.settingsContainer.setVisibility(View.VISIBLE);
        int size = this.listVideos.size();
        int i = this.currentSelect;
        if (size > i) {
            setFileSize(this.listVideos.get(i).size);
        }
        this.ll_topbar.setVisibility(View.GONE);
        this.ll_bottombar.setVisibility(View.GONE);
        return this;
    }

    public PlayerView toggleProcessDurationOrientation(boolean z) {
        setProcessDurationOrientation(z ? 1 : 2);
        return this;
    }

    public PlayerView setProcessDurationOrientation(int i) {
        if (i == 2) {
            this.query.id(R.id.app_video_currentTime_full).visible();
            this.query.id(R.id.app_video_endTime_full).visible();
            this.query.id(R.id.app_video_center).gone();
            this.query.id(R.id.app_video_lift).gone();
        } else if (i == 1) {
            this.query.id(R.id.app_video_currentTime_full).visible();
            this.query.id(R.id.app_video_endTime_full).visible();
            this.query.id(R.id.app_video_center).gone();
            this.query.id(R.id.app_video_lift).gone();
        } else {
            this.query.id(R.id.app_video_currentTime_full).gone();
            this.query.id(R.id.app_video_endTime_full).gone();
            this.query.id(R.id.app_video_center).visible();
            this.query.id(R.id.app_video_lift).gone();
        }
        return this;
    }

    public int getScreenOrientation() {
        int rotation = this.mActivity.getWindowManager().getDefaultDisplay().getRotation();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (((rotation == 0 || rotation == 2) && i2 > i) || ((rotation == 1 || rotation == 3) && i > i2)) {
            if (rotation != 0) {
                if (rotation == 1) {
                    return 0;
                }
                if (rotation != 2) {
                    if (rotation == 3) {
                        return 8;
                    }
                }
            }
            return 1;
        } else if (rotation == 0) {
            return 0;
        } else {
            if (rotation != 1) {
                if (rotation != 2) {
                    return rotation != 3 ? 0 : 9;
                }
                return 8;
            }
            return 1;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void statusChange(int i) {
        if (i == 336) {
            this.status = PlayStateParams.STATE_COMPLETED;
            this.ivBigPlayer.setVisibility(View.VISIBLE);
            this.isShowControlPanel = false;
            this.isPlay = false;
            updatePausePlay();
            this.currentPosition = 0;
            if (this.submitRoot.getVisibility() != View.VISIBLE && this.streamSelectView.getVisibility() != View.VISIBLE && this.settingsContainer.getVisibility() != View.VISIBLE) {
                hideAll();
            }
        } else if (i == 332 || i == 701) {
            this.status = PlayStateParams.STATE_PREPARING;
            this.ivBigPlayer.setVisibility(View.GONE);
            this.query.id(R.id.app_video_loading).visible();
        } else if (i == 3 || i == 334 || i == 333 || i == 702 || i == 335) {
            if (this.status == 335) {
                this.status = PlayStateParams.STATE_PAUSED;
            } else {
                this.status = PlayStateParams.STATE_PLAYING;
            }
            this.mHandler.postDelayed(new Runnable() {
                /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass11 */

                public void run() {
                    PlayerView.this.hideStatusUI();
                    PlayerView.this.isShowControlPanel = false;
                    PlayerView.this.operatorPanel();
                    PlayerView.this.query.id(R.id.iv_trumb).gone();
                }
            }, 500);
        } else if (i == -10000) {
            this.status = 331;
            if (!this.isGNetWork || !(NetworkUtils.getNetworkType(this.mContext) == 4 || NetworkUtils.getNetworkType(this.mContext) == 5 || NetworkUtils.getNetworkType(this.mContext) == 6)) {
                hideAll();
                if (!this.isErrorStop && this.isAutoReConnect) {
                    this.mHandler.sendEmptyMessageDelayed(5, (long) this.autoConnectTime);
                    return;
                }
                return;
            }
            this.query.id(R.id.app_video_netTie).visible();
        } else if (i == 331 || i == 1 || i == -1004 || i == -1007 || i == -1010 || i == -110 || i == 100) {
            this.status = 331;
            if (!this.isGNetWork || !(NetworkUtils.getNetworkType(this.mContext) == 4 || NetworkUtils.getNetworkType(this.mContext) == 5 || NetworkUtils.getNetworkType(this.mContext) == 6)) {
                hideStatusUI();
                if (!this.isErrorStop && this.isAutoReConnect) {
                    this.mHandler.sendEmptyMessageDelayed(5, (long) this.autoConnectTime);
                    return;
                }
                return;
            }
            this.query.id(R.id.app_video_netTie).visible();
        }
    }

    private void doOnConfigurationChanged(final boolean z) {
        if (this.videoView != null) {
            this.mHandler.post(new Runnable() {
                /* class com.slzhibo.library.utils.live.vod.widget.PlayerView.AnonymousClass12 */

                public void run() {
                    if (!z) {
                        PlayerView.this.query.id(R.id.app_video_title).visible();
                        PlayerView.this.query.id(R.id.app_video_stream).visible();
                        PlayerView.this.ivSmallplayer.setVisibility(View.VISIBLE);
                        PlayerView.this.query.id(R.id.ll_more_bg).visible();
                        PlayerView.this.query.id(R.id.app_video_box).height(Math.min(PlayerView.this.mActivity.getResources().getDisplayMetrics().heightPixels, PlayerView.this.mActivity.getResources().getDisplayMetrics().widthPixels), false);
                    } else if (!PlayerView.this.isPreViewMode()) {
                        PlayerView.this.query.id(R.id.app_video_currentTime_full).visible();
                        PlayerView.this.query.id(R.id.app_video_endTime_full).visible();
                        PlayerView.this.query.id(R.id.ll_more_bg).gone();
                        PlayerView.this.query.id(R.id.app_video_title).gone();
                        PlayerView.this.query.id(R.id.app_video_box).height(PlayerView.this.initHeight, false);
                        PlayerView.this.ivSmallplayer.setVisibility(View.GONE);
                        PlayerView.this.query.id(R.id.app_video_stream).gone();
                        PlayerView.this.settingsContainer.setVisibility(View.GONE);
                        PlayerView.this.streamSelectView.setVisibility(View.GONE);
                        PlayerView.this.submitRoot.setVisibility(View.GONE);
                    }
                    PlayerView.this.updateFullScreenButton();
                }
            });
            this.orientationEventListener.enable();
        }
    }

    private void setFullScreen(boolean z) {
        toggleProcessDurationOrientation(z);
    }

    private void tryFullScreen(boolean z) {
        setFullScreen(z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void hideStatusUI() {
        this.settingsContainer.setVisibility(View.GONE);
        this.streamSelectView.setVisibility(View.GONE);
        this.submitRoot.setVisibility(View.GONE);
        this.query.id(R.id.app_video_netTie).gone();
        this.query.id(R.id.app_video_loading).gone();
    }

    private void hideAll() {
        this.ll_topbar.setVisibility(View.GONE);
        this.ll_bottombar.setVisibility(View.GONE);
        hideStatusUI();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showStreamSelectView() {
        this.streamSelectView.setVisibility(View.VISIBLE);
        this.ll_topbar.setVisibility(View.GONE);
        this.ll_bottombar.setVisibility(View.GONE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void hideStreamSelectView() {
        this.streamSelectView.setVisibility(View.GONE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void endGesture() {
        this.volume = -1;
        this.brightness = -1.0f;
        if (this.newPosition >= 0) {
            this.mHandler.removeMessages(3);
            this.mHandler.sendEmptyMessage(3);
        }
        this.mHandler.removeMessages(4);
        this.mHandler.sendEmptyMessageDelayed(4, 500);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private long syncProgress() {
        if (this.isDragging) {
            return 0;
        }
        long currentPosition2 = (long) this.videoView.getCurrentPosition();
        long duration2 = (long) this.videoView.getDuration();
        SeekBar seekBar = this.videoPlaySeekBar;
        if (seekBar != null) {
            if (duration2 > 0) {
                long j = (1000 * currentPosition2) / duration2;
                if (this.status == 336) {
                    seekBar.setProgress(1000);
                } else {
                    seekBar.setProgress((int) j);
                }
            }
            this.videoPlaySeekBar.setSecondaryProgress(this.videoView.getBufferPercentage() * 10);
        }
        this.query.id(R.id.app_video_currentTime).text(generateTime(currentPosition2));
        this.query.id(R.id.app_video_currentTime_full).text(generateTime(currentPosition2));
        this.query.id(R.id.app_video_currentTime_left).text(generateTime(currentPosition2));
        this.query.id(R.id.app_video_endTime).text(generateTime(duration2));
        this.query.id(R.id.app_video_endTime_full).text(generateTime(duration2));
        this.query.id(R.id.app_video_endTime_left).text(generateTime(duration2));
        return currentPosition2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String generateTime(long j) {
        int i = (int) (j / 1000);
        int i2 = i % 60;
        int i3 = (i / 60) % 60;
        int i4 = i / 3600;
        if (i4 > 0) {
            return String.format("%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2));
        }
        return String.format("%02d:%02d", Integer.valueOf(i3), Integer.valueOf(i2));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updatePausePlay() {
        if (this.isPlay) {
            this.ivSmallplayer.setImageResource(R.drawable.fq_hj_simple_player_icon_media_pause);
            this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_pause_big);
            return;
        }
        this.ivSmallplayer.setImageResource(R.drawable.fq_hj_icon_player_play_small);
        this.ivBigPlayer.setImageResource(R.drawable.fq_hj_icon_player_play);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateFullScreenButton() {
        if (getScreenOrientation() == 0) {
            this.iv_rotation.setVisibility(View.GONE);
        } else {
            this.iv_rotation.setVisibility(View.VISIBLE);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onVolumeSlide(float f) {
        if (this.volume == -1) {
            this.volume = this.audioManager.getStreamVolume(3);
            if (this.volume < 0) {
                this.volume = 0;
            }
        }
        int i = this.mMaxVolume;
        int i2 = ((int) (f * ((float) i))) + this.volume;
        if (i2 > i) {
            i2 = i;
        } else if (i2 < 0) {
            i2 = 0;
        }
        this.audioManager.setStreamVolume(3, i2, 0);
        int i3 = (int) (((((double) i2) * 1.0d) / ((double) this.mMaxVolume)) * 100.0d);
        String str = i3 + "%";
        if (i3 == 0) {
            str = "off";
        }
        this.query.id(R.id.app_video_volume_icon).image(i3 == 0 ? R.drawable.fq_hj_icon_player_volume_off : R.drawable.fq_hj_icon_player_volume_on);
        this.query.id(R.id.app_video_brightness_box).gone();
        this.query.id(R.id.app_video_volume_box).visible();
        this.query.id(R.id.app_video_volume_box).visible();
        this.query.id(R.id.app_video_volume).text(str).visible();
    }

    private void onProgressSlide(float f) {
        StringBuilder sb = null;
        String str;
        int currentPosition2 = this.videoView.getCurrentPosition();
        long duration2 = (long) this.videoView.getDuration();
        long j = (long) currentPosition2;
        long min = (long) (((float) Math.min(100000L, duration2 - j)) * f);
        this.newPosition = j + min;
        long j2 = this.newPosition;
        if (j2 > duration2) {
            this.newPosition = duration2;
        } else if (j2 <= 0) {
            this.newPosition = 0;
            min = (long) (-currentPosition2);
        }
        int i = ((int) min) / 1000;
        if (i != 0) {
            this.query.id(R.id.app_video_fastForward_box).visible();
            if (i > 0) {
                str = "+";
            } else {
                sb = new StringBuilder();
                str = "";
            }
            sb.append(str);
            sb.append(i);
            String sb2 = sb.toString();
            LayoutQuery id = this.query.id(R.id.app_video_fastForward);
            id.text(sb2 + "s");
            LayoutQuery id2 = this.query.id(R.id.app_video_fastForward_target);
            id2.text(generateTime(this.newPosition) + "/");
            this.query.id(R.id.app_video_fastForward_all).text(generateTime(duration2));
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onBrightnessSlide(float f) {
        if (this.brightness < 0.0f) {
            this.brightness = this.mActivity.getWindow().getAttributes().screenBrightness;
            float f2 = this.brightness;
            if (f2 <= 0.0f) {
                this.brightness = 0.5f;
            } else if (f2 < 0.01f) {
                this.brightness = 0.01f;
            }
        }
        this.query.id(R.id.app_video_brightness_box).visible();
        WindowManager.LayoutParams attributes = this.mActivity.getWindow().getAttributes();
        attributes.screenBrightness = this.brightness + f;
        float f3 = attributes.screenBrightness;
        if (f3 > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f3 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        LayoutQuery id = this.query.id(R.id.app_video_brightness);
        id.text(((int) (attributes.screenBrightness * 100.0f)) + "%");
        this.mActivity.getWindow().setAttributes(attributes);
    }

    public PlayerView setFileSize(String str) {
        this.query.id(R.id.tv_video_size).text(byte2FitMemorySize(NumberUtils.string2long(str)));
        return this;
    }

    public static String byte2FitMemorySize(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < 1024) {
            return String.format("%.3fB", Double.valueOf((double) j));
        } else if (j < 1048576) {
            return String.format("%.1fK", Double.valueOf(((double) j) / 1024.0d));
        } else if (j < 1073741824) {
            return String.format("%.1fM", Double.valueOf(((double) j) / 1048576.0d));
        } else {
            return String.format("%.1fG", Double.valueOf(((double) j) / 1.073741824E9d));
        }
    }

    public void setReportEnable(boolean z) {
        TextView textView = this.tvSubmit;
        if (textView != null) {
            textView.setEnabled(z);
            this.tvSubmit.setText(R.string.fq_hj_submitted_report);
            this.tvSubmit.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_msg_C7C7C7));
        }
    }

    public boolean isPreViewMode() {
        return this.mode == 0;
    }

    private class AutoPlayRunnable implements Runnable {
        private final int AUTO_PLAY_INTERVAL = 5000;
        private boolean mShouldAutoPlay = false;

        public AutoPlayRunnable() {
        }

        public void start() {
            if (!this.mShouldAutoPlay) {
                this.mShouldAutoPlay = true;
                PlayerView.this.mHandler.removeCallbacks(this);
                PlayerView.this.mHandler.postDelayed(this, (long) this.AUTO_PLAY_INTERVAL);
            }
        }

        public void stop() {
            if (this.mShouldAutoPlay) {
                PlayerView.this.mHandler.removeCallbacks(this);
                this.mShouldAutoPlay = false;
            }
        }

        public void run() {
            if (this.mShouldAutoPlay) {
                PlayerView.this.mHandler.removeCallbacks(this);
                if (PlayerView.this.isShowControlPanel && PlayerView.this.status != 336 && PlayerView.this.submitRoot.getVisibility() != View.VISIBLE && PlayerView.this.streamResolutionDialog != null && PlayerView.this.streamResolutionDialog.isShowing() && PlayerView.this.settingsContainer.getVisibility() != View.VISIBLE && PlayerView.this.streamSelectView.getVisibility() != View.VISIBLE) {
                    PlayerView.this.operatorPanel();
                }
            }
        }
    }

    public class PlayerGestureListener extends GestureDetector.SimpleOnGestureListener {
        private boolean isDownTouch;
        private boolean isLandscape;
        private boolean isVolume;

        public PlayerGestureListener() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (PlayerView.this.videoView.isPlaying()) {
                PlayerView.this.pausePlay();
            }
            PlayerView.this.isShowControlPanel = false;
            PlayerView.this.isPlay = false;
            PlayerView.this.hideStatusUI();
            PlayerView.this.operatorPanel();
            return true;
        }

        public boolean onDown(MotionEvent motionEvent) {
            this.isDownTouch = true;
            return super.onDown(motionEvent);
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float x = motionEvent.getX();
            float y = motionEvent.getY() - motionEvent2.getY();
            motionEvent2.getX();
            if (this.isDownTouch) {
                boolean z = true;
                this.isLandscape = Math.abs(f) >= Math.abs(f2);
                if (x <= ((float) PlayerView.this.screenWidthPixels) * 0.5f) {
                    z = false;
                }
                this.isVolume = z;
                this.isDownTouch = false;
            }
            if (!this.isLandscape) {
                float height = y / ((float) PlayerView.this.videoView.getHeight());
                if (this.isVolume) {
                    PlayerView.this.onVolumeSlide(height);
                } else {
                    PlayerView.this.onBrightnessSlide(height);
                }
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            PlayerView.this.operatorPanel();
            return true;
        }
    }
}

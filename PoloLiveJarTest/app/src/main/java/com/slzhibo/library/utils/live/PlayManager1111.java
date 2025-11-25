package com.slzhibo.library.utils.live;

import android.content.Context;
import android.graphics.Bitmap;

import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
//import com.tencent.rtmp.ITXLivePlayListener;
//import com.tencent.rtmp.TXLivePlayConfig;
//import com.tencent.rtmp.TXLivePlayer;
//import com.tencent.rtmp.ui.TXCloudVideoView;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.NumberUtils;

import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class PlayManager1111 {
//    private static final int IJK_ERROR = -10000;
//    private static final String TAG ="PlayManager" ;
//    private boolean isFromRecyclerView;
//    private ImageView ivCover;
//    private OnPlayListener listener;
//    private Context mContext;
//    private RoundRelativeLayout mCurrentPlayView;
//    private IjkVideoView mIjkplayerView;
//    private TXCloudVideoView mPlayerView;
//    private RecyclerView recyclerView;
//    private AtomicInteger slowCount = new AtomicInteger(0);
//    private TXLivePlayer mLivePlayer = null;
//    private ArrayList<Integer> videoPositionList = new ArrayList<>();
//    private int[] childLocal = new int[2];
//    private int[] parentLocal = new int[2];
//    private int mPlayType = 0;
//    private int currentPlayIndex = 0;
//    private int playPosition = -1;
//    private AtomicInteger ijkOnErrorCount = new AtomicInteger(0);
//    private AtomicBoolean ijkOnPlaySuccessFlag = new AtomicBoolean(false);
//    private IjkVideoView.OnPlayStateListener onPlayStateListener = new IjkVideoView.OnPlayStateListener() { // from class: com.tomatolive.library.utils.live.PlayManager.2
//        @Override // com.tomatolive.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
//        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1189s("ijk 拉流监听 :" + i + ",extra = " + i2);
//            if (i == 3 || i == 10002) {
//                if (!PlayManager.this.ijkOnPlaySuccessFlag.get()) {
//                    PlayManager.this.ijkOnErrorCount.set(0);
//                    PlayManager.this.showPlayerView();
//                    if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
//                        AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
//                    }
//                    if (PlayManager.this.listener != null) {
//                        PlayManager.this.listener.onPlaySuccess();
//                    }
//                    PlayManager.this.ijkOnPlaySuccessFlag.set(true);
//                }
//            } else if (i == 701) {
//                if (PlayManager.this.isFromRecyclerView) {
//                    PlayManager.this.hidePlayerView();
//                }
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onStartBuffering();
//                }
//            } else if (i == 702) {
//                PlayManager.this.showPlayerView();
//                if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
//                    AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
//                }
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onEndBuffering();
//                }
//            }
//            return true;
//        }
//
//        @Override // com.tomatolive.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
//        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1188t("ijk onError ===> what = " + i + ",extra = " + i2);
//            if (PlayManager.this.ijkOnErrorCount.get() > 3) {
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onNetError();
//                }
//            } else if (PlayManager.this.listener != null) {
//                PlayManager.this.listener.resetPlay();
//            }
//            PlayManager.this.ijkOnErrorCount.incrementAndGet();
//            return true;
//        }
//    };
//    private ITXLivePlayListener playListener = new ITXLivePlayListener() { // from class: com.tomatolive.library.utils.live.PlayManager.3
//        @Override // com.tencent.rtmp.ITXLivePlayListener
//        public void onNetStatus(Bundle bundle) {
//        }
//
//        @Override // com.tencent.rtmp.ITXLivePlayListener
//        public void onPlayEvent(int i, Bundle bundle) {
//            LogManager.m1189s("tx拉流监听 ===>  i = " + i + ",reason = " + bundle.getString("EVT_MSG"));
//            if (i != -2301) {
//                if (i != 2105) {
//                    if (i == 2003) {
//                        PlayManager.this.slowCount.set(0);
//                        if (PlayManager.this.listener != null) {
//                            PlayManager.this.listener.onPlaySuccess();
//                            return;
//                        }
//                        return;
//                    } else if (i == 2004) {
//                        PlayManager.this.showPlayerView();
//                        if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
//                            AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
//                        }
//                        if (PlayManager.this.listener != null) {
//                            PlayManager.this.listener.onEndBuffering();
//                            return;
//                        }
//                        return;
//                    } else if (i != 2006) {
//                        if (i == 2007) {
//                            if (PlayManager.this.isFromRecyclerView) {
//                                PlayManager.this.hidePlayerView();
//                            }
//                            if (PlayManager.this.listener != null) {
//                                PlayManager.this.listener.onStartBuffering();
//                                return;
//                            }
//                            return;
//                        }
//                        return;
//                    }
//                } else if (PlayManager.this.slowCount.get() == 5) {
//                    if (PlayManager.this.listener != null) {
//                        PlayManager.this.listener.onNetError();
//                    }
//                    PlayManager.this.slowCount.set(0);
//                    return;
//                } else {
//                    PlayManager.this.slowCount.incrementAndGet();
//                    return;
//                }
//            }
//            if (PlayManager.this.isFromRecyclerView) {
//                PlayManager.this.hidePlayerView();
//            }
//            if (PlayManager.this.listener != null) {
//                PlayManager.this.listener.onNetError();
//            }
//        }
//    };
//    private boolean isEnableVideoStreamEncode = SysConfigInfoManager.getInstance().isEnableVideoStreamEncode();
//
//    /* loaded from: classes4.dex */
//    public interface OnPlayListener {
//        void onEndBuffering();
//
//        void onNetError();
//
//        void onPlayError();
//
//        void onPlaySuccess();
//
//        void onScreenshot(Bitmap bitmap);
//
//        void onStartBuffering();
//
//        void resetPlay();
//    }
//
//    public PlayManager(Context context) {
//        this.mContext = context;
//    }
//
//    public void initRoomPlayManager(ViewGroup viewGroup, String str) {
//        this.isFromRecyclerView = false;
//        if (viewGroup != null) {
//            if (this.isEnableVideoStreamEncode) {
//                initIjkVideoView();
//                viewGroup.addView(this.mIjkplayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//            } else {
//                initTXPlayer();
//                this.mLivePlayer.setMute(false);
//                viewGroup.addView(this.mPlayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//            }
//            startPlayWithListener(str);
//        }
//    }
//
//    public void initRecyclerViewPlayManager(RecyclerView recyclerView) {
//        this.recyclerView = recyclerView;
//        this.isFromRecyclerView = true;
//        if (this.isEnableVideoStreamEncode) {
//            initIjkVideoView();
//        } else {
//            initTXPlayer();
//        }
//    }
//
//    private void initIjkVideoView() {
//        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() { // from class: com.tomatolive.library.utils.live.PlayManager.1
//            public void accept(Boolean bool) throws Exception {
//                try {
//                    Log.e("TAG:","IjkMediaPlayer.native_profileBegin(\"libfqplayer.so\")");
//                    IjkMediaPlayer.loadLibrariesOnce(null);
//                    IjkMediaPlayer.native_profileBegin("libfqplayer.so");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//        this.mIjkplayerView = new IjkVideoView(this.mContext);
//        if (!this.isFromRecyclerView) {
//            this.mIjkplayerView.setMute(false);
//        }
//    }
//
//    private void checkPlayUrl(String str) {
//        if (str.startsWith("rtmp://")) {
//            this.mPlayType = 0;
//        } else if ((str.startsWith("http://") || str.startsWith("https://")) && str.contains(".flv")) {
//            this.mPlayType = 1;
//        } else if ((str.startsWith("http://") || str.startsWith("https://")) && str.contains(".m3u8")) {
//            this.mPlayType = 3;
//        }
//    }
//
//    public void setOnPlayListener(OnPlayListener onPlayListener) {
//        this.listener = onPlayListener;
//    }
//
//    public OnPlayListener getListener() {
//        return this.listener;
//    }
//
//    public void startPlayWithListener(String str) {
//        Log.e("TAG","startPlayWithListener");
//        checkPlayUrl(str);
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null) {
//                ijkVideoView.setOnPlayStateListener(this.onPlayStateListener);
//                Log.e(TAG,"setVideoPath");
//                this.mIjkplayerView.setVideoPath(str);
//                this.mIjkplayerView.start();
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer != null) {
//            tXLivePlayer.setPlayListener(this.playListener);
//            this.mLivePlayer.startLivePlay(str, this.mPlayType);
//        }
//    }
//
//    public void switchStream(String str) {
//        this.ijkOnPlaySuccessFlag.set(false);
//        checkPlayUrl(str);
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null) {
//                ijkVideoView.switchStream(str);
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer != null) {
//            tXLivePlayer.stopPlay(true);
//            this.mLivePlayer.startLivePlay(str, this.mPlayType);
//        }
//    }
//
//    public void initTXPlayer() {
//        this.mPlayerView = new TXCloudVideoView(this.mContext);
//        this.mLivePlayer = new TXLivePlayer(this.mContext);
//        TXLivePlayConfig tXLivePlayConfig = new TXLivePlayConfig();
//        tXLivePlayConfig.setAutoAdjustCacheTime(true);
//        tXLivePlayConfig.setMinAutoAdjustCacheTime(1.0f);
//        tXLivePlayConfig.setMaxAutoAdjustCacheTime(1.0f);
//        this.mLivePlayer.setConfig(tXLivePlayConfig);
//        this.mLivePlayer.setRenderRotation(0);
//        this.mLivePlayer.setRenderMode(0);
//        this.mLivePlayer.setPlayerView(this.mPlayerView);
//        this.slowCount.set(0);
//    }
//
//    public void onScreenshot() {
//        OnPlayListener onPlayListener;
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null && (onPlayListener = this.listener) != null) {
//                onPlayListener.onScreenshot(ijkVideoView.getShortcut());
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer == null) {
//            return;
//        }
//        if (!tXLivePlayer.isPlaying()) {
//            OnPlayListener onPlayListener2 = this.listener;
//            if (onPlayListener2 != null) {
//                onPlayListener2.onScreenshot(null);
//                return;
//            }
//            return;
//        }
//        this.mLivePlayer.snapshot(new TXLivePlayer.ITXSnapshotListener() { // from class: com.tomatolive.library.utils.live.-$$Lambda$PlayManager$OldKuRpENWqhtOLO2xh-6ufOjew
//            @Override // com.tencent.rtmp.TXLivePlayer.ITXSnapshotListener
//            public final void onSnapshot(Bitmap bitmap) {
//                PlayManager.this.lambda$onScreenshot$0$PlayManager(bitmap);
//            }
//        });
//    }
//
//    public /* synthetic */ void lambda$onScreenshot$0$PlayManager(Bitmap bitmap) {
//        OnPlayListener onPlayListener = this.listener;
//        if (onPlayListener != null) {
//            onPlayListener.onScreenshot(bitmap);
//        }
//    }
//
//    public void resumePlay(boolean z) {
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null && z) {
//                ijkVideoView.start();
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer != null && z) {
//            tXLivePlayer.resume();
//        }
//    }
//
//    public void pausePlay() {
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null && ijkVideoView.isPlaying()) {
//                this.mIjkplayerView.pause();
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer != null && tXLivePlayer.isPlaying()) {
//            this.mLivePlayer.pause();
//        }
//    }
//
//    public void stopLastPlay() {
//        this.ijkOnPlaySuccessFlag.set(false);
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null) {
//                ijkVideoView.stopPlayback();
//                return;
//            }
//            return;
//        }
//        TXLivePlayer tXLivePlayer = this.mLivePlayer;
//        if (tXLivePlayer != null) {
//            tXLivePlayer.stopPlay(true);
//        }
//    }
//
//    private void clearAnimationAndSetVisible(View view) {
//        if (view != null) {
//            if (view.getAnimation() != null) {
//                view.getAnimation().setAnimationListener(null);
//            }
//            view.clearAnimation();
//            view.setVisibility(0);
//        }
//    }
//
//    public void stopPlay() {
//        ViewParent parent;
//        ViewParent parent2;
//        this.ijkOnPlaySuccessFlag.set(false);
//        ImageView imageView = this.ivCover;
//        if (imageView != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        if (this.isEnableVideoStreamEncode) {
//            IjkVideoView ijkVideoView = this.mIjkplayerView;
//            if (ijkVideoView != null) {
//                if (this.isFromRecyclerView && (parent2 = ijkVideoView.getParent()) != null && (parent2 instanceof RelativeLayout)) {
//                    ((RelativeLayout) parent2).removeView(this.mIjkplayerView);
//                }
//                this.mIjkplayerView.stopPlayback();
//            }
//        } else {
//            TXLivePlayer tXLivePlayer = this.mLivePlayer;
//            if (tXLivePlayer != null) {
//                tXLivePlayer.stopPlay(true);
//                this.mLivePlayer.setPlayListener(null);
//                this.mCurrentPlayView = null;
//            }
//            TXCloudVideoView tXCloudVideoView = this.mPlayerView;
//            if (tXCloudVideoView != null) {
//                if (this.isFromRecyclerView && (parent = tXCloudVideoView.getParent()) != null && (parent instanceof RelativeLayout)) {
//                    ((RelativeLayout) parent).removeView(this.mPlayerView);
//                }
//                this.mPlayerView.onDestroy();
//            }
//        }
//        this.listener = null;
//    }
//
//    public void onDestroyPlay() {
//        stopPlay();
//        if (this.isEnableVideoStreamEncode && this.mIjkplayerView != null) {
//            Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() { // from class: com.tomatolive.library.utils.live.PlayManager.4
//                public void accept(Boolean bool) throws Exception {
//                    try {
//                        IjkMediaPlayer.native_profileEnd();
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                }
//            });
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void hidePlayerView() {
//        ImageView imageView;
//        if (this.isFromRecyclerView && (imageView = this.ivCover) != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        TXCloudVideoView tXCloudVideoView = this.mPlayerView;
//        if (tXCloudVideoView != null) {
//            tXCloudVideoView.setVisibility(4);
//        }
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.setVisibility(4);
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void showPlayerView() {
//        TXCloudVideoView tXCloudVideoView = this.mPlayerView;
//        if (tXCloudVideoView != null) {
//            tXCloudVideoView.setVisibility(0);
//        }
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.setVisibility(0);
//        }
//    }
//
//    public void releaseLivePlay() {
//        stopLastPlay();
//        this.listener = null;
//    }
//
//    public void onRecyclerViewResume() {
//        ImageView imageView = this.ivCover;
//        if (imageView != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        refreshVideo();
//    }
//
//    public void onRecyclerViewPause() {
//        stopPlay();
//    }
//
//    public void refreshVideo() {
//        checkPlayVideo();
//        playVideoByPosition();
//    }
//
//    public void onScrolled() {
//        RoundRelativeLayout roundRelativeLayout = this.mCurrentPlayView;
//        if (roundRelativeLayout != null && !isPlayRange(roundRelativeLayout, this.recyclerView)) {
//            stopPlay();
//        }
//    }
//
//    public void onScrollStateChanged() {
//        if (this.mCurrentPlayView == null) {
//            checkPlayVideo();
//            playVideoByPosition();
//        }
//    }
//
//    private boolean isPlayRange(View view, View view2) {
//        if (view == null || view2 == null) {
//            return false;
//        }
//        view.getLocationOnScreen(this.childLocal);
//        view2.getLocationOnScreen(this.parentLocal);
//        int[] iArr = this.childLocal;
//        int i = iArr[1];
//        int[] iArr2 = this.parentLocal;
//        return i >= iArr2[1] && iArr[1] <= (iArr2[1] + view2.getHeight()) - view.getHeight();
//    }
//
//    private void checkPlayVideo() {
//        LiveEntity liveEntity;
//        this.currentPlayIndex = 0;
//        this.videoPositionList.clear();
//        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
//        int itemCount = baseQuickAdapter.getItemCount();
//        for (int i = 0; i < itemCount; i++) {
//            if (isPlayRange(baseQuickAdapter.getViewByPosition(i, R.id.sq_root), this.recyclerView) && (liveEntity = (LiveEntity) baseQuickAdapter.getItem(i - baseQuickAdapter.getHeaderLayoutCount())) != null && liveEntity.isCoverPreview() && i >= 0 && !this.videoPositionList.contains(Integer.valueOf(i))) {
//                this.videoPositionList.add(Integer.valueOf(i));
//            }
//        }
//        if (this.videoPositionList.size() > 1) {
//            this.currentPlayIndex = NumberUtils.getIntRandom(this.videoPositionList.size());
//        }
//    }
//
//    private void playVideoByPosition() {
//        if (this.videoPositionList.size() != 0) {
//            playVideoByPosition(this.videoPositionList.get(this.currentPlayIndex).intValue());
//        }
//    }
//
//    public void playVideoByPosition(int i) {
//        if (this.playPosition != i) {
//            stopPlay();
//            BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.findViewHolderForAdapterPosition(i);
//            if (baseViewHolder != null) {
//                BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
//                LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getData().get(i - baseQuickAdapter.getHeaderLayoutCount());
//                if (liveEntity != null) {
//                    this.playPosition = i;
//                    if (!liveEntity.isCoverPreview()) {
//                        refreshVideo();
//                        return;
//                    }
//                    this.mCurrentPlayView = (RoundRelativeLayout) baseViewHolder.getView(R.id.sq_root);
//                    this.ivCover = (ImageView) baseViewHolder.getView(R.id.iv_cover);
//                    if (this.isEnableVideoStreamEncode) {
//                        IjkVideoView ijkVideoView = this.mIjkplayerView;
//                        if (ijkVideoView != null) {
//                            ijkVideoView.setMute(true);
//                            this.mCurrentPlayView.addView(this.mIjkplayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//                            startPlayWithListener(liveEntity.getDefPullStreamUrlStr());
//                            Log.e("TAG:","startPlayWithListener(liveEntity.getDefPullStreamUrlStr())："+liveEntity.getDefPullStreamUrlStr());
//                            return;
//                        }
//                        return;
//                    }
//                    TXLivePlayer tXLivePlayer = this.mLivePlayer;
//                    if (tXLivePlayer != null && this.mPlayerView != null) {
//                        tXLivePlayer.setMute(true);
//                        this.mCurrentPlayView.addView(this.mPlayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//                        startPlayWithListener(liveEntity.getDefPullStreamUrlStr());
//                    }
//                }
//            }
//        }
//    }
//
//    public void stopRTMPStream() {
//        this.ijkOnPlaySuccessFlag.set(false);
//        if (this.isEnableVideoStreamEncode) {
//            this.mIjkplayerView.setVisibility(8);
//            this.mIjkplayerView.stopPlayback();
//            return;
//        }
//        this.mLivePlayer.stopPlay(true);
//        this.mPlayerView.setVisibility(8);
//    }
//
//    public void startRTMPStream(String str) {
//        if (this.isEnableVideoStreamEncode) {
//            this.mIjkplayerView.setVisibility(0);
//        } else {
//            this.mPlayerView.setVisibility(0);
//        }
//        switchStream(str);
//    }










































//    private boolean isFromRecyclerView;
//    private ImageView ivCover;
//    private OnPlayListener listener;
//    private Context mContext;
//    private RoundRelativeLayout mCurrentPlayView;
//    private IjkVideoView mIjkplayerView;
//    private RecyclerView recyclerView;
//    private ArrayList<Integer> videoPositionList = new ArrayList<>();
//    private int[] childLocal = new int[2];
//    private int[] parentLocal = new int[2];
//    private int currentPlayIndex = 0;
//    private int playPosition = -1;
//    private AtomicInteger ijkOnErrorCount = new AtomicInteger(0);
//    private AtomicBoolean ijkOnPlaySuccessFlag = new AtomicBoolean(false);
//    private IjkVideoView.OnPlayStateListener onPlayStateListener = new IjkVideoView.OnPlayStateListener() { // from class: com.slzhibo.library.utils.live.PlayManager.2
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
//        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1188t("ijk 拉流监听 :" + i + ",extra = " + i2);
//            if (i == 3 || i == 10002) {
//                if (!PlayManager.this.ijkOnPlaySuccessFlag.get()) {
//                    PlayManager.this.ijkOnErrorCount.set(0);
//                    PlayManager.this.showPlayerView();
//                    if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
//                        AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
//                    }
//                    if (PlayManager.this.listener != null) {
//                        PlayManager.this.listener.onPlaySuccess();
//                    }
//                    PlayManager.this.ijkOnPlaySuccessFlag.set(true);
//                }
//            } else if (i == 701) {
//                if (PlayManager.this.isFromRecyclerView) {
//                    PlayManager.this.hidePlayerView();
//                }
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onStartBuffering();
//                }
//            } else if (i == 702) {
//                PlayManager.this.showPlayerView();
//                if (PlayManager.this.isFromRecyclerView && PlayManager.this.ivCover != null) {
//                    AnimUtils.playHideAnimation(PlayManager.this.ivCover, 800L);
//                }
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onEndBuffering();
//                }
//            }
//            return true;
//        }
//
//        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.OnPlayStateListener, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
//        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
//            LogManager.m1188t("ijk onError ===> what = " + i + ",extra = " + i2);
//            if (PlayManager.this.ijkOnErrorCount.get() > 3) {
//                if (PlayManager.this.listener != null) {
//                    PlayManager.this.listener.onNetError();
//                }
//            } else if (PlayManager.this.listener != null) {
//                PlayManager.this.listener.resetPlay();
//            }
//            PlayManager.this.ijkOnErrorCount.incrementAndGet();
//            return true;
//        }
//    };
//
//    /* loaded from: classes3.dex */
//    public interface OnPlayListener {
//        void onEndBuffering();
//
//        void onNetError();
//
//        void onPlaySuccess();
//
//        void onScreenshot(Bitmap bitmap);
//
//        void onStartBuffering();
//
//        void resetPlay();
//    }
//
//    public PlayManager(Context context) {
//        new AtomicInteger(0);
//        this.mContext = context;
//    }
//
//    public void initRoomPlayManager(ViewGroup viewGroup, String str) {
//        this.isFromRecyclerView = false;
//        if (viewGroup != null) {
//            initIjkVideoView();
//            viewGroup.addView(this.mIjkplayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//            startPlayWithListener(str);
//        }
//    }
//
//    public void initRecyclerViewPlayManager(RecyclerView recyclerView) {
//        this.recyclerView = recyclerView;
//        this.isFromRecyclerView = true;
//        initIjkVideoView();
//    }
//
//    private void initIjkVideoView() {
//        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() { // from class: com.slzhibo.library.utils.live.PlayManager.1
//            public void accept(Boolean bool) throws Exception {
//                try {
//                    IjkMediaPlayer.loadLibrariesOnce(null);
//                    IjkMediaPlayer.native_profileBegin("libfqplayer.so");
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//        this.mIjkplayerView = new IjkVideoView(this.mContext);
//        if (!this.isFromRecyclerView) {
//            this.mIjkplayerView.setMute(false);
//        }
//    }
//
//    public void setOnPlayListener(OnPlayListener onPlayListener) {
//        this.listener = onPlayListener;
//    }
//
//    public OnPlayListener getListener() {
//        return this.listener;
//    }
//
//    public void startPlayWithListener(String str) {
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.setOnPlayStateListener(this.onPlayStateListener);
//            this.mIjkplayerView.setVideoPath(str);
//            this.mIjkplayerView.start();
//        }
//    }
//
//    public void switchStream(String str) {
//        this.ijkOnPlaySuccessFlag.set(false);
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.switchStream(str);
//        }
//    }
//
//    public void onScreenshot() {
//        OnPlayListener onPlayListener;
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null && (onPlayListener = this.listener) != null) {
//            onPlayListener.onScreenshot(ijkVideoView.getShortcut());
//        }
//    }
//
//    public void resumePlay(boolean z) {
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null && z) {
//            ijkVideoView.start();
//        }
//    }
//
//    public void pausePlay() {
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null && ijkVideoView.isPlaying()) {
//            this.mIjkplayerView.pause();
//        }
//    }
//
//    public void stopLastPlay() {
//        this.ijkOnPlaySuccessFlag.set(false);
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.stopPlayback();
//        }
//    }
//
//    private void clearAnimationAndSetVisible(View view) {
//        if (view != null) {
//            if (view.getAnimation() != null) {
//                view.getAnimation().setAnimationListener(null);
//            }
//            view.clearAnimation();
//            view.setVisibility(View.VISIBLE);
//        }
//    }
//
//    public void stopPlay() {
//        ViewParent parent;
//        this.ijkOnPlaySuccessFlag.set(false);
//        ImageView imageView = this.ivCover;
//        if (imageView != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            if (this.isFromRecyclerView && (parent = ijkVideoView.getParent()) != null && (parent instanceof RelativeLayout)) {
//                ((RelativeLayout) parent).removeView(this.mIjkplayerView);
//            }
//            this.mIjkplayerView.stopPlayback();
//        }
//        this.listener = null;
//        this.mCurrentPlayView = null;
//    }
//
//    public void onDestroyPlay() {
//        stopPlay();
//        if (this.mIjkplayerView != null) {
//            Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer<Boolean>() { // from class: com.slzhibo.library.utils.live.PlayManager.3
//                public void accept(Boolean bool) throws Exception {
//                    try {
//                        IjkMediaPlayer.native_profileEnd();
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                }
//            });
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void hidePlayerView() {
//        ImageView imageView;
//        if (this.isFromRecyclerView && (imageView = this.ivCover) != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.setVisibility(View.INVISIBLE);
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void showPlayerView() {
//        IjkVideoView ijkVideoView = this.mIjkplayerView;
//        if (ijkVideoView != null) {
//            ijkVideoView.setVisibility(View.VISIBLE);
//        }
//    }
//
//    public void releaseLivePlay() {
//        stopLastPlay();
//        this.listener = null;
//    }
//
//    public void onRecyclerViewResume() {
//        ImageView imageView = this.ivCover;
//        if (imageView != null) {
//            clearAnimationAndSetVisible(imageView);
//        }
//        refreshVideo();
//    }
//
//    public void onRecyclerViewPause() {
//        stopPlay();
//    }
//
//    public void refreshVideo() {
//        checkPlayVideo();
//        playVideoByPosition();
//    }
//
//    public void onScrolled() {
//        RoundRelativeLayout roundRelativeLayout = this.mCurrentPlayView;
//        if (roundRelativeLayout != null && !isPlayRange(roundRelativeLayout, this.recyclerView)) {
//            stopPlay();
//        }
//    }
//
//    public void onScrollStateChanged() {
//        if (this.mCurrentPlayView == null) {
//            checkPlayVideo();
//            playVideoByPosition();
//        }
//    }
//
//    private boolean isPlayRange(View view, View view2) {
//        if (view == null || view2 == null) {
//            return false;
//        }
//        view.getLocationOnScreen(this.childLocal);
//        view2.getLocationOnScreen(this.parentLocal);
//        int[] iArr = this.childLocal;
//        int i = iArr[1];
//        int[] iArr2 = this.parentLocal;
//        return i >= iArr2[1] && iArr[1] <= (iArr2[1] + view2.getHeight()) - view.getHeight();
//    }
//
//    private void checkPlayVideo() {
//        LiveEntity liveEntity;
//        this.currentPlayIndex = 0;
//        this.videoPositionList.clear();
//        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
//        int itemCount = baseQuickAdapter.getItemCount();
//        for (int i = 0; i < itemCount; i++) {
//            if (isPlayRange(baseQuickAdapter.getViewByPosition(i, R.id.sq_root), this.recyclerView) && (liveEntity = (LiveEntity) baseQuickAdapter.getItem(i - baseQuickAdapter.getHeaderLayoutCount())) != null && liveEntity.isCoverPreview() && i >= 0 && !this.videoPositionList.contains(Integer.valueOf(i))) {
//                this.videoPositionList.add(Integer.valueOf(i));
//            }
//        }
//        if (this.videoPositionList.size() > 1) {
//            this.currentPlayIndex = NumberUtils.getIntRandom(this.videoPositionList.size());
//        }
//    }
//
//    private void playVideoByPosition() {
//        if (this.videoPositionList.size() != 0) {
//            playVideoByPosition(this.videoPositionList.get(this.currentPlayIndex).intValue());
//        }
//    }
//
//    public void playVideoByPosition(int i) {
//        if (this.playPosition != i) {
//            stopPlay();
//            BaseViewHolder baseViewHolder = (BaseViewHolder) this.recyclerView.findViewHolderForAdapterPosition(i);
//            if (baseViewHolder != null) {
//                BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.recyclerView.getAdapter();
//                LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getData().get(i - baseQuickAdapter.getHeaderLayoutCount());
//                if (liveEntity != null) {
//                    this.playPosition = i;
//                    if (!liveEntity.isCoverPreview()) {
//                        refreshVideo();
//                        return;
//                    }
//                    this.mCurrentPlayView = (RoundRelativeLayout) baseViewHolder.getView(R.id.sq_root);
//                    this.ivCover = (ImageView) baseViewHolder.getView(R.id.iv_cover);
//                    IjkVideoView ijkVideoView = this.mIjkplayerView;
//                    if (ijkVideoView != null) {
//                        ijkVideoView.setMute(true);
//                        this.mCurrentPlayView.addView(this.mIjkplayerView, 0, new ViewGroup.LayoutParams(-1, -1));
//                        startPlayWithListener(liveEntity.getDefPullStreamUrlStr());
//                    }
//                }
//            }
//        }
//    }
//
//    public void stopRTMPStream() {
//        this.ijkOnPlaySuccessFlag.set(false);
//        this.mIjkplayerView.setVisibility(View.GONE);
//        this.mIjkplayerView.stopPlayback();
//    }
//
//    public void startRTMPStream(String str) {
//        this.mIjkplayerView.setVisibility(View.VISIBLE);
//        switchStream(str);
//    }






}

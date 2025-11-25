package com.seven.fenglizhibo.utils.live;



import android.annotation.SuppressLint;
import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
//import com.slzhibo.library.C6128R;
//import com.slzhibo.library.p115ui.interfaces.RTCCallBack;
//import com.slzhibo.library.utils.ClipUtils;
//import com.slzhibo.library.utils.GlideUtils;
//import com.slzhibo.library.utils.LogManager;
//import com.slzhibo.library.utils.MainThreadUtils;
//import com.slzhibo.library.utils.live.RTCController;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;
//import io.reactivex.Observable;
//import io.reactivex.android.schedulers.AndroidSchedulers;
//import io.reactivex.disposables.Disposable;
//import io.reactivex.functions.Consumer;
//import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class RTCController {
//    public String anchorAvatarUrl;
//    private View bigCloseView;
//    private ViewGroup bigViewGroup;
//    private RTCCallBack callBack;
//    private int curType;
//    private List<Integer> dropUidList;
//    boolean localViewInSmallWindow;
//    private Context mContext;
//    private VideoCanvas mLocalVideo;
//    private VideoCanvas mRemoteVideo;
//    private RtcEngine mRtcEngine;
//    private IRtcEngineEventHandler mRtcEngineEventHandler;
//    private int mUid;
//    private Disposable mUserDroppedObserver;
//    private Disposable mWaitUserJoinObserver;
//    private View smallCloseView;
//    private ViewGroup smallViewGroup;
//    public String userAvatarUrl;
//
//    /* synthetic */ RTCController(C82161 r1) {
//        this();
//    }
//
//    /* loaded from: classes12.dex */
//    private static class SingletonHolder {
//        private static RTCController INSTANCE = new RTCController((C82161) null);
//
//        private SingletonHolder() {
//        }
//    }
//
//    private RTCController() {
//        this.dropUidList = new ArrayList();
//        this.curType = -1;
//        this.localViewInSmallWindow = true;
//        this.mRtcEngineEventHandler = new C82161();
//    }
//
//    public static RTCController getInstance() {
//        return SingletonHolder.INSTANCE;
//    }
//
//    public RTCController(Context context) {
//        this.dropUidList = new ArrayList();
//        this.curType = -1;
//        this.localViewInSmallWindow = true;
//        this.mRtcEngineEventHandler = new C82161();
//        this.mContext = context;
//    }
//
//    public void setCallBack(RTCCallBack rTCCallBack) {
//        this.callBack = rTCCallBack;
//    }
//
//    /* renamed from: com.slzhibo.library.utils.live.RTCController$1 */
//    /* loaded from: classes12.dex */
//    class C82161 extends IRtcEngineEventHandler {
//        C82161() {
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onUserMuteVideo(int i, boolean z) {
//            super.onUserMuteVideo(i, z);
//            LogManager.m1316s("rtc  onUserMuteVideo ===> uid = " + i + "----muted=" + z);
//            if (RTCController.this.isVideoCallType()) {
//                RTCController.this.enableRemoteVideo(!z);
//            }
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onError(int i) {
//            super.onError(i);
//            LogManager.m1315t("rtc  onError ===> err = " + i);
//            if (i != 0 && RTCController.this.callBack != null) {
//                RTCController.this.callBack.onJoinChannelFail(i);
//            }
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onWarning(int i) {
//            super.onWarning(i);
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onRemoteVideoStateChanged(int i, int i2, int i3, int i4) {
//            LogManager.m1315t("onRemoteVideoStateChanged ===> uid = " + i + ",state = " + i2 + ",resaon = " + i3 + ",currentThread = " + Thread.currentThread().getName());
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onJoinChannelSuccess(final String str, int i, int i2) {
//            super.onJoinChannelSuccess(str, i, i2);
//            RTCController.this.mUid = i;
//            LogManager.m1315t("自己进入频道 onJoinChannelSuccess ===> channel = " + str + ",uid = " + i);
//            MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$VPznCpizUd4gHsygNeBOlyjPkho
//                @Override // com.slzhibo.library.utils.MainThreadUtils.Action
//                public final void action() {
//                    RTCController.C82161.this.lambda$onJoinChannelSuccess$0$RTCController$1(str);
//                }
//            });
//            if (RTCController.this.curType == 1) {
//                RTCController.this.mWaitUserJoinObserver = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$Vr3WnIA_BRva2zjYBfB4ITI4xUA
//                    @Override // io.reactivex.functions.Consumer
//                    public final void accept(Object obj) {
//                        RTCController.C82161.this.lambda$onJoinChannelSuccess$1$RTCController$1((Long) obj);
//                    }
//                });
//            }
//            if (RTCController.this.curType == 4) {
//                RTCController.this.mWaitUserJoinObserver = Observable.timer(20L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$8KHB3eGDxzrZ-WK0uWs_cOgqZr4
//                    @Override // io.reactivex.functions.Consumer
//                    public final void accept(Object obj) {
//                        RTCController.C82161.this.lambda$onJoinChannelSuccess$2$RTCController$1((Long) obj);
//                    }
//                });
//            }
//        }
//
//        public /* synthetic */ void lambda$onJoinChannelSuccess$0$RTCController$1(String str) {
//            if (RTCController.this.callBack != null) {
//                RTCController.this.callBack.onJoinSuccess(str);
//            }
//        }
//
//        public /* synthetic */ void lambda$onJoinChannelSuccess$1$RTCController$1(Long l) throws Exception {
//            if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
//                RTCController.this.callBack.onJoinFailure();
//            }
//        }
//
//        public /* synthetic */ void lambda$onJoinChannelSuccess$2$RTCController$1(Long l) throws Exception {
//            if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
//                RTCController.this.callBack.onJoinFailure();
//            }
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onUserJoined(final int i, int i2) {
//            super.onUserJoined(i, i2);
//            LogManager.m1315t("主播进入频道 onUserJoined ===> uid = " + i);
//            int i3 = RTCController.this.curType;
//            if (i3 == 1) {
//                RTCController.this.waitUserJoinObserverDispose();
//                if (RTCController.this.isUserDroppedObserverDispose(i)) {
//                    RTCController.this.userDroppedObserverDispose();
//                } else {
//                    MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$jMNTnB1EeWcwQoYxAqwdOslJIX8
//                        @Override // com.slzhibo.library.utils.MainThreadUtils.Action
//                        public final void action() {
//                            RTCController.C82161.this.lambda$onUserJoined$3$RTCController$1(i);
//                        }
//                    });
//                }
//            } else if (i3 == 4) {
//                RTCController.this.waitUserJoinObserverDispose();
//                if (RTCController.this.isUserDroppedObserverDispose(i)) {
//                    RTCController.this.userDroppedObserverDispose();
//                } else {
//                    MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$Qm77S8VoK9kYD4wFSZ3XJ2ofK_Y
//                        @Override // com.slzhibo.library.utils.MainThreadUtils.Action
//                        public final void action() {
//                            RTCController.C82161.this.lambda$onUserJoined$4$RTCController$1(i);
//                        }
//                    });
//                }
//            }
//        }
//
//        public /* synthetic */ void lambda$onUserJoined$3$RTCController$1(int i) {
//            VideoCanvas onRemoteUserJoinSuccess;
//            if (RTCController.this.callBack != null && (onRemoteUserJoinSuccess = RTCController.this.callBack.onRemoteUserJoinSuccess(i)) != null && RTCController.this.mRtcEngine != null) {
//                RTCController.this.mRtcEngine.setupRemoteVideo(onRemoteUserJoinSuccess);
//            }
//        }
//
//        public /* synthetic */ void lambda$onUserJoined$4$RTCController$1(int i) {
//            if (RTCController.this.callBack != null) {
//                RTCController.this.callBack.onRemoteUserJoinSuccess(i);
//                RTCController.this.setupRemoteVideo(i);
//            }
//        }
//
//        @Override // io.agora.rtc.IRtcEngineEventHandler
//        public void onUserOffline(int i, int i2) {
//            super.onUserOffline(i, i2);
//            LogManager.m1315t("onUserOffline ===> uid = " + i + ",reason = " + i2);
//            MainThreadUtils.getInstance().executeOnMainThread(new C82171(i2, i));
//        }
//
//        /* renamed from: com.slzhibo.library.utils.live.RTCController$1$1 */
//        /* loaded from: classes12.dex */
//        class C82171 implements MainThreadUtils.Action {
//            final /* synthetic */ int val$reason;
//            final /* synthetic */ int val$uid;
//
//            C82171(int i, int i2) {
//                this.val$reason = i;
//                this.val$uid = i2;
//            }
//
//            @Override // com.slzhibo.library.utils.MainThreadUtils.Action
//            public void action() {
//                int i = this.val$reason;
//                if (i != 0) {
//                    if (i == 1) {
//                        if (RTCController.this.curType == 1) {
//                            RTCController.this.dropUidList.add(Integer.valueOf(this.val$uid));
//                            RTCController rTCController = RTCController.this;
//                            Observable<Long> timer = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread());
//                            final int i2 = this.val$uid;
//                            rTCController.mUserDroppedObserver = timer.subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$1$16cF4peNidDvvIJuAWfNepHGL9c
//                                @Override // io.reactivex.functions.Consumer
//                                public final void accept(Object obj) {
//                                    RTCController.C82161.C82171.this.lambda$action$0$RTCController$1$1(i2, (Long) obj);
//                                }
//                            });
//                        }
//                        if (RTCController.this.isVideoCallType() && RTCController.this.callBack != null && RTCController.this.mUid != this.val$uid) {
//                            RTCController.this.callBack.onUserDropped(this.val$uid);
//                        }
//                    }
//                } else if (RTCController.this.callBack != null && RTCController.this.mUid != this.val$uid) {
//                    RTCController.this.callBack.onUserQuit(this.val$uid);
//                }
//            }
//
//            public /* synthetic */ void lambda$action$0$RTCController$1$1(int i, Long l) throws Exception {
//                if (RTCController.this.mUserDroppedObserver != null && RTCController.this.callBack != null) {
//                    RTCController.this.callBack.onUserDropped(i);
//                }
//            }
//        }
//    }
//
//    public void startRtc(RTCConfig rTCConfig) {
//        this.smallCloseView = rTCConfig.smallCloseView;
//        this.bigCloseView = rTCConfig.bigCloseView;
//        this.curType = rTCConfig.type;
//        this.mContext = rTCConfig.mContext;
//        this.callBack = rTCConfig.callBack;
//        this.smallViewGroup = rTCConfig.localViewContainer;
//        this.bigViewGroup = rTCConfig.remoteViewContainer;
//        this.anchorAvatarUrl = rTCConfig.anchorAvatarUrl;
//        this.userAvatarUrl = rTCConfig.userAvatarUrl;
//        initGroup(this.smallViewGroup, this.smallCloseView);
//        initGroup(this.bigViewGroup, this.bigCloseView);
//        initializeEngine(rTCConfig.rtcAppId);
//        setLocalVideo();
//        setupVideoConfig();
//        joinChannel(rTCConfig.token, rTCConfig.rtcRoomId, rTCConfig.uid);
//    }
//
//    private void initGroup(ViewGroup viewGroup, View view) {
//        if (viewGroup.indexOfChild(view) < 0) {
//            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
//            view.setVisibility(8);
//        }
//    }
//
//    private void initializeEngine(String str) {
//        try {
//            this.mRtcEngine = RtcEngine.create(this.mContext, str, this.mRtcEngineEventHandler);
//        } catch (Exception unused) {
//            RTCCallBack rTCCallBack = this.callBack;
//            if (rTCCallBack != null) {
//                rTCCallBack.onRtcInitError();
//            }
//        }
//    }
//
//    private void setupVideoConfig() {
//        int i = this.curType;
//        if (i == 1) {
//            this.mRtcEngine.enableVideo();
//            this.mRtcEngine.enableLocalVideo(false);
//            this.mRtcEngine.setChannelProfile(1);
//            this.mRtcEngine.setClientRole(1);
//        } else if (i == 2) {
//            this.mRtcEngine.disableVideo();
//            this.mRtcEngine.setChannelProfile(1);
//            this.mRtcEngine.setClientRole(1);
//        } else if (i == 4) {
//            this.mRtcEngine.setChannelProfile(1);
//            this.mRtcEngine.setClientRole(1);
//            this.mRtcEngine.setClientRole(0);
//            this.mRtcEngine.setVideoEncoderConfiguration(new VideoEncoderConfiguration(VideoEncoderConfiguration.VD_1280x720, VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15, 0, VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT));
//            this.mRtcEngine.enableVideo();
//        }
//    }
//
//    private void joinChannel(String str, String str2, int i) {
//        int i2 = 0;
//        try {
//            int i3 = this.curType;
//            if (i3 == 1 || i3 == 2 || i3 == 4) {
//                i2 = this.mRtcEngine.joinChannel(str, str2, "yy", i);
//                LogManager.m1315t("joinRes = " + i2);
//            }
//            if (i2 != 0) {
//                this.mRtcEngine.leaveChannel();
//                throw new Exception("ERR_REFUSED");
//            }
//        } catch (Exception unused) {
//            RTCCallBack rTCCallBack = this.callBack;
//            if (rTCCallBack != null) {
//                rTCCallBack.onRtcInitError();
//            }
//        }
//    }
//
//    public void switchWindow() {
//        this.localViewInSmallWindow = !this.localViewInSmallWindow;
//        switchView(this.mLocalVideo);
//        switchView(this.mRemoteVideo);
//    }
//
//    private ViewGroup removeFromParent(VideoCanvas videoCanvas) {
//        ViewParent parent;
//        if (videoCanvas == null || (parent = videoCanvas.view.getParent()) == null) {
//            return null;
//        }
//        ViewGroup viewGroup = (ViewGroup) parent;
//        viewGroup.removeView(videoCanvas.view);
//        return viewGroup;
//    }
//
//    private void switchView(VideoCanvas videoCanvas) {
//        ViewGroup removeFromParent = removeFromParent(videoCanvas);
//        ViewGroup viewGroup = this.smallViewGroup;
//        int i = 0;
//        if (removeFromParent == viewGroup) {
//            this.bigViewGroup.addView(videoCanvas.view);
//            ClipUtils.cancelClip(videoCanvas.view);
//            View view = this.bigCloseView;
//            if (videoCanvas.view.getVisibility() == 0) {
//                i = 4;
//            }
//            view.setVisibility(i);
//        } else if (removeFromParent == this.bigViewGroup) {
//            viewGroup.addView(videoCanvas.view);
//            ClipUtils.clipWithDefaultRadius(videoCanvas.view);
//            View view2 = this.smallCloseView;
//            if (videoCanvas.view.getVisibility() == 0) {
//                i = 4;
//            }
//            view2.setVisibility(i);
//        }
//    }
//
//    @SuppressLint({"CheckResult"})
//    @Deprecated
//    public void startRtc(final String str, final int i, final String str2, final String str3, final int i2) {
//        Observable.just(true).observeOn(Schedulers.m234io()).subscribeOn(Schedulers.m234io()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$w1qcYJ8mmfM8LS6RTgwp_9_M5z4
//            @Override // io.reactivex.functions.Consumer
//            public final void accept(Object obj) {
//                RTCController.this.lambda$startRtc$0$RTCController(str, i, str2, i2, str3, (Boolean) obj);
//            }
//        });
//    }
//
//    public /* synthetic */ void lambda$startRtc$0$RTCController(String str, int i, String str2, int i2, String str3, Boolean bool) throws Exception {
//        LogManager.m1315t("startRtc ===> rtcAppId = " + str + ",uid = " + i + ",rtcRoomId = " + str2 + ",token = ,type = " + i2);
//        if (this.mRtcEngine == null) {
//            try {
//                this.mRtcEngine = RtcEngine.create(this.mContext.getApplicationContext(), str, this.mRtcEngineEventHandler);
//                this.mRtcEngine.setChannelProfile(1);
//                this.mRtcEngine.setClientRole(1);
//                this.curType = i2;
//                int i3 = this.curType;
//                int i4 = 0;
//                if (i3 == 1) {
//                    this.mRtcEngine.enableVideo();
//                    this.mRtcEngine.enableLocalVideo(false);
//                    i4 = this.mRtcEngine.joinChannel(str3, str2, "yy", i);
//                } else if (i3 == 2) {
//                    this.mRtcEngine.disableVideo();
//                    i4 = this.mRtcEngine.joinChannel(str3, str2, "yy", i);
//                }
//                if (i4 != 0) {
//                    this.mRtcEngine.leaveChannel();
//                    throw new Exception("ERR_REFUSED");
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//                LogManager.m1315t("rtc init e = " + e.getLocalizedMessage());
//                RTCCallBack rTCCallBack = this.callBack;
//                if (rTCCallBack != null) {
//                    rTCCallBack.onRtcInitError();
//                }
//            }
//        }
//    }
//
//    public void setLocalVideo() {
//        if (isVideoCallType()) {
//            TextureView CreateTextureView = RtcEngine.CreateTextureView(this.mContext);
//            ClipUtils.clipWithDefaultRadius(CreateTextureView);
//            this.smallViewGroup.addView(CreateTextureView);
//            this.mLocalVideo = new VideoCanvas(CreateTextureView, 1, 0);
//            this.mRtcEngine.setupLocalVideo(this.mLocalVideo);
//        }
//    }
//
//    public void muteLocalAudio(boolean z) {
//        RtcEngine rtcEngine = this.mRtcEngine;
//        if (rtcEngine != null) {
//            rtcEngine.muteLocalAudioStream(z);
//        }
//    }
//
//    public void muteAllRemoteVideoAudioStreams(boolean z) {
//        RtcEngine rtcEngine = this.mRtcEngine;
//        if (rtcEngine != null) {
//            rtcEngine.muteAllRemoteAudioStreams(z);
//            this.mRtcEngine.muteAllRemoteVideoStreams(z);
//        }
//    }
//
//    public void onRelease() {
//        VideoCanvas videoCanvas = this.mLocalVideo;
//        if (videoCanvas != null) {
//            removeFromParent(videoCanvas);
//            this.mLocalVideo = null;
//        }
//        VideoCanvas videoCanvas2 = this.mRemoteVideo;
//        if (videoCanvas2 != null) {
//            removeFromParent(videoCanvas2);
//            this.mRemoteVideo = null;
//        }
//        Observable.just(true).observeOn(Schedulers.m234io()).subscribeOn(Schedulers.m234io()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$NIBazDL6lFbMYYWi6Do_r49zns0
//            @Override // io.reactivex.functions.Consumer
//            public final void accept(Object obj) {
//                RTCController.this.lambda$onRelease$1$RTCController((Boolean) obj);
//            }
//        });
//    }
//
//    public /* synthetic */ void lambda$onRelease$1$RTCController(Boolean bool) throws Exception {
//        RtcEngine rtcEngine = this.mRtcEngine;
//        if (rtcEngine != null) {
//            rtcEngine.leaveChannel();
//        }
//        RtcEngine.destroy();
//        this.mRtcEngine = null;
//        this.callBack = null;
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void waitUserJoinObserverDispose() {
//        Disposable disposable = this.mWaitUserJoinObserver;
//        if (disposable != null) {
//            disposable.dispose();
//            this.mWaitUserJoinObserver = null;
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void userDroppedObserverDispose() {
//        Disposable disposable = this.mUserDroppedObserver;
//        if (disposable != null) {
//            disposable.dispose();
//            this.mUserDroppedObserver = null;
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public boolean isUserDroppedObserverDispose(int i) {
//        List<Integer> list;
//        return this.mUserDroppedObserver != null && (list = this.dropUidList) != null && !list.isEmpty() && this.dropUidList.get(0).intValue() == i;
//    }
//
//    public void enableLocalVideo(boolean z) {
//        RtcEngine rtcEngine = this.mRtcEngine;
//        if (rtcEngine != null) {
//            rtcEngine.muteLocalVideoStream(z);
//        }
//        int i = 0;
//        this.mLocalVideo.view.setVisibility(!z ? 0 : 4);
//        View view = this.localViewInSmallWindow ? this.smallCloseView : this.bigCloseView;
//        if (!z) {
//            i = 4;
//        }
//        view.setVisibility(i);
//        if (view == this.bigCloseView) {
//            loadBigViewCover(this.userAvatarUrl);
//        }
//    }
//
//    public void enableRemoteVideo(final boolean z) {
//        MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$7ljzsdiI1vpSxn2Lrw5eh724snk
//            @Override // com.slzhibo.library.utils.MainThreadUtils.Action
//            public final void action() {
//                RTCController.this.lambda$enableRemoteVideo$2$RTCController(z);
//            }
//        });
//    }
//
//    public /* synthetic */ void lambda$enableRemoteVideo$2$RTCController(boolean z) {
//        if (isVideoCallType()) {
//            int i = 0;
//            this.mRemoteVideo.view.setVisibility(z ? 0 : 4);
//            View view = this.localViewInSmallWindow ? this.bigCloseView : this.smallCloseView;
//            if (z) {
//                i = 4;
//            }
//            view.setVisibility(i);
//            if (this.localViewInSmallWindow && !z) {
//                loadBigViewCover(this.anchorAvatarUrl);
//            }
//        }
//    }
//
//    public void switchCamera() {
//        RtcEngine rtcEngine = this.mRtcEngine;
//        if (rtcEngine != null) {
//            rtcEngine.switchCamera();
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void setupRemoteVideo(int i) {
//        ViewGroup viewGroup = this.bigViewGroup;
//        if (viewGroup.indexOfChild(this.mLocalVideo.view) > -1) {
//            viewGroup = this.smallViewGroup;
//        }
//        if (this.mRemoteVideo == null) {
//            TextureView CreateTextureView = RtcEngine.CreateTextureView(this.mContext);
//            viewGroup.addView(CreateTextureView);
//            if (viewGroup == this.smallViewGroup) {
//                ClipUtils.clipWithDefaultRadius(CreateTextureView);
//            }
//            this.mRemoteVideo = new VideoCanvas(CreateTextureView, 1, i);
//            this.mRtcEngine.setupRemoteVideo(this.mRemoteVideo);
//        }
//    }
//
//    private void loadBigViewCover(String str) {
//        GlideUtils.loadImageBlur(this.mContext, (ImageView) this.bigCloseView.findViewById(C6128R.C6133id.iv_user_avatar), str, C6128R.C6132drawable.fq_ic_placeholder_corners);
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public boolean isVideoCallType() {
//        return this.curType == 4;
//    }
}

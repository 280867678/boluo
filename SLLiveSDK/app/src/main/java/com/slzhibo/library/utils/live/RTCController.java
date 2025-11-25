package com.slzhibo.library.utils.live;

import android.content.Context;
import com.slzhibo.library.ui.interfaces.RTCCallBack;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.MainThreadUtils;
import com.slzhibo.library.utils.live.RTCController;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class RTCController {
    private RTCCallBack callBack;
    private final Context mContext;
    private RtcEngine mRtcEngine;
    private Disposable mUserDroppedObserver;
    private Disposable mWaitUserJoinObserver;
    private final List<Integer> dropUidList = new ArrayList();
    private int curType = -1;
    private final IRtcEngineEventHandler mRtcEngineEventHandler = new AnonymousClass1();

    public RTCController(Context context) {
        this.mContext = context;
    }

    public void setCallBack(RTCCallBack rTCCallBack) {
        this.callBack = rTCCallBack;
    }

    /* renamed from: com.slzhibo.library.utils.live.RTCController$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends IRtcEngineEventHandler {
        AnonymousClass1() {
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onError(int i) {
            super.onError(i);
            LogManager.t("rtc  onError ===> err = " + i);
            if (i != 0 && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinChannelFail(i);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onWarning(int i) {
            super.onWarning(i);
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String str, int i, int i2) {
            super.onJoinChannelSuccess(str, i, i2);
            if (RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinSuccess(str);
            }
            if (RTCController.this.curType == 1) {
                RTCController.this.mWaitUserJoinObserver = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$pCYxLSZgzWoL9skkDuOjDrz0xLA
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) throws Exception {
                        RTCController.AnonymousClass1.this.lambda$onJoinChannelSuccess$0$RTCController$1((Long) obj);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onJoinChannelSuccess$0$RTCController$1(Long l) throws Exception {
            if (RTCController.this.mWaitUserJoinObserver != null && RTCController.this.callBack != null) {
                RTCController.this.callBack.onJoinFailure();
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserJoined(final int i, int i2) {
            super.onUserJoined(i, i2);
            if (RTCController.this.curType == 1) {
                RTCController.this.waitUserJoinObserverDispose();
                if (RTCController.this.isUserDroppedObserverDispose(i)) {
                    RTCController.this.userDroppedObserverDispose();
                } else {
                    MainThreadUtils.getInstance().executeOnMainThread(new MainThreadUtils.Action() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$aVxoaAlKrjrmBPCy-JOtyWugjxs
                        @Override // com.slzhibo.library.utils.MainThreadUtils.Action
                        public final void action() {
                            RTCController.AnonymousClass1.this.lambda$onUserJoined$1$RTCController$1(i);
                        }
                    });
                }
            }
        }

        public /* synthetic */ void lambda$onUserJoined$1$RTCController$1(int i) {
            VideoCanvas onRemoteUserJoinSuccess;
            if (RTCController.this.callBack != null && (onRemoteUserJoinSuccess = RTCController.this.callBack.onRemoteUserJoinSuccess(i)) != null && RTCController.this.mRtcEngine != null) {
                RTCController.this.mRtcEngine.setupRemoteVideo(onRemoteUserJoinSuccess);
            }
        }

        @Override // io.agora.rtc.IRtcEngineEventHandler
        public void onUserOffline(final int i, int i2) {
            super.onUserOffline(i, i2);
            if (i2 != 0) {
                if (i2 == 1 && RTCController.this.curType == 1) {
                    RTCController.this.dropUidList.add(Integer.valueOf(i));
                    RTCController.this.mUserDroppedObserver = Observable.timer(60L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$1$nr_XGnJnW1Kq1RIsRfj8qJ3DyOY
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) throws Exception {
                            RTCController.AnonymousClass1.this.lambda$onUserOffline$2$RTCController$1(i, (Long) obj);
                        }
                    });
                }
            } else if (RTCController.this.callBack != null) {
                RTCController.this.callBack.onUserQuit(i);
            }
        }

        public /* synthetic */ void lambda$onUserOffline$2$RTCController$1(int i, Long l) throws Exception {
            if (RTCController.this.mUserDroppedObserver != null && RTCController.this.callBack != null) {
                RTCController.this.callBack.onUserDropped(i);
            }
        }
    }

    public void startRtc(final String str, final int i, final String str2, final String str3, final int i2) {
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$pDleNNoH33UL5FE5gXQSFa6nB68
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                RTCController.this.lambda$startRtc$0$RTCController(str, i2, str3, str2, i, (Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$startRtc$0$RTCController(String str, int i, String str2, String str3, int i2, Boolean bool) throws Exception {
        if (this.mRtcEngine == null) {
            try {
                this.mRtcEngine = RtcEngine.create(this.mContext.getApplicationContext(), str, this.mRtcEngineEventHandler);
                this.mRtcEngine.setChannelProfile(1);
                this.mRtcEngine.setClientRole(1);
                this.curType = i;
                if (this.curType == 1) {
                    this.mRtcEngine.enableVideo();
                    this.mRtcEngine.enableLocalVideo(false);
                } else if (this.curType == 2) {
                    this.mRtcEngine.disableVideo();
                }
                if (this.mRtcEngine.joinChannel(str2, str3, "yy", i2) != 0) {
                    this.mRtcEngine.leaveChannel();
                    throw new Exception("ERR_REFUSED");
                }
            } catch (Exception e) {
                e.printStackTrace();
                RTCCallBack rTCCallBack = this.callBack;
                if (rTCCallBack != null) {
                    rTCCallBack.onRtcInitError();
                }
            }
        }
    }

    public void muteLocalAudio(boolean z) {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.muteLocalAudioStream(z);
        }
    }

    public void muteAllRemoteVideoAudioStreams(boolean z) {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.muteAllRemoteAudioStreams(z);
            this.mRtcEngine.muteAllRemoteVideoStreams(z);
        }
    }

    public void onRelease() {
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.slzhibo.library.utils.live.-$$Lambda$RTCController$NIBazDL6lFbMYYWi6Do_r49zns0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                RTCController.this.lambda$onRelease$1$RTCController((Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$onRelease$1$RTCController(Boolean bool) throws Exception {
        RtcEngine rtcEngine = this.mRtcEngine;
        if (rtcEngine != null) {
            rtcEngine.leaveChannel();
        }
        RtcEngine.destroy();
        this.mRtcEngine = null;
        this.callBack = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitUserJoinObserverDispose() {
        Disposable disposable = this.mWaitUserJoinObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mWaitUserJoinObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void userDroppedObserverDispose() {
        Disposable disposable = this.mUserDroppedObserver;
        if (disposable != null) {
            disposable.dispose();
            this.mUserDroppedObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUserDroppedObserverDispose(int i) {
        List<Integer> list;
        return this.mUserDroppedObserver != null && (list = this.dropUidList) != null && !list.isEmpty() && this.dropUidList.get(0).intValue() == i;
    }
}

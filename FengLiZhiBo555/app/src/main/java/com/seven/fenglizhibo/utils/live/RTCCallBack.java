package com.seven.fenglizhibo.utils.live;



import io.agora.rtc.video.VideoCanvas;

/* loaded from: classes10.dex */
public interface RTCCallBack {
    void onJoinChannelFail(int i);

    void onJoinFailure();

    void onJoinSuccess(String str);

    VideoCanvas onRemoteUserJoinSuccess(int i);

    void onRtcInitError();

    void onUserDropped(int i);

    void onUserQuit(int i);
}


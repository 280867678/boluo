package com.seven.fenglizhibo;



import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.seven.fenglizhibo.utils.live.RTCCallBack;
import com.seven.fenglizhibo.utils.live.RTCController;

import java.util.Timer;
import java.util.TimerTask;

import io.agora.mediaplayer.AgoraMediaPlayerKit;
import io.agora.mediaplayer.AudioFrameObserver;
import io.agora.mediaplayer.Constants;
import io.agora.mediaplayer.MediaPlayerObserver;
import io.agora.mediaplayer.VideoFrameObserver;
import io.agora.mediaplayer.data.AudioFrame;
import io.agora.mediaplayer.data.VideoFrame;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;


public class AgoraPlayer extends AppCompatActivity {
    FrameLayout local_video_view_container;
    private PlayManager playManager;
    private FrameLayout rootView;
    private RTCController rtcController;
    private String pullStreamUrl;
    private TextureView remoteRTCView;
    private int liveType = 1;
    private boolean isRTCStream;


    private static final String TAG = AgoraPlayer.class.getSimpleName();
    private static final int PERMISSION_REQ_ID = 22;
    private static final String[] REQUESTED_PERMISSIONS = {
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.CAMERA
    };
    Timer times;
    private RtcEngine mRtcEngine;
    boolean ass= false;
    private boolean mCallEnd;
    private boolean mMuted;
    private FrameLayout mLocalContainer;
    private RelativeLayout mRemoteContainer;
    private VideoCanvas mLocalVideo;
    private VideoCanvas mRemoteVideo;

    private ImageView mCallBtn;
    private ImageView mMuteBtn;
    private ImageView mSwitchCameraBtn;
    LiveInfo liveInfo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agora_player);
         liveInfo = (LiveInfo) getIntent().getSerializableExtra("liveInfo");
        Log.e("liveInfo:appId:",liveInfo.appId);
        Log.e("liveInfo:liveId:",liveInfo.liveId);
        Log.e("liveInfo:openId:",liveInfo.openId);
        Log.e("liveInfo:liveType:",liveInfo.liveType);
        Log.e("liveInfo:userId:",liveInfo.userId);
        Log.e("liveInfo:getTokenById:",Api.getTokenById);
        Log.e("liveInfo:Token:",Api.Token);
        Log.e("liveInfo:zbToken:",Api.zbToken);
//        "zbUid": "d727a4f1208341bcc18b14b06b2255cf"
//        "token": "3b7a439549a63153594b5a14724400a6"
        String url = liveInfo.getPullStreamUrlList().get(0);
        local_video_view_container = findViewById(R.id.local_video_view_container);
        this.rootView = findViewById(R.id.rl_play_root);








//        updatePullStreamUrlByEntity(liveEntity2.pullStreamUrl, liveEntity2.pullStreamUrlH265);
//        this.playManager.initRoomPlayManager(this.rootView, this.pullStreamUrl);
//        this.rtcController = new RTCController(this.mContext);
//
//        startRTC(yYRTCEntity.rtcAppId, yYRTCEntity.rtcToken, NumberUtils.string2int(yYRTCEntity.rtcUid), yYRTCEntity.rtcRoomId);



        initUI();
        if (checkSelfPermission(REQUESTED_PERMISSIONS[0], PERMISSION_REQ_ID) &&
                checkSelfPermission(REQUESTED_PERMISSIONS[1], PERMISSION_REQ_ID))
        {
            initEngineAndJoinChannel();
        }

    }

    private boolean checkSelfPermission(String permission, int requestCode) {
        if (ContextCompat.checkSelfPermission(this, permission) !=
                PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, REQUESTED_PERMISSIONS, requestCode);
            return false;
        }

        return true;
    }







    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String permissions[], @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case PERMISSION_REQ_ID: {
                if (grantResults[0] != PackageManager.PERMISSION_GRANTED || grantResults[1] != PackageManager.PERMISSION_GRANTED) {
                    break;
                }
                initEngineAndJoinChannel();
                break;
            }
        }
    }







    @SuppressLint("WrongViewCast")
    private void initUI() {
        mLocalContainer = findViewById(R.id.local_video_view_container);
        mRemoteContainer = findViewById(R.id.remote_video_view_container);

        mCallBtn = findViewById(R.id.btn_call);
        mMuteBtn = findViewById(R.id.btn_mute);
        mSwitchCameraBtn = findViewById(R.id.btn_switch_camera);
    }

    private void setupVideoConfig() {
        mRtcEngine.enableVideo();
        mRtcEngine.setVideoEncoderConfiguration(new VideoEncoderConfiguration(
                VideoEncoderConfiguration.VD_640x360,
                VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15,
                VideoEncoderConfiguration.STANDARD_BITRATE,
                VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT));
    }

    private void setupLocalVideo() {

        SurfaceView view = RtcEngine.CreateRendererView(getBaseContext());
        view.setZOrderMediaOverlay(true);
        mLocalContainer.addView(view);
        mLocalVideo = new VideoCanvas(view, VideoCanvas.RENDER_MODE_HIDDEN, 0);
        mRtcEngine.setupLocalVideo(mLocalVideo);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (!mCallEnd) {
            leaveChannel();
        }
        RtcEngine.destroy();
    }
    private void leaveChannel() {
        mRtcEngine.leaveChannel();
    }

    private void joinChannel() {
        //showLongToast(tok);
        String token = Api.Token;
        if (TextUtils.isEmpty(token)) {
            token = null;
        }
        mRtcEngine.joinChannel(token, "test", "Extra Optional Data", 0);
    }

    private void initEngineAndJoinChannel() {
        initializeEngine();
        setupVideoConfig();
        setupLocalVideo();
        joinChannel();
    }

    private void initializeEngine() {
        try {
            mRtcEngine = RtcEngine.create(getBaseContext(),Api.Token, mRtcEventHandler);
        } catch (Exception e) {
            Log.e(TAG, Log.getStackTraceString(e));
        }
    }












        private final IRtcEngineEventHandler mRtcEventHandler = new IRtcEngineEventHandler() {
            @Override
            public void onJoinChannelSuccess(String channel, final int uid, int elapsed) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        times = new Timer();
                        times.schedule(new TimerTask() {
                            @Override
                            public void run() {
                                if(!ass)
                                {
                                    showLongToast("Try again after some time");
                                    endVideoCall();
                                }
                            }
                        },15000);
                    }
                });
            }

            @Override
            public void onUserJoined(final int uid, int elapsed) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        ass=true;
                        setupRemoteVideo(uid);
                    }
                });
            }

            @Override
            public void onUserOffline(final int uid, int reason) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        ass=true;
                        endCall();
                        onRemoteUserLeft(uid);
                    }
                });
            }
        };


    private void showLongToast(final String msg) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void endVideoCall() {
        finish();
    }



    private void setupRemoteVideo(int uid) {
        ViewGroup parent = mRemoteContainer;
        if (parent.indexOfChild(mLocalVideo.view) > -1) {
            parent = mLocalContainer;
        }
        if (mRemoteVideo != null) {
            return;
        }

        SurfaceView view = RtcEngine.CreateRendererView(getBaseContext());
        view.setZOrderMediaOverlay(parent == mLocalContainer);
        parent.addView(view);
        mRemoteVideo = new VideoCanvas(view, VideoCanvas.RENDER_MODE_HIDDEN, uid);
        mRtcEngine.setupRemoteVideo(mRemoteVideo);
    }



    private void endCall() {
        removeFromParent(mLocalVideo);
        mLocalVideo = null;
        removeFromParent(mRemoteVideo);
        mRemoteVideo = null;
        leaveChannel();

        /*Intent s= new Intent(VideoChatViewActivity.this,MainActivity.class);
        s.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(s);*/
        endVideoCall();
    }

    private ViewGroup removeFromParent(VideoCanvas canvas) {
        if (canvas != null) {
            ViewParent parent = canvas.view.getParent();
            if (parent != null) {
                ViewGroup group = (ViewGroup) parent;
                group.removeView(canvas.view);
                return group;
            }
        }
        return null;
    }




    private void onRemoteUserLeft(int uid) {
        if (mRemoteVideo != null && mRemoteVideo.uid == uid) {
            removeFromParent(mRemoteVideo);
            mRemoteVideo = null;
        }
        endVideoCall();
    }





































































































//    /* JADX INFO: Access modifiers changed from: private */
//    public void startRTC(String str, String str2, int i, String str3) {
////        if (!PermissionUtils.isGranted(Permission.RECORD_AUDIO)) {
////            PermissionDialog.newInstance(PermissionDialog.MIC_TIP).show(getChildFragmentManager());
////            return;
////        }
//        this.isRTCStream = true;
////        if (this.playManager != null) {
////            showLiveLoadingView(4);
////            this.playManager.stopRTMPStream();
////        }
//        if (this.rtcController == null) {
//            this.rtcController = new RTCController(this.mContext);
//        }
//        this.rtcController.setCallBack(new RTCCallBack() { // from class: com.slzhibo.library.ui.activity.live.SLLiveFragment.91
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onJoinSuccess(String str4) {
//                ((SLLivePresenter) ((BaseFragment) SLLiveFragment.this).mPresenter).onSendVideoUserConnectSuccessRequest(SLLiveFragment.this.liveId, SLLiveFragment.this.liveCount, str4);
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public VideoCanvas onRemoteUserJoinSuccess(int i2) {
////                if (SLLiveFragment.this.isVoiceRoomType()) {
////                    return null;
////                }
//                return addRemoteVideoRenderView(i2);
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onJoinFailure() {
////                if (SLLiveFragment.this.isVideoRoomType()) {
////                    SLLiveFragment.this.disconnectVideoLink(true);
////                }
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onUserQuit(int i2) {
////                if (!SLLiveFragment.this.isVoiceRoomType()) {
////                    SLLiveFragment.this.isVideoRoomType();
////                }
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onUserDropped(int i2) {
////                if (!SLLiveFragment.this.isVoiceRoomType() && SLLiveFragment.this.isVideoRoomType()) {
////                    SLLiveFragment.this.disconnectVideoLink(true);
////                }
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onRtcInitError() {
////                SLLiveFragment.this.disconnectVideoLink(true);
//            }
//
//            @Override // com.slzhibo.library.p115ui.interfaces.RTCCallBack
//            public void onJoinChannelFail(int i2) {
////                SLLiveFragment.this.disconnectVideoLink(true);
//            }
//        });
//        this.rtcController.startRtc(str, i, str3, str2, this.liveType);
//    }







//        AgoraMediaPlayerKit agoraMediaPlayerKit1 = new AgoraMediaPlayerKit(getApplicationContext());
//
//        agoraMediaPlayerKit1.registerPlayerObserver(new MediaPlayerObserver() {
//            @Override
//            public void onPlayerStateChanged(Constants.MediaPlayerState state, Constants.MediaPlayerError error) {
////                LogUtil.i("agoraMediaPlayerKit1 onPlayerStateChanged:"+state+" "+error);
//            }
//
//            @Override
//            public void onPositionChanged(final long position) {
////                LogUtil.i("agoraMediaPlayerKit1 onPositionChanged:"+position+" duration:"+player1Duration);
//            }
//
//            @Override
//            public void onPlayerEvent(Constants.MediaPlayerEvent eventCode) {
////                LogUtil.i("agoraMediaPlayerKit1 onEvent:"+eventCode);
//            }
//
//            @Override
//            public void onMetaData(Constants.MediaPlayerMetadataType mediaPlayerMetadataType, byte[] bytes) {
//
//            }
//
//            @Override
//            public void onPlayBufferUpdated(long l) {
//
//            }
//
//            @Override
//            public void onPreloadEvent(String s, Constants.MediaPlayerPreloadEvent mediaPlayerPreloadEvent) {
//
//            }
//
//
//        });
//
//        agoraMediaPlayerKit1.registerVideoFrameObserver(new VideoFrameObserver() {
//            @Override
//            public void onFrame(VideoFrame videoFrame) {
////                LogUtil.i("agoraMediaPlayerKit1 video onFrame :"+videoFrame);
//            }
//        });
//
//        agoraMediaPlayerKit1.registerAudioFrameObserver(new AudioFrameObserver() {
//            @Override
//            public void onFrame(AudioFrame audioFrame) {
////                LogUtil.i("agoraMediaPlayerKit1 audio onFrame :"+audioFrame);
//            }
//        });
//
//        agoraMediaPlayerKit1.setView(local_video_view_container);
//        agoraMediaPlayerKit1.open(url,0);
//        agoraMediaPlayerKit1.play();
////        agoraMediaPlayerKit1.stop();







    /* JADX INFO: Access modifiers changed from: private */
//    public void updatePullStreamUrlByEntity(String str, String str2) {
//        if (this.liveItemEntity == null) {
//            this.liveItemEntity = new LiveItemEntity();
//        }
//        LiveItemEntity liveItemEntity = this.liveItemEntity;
//        liveItemEntity.pullStreamUrl = str;
//        liveItemEntity.pullStreamUrlH265 = str2;
//        if (SysConfigInfoManager.getInstance().isPlayH265Video()) {
//            LiveItemEntity liveItemEntity2 = this.liveItemEntity;
//            updatePullStreamUrl(liveItemEntity2.getDefPullStreamUrlStr(liveItemEntity2.getPullStreamUrlListByH265()), this.liveItemEntity.getPullStreamUrlListByH265());
//            return;
//        }
//        LiveItemEntity liveItemEntity3 = this.liveItemEntity;
//        updatePullStreamUrl(liveItemEntity3.getDefPullStreamUrlStr(liveItemEntity3.getPullStreamUrlListByH264()), this.liveItemEntity.getPullStreamUrlListByH264());
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public void updatePullStreamUrl(String str, List<String> list) {
//        this.pullStreamUrl = str;
//        this.pullStreamUrlList.clear();
//        this.pullStreamUrlList.addAll(list);
//    }
//
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public VideoCanvas addRemoteVideoRenderView(int i) {
//        TextureView textureView = this.remoteRTCView;
//        this.remoteRTCView = RtcEngine.CreateTextureView(this.mContext);
//        ReSizeUtils.reAudienceSizeViewBig(this.remoteRTCView);
//        FrameLayout frameLayout = this.rootView;
//        if (frameLayout != null) {
//            if (textureView != null) {
//                frameLayout.removeView(textureView);
//            }
//            this.rootView.addView(this.remoteRTCView, 0);
//        }
//        return new VideoCanvas(this.remoteRTCView, 1, i);
//    }


}
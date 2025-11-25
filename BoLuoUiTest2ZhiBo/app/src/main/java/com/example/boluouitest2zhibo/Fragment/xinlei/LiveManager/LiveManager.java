package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;


import com.example.boluouitest2zhibo.Fragment.xinlei.service.BizCallback;

/* loaded from: classes13.dex */
public class LiveManager {
    private static LiveManager instance;
    private boolean isEnterOpenLive;
    private LiveInterface mLiveInterface = new LiveInterface();

    private LiveManager() {
    }

    public static LiveManager getInstance() {
        if (instance == null) {
            instance = new LiveManager();
        }
        return instance;
    }

    public void enterOpenLive() {
        this.isEnterOpenLive = true;
    }

    public void enterLive() {
        this.isEnterOpenLive = false;
    }

    public boolean isEnterOpenLive() {
        return this.isEnterOpenLive;
    }

    public void initSDK(BizCallback bizCallback) {
        this.mLiveInterface.setupConfig(true, bizCallback);
    }

    public void refreshToken(BizCallback bizCallback) {
        this.mLiveInterface.setupConfig(false, bizCallback);
    }

    public void reLogin() {
        this.mLiveInterface.setupConfig(true, new BizCallback() { // from class: com.seven.movie.live.app.LiveManager.1
            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError() {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(int i) {
                BizCallback.CC.$default$onError(this, i);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onSuccess() {
            }

            @Override
            public void onSuccess(Object o) {
                BizCallback.CC.$default$onSuccess(this, o);
            }

//            @Override // com.seven.movie.commonservice.common.BizCallback
//            public /* synthetic */ void onSuccess(T t) {
//                BizCallback.CC.$default$onSuccess(this, t);
//            }
        });
    }
}


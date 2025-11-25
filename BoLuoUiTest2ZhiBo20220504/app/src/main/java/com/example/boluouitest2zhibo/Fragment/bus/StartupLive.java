package com.example.boluouitest2zhibo.Fragment.bus;

//package com.seven.movie.common.live;
//
//import com.common.use.util.TimerHandler;
//import com.example.boluouitest2zhibo.Fragment.xinlei.service.LiveBizService;
//import com.seven.movie.common.data.ChannelInfoMgr;
//import com.seven.movie.commonservice.cache.entity.SessionUser;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.common.BizCallback;
//import com.seven.movie.commonservice.live.service.LiveBizService;
import kotlin.Lazy;
//import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

import kotlin.jvm.internal.Lambda;
import timber.log.Timber;


import android.annotation.SuppressLint;

import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.ChannelInfoMgr;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.app.TimerHandler;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionUser;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.BizCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.LiveBizService;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ARouterUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.RouterHub;

import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

public final class StartupLive {
    @NotNull
    public static final String EVENT_LIVE_INIT_MESSAGE = "event_live_init_message";
    public static final StartupLive INSTANCE = new StartupLive();
    public static final int LIVE_INIT_FINISH = 2;
    public static final int LIVE_INIT_START = 1;
    public static final int LIVE_STARTUP_STATUS_IS_OPEN = 1;
    public static final int LIVE_STARTUP_STATUS_NORMAL = 0;
    public static final int LIVE_STARTUP_STATUS_NOT_OPEN = 2;
    public static final int LIVE_STARTUP_STATUS_STARTING = 3;
    public static final int LIVE_STARTUP_STATUS_START_FAIL = 4;
    public static final int LIVE_STARTUP_STATUS_START_ING = 5;
    private static int liveStartupStatus;
    private static final Lazy mLiveBizService$delegate;
    private static TimerHandler timerHandler;

    private final LiveBizService getMLiveBizService() {
        return (LiveBizService) mLiveBizService$delegate.getValue();
    }

    static {
        Lazy lazy = null;
//        lazy = LazyKt__LazyJVMKt.lazy(StartupLive$mLiveBizService$2.INSTANCE);
        mLiveBizService$delegate = lazy;
    }

    private StartupLive() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint("TimberArgCount")
    public final void initLiveSDK() {
        Timber.tag("StartupLive").i("initLiveSDK", new Object[0]);
        if (!ChannelInfoMgr.getInstance().fetchChannelInfo().isOpenLive()) {
            liveStartupStatus = 2;
            TimerHandler timerHandler2 = timerHandler;
            if (timerHandler2 != null) {
                timerHandler2.cancelTime();
                return;
            }
            return;
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        if (sessionUser.getUserId() == -1) {
            liveStartupStatus = 1;
            return;
        }
        int i = liveStartupStatus;
        if (i != 5) {
            if (i == 3) {
                TimerHandler timerHandler3 = timerHandler;
                if (timerHandler3 != null) {
                    timerHandler3.cancelTime();
                    return;
                }
                return;
            }
            liveStartupStatus = 5;
            Timber.Tree tag = Timber.tag("StartupLive");
            tag.i("  starting liveStartupStatus:" + liveStartupStatus + ' ', new Object[0]);
            EventBus.getDefault().post(1, EVENT_LIVE_INIT_MESSAGE);
            getMLiveBizService().initSDK(new BizCallback<Object>() { // from class: com.seven.movie.common.live.StartupLive$initLiveSDK$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i2) {
                    BizCallback.CC.$default$onError(this, i2);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

//                @Override // com.seven.movie.commonservice.common.BizCallback
//                public /* synthetic */ void onSuccess(T t) {
//                    BizCallback.CC.$default$onSuccess(this, t);
//                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onSuccess() {
                    StartupLive startupLive = StartupLive.INSTANCE;
                    StartupLive.liveStartupStatus = 3;
                    EventBus.getDefault().post(2, StartupLive.EVENT_LIVE_INIT_MESSAGE);
                    Timber.tag("StartupLive").i(" start onSuccess ", new Object[0]);
                }

                @Override
                public void onSuccess(Object o) {
                    BizCallback.CC.$default$onSuccess(this, o);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError() {
                    StartupLive startupLive = StartupLive.INSTANCE;
                    StartupLive.liveStartupStatus = 4;
                    Timber.tag("StartupLive").i(" start onError ", new Object[0]);
                }
            });
        }
    }

    public final void startLive() {
        if (timerHandler == null) {
            timerHandler = new TimerHandler(10000, 10000L);
        }
        TimerHandler timerHandler2 = timerHandler;
        if (timerHandler2 != null) {
//            timerHandler2.setExecTimerListener(StartupLive$startLive$1.INSTANCE);
        }
        TimerHandler timerHandler3 = timerHandler;
        if (timerHandler3 != null) {
            timerHandler3.startTime();
        }
    }

    public final boolean isStartupLive() {
        return ChannelInfoMgr.getInstance().fetchChannelInfo().isOpenLive() && liveStartupStatus == 3;
    }

    public final void restartStatus() {
        liveStartupStatus = 0;
    }
}




//final class StartupLive$mLiveBizService$2 extends Lambda implements Function0<LiveBizService> {
//    public static final StartupLive$mLiveBizService$2 INSTANCE = new StartupLive$mLiveBizService$2();
//
//    StartupLive$mLiveBizService$2() {
//        super(0);
//    }
//
//    /* JADX WARN: Can't rename method to resolve collision */
//    @Override // kotlin.jvm.functions.Function0
//    @NotNull
//    public final LiveBizService invoke() {
//        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
//        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…mponent.LIVE_BIZ_SERVICE)");
//        return (LiveBizService) convertServiceForUri;
//    }
//}

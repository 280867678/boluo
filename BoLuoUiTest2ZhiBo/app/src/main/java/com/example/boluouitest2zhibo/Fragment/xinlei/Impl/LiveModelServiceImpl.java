package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import com.alibaba.android.arouter.facade.annotation.Route;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveConfigResponse;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.LiveModelService;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.NetModelCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.RouterHub;
import com.jess.arms.integration.IRepositoryManager;

import io.reactivex.ObservableTransformer;
import java.util.List;

@Route(name = "直播接口服务", path = RouterHub.LiveComponent.LIVE_MODEL_SERVICE)
/* loaded from: classes13.dex */
public class LiveModelServiceImpl extends HModelService implements LiveModelService {
    @Override // com.seven.movie.commonservice.common.HModelService, com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
    }

    @Override // com.seven.movie.commonservice.live.service.LiveModelService
    public void queryConfig(ObservableTransformer observableTransformer, final NetModelCallback<LiveConfigResponse> netModelCallback) {
        ((Api) getApi(Api.class)).queryLiveConfig(new BaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LiveConfigResponse>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.1
            public void onSuccessHandler(LiveConfigResponse liveConfigResponse) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(liveConfigResponse);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void queryLivePayList(ObservableTransformer observableTransformer, final NetModelCallback<LiveDepositConfigResponse> netModelCallback) {
        if (observableTransformer == null) {
            observableTransformer = Transformer.getInstance().composeNoLoading();
        }
        ((Api) getApi(Api.class)).queryLivePayList(convertBaseReq()).compose(observableTransformer).subscribe(new ResultHandleSubscriber<LiveDepositConfigResponse>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.2
            public void onSuccessHandler(LiveDepositConfigResponse liveDepositConfigResponse) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(liveDepositConfigResponse);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void queryLivePayList(NetModelCallback<LiveDepositConfigResponse> netModelCallback) {
        queryLivePayList(null, netModelCallback);
    }

    public void selectLiveNotice(final NetModelCallback<LiveNoticeResponse> netModelCallback) {
        ((Api) getApi(Api.class)).selectLiveNotice(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<LiveNoticeResponse>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.3
            public void onSuccessHandler(LiveNoticeResponse liveNoticeResponse) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(liveNoticeResponse);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void liveAdList(String str, final NetModelCallback<List<LiveAdResponse>> netModelCallback) {
        ((Api) getApi(Api.class)).liveAdList(convertBaseReq(Integer.valueOf(Integer.valueOf(str).intValue()))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<LiveAdResponse>>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.4
            public void onSuccessHandler(List<LiveAdResponse> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str2) {
                super.onErrorHandlerCode(str2);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str2);
                }
            }
        });
    }

    public void getChannelInfo(final NetModelCallback<ChannalInfo> netModelCallback) {
        ((Api) getApi(Api.class)).getChannelInfo(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<ChannalInfo>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.5
            public void onSuccessHandler(ChannalInfo channalInfo) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(channalInfo);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void getGameList(final NetModelCallback<List<GameList>> netModelCallback) {
        ((Api) getApi(Api.class)).getGameList(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<GameList>>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.6
            public void onSuccessHandler(List<GameList> list) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public void fetchLiveShowToken(final NetModelCallback<String> netModelCallback) {
        ((Api) getApi(Api.class)).fetchLiveShowToken(convertBaseReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.live.app.service.LiveModelServiceImpl.7
            public void onSuccessHandler(String str) throws Exception {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}


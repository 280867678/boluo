package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;




import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveConfigResponse;

import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public interface Api {
    @POST("api/app/pay/live/show/fetchLiveShowToken")
    Observable<BaseRep<String>> fetchLiveShowToken(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/live/getChannelInfo")
    Observable<BaseRep<ChannalInfo>> getChannelInfo(@Body BaseReq baseReq);

    @POST("/api/app/gamecenter/live/getGameList")
    Observable<BaseRep<List<GameList>>> getGameList(@Body BaseReq baseReq);

    @POST("/api/app/pay/live/adv/list")
    Observable<BaseRep<List<LiveAdResponse>>> liveAdList(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/queryLiveConfig")
    Observable<BaseRep<LiveConfigResponse>> queryLiveConfig(@Body BaseReq baseReq);

    @POST("/api/app/pay/platform/queryLivePayList")
    Observable<BaseRep<LiveDepositConfigResponse>> queryLivePayList(@Body BaseReq baseReq);

    @POST("/api/app/live/queryPayResult")
    Observable<BaseRep<LivePayResultResponse>> queryPayResult(@Body BaseReq baseReq);

    @POST("/api/app/pay/live/notice/selectLiveNotice")
    Observable<BaseRep<LiveNoticeResponse>> selectLiveNotice(@Body BaseReq baseReq);
}


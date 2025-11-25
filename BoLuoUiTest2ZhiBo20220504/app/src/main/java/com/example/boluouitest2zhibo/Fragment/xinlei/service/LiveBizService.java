package com.example.boluouitest2zhibo.Fragment.xinlei.service;



import android.app.Activity;
import android.content.Context;

import com.example.boluouitest2zhibo.Fragment.xinlei.bean.ActorRanking;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveActor;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveConfigResponse;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveItem;

import java.util.List;

/* loaded from: classes10.dex */
public interface LiveBizService extends BizService {
    public static final int LIVE_HOUSE_TYPE_ALL = 2;
    public static final int LIVE_HOUSE_TYPE_RECOMMEND = 1;
    public static final int LIVE_RANKING_CHARM_AVATAR = 0;
    public static final int LIVE_RANKING_STRENGTH_AVATAR = 1;

    void checkActorStatus(Context context, String str, BizCallback<LiveActor> bizCallback);

    void clearUserToken();

    void destroyImmersionBar(Activity activity);

    LiveConfigResponse fetchLiveConfig();

    void fetchLiveList(int i, int i2, BizCallback<List<LiveItem>> bizCallback);

    void fetchRankingActor(BizCallback<ActorRanking> bizCallback);

    void initSDK(BizCallback bizCallback);

    void initStyle(Activity activity);

    void onUpdateUserAvatar(Context context, String str);

    void onUpdateUserNickName(Context context, String str);

    void openLiveHouse(Context context, String str);

    void openRankingActor(Context context, int i);

    void setLiveConfig(LiveConfigResponse liveConfigResponse);

    void updateAdvChannelField();

    void updateLiveBalance();

    void updateLiveConfig();
}


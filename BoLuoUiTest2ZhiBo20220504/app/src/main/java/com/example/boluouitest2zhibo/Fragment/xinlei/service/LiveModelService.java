package com.example.boluouitest2zhibo.Fragment.xinlei.service;




import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveConfigResponse;

import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public interface LiveModelService extends ModelService {
    void queryConfig(ObservableTransformer observableTransformer, NetModelCallback<LiveConfigResponse> netModelCallback);
}


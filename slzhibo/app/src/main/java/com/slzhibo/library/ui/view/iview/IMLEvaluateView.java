package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLEndDetailEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IMLEvaluateView extends BaseView {
    void onCallAnchorFail(int i);

    void onCallAnchorSuccess(MLCallAnchorEntity mLCallAnchorEntity);

    void onDataDetailFail();

    void onDataDetailSuccess(MLEndDetailEntity mLEndDetailEntity);

    void onRecommendAnchorDataListSuccess(List<MLAnchorEntity> list);

    void onSubmitSuccess();
}

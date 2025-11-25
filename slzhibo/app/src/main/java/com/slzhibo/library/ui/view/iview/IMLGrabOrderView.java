package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MLGrabOrderEntity;

/* loaded from: classes11.dex */
public interface IMLGrabOrderView extends BaseView {
    void onDataListFail();

    void onDataListSuccess(MLGrabOrderEntity mLGrabOrderEntity);
}

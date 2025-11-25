package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LiveEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IMLHomeNearbyView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3);
}

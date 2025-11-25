package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AwardHistoryEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IAwardListView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<AwardHistoryEntity> list, boolean z, boolean z2);
}

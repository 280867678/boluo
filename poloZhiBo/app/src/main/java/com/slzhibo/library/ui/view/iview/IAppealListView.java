package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AppealHistoryEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface IAppealListView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<AppealHistoryEntity> list, boolean z, boolean z2);
}

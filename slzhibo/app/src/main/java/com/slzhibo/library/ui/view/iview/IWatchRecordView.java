package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LiveEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IWatchRecordView extends BaseView {
    void onDataListFail();

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2);

    void onDeleteAllSuccess();

    void onDeleteSuccess(int i);
}

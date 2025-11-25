package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MLTabDetailEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IMLUserDetailView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MLTabDetailEntity> list, boolean z, boolean z2);
}

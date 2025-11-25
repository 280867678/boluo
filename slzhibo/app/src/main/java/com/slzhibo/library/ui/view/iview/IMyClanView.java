package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyClanEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IMyClanView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyClanEntity> list, boolean z, boolean z2);
}

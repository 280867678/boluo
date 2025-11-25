package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJProductSectionEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IHJProductDynamicView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<HJProductSectionEntity> list, boolean z, boolean z2);
}

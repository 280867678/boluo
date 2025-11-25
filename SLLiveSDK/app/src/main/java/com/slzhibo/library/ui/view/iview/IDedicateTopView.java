package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AnchorEntity;
import java.util.List;

public interface IDedicateTopView extends BaseView {
    void onDataListSuccess(List<AnchorEntity> list, boolean z, boolean z2);
}

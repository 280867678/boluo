package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.NobilityEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface INobilityOpenView extends BaseView {
    void onInitDataFail();

    void onInitDataSuccess(List<NobilityEntity> list);
}

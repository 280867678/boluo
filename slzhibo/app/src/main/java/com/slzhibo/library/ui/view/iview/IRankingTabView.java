package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IRankingTabView extends BaseView {
    void onRankConfigFail();

    void onRankConfigSuccess(List<LabelEntity> list);
}

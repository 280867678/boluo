package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AnchorEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IRankingView extends BaseView {
    void onAttentionSuccess();

    void onCharmTopListSuccess(List<AnchorEntity> list, int i, boolean z);

    void onRankConfigFail();

    void onRankConfigSuccess(List<String> list);

    void onStrengthTopListSuccess(List<AnchorEntity> list, int i, boolean z);
}

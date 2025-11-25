package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.BannedEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IBannedView extends BaseView {
    void onBannedSettingSuccess(int i, BannedEntity bannedEntity);

    void onDataListSuccess(int i, List<BannedEntity> list, boolean z, boolean z2);

    void onSearchDataListSuccess(List<BannedEntity> list);
}

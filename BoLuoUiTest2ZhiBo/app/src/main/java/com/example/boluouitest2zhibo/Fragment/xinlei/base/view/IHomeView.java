package com.example.boluouitest2zhibo.Fragment.xinlei.base.view;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LabelEntity;

import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IHomeView */
/* loaded from: classes6.dex */
public interface IHomeView extends BaseView {
    void onTagListFail();

    void onTagListSuccess(List<LabelEntity> list);
}


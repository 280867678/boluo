package com.example.boluouitest2zhibo.Fragment.xinlei.base.view;



import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IMLHomeHotView */
/* loaded from: classes6.dex */
public interface IMLHomeHotView extends BaseView {
    void onAnchorAuthSuccess(AnchorEntity anchorEntity);

    void onDataListFail(boolean z);

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3);

    void onLiveHelperAppConfigFail();

    void onLiveHelperAppConfigSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity);

    void onTypeTagDataListSuccess(List<LabelEntity> list);
}


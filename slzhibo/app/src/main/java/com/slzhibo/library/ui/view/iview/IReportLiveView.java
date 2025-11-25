package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.ReportTypeEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IReportLiveView extends BaseView {
    void onReportSuccess();

    void onReportTypeListSuccess(List<ReportTypeEntity> list);
}

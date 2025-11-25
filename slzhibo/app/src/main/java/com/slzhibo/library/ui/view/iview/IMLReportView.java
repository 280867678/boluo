package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.UploadFileEntity;

/* loaded from: classes11.dex */
public interface IMLReportView extends BaseView {
    void onReportFail();

    void onReportSuccess();

    void onUploadImgFail();

    void onUploadImgSuccess(UploadFileEntity uploadFileEntity);
}

package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IAnchorAuthView extends BaseView {
    void onAuthSuccess();

    void onCountryPhoneCodeSuccess(List<CountryCodeEntity> list);

    void onSendPhoneCodeFail();

    void onSendPhoneCodeSuccess();

    void onUploadFail(boolean z);

    void onUploadSuc(UploadFileEntity uploadFileEntity, boolean z);
}

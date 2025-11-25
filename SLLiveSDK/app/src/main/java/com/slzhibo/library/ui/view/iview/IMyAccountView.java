package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyAccountEntity;

public interface IMyAccountView extends BaseView {
    void onUserOverFail();

    void onUserOverSuccess(MyAccountEntity myAccountEntity);
}

package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJShopEntity;

/* loaded from: classes11.dex */
public interface IHJApplyOpenView extends BaseView {
    void onApplyOpenFail();

    void onApplyOpenSuccess();

    void onShopAuthInfoFail();

    void onShopAuthInfoSuccess(HJShopEntity hJShopEntity);
}

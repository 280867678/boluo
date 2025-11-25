package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface ISLVideoCallingView {
    void onEndVideoCallFail();

    void onEndVideoCallSuccess();

    void onGiftListFail();

    void onGiftListSuccess(List<GiftDownloadItemEntity> list);

    void onUserOverFail();

    void onUserOverSuccess(MyAccountEntity myAccountEntity);
}

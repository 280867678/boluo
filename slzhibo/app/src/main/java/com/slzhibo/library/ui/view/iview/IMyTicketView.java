package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyTicketEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IMyTicketView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyTicketEntity> list, boolean z, boolean z2);
}

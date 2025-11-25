package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.IncomeEntity;
import java.util.List;

/* loaded from: classes11.dex */
public interface IIncomeDetailView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<? extends IncomeEntity> list, boolean z, boolean z2, String str);
}

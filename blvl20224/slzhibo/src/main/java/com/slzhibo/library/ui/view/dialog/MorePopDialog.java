package com.slzhibo.library.ui.view.dialog;

import android.support.v4.app.Fragment;
import android.view.View;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;

/* loaded from: classes2.dex */
public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Fragment fragment) {
        super(fragment);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        return a(R$layout.fq_dialog_pop_lottery_more);
    }
}

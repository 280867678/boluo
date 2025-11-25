package com.slzhibo.library.ui.view.dialog;

import androidx.core.app.Fragment;
import android.view.View;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;

/* loaded from: classes3.dex */
public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Fragment fragment) {
        super(fragment);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View onCreateContentView() {
        return createPopupById(R$layout.fq_dialog_pop_lottery_more);
    }
}

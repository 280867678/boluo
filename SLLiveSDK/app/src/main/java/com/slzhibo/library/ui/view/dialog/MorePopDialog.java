package com.slzhibo.library.ui.view.dialog;

//import android.support.v4.app.Fragment;
import android.view.View;

import androidx.fragment.app.Fragment;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;

public class MorePopDialog extends BasePopupWindow {
    public MorePopDialog(Fragment fragment) {
        super(fragment);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View onCreateContentView() {
        return createPopupById(R.layout.fq_dialog_pop_lottery_more);
    }
}

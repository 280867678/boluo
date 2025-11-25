package com.slzhibo.library.ui.view.widget.pop.widget;

import android.view.View;

public abstract class OnQuickPopupClickListenerWrapper implements View.OnClickListener {
    QuickPopup mQuickPopup;

    public abstract void onClick(QuickPopup quickPopup, View view);

    @Deprecated
    public void onClick(View view) {
        onClick(this.mQuickPopup, view);
    }
}

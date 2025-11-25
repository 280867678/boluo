package com.slzhibo.library.ui.view.widget.pop.widget;

import android.view.View;

/* loaded from: classes11.dex */
public abstract class OnQuickPopupClickListenerWrapper implements View.OnClickListener {
    QuickPopup mQuickPopup;

    public abstract void onClick(QuickPopup quickPopup, View view);

    @Override // android.view.View.OnClickListener
    @Deprecated
    public void onClick(View view) {
        onClick(this.mQuickPopup, view);
    }
}

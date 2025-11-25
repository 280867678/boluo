package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Dialog;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes11.dex */
public abstract class BaseLazyPopupWindow extends BasePopupWindow {
    private boolean initImmediately = false;
    private Pair<Integer, Integer> sizeCached;

    public BaseLazyPopupWindow(Context context) {
        super(context);
    }

    public BaseLazyPopupWindow(Context context, int i, int i2) {
        super(context, i, i2);
    }

    public BaseLazyPopupWindow(Fragment fragment) {
        super(fragment);
    }

    public BaseLazyPopupWindow(Fragment fragment, int i, int i2) {
        super(fragment, i, i2);
    }

    public BaseLazyPopupWindow(Dialog dialog) {
        super(dialog);
    }

    public BaseLazyPopupWindow(Dialog dialog, int i, int i2) {
        super(dialog, i, i2);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    void onCreateConstructor(Object obj, int i, int i2) {
        super.onCreateConstructor(obj, i, i2);
        this.sizeCached = Pair.create(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void initImmediately() {
        this.initImmediately = true;
        Pair<Integer, Integer> pair = this.sizeCached;
        if (pair != null) {
            initView(((Integer) pair.first).intValue(), ((Integer) this.sizeCached.second).intValue());
            this.sizeCached = null;
            return;
        }
        initView(0, 0);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    void initView(int i, int i2) {
        if (this.initImmediately) {
            super.initView(i, i2);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    void tryToShowPopup(View view, boolean z) {
        if (!this.initImmediately) {
            initImmediately();
        }
        super.tryToShowPopup(view, z);
    }
}

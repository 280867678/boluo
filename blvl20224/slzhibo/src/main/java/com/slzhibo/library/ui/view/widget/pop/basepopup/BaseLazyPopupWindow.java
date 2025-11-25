package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Dialog;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.util.Pair;
import android.view.View;

/* loaded from: classes2.dex */
public abstract class BaseLazyPopupWindow extends BasePopupWindow {
    public boolean l = false;
    public Pair<Integer, Integer> m;

    public BaseLazyPopupWindow(Context context, int i2, int i3) {
        super(context, i2, i3);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void a(Object obj, int i2, int i3) {
        super.a(obj, i2, i3);
        this.m = Pair.create(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void b(View view, boolean z) {
        if (!this.l) {
            r();
        }
        super.b(view, z);
    }

    public final void r() {
        this.l = true;
        Pair<Integer, Integer> pair = this.m;
        if (pair != null) {
            a(((Integer) pair.first).intValue(), ((Integer) this.m.second).intValue());
            this.m = null;
            return;
        }
        a(0, 0);
    }

    public BaseLazyPopupWindow(Fragment fragment, int i2, int i3) {
        super(fragment, i2, i3);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void a(int i2, int i3) {
        if (this.l) {
            super.a(i2, i3);
        }
    }

    public BaseLazyPopupWindow(Dialog dialog, int i2, int i3) {
        super(dialog, i2, i3);
    }
}

package com.slzhibo.library.ui.view.sticker.core;

import android.graphics.Path;

import androidx.core.internal.view.SupportMenu;
//import android.support.v4.internal.view.SupportMenu;

public class IMGPath {
    public void setColor(int i) {
    }

    public void setMode(IMGMode iMGMode) {
    }

    public IMGPath() {
        this(new Path());
    }

    public IMGPath(Path path) {
        this(path, IMGMode.DOODLE);
    }

    public IMGPath(Path path, IMGMode iMGMode) {
        this(path, iMGMode, SupportMenu.CATEGORY_MASK);
    }

    public IMGPath(Path path, IMGMode iMGMode, int i) {
        this(path, iMGMode, i, 72.0f);
    }

    public IMGPath(Path path, IMGMode iMGMode, int i, float f) {
        IMGMode iMGMode2 = IMGMode.DOODLE;
        if (iMGMode == IMGMode.MOSAIC) {
            path.setFillType(Path.FillType.EVEN_ODD);
        }
    }
}

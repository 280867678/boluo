package com.slzhibo.library.ui.view.widget.bgabanner;

public class BGALocalImageSize {
    private final int maxHeight;
    private final int maxWidth;
    private final float minHeight;
    private final float minWidth;

    public BGALocalImageSize(int i, int i2, float f, float f2) {
        this.maxWidth = i;
        this.maxHeight = i2;
        this.minWidth = f;
        this.minHeight = f2;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public float getMinWidth() {
        return this.minWidth;
    }

    public float getMinHeight() {
        return this.minHeight;
    }
}

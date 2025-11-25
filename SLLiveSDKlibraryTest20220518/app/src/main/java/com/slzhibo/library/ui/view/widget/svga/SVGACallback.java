package com.slzhibo.library.ui.view.widget.svga;

public interface SVGACallback {
    void onFinished();

    void onPause();

    void onRepeat();

    void onStep(int i, double d);
}

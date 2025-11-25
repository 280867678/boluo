package com.slzhibo.library.ui.view.widget.pickView.timer;

import android.os.Handler;
import android.os.Message;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;

public final class MessageHandler extends Handler {
    private final WheelView wheelView;

    public MessageHandler(WheelView wheelView2) {
        this.wheelView = wheelView2;
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.wheelView.invalidate();
        } else if (i == 2000) {
            this.wheelView.smoothScroll(WheelView.ACTION.FLING);
        } else if (i == 3000) {
            this.wheelView.onItemSelected();
        }
    }
}

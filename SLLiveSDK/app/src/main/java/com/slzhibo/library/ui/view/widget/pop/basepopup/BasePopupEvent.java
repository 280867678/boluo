package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.os.Message;

/* access modifiers changed from: package-private */
public class BasePopupEvent {

    public interface EventObserver {
        void onEvent(Message message);
    }

    static Message getMessage(int i) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return obtain;
    }
}

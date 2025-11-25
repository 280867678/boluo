package com.slzhibo.library.utils;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;

public class HandlerUtils {
    private Handler ioHandler;
    private HandlerThread ioHandlerThread;

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final HandlerUtils INSTANCE = new HandlerUtils();
    }

    private HandlerUtils() {
    }

    public static HandlerUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public Handler startIOThread(String str, Handler.Callback callback) {
        HandlerThread handlerThread = this.ioHandlerThread;
        if (handlerThread != null && handlerThread.isAlive()) {
            return null;
        }
        this.ioHandlerThread = new HandlerThread(str);
        this.ioHandlerThread.start();
        this.ioHandler = new Handler(this.ioHandlerThread.getLooper(), callback);
        return this.ioHandler;
    }

    public void stopIOThread() {
        Handler handler = this.ioHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.ioHandler = null;
        }
        HandlerThread handlerThread = this.ioHandlerThread;
        if (handlerThread != null) {
            try {
                if (Build.VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                this.ioHandlerThread = null;
                throw th;
            }
            this.ioHandlerThread = null;
        }
    }
}

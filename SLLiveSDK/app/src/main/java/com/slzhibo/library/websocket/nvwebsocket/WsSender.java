package com.slzhibo.library.websocket.nvwebsocket;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentLinkedQueue;

public class WsSender implements Handler.Callback {
    private Handler handler;
    private HandlerThread handlerThread;
    private boolean hasHeartBeatMessage;
    private final ConcurrentLinkedQueue<String> sendQueue;
    private final WsManager wsManager;

    public WsSender(WsManager wsManager2) {
        if (wsManager2 != null) {
            this.wsManager = wsManager2;
            this.sendQueue = new ConcurrentLinkedQueue<>();
            return;
        }
        throw new NullPointerException("SocketController can not be null!");
    }

    private void notifyMessage(int i) {
        Handler handler2;
        if (!this.sendQueue.isEmpty() && (handler2 = this.handler) != null) {
            if (i == 0) {
                handler2.sendEmptyMessage(0);
            } else {
                handler2.sendEmptyMessageDelayed(0, (long) i);
            }
        }
    }

    public void startSendThread() {
        HandlerThread handlerThread2 = this.handlerThread;
        if (handlerThread2 == null || !handlerThread2.isAlive()) {
            this.handlerThread = new HandlerThread("Socket-SendThread");
            this.handlerThread.setPriority(4);
            this.handlerThread.start();
            this.handler = new Handler(this.handlerThread.getLooper(), this);
        }
    }

    public void stopSendThread() {
        this.sendQueue.clear();
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        try {
            if (this.handlerThread == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 18) {
                this.handlerThread.quitSafely();
            } else {
                this.handlerThread.quit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendSocketMsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("ping", str)) {
                if (!this.hasHeartBeatMessage) {
                    this.hasHeartBeatMessage = true;
                } else {
                    return;
                }
            }
            this.sendQueue.offer(str);
            notifyMessage(0);
        }
    }

    public boolean handleMessage(Message message) {
        try {
            if (this.wsManager.getSocketStatus() == WsStatus.CONNECT_SUCCESS) {
                String poll = this.sendQueue.poll();
                if (TextUtils.equals("ping", poll)) {
                    this.hasHeartBeatMessage = false;
                }
                this.wsManager.doSendMessage(poll);
                notifyMessage(0);
                return true;
            }
            this.sendQueue.clear();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}

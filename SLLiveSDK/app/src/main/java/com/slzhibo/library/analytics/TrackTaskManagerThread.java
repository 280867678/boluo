package com.slzhibo.library.analytics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TrackTaskManagerThread implements Runnable {
    private final boolean isStop = false;
    private ExecutorService mPool;
    private TrackTaskManager mTrackTaskManager;

    public TrackTaskManagerThread() {
        try {
            this.mTrackTaskManager = TrackTaskManager.getInstance();
            this.mPool = Executors.newFixedThreadPool(1);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:0:0x0000 */
    /* JADX WARNING: Removed duplicated region for block: B:3:0x0004 A[Catch:{ Exception -> 0x0035 }] */
    public void run() {
        while (!this.isStop) {
            try {
                Runnable trackEventTask = this.mTrackTaskManager.getTrackEventTask();
                if (trackEventTask != null) {
                    this.mPool.execute(trackEventTask);
                } else {
                    Thread.sleep(300);
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (this.isStop) {
            Runnable trackEventTask2 = this.mTrackTaskManager.getTrackEventTask();
            while (trackEventTask2 != null) {
                this.mPool.execute(trackEventTask2);
                trackEventTask2 = this.mTrackTaskManager.getTrackEventTask();
            }
            this.mPool.shutdown();
        }
    }
}

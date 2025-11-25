package com.slzhibo.library.analytics;

import java.util.LinkedList;

public class TrackTaskManager {
    private static TrackTaskManager trackTaskManager;
    private final LinkedList<Runnable> mTrackEventTasks = new LinkedList<>();

    private TrackTaskManager() {
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
    public static synchronized TrackTaskManager getInstance() {
        TrackTaskManager trackTaskManager2;
        synchronized (TrackTaskManager.class) {
            if (trackTaskManager == null) {
                trackTaskManager = new TrackTaskManager();
            }
            trackTaskManager2 = trackTaskManager;
        }
        return trackTaskManager2;
    }

    public void addTrackEventTask(Runnable runnable) {
        try {
            synchronized (this.mTrackEventTasks) {
                this.mTrackEventTasks.addLast(runnable);
            }
        } catch (Exception unused) {
        }
    }

    public Runnable getTrackEventTask() {
        try {
            synchronized (this.mTrackEventTasks) {
                if (this.mTrackEventTasks.size() <= 0) {
                    return null;
                }
                return this.mTrackEventTasks.removeFirst();
            }
        } catch (Exception unused) {
            return null;
        }
    }
}

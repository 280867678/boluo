package com.slzhibo.library.analytics;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class EventTimer {
    private long endTime;
    private long eventAccumulatedDuration;
    private final boolean isPaused = false;
    private long startTime;
    private final TimeUnit timeUnit;

    EventTimer(TimeUnit timeUnit2, long j) {
        this.startTime = j;
        this.timeUnit = timeUnit2;
        this.eventAccumulatedDuration = 0;
        this.endTime = -1;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005a A[Catch:{ Exception -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005f A[Catch:{ Exception -> 0x0077 }] */
    public String duration() {
        float f;
        float f2 = 0;
        if (this.isPaused) {
            this.endTime = this.startTime;
        } else {
            long j = this.endTime;
            if (j < 0) {
                j = SystemClock.elapsedRealtime();
            }
            this.endTime = j;
        }
        long j2 = (this.endTime - this.startTime) + this.eventAccumulatedDuration;
        if (j2 < 0 || j2 > 86400000) {
            return String.valueOf(0);
        }
        try {
            if (this.timeUnit != TimeUnit.MILLISECONDS) {
                if (this.timeUnit == TimeUnit.SECONDS) {
                    f = ((float) j2) / 1000.0f;
                } else {
                    if (this.timeUnit == TimeUnit.MINUTES) {
                        f2 = ((float) j2) / 1000.0f;
                    } else if (this.timeUnit == TimeUnit.HOURS) {
                        f2 = (((float) j2) / 1000.0f) / 60.0f;
                    }
                    f = f2 / 60.0f;
                }
                if (f >= 0.0f) {
                    return String.valueOf(0);
                }
                return String.format(Locale.CHINA, "%.3f", Float.valueOf(f));
            }
            f = (float) j2;
            if (f >= 0.0f) {
            }
        } catch (Exception unused) {
            return String.valueOf(0);
        }
        return String.valueOf(0);
    }

    /* access modifiers changed from: package-private */
    public long getStartTime() {
        return this.startTime;
    }

    /* access modifiers changed from: package-private */
    public void setStartTime(long j) {
        this.startTime = j;
    }

    /* access modifiers changed from: package-private */
    public void setEndTime(long j) {
        this.endTime = j;
    }

    /* access modifiers changed from: package-private */
    public long getEventAccumulatedDuration() {
        return this.eventAccumulatedDuration;
    }

    /* access modifiers changed from: package-private */
    public void setEventAccumulatedDuration(long j) {
        this.eventAccumulatedDuration = j;
    }

    /* access modifiers changed from: package-private */
    public boolean isPaused() {
        return this.isPaused;
    }
}

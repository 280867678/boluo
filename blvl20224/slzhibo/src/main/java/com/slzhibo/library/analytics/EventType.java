package com.slzhibo.library.analytics;

/* loaded from: classes2.dex */
public enum EventType {
    TRACK("track", true, false);
    
    public String eventType;
    public boolean profile;
    public boolean track;

    EventType(String str, boolean z, boolean z2) {
        this.eventType = str;
        this.track = z;
        this.profile = z2;
    }

    public String getEventType() {
        return this.eventType;
    }

    public boolean isProfile() {
        return this.profile;
    }

    public boolean isTrack() {
        return this.track;
    }
}

package com.slzhibo.library.model.event;

public class WeekStarAnchorEvent extends BaseEvent {
    public String markId;

    public WeekStarAnchorEvent() {
    }

    public WeekStarAnchorEvent(String str) {
        this.markId = str;
    }
}

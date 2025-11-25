package com.slzhibo.library.model.event;

public class ListDataUpdateEvent extends BaseEvent {
    public boolean isAutoRefresh = false;

    public ListDataUpdateEvent() {
    }

    public ListDataUpdateEvent(boolean z) {
        this.isAutoRefresh = z;
    }
}

package com.blmvl.blvl.event;

/* loaded from: classes.dex */
public class PositionChangeEvent {
    public int from;
    public int position;

    public PositionChangeEvent(int i2, int i3) {
        this.from = i2;
        this.position = i3;
    }

    public int getFrom() {
        return this.from;
    }

    public int getPosition() {
        return this.position;
    }

    public void setFrom(int i2) {
        this.from = i2;
    }

    public void setPosition(int i2) {
        this.position = i2;
    }
}

package com.example.boluouitest2zhibo.Fragment.xinlei.bean;



/* loaded from: classes10.dex */
public class NavItem {
    private boolean hasValid;

    /* renamed from: id */
    private transient int f1961id;
    private String name;
    private int value;

    public NavItem() {
    }

    public NavItem(int i, String str, int i2, boolean z) {
        this.f1961id = i;
        this.name = str;
        this.value = i2;
        this.hasValid = z;
    }

    public int getId() {
        return this.f1961id;
    }

    public void setId(int i) {
        this.f1961id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public boolean isHasValid() {
        return this.hasValid;
    }

    public void setHasValid(boolean z) {
        this.hasValid = z;
    }

    public boolean isLVideoNav() {
        return this.value == 3;
    }

    public boolean isPromotionNav() {
        return this.value == 5;
    }

    public boolean isGameCenterNav() {
        return this.value == 4;
    }

    public boolean isPromotionVIPNav() {
        return this.value == 8;
    }

    public boolean isLiveNav() {
        return this.value == 8;
    }
}


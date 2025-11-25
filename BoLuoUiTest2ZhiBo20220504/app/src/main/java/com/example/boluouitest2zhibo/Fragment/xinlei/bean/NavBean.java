package com.example.boluouitest2zhibo.Fragment.xinlei.bean;



import java.util.List;

/* loaded from: classes10.dex */
public class NavBean {
    public static final String NAV_MODE_CHANNEL = "2";
    public static final String NAV_MODE_LITTLE_VIDEO = "3";
    public static final String NAV_MODE_WELFARE = "1";
    private String code;

    /* renamed from: id */
    private int f1960id;
    private List<NavItem> list;
    private int sidePromotionSwitch;

    public int getSidePromotionSwitch() {
        return this.sidePromotionSwitch;
    }

    public void setSidePromotionSwitch(int i) {
        this.sidePromotionSwitch = i;
    }

    public int getId() {
        return this.f1960id;
    }

    public void setId(int i) {
        this.f1960id = i;
    }

    public List<NavItem> getList() {
        return this.list;
    }

    public void setList(List<NavItem> list) {
        this.list = list;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }
}


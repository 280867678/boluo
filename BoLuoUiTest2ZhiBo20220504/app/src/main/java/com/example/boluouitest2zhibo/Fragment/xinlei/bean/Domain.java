package com.example.boluouitest2zhibo.Fragment.xinlei.bean;



import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class Domain {
    private List<String> API_URL;
    private List<String> BLOG_URL;
    private List<String> DOMAIN_URL;
    private List<String> HTML_URL;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public List<String> getUrlWithKey(String str) {
        char c;
        ArrayList arrayList = new ArrayList();
        switch (str.hashCode()) {
            case -757514412:
                if (str.equals("DOMAIN_URL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -81139318:
                if (str.equals("API_URL")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 122355506:
                if (str.equals("BLOG_URL")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 446737083:
                if (str.equals("HTML_URL")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return getDOMAIN_URL();
        }
        if (c == 1) {
            return getHTML_URL();
        }
        if (c != 2) {
            return c != 3 ? arrayList : getAPI_URL();
        }
        return getBLOG_URL();
    }

    public List<String> getDOMAIN_URL() {
        return this.DOMAIN_URL;
    }

    public void setDOMAIN_URL(List<String> list) {
        this.DOMAIN_URL = list;
    }

    public List<String> getHTML_URL() {
        return this.HTML_URL;
    }

    public void setHTML_URL(List<String> list) {
        this.HTML_URL = list;
    }

    public List<String> getBLOG_URL() {
        return this.BLOG_URL;
    }

    public void setBLOG_URL(List<String> list) {
        this.BLOG_URL = list;
    }

    public List<String> getAPI_URL() {
        return this.API_URL;
    }

    public void setAPI_URL(List<String> list) {
        this.API_URL = list;
    }
}


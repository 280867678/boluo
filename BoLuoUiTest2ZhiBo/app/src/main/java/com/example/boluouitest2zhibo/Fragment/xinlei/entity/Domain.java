package com.example.boluouitest2zhibo.Fragment.xinlei.entity;




import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ArrayUtils;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class Domain {
    private List<String> domain_pos;
    private List<String> img_addr;
    private List<String> video_addr;
    private List<String> video_ts_addr;

    public List<String> getVideo_addr() {
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(this.video_addr)) {
            arrayList.addAll(this.video_addr);
        }
        return arrayList;
    }

    public List<String> getVideo_ts_addr() {
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(arrayList)) {
            arrayList.addAll(this.video_ts_addr);
        }
        return arrayList;
    }

    public void setVideo_ts_addr(List<String> list) {
        this.video_ts_addr = list;
    }

    public void setVideo_addr(List<String> list) {
        this.video_addr = list;
    }

    public List<String> getImg_addr() {
        ArrayList arrayList = new ArrayList();
        if (ArrayUtils.isNotEmpty(this.img_addr)) {
            arrayList.addAll(this.img_addr);
        }
        return arrayList;
    }

    public void setImg_addr(List<String> list) {
        this.img_addr = list;
    }

    public List<String> getDomain_pos() {
        return this.domain_pos;
    }

    public void setDomain_pos(List<String> list) {
        this.domain_pos = list;
    }
}


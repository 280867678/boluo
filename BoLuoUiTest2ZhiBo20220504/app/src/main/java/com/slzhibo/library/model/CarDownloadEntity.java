package com.slzhibo.library.model;

import com.slzhibo.library.utils.GlideUtils;

import java.io.Serializable;

import p067e.blankj.utilcode.util.FileUtils;

/* loaded from: classes2.dex */
public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;

    /* renamed from: id */
    public String f4631id;
    public String imgUrl;
    public String name;
    public String versionCode = "0";

    public String getAnimalUrl() {
        return GlideUtils.formatDownUrl(this.animalUrl);
    }

    public String getCarFileName() {
        return FileUtils.m10346c(this.animalUrl);
    }

    public String toString() {
        return "CarDownloadEntity{id='" + this.f4631id + "', name='" + this.name + "', animLocalPath='" + this.animLocalPath + "'}";
    }
}

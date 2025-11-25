package com.slzhibo.library.model;

import com.slzhibo.library.utils.GlideUtils;
import e.b.a.b.f;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CarDownloadEntity implements Serializable {
    public String animLocalPath;
    public String animalUrl;
    public String id;
    public String imgUrl;
    public String name;
    public String versionCode = "0";

    public String getAnimalUrl() {
        return GlideUtils.formatDownUrl(this.animalUrl);
    }

    public String getCarFileName() {
        return f.c(this.animalUrl);
    }

    public String toString() {
        return "CarDownloadEntity{id='" + this.id + "', name='" + this.name + "', animLocalPath='" + this.animLocalPath + "'}";
    }
}

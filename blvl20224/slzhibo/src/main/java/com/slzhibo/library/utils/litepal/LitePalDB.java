package com.slzhibo.library.utils.litepal;

import com.slzhibo.library.utils.litepal.parser.LitePalConfig;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LitePalDB {
    public List<String> classNames;
    public String dbName;
    public boolean isExternalStorage = false;
    public String storage;
    public int version;

    public LitePalDB(String str, int i2) {
        this.dbName = str;
        this.version = i2;
    }

    public static LitePalDB fromDefault(String str) {
        LitePalConfig parseLitePalConfiguration = LitePalParser.parseLitePalConfiguration();
        LitePalDB litePalDB = new LitePalDB(str, parseLitePalConfiguration.getVersion());
        litePalDB.setStorage(parseLitePalConfiguration.getStorage());
        litePalDB.setClassNames(parseLitePalConfiguration.getClassNames());
        return litePalDB;
    }

    public void addClassName(String str) {
        getClassNames().add(str);
    }

    public List<String> getClassNames() {
        List<String> list = this.classNames;
        if (list == null) {
            this.classNames = new ArrayList();
            this.classNames.add("model.Table_Schema");
        } else if (list.isEmpty()) {
            this.classNames.add("model.Table_Schema");
        }
        return this.classNames;
    }

    public String getDbName() {
        return this.dbName;
    }

    public String getStorage() {
        return this.storage;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isExternalStorage() {
        return this.isExternalStorage;
    }

    public void setClassNames(List<String> list) {
        this.classNames = list;
    }

    public void setExternalStorage(boolean z) {
        this.isExternalStorage = z;
    }

    public void setStorage(String str) {
        this.storage = str;
    }
}

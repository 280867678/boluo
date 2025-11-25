package com.slzhibo.library.utils.litepal.parser;

import com.slzhibo.library.utils.litepal.util.Const;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LitePalConfig {
    public String cases;
    public List<String> classNames;
    public String dbName;
    public String storage;
    public int version;

    public void addClassName(String str) {
        getClassNames().add(str);
    }

    public String getCases() {
        return this.cases;
    }

    public List<String> getClassNames() {
        List<String> list = this.classNames;
        if (list == null) {
            this.classNames = new ArrayList();
            this.classNames.add(Const.Utils.TABLE_SCHEMA_CLASS_NAME);
        } else if (list.isEmpty()) {
            this.classNames.add(Const.Utils.TABLE_SCHEMA_CLASS_NAME);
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

    public void setCases(String str) {
        this.cases = str;
    }

    public void setClassNames(List<String> list) {
        this.classNames = list;
    }

    public void setDbName(String str) {
        this.dbName = str;
    }

    public void setStorage(String str) {
        this.storage = str;
    }

    public void setVersion(int i2) {
        this.version = i2;
    }
}

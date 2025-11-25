package com.slzhibo.library.utils.litepal.tablemanager.model;

import android.support.transition.Transition;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ColumnModel {
    public String columnName;
    public String columnType;
    public boolean isNullable = true;
    public boolean isUnique = false;
    public String defaultValue = "";

    public String getColumnName() {
        return this.columnName;
    }

    public String getColumnType() {
        return this.columnType;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public boolean isIdColumn() {
        return "_id".equalsIgnoreCase(this.columnName) || Transition.MATCH_ID_STR.equalsIgnoreCase(this.columnName);
    }

    public boolean isNullable() {
        return this.isNullable;
    }

    public boolean isUnique() {
        return this.isUnique;
    }

    public void setColumnName(String str) {
        this.columnName = str;
    }

    public void setColumnType(String str) {
        this.columnType = str;
    }

    public void setDefaultValue(String str) {
        if (!"text".equalsIgnoreCase(this.columnType)) {
            this.defaultValue = str;
        } else if (!TextUtils.isEmpty(str)) {
            this.defaultValue = "'" + str + "'";
        }
    }

    public void setNullable(boolean z) {
        this.isNullable = z;
    }

    public void setUnique(boolean z) {
        this.isUnique = z;
    }
}

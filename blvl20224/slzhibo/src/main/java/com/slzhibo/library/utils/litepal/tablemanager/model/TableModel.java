package com.slzhibo.library.utils.litepal.tablemanager.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class TableModel {
    public String className;
    public List<ColumnModel> columnModels = new ArrayList();
    public String tableName;

    public void addColumnModel(ColumnModel columnModel) {
        this.columnModels.add(columnModel);
    }

    public boolean containsColumn(String str) {
        for (int i2 = 0; i2 < this.columnModels.size(); i2++) {
            if (str.equalsIgnoreCase(this.columnModels.get(i2).getColumnName())) {
                return true;
            }
        }
        return false;
    }

    public String getClassName() {
        return this.className;
    }

    public ColumnModel getColumnModelByName(String str) {
        for (ColumnModel columnModel : this.columnModels) {
            if (columnModel.getColumnName().equalsIgnoreCase(str)) {
                return columnModel;
            }
        }
        return null;
    }

    public List<ColumnModel> getColumnModels() {
        return this.columnModels;
    }

    public String getTableName() {
        return this.tableName;
    }

    public void removeColumnModelByName(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.columnModels.size()) {
                    i2 = -1;
                    break;
                } else if (str.equalsIgnoreCase(this.columnModels.get(i2).getColumnName())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 != -1) {
                this.columnModels.remove(i2);
            }
        }
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setTableName(String str) {
        this.tableName = str;
    }
}

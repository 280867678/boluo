package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.Const;
import com.slzhibo.library.utils.litepal.util.LitePalLog;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class Dropper extends AssociationUpdater {
    public Collection<TableModel> mTableModels;

    private void dropTables() {
        List<String> findTablesToDrop = findTablesToDrop();
        dropTables(findTablesToDrop, this.mDb);
        clearCopyInTableSchema(findTablesToDrop);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0053, code lost:
        if (r1 == null) goto L_0x0061;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        if (r1 == null) goto L_0x0061;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> findTablesToDrop() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = this.mDb.query(Const.TableSchema.TABLE_NAME, null, null, null, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        if (shouldDropThisTable(string, cursor.getInt(cursor.getColumnIndexOrThrow("type")))) {
                            LitePalLog.m13130d(AssociationUpdater.TAG, "need to drop " + string);
                            arrayList.add(string);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private List<String> pickTableNamesFromTableModels() {
        ArrayList arrayList = new ArrayList();
        for (TableModel tableModel : this.mTableModels) {
            arrayList.add(tableModel.getTableName());
        }
        return arrayList;
    }

    private boolean shouldDropThisTable(String str, int i) {
        return !BaseUtility.containsIgnoreCases(pickTableNamesFromTableModels(), str) && i == 0;
    }

    @Override // com.slzhibo.library.utils.litepal.tablemanager.AssociationUpdater, com.slzhibo.library.utils.litepal.tablemanager.Creator, com.slzhibo.library.utils.litepal.tablemanager.AssociationCreator, com.slzhibo.library.utils.litepal.tablemanager.Generator
    public void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z) {
        this.mTableModels = getAllTableModels();
        this.mDb = sQLiteDatabase;
        dropTables();
    }
}

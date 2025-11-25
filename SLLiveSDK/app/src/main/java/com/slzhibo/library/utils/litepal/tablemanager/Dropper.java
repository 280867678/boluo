package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.LitePalLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Dropper extends AssociationUpdater {
    private Collection<TableModel> mTableModels;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.litepal.tablemanager.Generator, com.slzhibo.library.utils.litepal.tablemanager.AssociationUpdater, com.slzhibo.library.utils.litepal.tablemanager.Creator, com.slzhibo.library.utils.litepal.tablemanager.AssociationCreator
    public void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z) {
        this.mTableModels = getAllTableModels();
        this.mDb = sQLiteDatabase;
        dropTables();
    }

    private void dropTables() {
        List<String> findTablesToDrop = findTablesToDrop();
        dropTables(findTablesToDrop, this.mDb);
        clearCopyInTableSchema(findTablesToDrop);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0061, code lost:
        if (0 == 0) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0063, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0066, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        if (r1 != null) goto L_0x0063;
     */
    private List<String> findTablesToDrop() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.mDb.query("table_schema", null, null, null, null, null, null);
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    if (shouldDropThisTable(string, cursor.getInt(cursor.getColumnIndexOrThrow("type")))) {
                        LitePalLog.d("AssociationUpdater", "need to drop " + string);
                        arrayList.add(string);
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        return arrayList;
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
}

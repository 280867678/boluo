package com.slzhibo.library.utils.tinypinyin;

import android.content.Context;
import com.slzhibo.library.utils.tinypinyin.pinyinhelper.PinyinMapDict;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class AndroidAssetDict extends PinyinMapDict {
    final Context mContext;
    final Map<String, String[]> mDict = new HashMap();

    protected abstract String assetFileName();

    public AndroidAssetDict(Context context) {
        this.mContext = context.getApplicationContext();
        init();
    }

    @Override // com.slzhibo.library.utils.tinypinyin.pinyinhelper.PinyinMapDict
    public Map<String, String[]> mapping() {
        return this.mDict;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void init() {
        /*
            r6 = this;
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: all -> 0x0045, IOException -> 0x004a
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0045, IOException -> 0x004a
            android.content.Context r3 = r6.mContext     // Catch: all -> 0x0045, IOException -> 0x004a
            android.content.res.AssetManager r3 = r3.getAssets()     // Catch: all -> 0x0045, IOException -> 0x004a
            java.lang.String r4 = r6.assetFileName()     // Catch: all -> 0x0045, IOException -> 0x004a
            java.io.InputStream r3 = r3.open(r4)     // Catch: all -> 0x0045, IOException -> 0x004a
            java.lang.String r4 = "utf-8"
            r2.<init>(r3, r4)     // Catch: all -> 0x0045, IOException -> 0x004a
            r1.<init>(r2)     // Catch: all -> 0x0045, IOException -> 0x004a
        L_0x001b:
            java.lang.String r0 = r1.readLine()     // Catch: IOException -> 0x0043, all -> 0x005c
            if (r0 == 0) goto L_0x003f
            java.lang.String r2 = "\\s+"
            java.lang.String[] r0 = r0.split(r2)     // Catch: IOException -> 0x0043, all -> 0x005c
            if (r0 == 0) goto L_0x001b
            int r2 = r0.length     // Catch: IOException -> 0x0043, all -> 0x005c
            r3 = 2
            if (r2 != r3) goto L_0x001b
            r2 = 0
            r2 = r0[r2]     // Catch: IOException -> 0x0043, all -> 0x005c
            java.lang.String r3 = "'"
            java.lang.String[] r2 = r2.split(r3)     // Catch: IOException -> 0x0043, all -> 0x005c
            java.util.Map<java.lang.String, java.lang.String[]> r3 = r6.mDict     // Catch: IOException -> 0x0043, all -> 0x005c
            r4 = 1
            r0 = r0[r4]     // Catch: IOException -> 0x0043, all -> 0x005c
            r3.put(r0, r2)     // Catch: IOException -> 0x0043, all -> 0x005c
            goto L_0x001b
        L_0x003f:
            r1.close()     // Catch: IOException -> 0x0057
            goto L_0x005b
        L_0x0043:
            r0 = move-exception
            goto L_0x004e
        L_0x0045:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x005d
        L_0x004a:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L_0x004e:
            r0.printStackTrace()     // Catch: all -> 0x005c
            if (r1 == 0) goto L_0x005b
            r1.close()     // Catch: IOException -> 0x0057
            goto L_0x005b
        L_0x0057:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005b:
            return
        L_0x005c:
            r0 = move-exception
        L_0x005d:
            if (r1 == 0) goto L_0x0067
            r1.close()     // Catch: IOException -> 0x0063
            goto L_0x0067
        L_0x0063:
            r1 = move-exception
            r1.printStackTrace()
        L_0x0067:
            goto L_0x0069
        L_0x0068:
            throw r0
        L_0x0069:
            goto L_0x0068
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.tinypinyin.AndroidAssetDict.init():void");
    }
}

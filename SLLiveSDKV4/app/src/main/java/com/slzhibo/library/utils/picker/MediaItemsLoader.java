package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.core.content.CursorLoader;
import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public class MediaItemsLoader extends CursorLoader {
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] PROJECTION = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }

    private MediaItemsLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, PROJECTION, str, strArr, "date_modified DESC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CursorLoader newInstance(Context context, ImageSet imageSet, Set<MimeType> set) {
        int i;
        String str;
        String[] strArr;
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String str2 = "";
        if (imageSet.isAllMedia() || imageSet.isAllVideo()) {
            strArr = new String[mimeTypeList.size()];
            str = str2;
            i = 0;
        } else {
            strArr = new String[mimeTypeList.size() + 1];
            strArr[0] = imageSet.id;
            str = " bucket_id=? AND ";
            i = 1;
        }
        Iterator<String> it2 = mimeTypeList.iterator();
        while (it2.hasNext()) {
            strArr[i] = it2.next();
            str2 = String.format("%s =? OR %s", "mime_type", str2);
            i++;
        }
        if (str2.endsWith(" OR ")) {
            str2 = str2.substring(0, str2.length() - 4);
        }
        return new MediaItemsLoader(context, str + "(media_type" + SimpleComparison.EQUAL_TO_OPERATION + "1 OR media_type" + SimpleComparison.EQUAL_TO_OPERATION + "3) AND _size>0 AND (" + str2 + ")", strArr);
    }
}

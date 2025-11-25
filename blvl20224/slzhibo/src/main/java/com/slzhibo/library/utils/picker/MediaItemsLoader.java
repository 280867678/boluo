package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v4.content.CursorLoader;
import com.luck.picture.lib.model.LocalMediaLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaItemsLoader extends CursorLoader {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f5882a = MediaStore.Files.getContentUri("external");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f5883b = {"_id", "_data", "_display_name", "width", "height", "mime_type", "_size", LocalMediaLoader.DURATION, "date_modified"};

    public MediaItemsLoader(Context context, String str, String[] strArr) {
        super(context, f5882a, f5883b, str, strArr, "date_modified DESC");
    }

    public static CursorLoader a(Context context, ImageSet imageSet, Set<MimeType> set) {
        int i2;
        String str;
        String[] strArr;
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String str2 = "";
        if (imageSet.isAllMedia() || imageSet.isAllVideo()) {
            strArr = new String[mimeTypeList.size()];
            str = str2;
            i2 = 0;
        } else {
            strArr = new String[mimeTypeList.size() + 1];
            strArr[0] = imageSet.id;
            str = " bucket_id=? AND ";
            i2 = 1;
        }
        Iterator<String> it = mimeTypeList.iterator();
        while (it.hasNext()) {
            strArr[i2] = it.next();
            str2 = String.format("%s =? OR %s", "mime_type", str2);
            i2++;
        }
        if (str2.endsWith(" OR ")) {
            str2 = str2.substring(0, str2.length() - 4);
        }
        return new MediaItemsLoader(context, str + "(media_type=1 OR media_type=3) AND _size>0 AND (" + str2 + ")", strArr);
    }

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }
}

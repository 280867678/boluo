package com.slzhibo.library.ui.view.widget.matisse.internal.loader;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v4.content.CursorLoader;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import e.t.a.h.f.k.w.e.a.c;
import e.t.a.h.f.k.w.e.d.b;

/* loaded from: classes2.dex */
public class AlbumMediaLoader extends CursorLoader {

    /* renamed from: b  reason: collision with root package name */
    public static final Uri f5351b = MediaStore.Files.getContentUri("external");

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f5352c = {"_id", "_display_name", "mime_type", "_size", LocalMediaLoader.DURATION};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f5353d = {String.valueOf(1), String.valueOf(3)};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5354a;

    public AlbumMediaLoader(Context context, String str, String[] strArr, boolean z) {
        super(context, f5351b, f5352c, str, strArr, "datetaken DESC");
        this.f5354a = z;
    }

    public static String[] a(int i2) {
        return new String[]{String.valueOf(i2)};
    }

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }

    public static String[] a(String str) {
        return new String[]{String.valueOf(1), String.valueOf(3), str};
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v4.content.CursorLoader, android.support.v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (!this.f5354a || !b.a(getContext())) {
            return loadInBackground;
        }
        MatrixCursor matrixCursor = new MatrixCursor(f5352c);
        matrixCursor.addRow(new Object[]{-1L, "Capture", "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, loadInBackground});
    }

    public static String[] a(int i2, String str) {
        return new String[]{String.valueOf(i2), str};
    }

    public static CursorLoader a(Context context, Album album, boolean z) {
        String[] strArr;
        String str;
        if (album.r()) {
            boolean b2 = c.g().b();
            str = LocalMediaLoader.SELECTION;
            if (b2) {
                strArr = a(1);
            } else if (c.g().c()) {
                strArr = a(3);
            } else {
                strArr = f5353d;
                str = "(media_type=? OR media_type=?) AND _size>0";
            }
        } else {
            str = "media_type=? AND  bucket_id=? AND _size>0";
            if (c.g().b()) {
                strArr = a(1, album.q());
            } else if (c.g().c()) {
                strArr = a(3, album.q());
            } else {
                strArr = a(album.q());
                str = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
            }
            z = false;
        }
        return new AlbumMediaLoader(context, str, strArr, z);
    }
}

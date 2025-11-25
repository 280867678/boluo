package com.slzhibo.library.utils.picker;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductContentEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes2.dex */
public class MediaItemsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<FragmentActivity> f5865a;

    /* renamed from: b  reason: collision with root package name */
    public LoaderManager f5866b;

    /* renamed from: c  reason: collision with root package name */
    public e f5867c;

    /* renamed from: f  reason: collision with root package name */
    public ImageSet f5870f;

    /* renamed from: g  reason: collision with root package name */
    public Cursor f5871g;

    /* renamed from: h  reason: collision with root package name */
    public Thread f5872h;
    public d j;

    /* renamed from: d  reason: collision with root package name */
    public int f5868d = 40;

    /* renamed from: e  reason: collision with root package name */
    public Set<MimeType> f5869e = MimeType.ofAll();

    /* renamed from: i  reason: collision with root package name */
    public Runnable f5873i = new a();

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity fragmentActivity = (FragmentActivity) MediaItemsDataSource.this.f5865a.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<HJProductContentEntity> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !MediaItemsDataSource.this.f5871g.isClosed() && MediaItemsDataSource.this.f5871g.moveToFirst()) {
                do {
                    HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                    try {
                        hJProductContentEntity.cursor_id = MediaItemsDataSource.this.b(MediaItemsDataSource.this.f5871g, "_id");
                        hJProductContentEntity.mimeType = MediaItemsDataSource.this.c(MediaItemsDataSource.this.f5871g, "mime_type");
                        hJProductContentEntity.displayName = MediaItemsDataSource.this.c(MediaItemsDataSource.this.f5871g, "_display_name");
                        hJProductContentEntity.fileSize = MediaItemsDataSource.this.b(MediaItemsDataSource.this.f5871g, "_size");
                        try {
                            hJProductContentEntity.path = MediaItemsDataSource.this.c(MediaItemsDataSource.this.f5871g, "_data");
                        } catch (Exception unused) {
                        }
                        Uri uri = hJProductContentEntity.getUri();
                        if (uri != null) {
                            hJProductContentEntity.setUriPath(uri.toString());
                        }
                        if (hJProductContentEntity.path == null || hJProductContentEntity.path.length() == 0) {
                            hJProductContentEntity.path = uri.toString();
                        }
                        hJProductContentEntity.width = MediaItemsDataSource.this.a(MediaItemsDataSource.this.f5871g, "width");
                        hJProductContentEntity.height = MediaItemsDataSource.this.a(MediaItemsDataSource.this.f5871g, "height");
                        hJProductContentEntity.setVideo(MimeType.isVideo(hJProductContentEntity.mimeType));
                        hJProductContentEntity.time = MediaItemsDataSource.this.b(MediaItemsDataSource.this.f5871g, "date_modified");
                        String str = hJProductContentEntity.path;
                        if (!(str == null || str.length() == 0)) {
                            if (hJProductContentEntity.isVideo()) {
                                MediaItemsDataSource mediaItemsDataSource = MediaItemsDataSource.this;
                                hJProductContentEntity.duration = mediaItemsDataSource.b(mediaItemsDataSource.f5871g, LocalMediaLoader.DURATION);
                                if (MediaItemsDataSource.this.f5870f.isAllMedia()) {
                                    arrayList2.add(hJProductContentEntity);
                                }
                            } else if ((hJProductContentEntity.width == 0 || hJProductContentEntity.height == 0) && !hJProductContentEntity.isUriPath()) {
                                int[] a2 = e.t.a.i.m0.a.a(hJProductContentEntity.path);
                                hJProductContentEntity.width = a2[0];
                                hJProductContentEntity.height = a2[1];
                            }
                            arrayList.add(hJProductContentEntity);
                            if (MediaItemsDataSource.this.j != null && arrayList.size() == MediaItemsDataSource.this.f5868d) {
                                MediaItemsDataSource.this.a(fragmentActivity, arrayList);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (fragmentActivity.isDestroyed() || MediaItemsDataSource.this.f5871g.isClosed()) {
                        break;
                    }
                } while (MediaItemsDataSource.this.f5871g.moveToNext());
            }
            ImageSet imageSet = null;
            if (arrayList2.size() > 0) {
                imageSet = new ImageSet();
                imageSet.id = "-2";
                imageSet.coverPath = arrayList2.get(0).path;
                imageSet.cover = arrayList2.get(0);
                imageSet.count = arrayList2.size();
                imageSet.imageItems = arrayList2;
                imageSet.name = fragmentActivity.getString(R$string.fq_hj_str_folder_item_video);
            }
            MediaItemsDataSource.this.a(fragmentActivity, arrayList, imageSet);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ FragmentActivity f5875b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ArrayList f5876c;

        public b(FragmentActivity fragmentActivity, ArrayList arrayList) {
            this.f5875b = fragmentActivity;
            this.f5876c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f5875b.isDestroyed()) {
                MediaItemsDataSource.this.j.a(this.f5876c);
                MediaItemsDataSource.this.j = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ FragmentActivity f5878b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ArrayList f5879c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ImageSet f5880d;

        public c(FragmentActivity fragmentActivity, ArrayList arrayList, ImageSet imageSet) {
            this.f5878b = fragmentActivity;
            this.f5879c = arrayList;
            this.f5880d = imageSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f5878b.isDestroyed()) {
                if (MediaItemsDataSource.this.f5867c != null) {
                    MediaItemsDataSource.this.f5867c.a(this.f5879c, this.f5880d);
                }
                if (MediaItemsDataSource.this.f5866b != null) {
                    MediaItemsDataSource.this.f5866b.destroyLoader(2);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(ArrayList<HJProductContentEntity> arrayList);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet);
    }

    public MediaItemsDataSource(FragmentActivity fragmentActivity, ImageSet imageSet) {
        this.f5870f = imageSet;
        this.f5865a = new WeakReference<>(fragmentActivity);
        this.f5866b = LoaderManager.getInstance(this.f5865a.get());
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i2, Bundle bundle) {
        FragmentActivity fragmentActivity = this.f5865a.get();
        if (fragmentActivity == null) {
            return null;
        }
        return MediaItemsLoader.a(fragmentActivity, this.f5870f, this.f5869e);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }

    public final int d(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final long b(Cursor cursor, String str) {
        int d2 = d(cursor, str);
        if (d2 != -1) {
            return cursor.getLong(d2);
        }
        return 0L;
    }

    public final String c(Cursor cursor, String str) {
        int d2 = d(cursor, str);
        return d2 != -1 ? cursor.getString(d2) : "";
    }

    public MediaItemsDataSource a(Set<MimeType> set) {
        this.f5869e = set;
        return this;
    }

    public void a(e eVar) {
        this.f5867c = eVar;
        this.f5866b.initLoader(2, null, this);
    }

    public static MediaItemsDataSource a(FragmentActivity fragmentActivity, ImageSet imageSet) {
        return new MediaItemsDataSource(fragmentActivity, imageSet);
    }

    /* renamed from: a */
    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor) {
        boolean z = true;
        boolean z2 = this.f5865a.get() == null;
        if (cursor != null) {
            z = false;
        }
        if ((!z2 && !z) && !cursor.isClosed()) {
            this.f5871g = cursor;
            Thread thread = this.f5872h;
            if (thread == null || !thread.isAlive()) {
                this.f5872h = new Thread(this.f5873i);
                this.f5872h.start();
            }
        }
    }

    public final void a(FragmentActivity fragmentActivity, ArrayList<HJProductContentEntity> arrayList) {
        fragmentActivity.runOnUiThread(new b(fragmentActivity, arrayList));
    }

    public final void a(FragmentActivity fragmentActivity, ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new c(fragmentActivity, arrayList, imageSet));
    }

    public final int a(Cursor cursor, String str) {
        int d2 = d(cursor, str);
        if (d2 != -1) {
            return cursor.getInt(d2);
        }
        return 0;
    }
}

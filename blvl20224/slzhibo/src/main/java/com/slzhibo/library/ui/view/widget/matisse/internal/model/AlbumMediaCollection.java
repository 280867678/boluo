package com.slzhibo.library.ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumMediaLoader;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class AlbumMediaCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Context> f5360a;

    /* renamed from: b  reason: collision with root package name */
    public LoaderManager f5361b;

    /* renamed from: c  reason: collision with root package name */
    public a f5362c;

    /* loaded from: classes2.dex */
    public interface a {
        void S();

        void a(Cursor cursor);
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f5360a.get() != null) {
            this.f5362c.a(cursor);
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i2, Bundle bundle) {
        Album album;
        Context context = this.f5360a.get();
        if (context == null || (album = (Album) bundle.getParcelable("args_album")) == null) {
            return null;
        }
        boolean z = false;
        if (album.r() && bundle.getBoolean("args_enable_capture", false)) {
            z = true;
        }
        return AlbumMediaLoader.a(context, album, z);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f5360a.get() != null) {
            this.f5362c.S();
        }
    }

    public void a(@NonNull FragmentActivity fragmentActivity, @NonNull a aVar) {
        this.f5360a = new WeakReference<>(fragmentActivity);
        this.f5361b = fragmentActivity.getSupportLoaderManager();
        this.f5362c = aVar;
    }

    public void a() {
        LoaderManager loaderManager = this.f5361b;
        if (loaderManager != null) {
            loaderManager.destroyLoader(2);
        }
        this.f5362c = null;
    }

    public void a(@Nullable Album album) {
        a(album, false);
    }

    public void a(@Nullable Album album, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_album", album);
        bundle.putBoolean("args_enable_capture", z);
        this.f5361b.initLoader(2, bundle, this);
    }
}

package com.slzhibo.library.ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.Loader;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class AlbumCollection implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Context> f5355a;

    /* renamed from: b  reason: collision with root package name */
    public LoaderManager f5356b;

    /* renamed from: c  reason: collision with root package name */
    public a f5357c;

    /* renamed from: d  reason: collision with root package name */
    public int f5358d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5359e;

    /* loaded from: classes2.dex */
    public interface a {
        void b(Cursor cursor);

        void n();
    }

    /* renamed from: a */
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        if (this.f5355a.get() != null && !this.f5359e) {
            this.f5359e = true;
            this.f5357c.b(cursor);
        }
    }

    public void b(Bundle bundle) {
        bundle.putInt("state_current_selection", this.f5358d);
    }

    public void c() {
        LoaderManager loaderManager = this.f5356b;
        if (loaderManager != null) {
            loaderManager.destroyLoader(1);
        }
        this.f5357c = null;
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int i2, Bundle bundle) {
        Context context = this.f5355a.get();
        if (context == null) {
            return null;
        }
        this.f5359e = false;
        return AlbumLoader.a(context);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (this.f5355a.get() != null) {
            this.f5357c.n();
        }
    }

    public void b() {
        this.f5356b.initLoader(1, null, this);
    }

    public void a(FragmentActivity fragmentActivity, a aVar) {
        this.f5355a = new WeakReference<>(fragmentActivity);
        this.f5356b = fragmentActivity.getSupportLoaderManager();
        this.f5357c = aVar;
    }

    public void a(Bundle bundle) {
        if (bundle != null) {
            this.f5358d = bundle.getInt("state_current_selection");
        }
    }

    public int a() {
        return this.f5358d;
    }

    public void a(int i2) {
        this.f5358d = i2;
    }
}

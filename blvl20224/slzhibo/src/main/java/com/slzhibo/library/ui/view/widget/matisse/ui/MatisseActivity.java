package com.slzhibo.library.ui.view.widget.matisse.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.MediaSelectionFragment;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.SelectedPreviewActivity;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckRadioView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog;
import e.t.a.h.f.k.w.e.a.c;
import e.t.a.h.f.k.w.e.d.b;
import e.t.a.h.f.k.w.e.d.d;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class MatisseActivity extends AppCompatActivity implements AlbumCollection.a, AdapterView.OnItemSelectedListener, MediaSelectionFragment.a, View.OnClickListener, AlbumMediaAdapter.c, AlbumMediaAdapter.e, AlbumMediaAdapter.f {

    /* renamed from: c  reason: collision with root package name */
    public b f5425c;

    /* renamed from: e  reason: collision with root package name */
    public c f5427e;

    /* renamed from: f  reason: collision with root package name */
    public e.t.a.h.f.k.w.e.c.b.a f5428f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.w.e.c.a.a f5429g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f5430h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f5431i;
    public View j;
    public View k;
    public LinearLayout l;
    public CheckRadioView m;
    public boolean n;

    /* renamed from: b  reason: collision with root package name */
    public final AlbumCollection f5424b = new AlbumCollection();

    /* renamed from: d  reason: collision with root package name */
    public e.t.a.h.f.k.w.e.b.a f5426d = new e.t.a.h.f.k.w.e.b.a(this);

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Cursor f5432b;

        public a(Cursor cursor) {
            this.f5432b = cursor;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5432b.moveToPosition(MatisseActivity.this.f5424b.a());
            e.t.a.h.f.k.w.e.c.b.a aVar = MatisseActivity.this.f5428f;
            MatisseActivity matisseActivity = MatisseActivity.this;
            aVar.b(matisseActivity, matisseActivity.f5424b.a());
            Album a2 = Album.a(this.f5432b);
            if (a2.r() && c.g().k) {
                a2.n();
            }
            MatisseActivity.this.a(a2);
        }
    }

    public final void B() {
        int d2 = this.f5426d.d();
        if (d2 == 0) {
            this.f5430h.setEnabled(false);
            this.f5431i.setEnabled(false);
            this.f5431i.setText(getString(R$string.fq_matisse_button_sure_default));
        } else if (d2 != 1 || !this.f5427e.e()) {
            this.f5430h.setEnabled(true);
            this.f5431i.setEnabled(true);
            this.f5431i.setText(getString(R$string.fq_matisse_button_sure, new Object[]{Integer.valueOf(d2)}));
        } else {
            this.f5430h.setEnabled(true);
            this.f5431i.setText(R$string.fq_matisse_button_sure_default);
            this.f5431i.setEnabled(true);
        }
        if (this.f5427e.s) {
            this.l.setVisibility(0);
            C();
            return;
        }
        this.l.setVisibility(4);
    }

    public final void C() {
        this.m.setChecked(this.n);
        if (z() > 0 && this.n) {
            IncapableDialog.a("", getString(R$string.fq_matisse_error_over_original_size, new Object[]{Integer.valueOf(this.f5427e.u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.m.setChecked(false);
            this.n = false;
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter.c
    public void K() {
        B();
        e.t.a.h.f.k.w.f.c cVar = this.f5427e.r;
        if (cVar != null) {
            cVar.a(this.f5426d.c(), this.f5426d.b());
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection.a
    public void n() {
        this.f5429g.swapCursor(null);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (i2 == 23) {
                Bundle bundleExtra = intent.getBundleExtra("extra_result_bundle");
                ArrayList<Item> parcelableArrayList = bundleExtra.getParcelableArrayList("state_selection");
                this.n = intent.getBooleanExtra("extra_result_original_enable", false);
                int i4 = bundleExtra.getInt("state_collection_type", 0);
                if (intent.getBooleanExtra("extra_result_apply", false)) {
                    Intent intent2 = new Intent();
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    if (parcelableArrayList != null) {
                        Iterator<Item> it = parcelableArrayList.iterator();
                        while (it.hasNext()) {
                            Item next = it.next();
                            arrayList.add(next.n());
                            arrayList2.add(e.t.a.h.f.k.w.e.d.c.a(this, next.n()));
                        }
                    }
                    intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                    intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                    intent2.putExtra("extra_result_original_enable", this.n);
                    setResult(-1, intent2);
                    finish();
                    return;
                }
                this.f5426d.a(parcelableArrayList, i4);
                Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag(MediaSelectionFragment.class.getSimpleName());
                if (findFragmentByTag instanceof MediaSelectionFragment) {
                    ((MediaSelectionFragment) findFragmentByTag).q();
                }
                B();
            } else if (i2 == 24) {
                Uri c2 = this.f5425c.c();
                String b2 = this.f5425c.b();
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                arrayList3.add(c2);
                ArrayList<String> arrayList4 = new ArrayList<>();
                arrayList4.add(b2);
                Intent intent3 = new Intent();
                intent3.putParcelableArrayListExtra("extra_result_selection", arrayList3);
                intent3.putStringArrayListExtra("extra_result_selection_path", arrayList4);
                setResult(-1, intent3);
                if (Build.VERSION.SDK_INT < 21) {
                    revokeUriPermission(c2, 3);
                }
                finish();
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_preview) {
            Intent intent = new Intent(this, SelectedPreviewActivity.class);
            intent.putExtra("extra_default_bundle", this.f5426d.f());
            intent.putExtra("extra_result_original_enable", this.n);
            startActivityForResult(intent, 23);
        } else if (view.getId() == R$id.button_apply) {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("extra_result_selection", (ArrayList) this.f5426d.c());
            intent2.putStringArrayListExtra("extra_result_selection_path", (ArrayList) this.f5426d.b());
            intent2.putExtra("extra_result_original_enable", this.n);
            setResult(-1, intent2);
            finish();
        } else if (view.getId() == R$id.originalLayout) {
            int z = z();
            if (z > 0) {
                IncapableDialog.a("", getString(R$string.fq_matisse_error_over_original_count, new Object[]{Integer.valueOf(z), Integer.valueOf(this.f5427e.u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            this.n = !this.n;
            this.m.setChecked(this.n);
            e.t.a.h.f.k.w.f.a aVar = this.f5427e.v;
            if (aVar != null) {
                aVar.a(this.n);
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        this.f5427e = c.g();
        setTheme(this.f5427e.f13641d);
        super.onCreate(bundle);
        if (!this.f5427e.q) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.fq_matisse_activity_matisse);
        if (this.f5427e.a()) {
            setRequestedOrientation(this.f5427e.f13642e);
        }
        if (this.f5427e.k) {
            this.f5425c = new b(this);
            e.t.a.h.f.k.w.e.a.a aVar = this.f5427e.l;
            if (aVar != null) {
                this.f5425c.a(aVar);
            } else {
                throw new RuntimeException("Don't forget to set CaptureStrategy.");
            }
        }
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        supportActionBar.setDisplayShowTitleEnabled(false);
        supportActionBar.setDisplayHomeAsUpEnabled(true);
        Drawable navigationIcon = toolbar.getNavigationIcon();
        TypedArray obtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        navigationIcon.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.f5430h = (TextView) findViewById(R$id.button_preview);
        this.f5431i = (TextView) findViewById(R$id.button_apply);
        this.f5430h.setOnClickListener(this);
        this.f5431i.setOnClickListener(this);
        this.j = findViewById(R$id.container);
        this.k = findViewById(R$id.empty_view);
        this.l = (LinearLayout) findViewById(R$id.originalLayout);
        this.m = (CheckRadioView) findViewById(R$id.original);
        this.l.setOnClickListener(this);
        this.f5426d.a(bundle);
        if (bundle != null) {
            this.n = bundle.getBoolean("checkState");
        }
        B();
        this.f5429g = new e.t.a.h.f.k.w.e.c.a.a(this, null, false);
        this.f5428f = new e.t.a.h.f.k.w.e.c.b.a(this);
        this.f5428f.setOnItemSelectedListener(this);
        this.f5428f.a((TextView) findViewById(R$id.selected_album));
        this.f5428f.a(findViewById(R$id.toolbar));
        this.f5428f.a(this.f5429g);
        this.f5424b.a(this, this);
        this.f5424b.a(bundle);
        this.f5424b.b();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f5424b.c();
        c cVar = this.f5427e;
        cVar.v = null;
        cVar.r = null;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
        this.f5424b.a(i2);
        this.f5429g.getCursor().moveToPosition(i2);
        Album a2 = Album.a(this.f5429g.getCursor());
        if (a2.r() && c.g().k) {
            a2.n();
        }
        a(a2);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f5426d.b(bundle);
        this.f5424b.b(bundle);
        bundle.putBoolean("checkState", this.n);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.MediaSelectionFragment.a
    public e.t.a.h.f.k.w.e.b.a s() {
        return this.f5426d;
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter.f
    public void y() {
        b bVar = this.f5425c;
        if (bVar != null) {
            bVar.a(this, 24);
        }
    }

    public final int z() {
        int d2 = this.f5426d.d();
        int i2 = 0;
        for (int i3 = 0; i3 < d2; i3++) {
            Item item = this.f5426d.a().get(i3);
            if (item.q() && d.a(item.f5344e) > this.f5427e.u) {
                i2++;
            }
        }
        return i2;
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumCollection.a
    public void b(Cursor cursor) {
        this.f5429g.swapCursor(cursor);
        new Handler(Looper.getMainLooper()).post(new a(cursor));
    }

    public final void a(Album album) {
        if (!album.r() || !album.s()) {
            this.j.setVisibility(0);
            this.k.setVisibility(8);
            getSupportFragmentManager().beginTransaction().replace(R$id.container, MediaSelectionFragment.a(album), MediaSelectionFragment.class.getSimpleName()).commitAllowingStateLoss();
            return;
        }
        this.j.setVisibility(8);
        this.k.setVisibility(0);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter.e
    @SuppressLint({"WrongConstant"})
    public void a(Album album, Item item, int i2) {
        Uri n = item.n();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(n);
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(e.t.a.h.f.k.w.e.d.c.a(this, n));
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("extra_result_selection", arrayList);
        intent.putStringArrayListExtra("extra_result_selection_path", arrayList2);
        setResult(-1, intent);
        if (Build.VERSION.SDK_INT < 21) {
            revokeUriPermission(n, 3);
        }
        finish();
    }
}

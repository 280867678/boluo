package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter;
import e.t.a.h.f.k.w.e.a.c;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class AlbumPreviewActivity extends BasePreviewActivity implements AlbumMediaCollection.a {
    public AlbumMediaCollection q = new AlbumMediaCollection();
    public boolean r;

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection.a
    public void S() {
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection.a
    public void a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Item.a(cursor));
        }
        if (!arrayList.isEmpty()) {
            PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f5365d.getAdapter();
            previewPagerAdapter.a(arrayList);
            previewPagerAdapter.notifyDataSetChanged();
            if (!this.r) {
                this.r = true;
                int indexOf = arrayList.indexOf((Item) getIntent().getParcelableExtra("extra_item"));
                this.f5365d.setCurrentItem(indexOf, false);
                this.j = indexOf;
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.BasePreviewActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!c.g().q) {
            setResult(0);
            finish();
            return;
        }
        this.q.a(this, this);
        this.q.a((Album) getIntent().getParcelableExtra("extra_album"));
        Item item = (Item) getIntent().getParcelableExtra("extra_item");
        if (this.f5364c.f13643f) {
            this.f5367f.setCheckedNum(this.f5363b.b(item));
        } else {
            this.f5367f.setChecked(this.f5363b.d(item));
        }
        b(item);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.q.a();
    }
}

package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import e.t.a.h.f.k.w.e.a.c;
import e.t.a.h.f.k.w.e.d.f;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes2.dex */
public class MediaSelectionFragment extends Fragment implements AlbumMediaCollection.a, AlbumMediaAdapter.c, AlbumMediaAdapter.e {

    /* renamed from: b  reason: collision with root package name */
    public final AlbumMediaCollection f5373b = new AlbumMediaCollection();

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f5374c;

    /* renamed from: d  reason: collision with root package name */
    public AlbumMediaAdapter f5375d;

    /* renamed from: e  reason: collision with root package name */
    public a f5376e;

    /* renamed from: f  reason: collision with root package name */
    public AlbumMediaAdapter.c f5377f;

    /* renamed from: g  reason: collision with root package name */
    public AlbumMediaAdapter.e f5378g;

    /* loaded from: classes2.dex */
    public interface a {
        e.t.a.h.f.k.w.e.b.a s();
    }

    public MediaSelectionFragment() {
        new Handler();
        new ArrayList();
        new HashSet();
    }

    public static MediaSelectionFragment a(Album album) {
        MediaSelectionFragment mediaSelectionFragment = new MediaSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_album", album);
        mediaSelectionFragment.setArguments(bundle);
        return mediaSelectionFragment;
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter.c
    public void K() {
        AlbumMediaAdapter.c cVar = this.f5377f;
        if (cVar != null) {
            cVar.K();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection.a
    public void S() {
        this.f5375d.b(null);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        int i2;
        super.onActivityCreated(bundle);
        Album album = (Album) getArguments().getParcelable("extra_album");
        this.f5375d = new AlbumMediaAdapter(getContext(), this.f5376e.s(), this.f5374c);
        this.f5375d.a(this);
        this.f5375d.registerOnMediaClickListener(this);
        this.f5374c.setHasFixedSize(true);
        c g2 = c.g();
        if (g2.n > 0) {
            i2 = f.a(getContext(), g2.n);
        } else {
            i2 = g2.m;
        }
        this.f5374c.setLayoutManager(new GridLayoutManager(getContext(), i2));
        this.f5374c.addItemDecoration(new MediaGridInset(i2, getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_spacing), false));
        this.f5374c.setAdapter(this.f5375d);
        this.f5373b.a(getActivity(), this);
        this.f5373b.a(album, g2.k);
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof a) {
            this.f5376e = (a) context;
            if (context instanceof AlbumMediaAdapter.c) {
                this.f5377f = (AlbumMediaAdapter.c) context;
            }
            if (context instanceof AlbumMediaAdapter.e) {
                this.f5378g = (AlbumMediaAdapter.e) context;
                return;
            }
            return;
        }
        throw new IllegalStateException("Context must implement SelectionProvider.");
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R$layout.fq_matisse_fragment_media_selection, viewGroup, false);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f5373b.a();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f5374c = (RecyclerView) view.findViewById(R$id.recyclerview);
    }

    public void q() {
        this.f5375d.notifyDataSetChanged();
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.model.AlbumMediaCollection.a
    public void a(Cursor cursor) {
        this.f5375d.b(cursor);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter.e
    public void a(Album album, Item item, int i2) {
        AlbumMediaAdapter.e eVar = this.f5378g;
        if (eVar != null) {
            eVar.a((Album) getArguments().getParcelable("extra_album"), item, i2);
        }
    }
}

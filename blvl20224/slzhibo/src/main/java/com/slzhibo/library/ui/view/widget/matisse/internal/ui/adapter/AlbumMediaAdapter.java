package com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid;

/* loaded from: classes2.dex */
public class AlbumMediaAdapter extends RecyclerViewCursorAdapter<RecyclerView.ViewHolder> implements MediaGrid.a {

    /* renamed from: c  reason: collision with root package name */
    public final e.t.a.h.f.k.w.e.b.a f5383c;

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f5384d;

    /* renamed from: e  reason: collision with root package name */
    public e.t.a.h.f.k.w.e.a.c f5385e = e.t.a.h.f.k.w.e.a.c.g();

    /* renamed from: f  reason: collision with root package name */
    public c f5386f;

    /* renamed from: g  reason: collision with root package name */
    public e f5387g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f5388h;

    /* renamed from: i  reason: collision with root package name */
    public int f5389i;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a(AlbumMediaAdapter albumMediaAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getContext() instanceof f) {
                ((f) view.getContext()).y();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f5390a;

        public b(View view) {
            super(view);
            this.f5390a = (TextView) view.findViewById(R$id.hint);
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void K();
    }

    /* loaded from: classes2.dex */
    public static class d extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public MediaGrid f5391a;

        public d(View view) {
            super(view);
            this.f5391a = (MediaGrid) view;
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(Album album, Item item, int i2);
    }

    /* loaded from: classes2.dex */
    public interface f {
        void y();
    }

    public AlbumMediaAdapter(Context context, e.t.a.h.f.k.w.e.b.a aVar, RecyclerView recyclerView) {
        super(null);
        this.f5383c = aVar;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_placeholder});
        this.f5384d = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.f5388h = recyclerView;
    }

    public static boolean b(Context context, Item item) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : e.t.a.h.f.k.w.e.a.c.g().f13638a) {
            if (mimeType.checkType(contentResolver, item.n())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.RecyclerViewCursorAdapter
    public void a(RecyclerView.ViewHolder viewHolder, Cursor cursor) {
        Drawable.ConstantState constantState;
        if (viewHolder instanceof b) {
            b bVar = (b) viewHolder;
            Drawable[] compoundDrawables = bVar.f5390a.getCompoundDrawables();
            TypedArray obtainStyledAttributes = viewHolder.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_capture_textColor});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            for (int i2 = 0; i2 < compoundDrawables.length; i2++) {
                Drawable drawable = compoundDrawables[i2];
                if (!(drawable == null || (constantState = drawable.getConstantState()) == null)) {
                    Drawable mutate = constantState.newDrawable().mutate();
                    mutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                    mutate.setBounds(drawable.getBounds());
                    compoundDrawables[i2] = mutate;
                }
            }
            bVar.f5390a.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (viewHolder instanceof d) {
            d dVar = (d) viewHolder;
            Item a2 = Item.a(cursor);
            dVar.f5391a.a(new MediaGrid.b(a(dVar.f5391a.getContext()), this.f5384d, this.f5385e.f13643f, viewHolder));
            dVar.f5391a.a(a2);
            dVar.f5391a.setOnMediaGridClickListener(this);
            a(a2, dVar.f5391a);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        if (i2 == 1) {
            b bVar = new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_matisse_photo_capture_item, viewGroup, false));
            bVar.itemView.setOnClickListener(new a(this));
            return bVar;
        } else if (i2 == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_matisse_media_grid_item, viewGroup, false));
        } else {
            return null;
        }
    }

    public void registerOnMediaClickListener(e eVar) {
        this.f5387g = eVar;
    }

    public final void a(Item item, MediaGrid mediaGrid) {
        if (this.f5385e.f13643f) {
            int b2 = this.f5383c.b(item);
            if (b2 > 0) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(b2);
            } else if (this.f5383c.g()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(b2);
            }
        } else if (this.f5383c.d(item)) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.f5383c.g()) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid.a
    public void a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder) {
        if (b(viewHolder.itemView.getContext(), item)) {
            e eVar = this.f5387g;
            if (eVar != null) {
                eVar.a(null, item, viewHolder.getAdapterPosition());
                return;
            }
            return;
        }
        Toast.makeText(viewHolder.itemView.getContext(), "不支持该文件格式", 0).show();
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid.a
    public void a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder) {
        if (this.f5385e.f13643f) {
            if (this.f5383c.b(item) != Integer.MIN_VALUE) {
                this.f5383c.e(item);
                a();
            } else if (a(viewHolder.itemView.getContext(), item)) {
                this.f5383c.a(item);
                a();
            }
        } else if (this.f5383c.d(item)) {
            this.f5383c.e(item);
            a();
        } else if (a(viewHolder.itemView.getContext(), item)) {
            this.f5383c.a(item);
            a();
        }
    }

    public final void a() {
        notifyDataSetChanged();
        c cVar = this.f5386f;
        if (cVar != null) {
            cVar.K();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.RecyclerViewCursorAdapter
    public int a(int i2, Cursor cursor) {
        return Item.a(cursor).o() ? 1 : 2;
    }

    public final boolean a(Context context, Item item) {
        e.t.a.h.f.k.w.e.a.b c2 = this.f5383c.c(item);
        e.t.a.h.f.k.w.e.a.b.a(context, c2);
        return c2 == null;
    }

    public void a(c cVar) {
        this.f5386f = cVar;
    }

    public final int a(Context context) {
        if (this.f5389i == 0) {
            int spanCount = ((GridLayoutManager) this.f5388h.getLayoutManager()).getSpanCount();
            this.f5389i = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.f5389i = (int) (this.f5389i * this.f5385e.o);
        }
        return this.f5389i;
    }
}

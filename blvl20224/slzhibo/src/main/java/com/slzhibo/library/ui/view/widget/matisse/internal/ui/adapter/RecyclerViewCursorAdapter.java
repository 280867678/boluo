package com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter;

import android.database.Cursor;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;

/* loaded from: classes2.dex */
public abstract class RecyclerViewCursorAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: a  reason: collision with root package name */
    public Cursor f5394a;

    /* renamed from: b  reason: collision with root package name */
    public int f5395b;

    public RecyclerViewCursorAdapter(Cursor cursor) {
        setHasStableIds(true);
        b(cursor);
    }

    public abstract int a(int i2, Cursor cursor);

    public abstract void a(VH vh, Cursor cursor);

    public final boolean a(Cursor cursor) {
        return cursor != null && !cursor.isClosed();
    }

    public void b(Cursor cursor) {
        if (cursor != this.f5394a) {
            if (cursor != null) {
                this.f5394a = cursor;
                this.f5395b = this.f5394a.getColumnIndexOrThrow("_id");
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeRemoved(0, getItemCount());
            this.f5394a = null;
            this.f5395b = -1;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (a(this.f5394a)) {
            return this.f5394a.getCount();
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        if (!a(this.f5394a)) {
            throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
        } else if (this.f5394a.moveToPosition(i2)) {
            return this.f5394a.getLong(this.f5395b);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i2 + " when trying to get an item id");
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (this.f5394a.moveToPosition(i2)) {
            return a(i2, this.f5394a);
        }
        throw new IllegalStateException("Could not move cursor to position " + i2 + " when trying to get item view type.");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i2) {
        if (!a(this.f5394a)) {
            throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
        } else if (this.f5394a.moveToPosition(i2)) {
            a((RecyclerViewCursorAdapter<VH>) vh, this.f5394a);
        } else {
            throw new IllegalStateException("Could not move cursor to position " + i2 + " when trying to bind view holder");
        }
    }
}

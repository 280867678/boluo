package com.comod.baselib.list;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;
import e.f.a.b.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseListViewAdapter<T extends c> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public a<T> mClickListener;
    public List<T> mList = new ArrayList();
    public b<T> mLongClickListener;

    /* loaded from: classes.dex */
    public interface a<T> {
        void a(View view, T t, int i2);
    }

    /* loaded from: classes.dex */
    public interface b<T> {
        boolean a(View view, T t, int i2);
    }

    /* loaded from: classes.dex */
    public static class c {
        public int startPosition;
        public int viewRenderType;

        public int getStartPosition() {
            return this.startPosition;
        }

        public int getViewRenderType() {
            return this.viewRenderType;
        }

        public void setStartPosition(int i2) {
            this.startPosition = i2;
        }

        public void setViewRenderType(int i2) {
            this.viewRenderType = i2;
        }
    }

    public /* synthetic */ void a(d dVar, int i2, View view) {
        dVar.a(view, getItem(i2), i2);
        a<T> aVar = this.mClickListener;
        if (aVar != null) {
            aVar.a(view, getItem(i2), i2);
        }
    }

    public void addItem(T t) {
        List<T> list = this.mList;
        if (list != null) {
            list.add(t);
            notifyDataSetChanged();
        }
    }

    public void addItems(List<T> list) {
        try {
            int i2 = 0;
            int size = (this.mList == null || this.mList.isEmpty()) ? 0 : this.mList.size() - 1;
            if (list != null && !list.isEmpty()) {
                i2 = list.size();
            }
            if (this.mList == null) {
                this.mList = new ArrayList();
            }
            if (i2 > 0) {
                this.mList.addAll(list);
                notifyItemRangeChanged(size, i2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[Catch: Exception -> 0x000d, TryCatch #0 {Exception -> 0x000d, blocks: (B:3:0x0002, B:5:0x0008, B:9:0x0010, B:11:0x0014, B:13:0x001d), top: B:16:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[Catch: Exception -> 0x000d, TRY_LEAVE, TryCatch #0 {Exception -> 0x000d, blocks: (B:3:0x0002, B:5:0x0008, B:9:0x0010, B:11:0x0014, B:13:0x001d), top: B:16:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addItemsNotifyAll(List<T> r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x000f
            boolean r0 = r3.isEmpty()     // Catch: Exception -> 0x000d
            if (r0 != 0) goto L_0x000f
            int r0 = r3.size()     // Catch: Exception -> 0x000d
            goto L_0x0010
        L_0x000d:
            r3 = move-exception
            goto L_0x0026
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r1 = r2.mList     // Catch: Exception -> 0x000d
            if (r1 != 0) goto L_0x001b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: Exception -> 0x000d
            r1.<init>()     // Catch: Exception -> 0x000d
            r2.mList = r1     // Catch: Exception -> 0x000d
        L_0x001b:
            if (r0 <= 0) goto L_0x0029
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r0 = r2.mList     // Catch: Exception -> 0x000d
            r0.addAll(r3)     // Catch: Exception -> 0x000d
            r2.notifyDataSetChanged()     // Catch: Exception -> 0x000d
            goto L_0x0029
        L_0x0026:
            r3.printStackTrace()
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.list.BaseListViewAdapter.addItemsNotifyAll(java.util.List):void");
    }

    public /* synthetic */ boolean b(d dVar, int i2, View view) {
        boolean b2 = dVar.b(view, getItem(i2), i2);
        b<T> bVar = this.mLongClickListener;
        return bVar != null ? bVar.a(view, getItem(i2), i2) : b2;
    }

    public void clear() {
        List<T> list = this.mList;
        if (list != null && !list.isEmpty()) {
            this.mList.clear();
            notifyDataSetChanged();
        }
    }

    public void clearItems() {
        List<T> list = this.mList;
        if (list != null && !list.isEmpty()) {
            this.mList.clear();
        }
    }

    public abstract d<T> createVHDelegate(int i2);

    public T getItem(int i2) {
        try {
            if (i2 < this.mList.size()) {
                return this.mList.get(i2);
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        try {
            return this.mList.size();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        try {
            return this.mList.get(i2).getViewRenderType();
        } catch (Exception unused) {
            return -1;
        }
    }

    public List<T> getItems() {
        return this.mList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i2) {
        try {
            BaseListViewHolder baseListViewHolder = (BaseListViewHolder) viewHolder;
            final d<T> a2 = baseListViewHolder.a();
            a2.a((d<T>) getItem(i2), i2);
            baseListViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: e.f.a.b.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseListViewAdapter.this.a(a2, i2, view);
                }
            });
            baseListViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.f.a.b.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return BaseListViewAdapter.this.b(a2, i2, view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void refreshAddItems(List<T> list) {
        try {
            if (this.mList != null && !this.mList.isEmpty()) {
                this.mList.clear();
            }
            int size = (list == null || list.isEmpty()) ? 0 : list.size();
            if (this.mList == null) {
                this.mList = new ArrayList();
            }
            if (size > 0) {
                this.mList.addAll(list);
                notifyDataSetChanged();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void refreshClearItems() {
        List<T> list = this.mList;
        if (list != null && !list.isEmpty()) {
            this.mList.clear();
            notifyDataSetChanged();
        }
    }

    public void removeItem(T t) {
        if (!this.mList.isEmpty()) {
            this.mList.remove(t);
        }
        notifyDataSetChanged();
    }

    public void removeItems(List<T> list) {
        List<T> list2 = this.mList;
        if (list2 != null && !list2.isEmpty()) {
            this.mList.removeAll(list);
            notifyDataSetChanged();
        }
    }

    public void setItem(int i2, T t) {
        try {
            if (this.mList != null) {
                this.mList.set(i2, t);
                notifyItemChanged(i2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setItemWithoutNotify(int i2, T t) {
        try {
            if (this.mList != null) {
                this.mList.set(i2, t);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setOnItemClickListener(a<T> aVar) {
        this.mClickListener = aVar;
    }

    public void setOnItemLongClickListener(b<T> bVar) {
        this.mLongClickListener = bVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        try {
            d<T> createVHDelegate = createVHDelegate(i2);
            return new BaseListViewHolder(createVHDelegate.a(viewGroup, this), createVHDelegate);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void addItem(int i2, T t) {
        try {
            if (this.mList != null) {
                this.mList.add(i2, t);
                notifyDataSetChanged();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void removeItem(int i2) {
        if (!this.mList.isEmpty() && i2 < this.mList.size()) {
            this.mList.remove(i2);
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[Catch: Exception -> 0x000d, TryCatch #0 {Exception -> 0x000d, blocks: (B:3:0x0002, B:5:0x0008, B:9:0x0010, B:11:0x0014, B:13:0x001d), top: B:16:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[Catch: Exception -> 0x000d, TRY_LEAVE, TryCatch #0 {Exception -> 0x000d, blocks: (B:3:0x0002, B:5:0x0008, B:9:0x0010, B:11:0x0014, B:13:0x001d), top: B:16:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addItems(int r3, List<T> r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L_0x000f
            boolean r0 = r4.isEmpty()     // Catch: Exception -> 0x000d
            if (r0 != 0) goto L_0x000f
            int r0 = r4.size()     // Catch: Exception -> 0x000d
            goto L_0x0010
        L_0x000d:
            r3 = move-exception
            goto L_0x0026
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r1 = r2.mList     // Catch: Exception -> 0x000d
            if (r1 != 0) goto L_0x001b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: Exception -> 0x000d
            r1.<init>()     // Catch: Exception -> 0x000d
            r2.mList = r1     // Catch: Exception -> 0x000d
        L_0x001b:
            if (r0 <= 0) goto L_0x0029
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r0 = r2.mList     // Catch: Exception -> 0x000d
            r0.addAll(r3, r4)     // Catch: Exception -> 0x000d
            r2.notifyDataSetChanged()     // Catch: Exception -> 0x000d
            goto L_0x0029
        L_0x0026:
            r3.printStackTrace()
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.list.BaseListViewAdapter.addItems(int, java.util.List):void");
    }
}

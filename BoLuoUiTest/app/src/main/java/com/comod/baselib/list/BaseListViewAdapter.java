package com.comod.baselib.list;


import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.comod.baselib.list.BaseListViewAdapter.C0890c;
import java.util.ArrayList;
import java.util.List;
//import p068e.p131f.p132a.p134b.VHDelegateImpl;


public abstract class BaseListViewAdapter<T extends C0890c> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public AbstractC0888a<T> mClickListener;
    public List<T> mList = new ArrayList();
    public AbstractC0889b<T> mLongClickListener;

    /* renamed from: com.comod.baselib.list.BaseListViewAdapter$a */
    public interface AbstractC0888a<T> {
        /* renamed from: a */
        void mo11555a(View view, T t, int i);
    }

    /* renamed from: com.comod.baselib.list.BaseListViewAdapter$b */
    public interface AbstractC0889b<T> {
        /* renamed from: a */
        boolean mo15035a(View view, T t, int i);
    }

    /* renamed from: com.comod.baselib.list.BaseListViewAdapter$c */
    public static class C0890c {
        public int startPosition;
        public int viewRenderType;

        public int getStartPosition() {
            return this.startPosition;
        }

        public int getViewRenderType() {
            return this.viewRenderType;
        }

        public void setStartPosition(int i) {
            this.startPosition = i;
        }

        public void setViewRenderType(int i) {
            this.viewRenderType = i;
        }
    }

    /* renamed from: a */
//    public /* synthetic */ void mo15015a(VHDelegateImpl dVar, int i, View view) {
//        dVar.mo34447a(view, getItem(i), i);
//        AbstractC0888a<T> aVar = this.mClickListener;
//        if (aVar != null) {
//            aVar.mo11555a(view, getItem(i), i);
//        }
//    }

    public void addItem(T t) {
        List<T> list = this.mList;
        if (list != null) {
            list.add(t);
            notifyDataSetChanged();
        }
    }

    public void addItems(List<T> list) {
        try {
            int i = 0;
            int size = (this.mList == null || this.mList.isEmpty()) ? 0 : this.mList.size() - 1;
            if (list != null && !list.isEmpty()) {
                i = list.size();
            }
            if (this.mList == null) {
                this.mList = new ArrayList();
            }
            if (i > 0) {
                this.mList.addAll(list);
                notifyItemRangeChanged(size, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0014 A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001d A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addItemsNotifyAll(java.util.List<T> r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x000f
            boolean r0 = r3.isEmpty()     // Catch:{ Exception -> 0x000d }
            if (r0 != 0) goto L_0x000f
            int r0 = r3.size()     // Catch:{ Exception -> 0x000d }
            goto L_0x0010
        L_0x000d:
            r3 = move-exception
            goto L_0x0026
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r1 = r2.mList     // Catch:{ Exception -> 0x000d }
            if (r1 != 0) goto L_0x001b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ Exception -> 0x000d }
            r1.<init>()     // Catch:{ Exception -> 0x000d }
            r2.mList = r1     // Catch:{ Exception -> 0x000d }
        L_0x001b:
            if (r0 <= 0) goto L_0x0029
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r0 = r2.mList     // Catch:{ Exception -> 0x000d }
            r0.addAll(r3)     // Catch:{ Exception -> 0x000d }
            r2.notifyDataSetChanged()     // Catch:{ Exception -> 0x000d }
            goto L_0x0029
        L_0x0026:
            r3.printStackTrace()
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.list.BaseListViewAdapter.addItemsNotifyAll(java.util.List):void");
    }

    /* renamed from: b */
//    public /* synthetic */ boolean mo15021b(VHDelegateImpl dVar, int i, View view) {
//        boolean b = dVar.mo35121b(view, getItem(i), i);
//        AbstractC0889b<T> bVar = this.mLongClickListener;
//        return bVar != null ? bVar.mo15035a(view, getItem(i), i) : b;
//    }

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

//    public abstract VHDelegateImpl<T> createVHDelegate(int i);

    public T getItem(int i) {
        try {
            if (i < this.mList.size()) {
                return this.mList.get(i);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        try {
            return this.mList.size();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        try {
            return this.mList.get(i).getViewRenderType();
        } catch (Exception unused) {
            return -1;
        }
    }

    public List<T> getItems() {
        return this.mList;
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        try {
            BaseListViewHolder baseListViewHolder = (BaseListViewHolder) viewHolder;
//            VHDelegateImpl<T> a = baseListViewHolder.mo15040a();
//            a.mo34444a(getItem(i), i);
            baseListViewHolder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
//                    this, a, i
                }
            });
            baseListViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View view) {
//                    this, a, i
                    return false;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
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
        } catch (Exception e) {
            e.printStackTrace();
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

    public void setItem(int i, T t) {
        try {
            if (this.mList != null) {
                this.mList.set(i, t);
                notifyItemChanged(i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setItemWithoutNotify(int i, T t) {
        try {
            if (this.mList != null) {
                this.mList.set(i, t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnItemClickListener(AbstractC0888a<T> aVar) {
        this.mClickListener = aVar;
    }

    public void setOnItemLongClickListener(AbstractC0889b<T> bVar) {
        this.mLongClickListener = bVar;
    }

    /* Return type fixed from 'com.comod.baselib.list.BaseListViewHolder<T extends com.comod.baselib.list.BaseListViewAdapter$c>' to match base method */
    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
//        try {
//            VHDelegateImpl<T> createVHDelegate = createVHDelegate(i);
//            return new BaseListViewHolder<>(createVHDelegate.mo35118a(viewGroup, this), createVHDelegate);
//        } catch (Exception e) {
//            e.printStackTrace();
            return null;
//        }
    }

    public void addItem(int i, T t) {
        try {
            if (this.mList != null) {
                this.mList.add(i, t);
                notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeItem(int i) {
        if (!this.mList.isEmpty() && i < this.mList.size()) {
            this.mList.remove(i);
        }
        notifyDataSetChanged();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0014 A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001d A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addItems(int r3, java.util.List<T> r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L_0x000f
            boolean r0 = r4.isEmpty()     // Catch:{ Exception -> 0x000d }
            if (r0 != 0) goto L_0x000f
            int r0 = r4.size()     // Catch:{ Exception -> 0x000d }
            goto L_0x0010
        L_0x000d:
            r3 = move-exception
            goto L_0x0026
        L_0x000f:
            r0 = 0
        L_0x0010:
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r1 = r2.mList     // Catch:{ Exception -> 0x000d }
            if (r1 != 0) goto L_0x001b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ Exception -> 0x000d }
            r1.<init>()     // Catch:{ Exception -> 0x000d }
            r2.mList = r1     // Catch:{ Exception -> 0x000d }
        L_0x001b:
            if (r0 <= 0) goto L_0x0029
            java.util.List<T extends com.comod.baselib.list.BaseListViewAdapter$c> r0 = r2.mList     // Catch:{ Exception -> 0x000d }
            r0.addAll(r3, r4)     // Catch:{ Exception -> 0x000d }
            r2.notifyDataSetChanged()     // Catch:{ Exception -> 0x000d }
            goto L_0x0029
        L_0x0026:
            r3.printStackTrace()
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.list.BaseListViewAdapter.addItems(int, java.util.List):void");
    }
}

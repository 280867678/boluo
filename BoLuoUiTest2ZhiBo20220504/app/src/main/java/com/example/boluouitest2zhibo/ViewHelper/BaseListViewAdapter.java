package com.example.boluouitest2zhibo.ViewHelper;



import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.boluouitest2zhibo.VHDelegate.VHDelegateImpl;
import com.example.boluouitest2zhibo.ViewHolder.BaseListViewHolder;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseListViewAdapter<T extends BaseListViewAdapter.C0890c> extends RecyclerView.Adapter<RecyclerView.ViewHolder>{
    public AbstractC0888a<T> mClickListener;
    public List<T> mList = new ArrayList();
    public AbstractC0889b<T> mLongClickListener;


    public interface AbstractC0888a<T> {
        /* renamed from: a */
        void mo9802a(View view, T t, int i);
    }

    /* renamed from: com.comod.baselib.list.BaseListViewAdapter$b */
    /* loaded from: classes.dex */
    public interface AbstractC0889b<T> {
        /* renamed from: a */
        boolean m20149a(View view, T t, int i);
    }



    /* renamed from: com.comod.baselib.list.BaseListViewAdapter$c */
    /* loaded from: classes.dex */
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
    public /* synthetic */ void m20151a(VHDelegateImpl dVar, int i, View view) {
        dVar.mo9235a(view, getItem(i), i);
        AbstractC0888a<T> aVar = this.mClickListener;
        if (aVar != null) {
            aVar.mo9802a(view, getItem(i), i);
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


    public void addItemsNotifyAll(List<T> r3) {

        int isize;
        try{
            if (r3 != null && !r3.isEmpty()) {
                isize = r3.size();

                if (this.mList == null) {
                    this.mList = new ArrayList();
                }
                if (isize > 0) {
                    this.mList.addAll(r3);
                    this.notifyDataSetChanged();
                }
            }else {
                isize = 0;
                if (this.mList == null) {
                    this.mList = new ArrayList();
                }
                if (isize > 0) {
                    this.mList.addAll(r3);
                    this.notifyDataSetChanged();
                }
            }
        }catch(java.lang.Exception e3){
            e3.printStackTrace();
        }
        return;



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

    }


    /* renamed from: b */
    public /* synthetic */ boolean m20150b(VHDelegateImpl dVar, int i, View view) {
        boolean b = dVar.m9231b(view, getItem(i), i);
        AbstractC0889b<T> bVar = this.mLongClickListener;
        return bVar != null ? bVar.m20149a(view, getItem(i), i) : b;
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

    public abstract VHDelegateImpl<T> createVHDelegate(int i);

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
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        try {
            BaseListViewHolder baseListViewHolder = (BaseListViewHolder) viewHolder;
            final VHDelegateImpl<T> a = baseListViewHolder.m20148a();
            a.mo9233a( getItem(i), i);
            baseListViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: e.f.a.b.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseListViewAdapter.this.m20151a(a, i, view);
                }
            });
            baseListViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.f.a.b.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return BaseListViewAdapter.this.m20150b(a, i, view);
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

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        try {
            VHDelegateImpl<T> createVHDelegate = createVHDelegate(i);
            View view= createVHDelegate.m9234a(viewGroup, this);
//            if(view == null){
//                Log.e("BaseListViewAdapter:::","控空空");
//            }
//            if(createVHDelegate == null){
//                Log.e("BaseListViewAdapter:::","createVHDelegate控空空");
//            }
            return new BaseListViewHolder(createVHDelegate.m9234a(viewGroup, this), createVHDelegate);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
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


    public void addItems(int r3, List<T> r4) {
        int isize;
        try{
            if (r4 != null && !r4.isEmpty()) {
                isize = r4.size();

                if (this.mList == null) {
                    this.mList = new ArrayList();
                }
                if (isize > 0) {
                    this.mList.addAll(r3, r4);
                    this.notifyDataSetChanged();
                }
            }else {
                isize = 0;
                if (this.mList == null) {
                    this.mList = new ArrayList();
                }
                if (isize > 0) {
                    this.mList.addAll(r3, r4);
                    this.notifyDataSetChanged();
                }
            }
        }catch(java.lang.Exception e3){
            e3.printStackTrace();
        }
        return;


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
    }






}


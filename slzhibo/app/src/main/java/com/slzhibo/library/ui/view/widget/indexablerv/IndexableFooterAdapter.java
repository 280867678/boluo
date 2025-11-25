package com.slzhibo.library.ui.view.widget.indexablerv;

import com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class IndexableFooterAdapter<T> extends AbstractHeaderFooterAdapter<T> {

    /* loaded from: classes11.dex */
    public interface OnItemFooterClickListener<T> extends OnItemClickListener<T> {
    }

    /* loaded from: classes11.dex */
    public interface OnItemFooterLongClickListener<T> extends OnItemLongClickListener<T> {
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    int getHeaderFooterType() {
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(int i, Object obj) {
        super.addData(i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addData(Object obj) {
        super.addData(obj);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(int i, List list) {
        super.addDatas(i, list);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void addDatas(List list) {
        super.addDatas(list);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void removeData(Object obj) {
        super.removeData(obj);
    }

    public IndexableFooterAdapter(String str, String str2, List<T> list) {
        super(str, str2, list);
    }

    public void setOnItemFooterClickListener(OnItemFooterClickListener<T> onItemFooterClickListener) {
        this.mListener = onItemFooterClickListener;
    }

    public void setOnItemFooterLongClickListener(OnItemFooterLongClickListener<T> onItemFooterLongClickListener) {
        this.mLongListener = onItemFooterLongClickListener;
    }
}

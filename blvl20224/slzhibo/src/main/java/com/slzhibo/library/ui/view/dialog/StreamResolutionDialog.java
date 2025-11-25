package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class StreamResolutionDialog extends BasePopupWindow {
    public RecyclerView l;
    public c m;
    public RecyclerViewCornerRadius n;
    public b o;
    public List<HJProductUrlEntity> p;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            if (StreamResolutionDialog.this.o != null) {
                StreamResolutionDialog.this.a();
                StreamResolutionDialog.this.o.onItemClick(i2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onItemClick(int i2);
    }

    /* loaded from: classes2.dex */
    public class c extends BaseQuickAdapter<HJProductUrlEntity, BaseViewHolder> {
        public c(StreamResolutionDialog streamResolutionDialog, List<HJProductUrlEntity> list) {
            super(R$layout.fq_item_list_spinner_stream, list);
        }

        public void convert(BaseViewHolder baseViewHolder, HJProductUrlEntity hJProductUrlEntity) {
            int i2 = R$id.tv_spinner_item;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(hJProductUrlEntity.resolutionName);
            stringBuffer.append("(");
            stringBuffer.append(hJProductUrlEntity.resolution);
            stringBuffer.append(")");
            baseViewHolder.setText(i2, stringBuffer.toString());
            baseViewHolder.getView(R$id.tv_spinner_item).setSelected(hJProductUrlEntity.select);
        }
    }

    public StreamResolutionDialog(Context context) {
        super(context);
        r();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        return a(R$layout.fq_dialog_stream_spinner);
    }

    public final void r() {
        this.p = new ArrayList();
        this.l = (RecyclerView) b(R$id.rv_spinner);
        this.m = new c(this, this.p);
        this.l.setLayoutManager(new LinearLayoutManager(b()));
        this.n = new RecyclerViewCornerRadius();
        this.n.a((int) e0.a(10.0f));
        this.l.addItemDecoration(this.n);
        this.m.bindToRecyclerView(this.l);
        this.l.setAdapter(this.m);
        this.n.a(this.l);
        this.m.setOnItemClickListener(new a());
    }

    public void s() {
        this.m.notifyDataSetChanged();
    }

    public void setOnSpinnerItemClickListener(b bVar) {
        this.o = bVar;
    }

    public void a(List<HJProductUrlEntity> list) {
        this.p.clear();
        this.p.addAll(list);
        this.m.notifyDataSetChanged();
    }
}

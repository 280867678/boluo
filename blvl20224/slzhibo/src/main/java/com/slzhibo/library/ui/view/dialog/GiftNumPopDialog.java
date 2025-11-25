package com.slzhibo.library.ui.view.dialog;

import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.ui.view.dialog.GiftNumPopDialog;
import com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.ui.view.gift.GiftNumAdapter;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.i.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftNumPopDialog extends BasePopupWindow {
    public RecyclerView l;
    public GiftNumAdapter m;
    public List<GiftBatchItemEntity> n;
    public RecyclerViewCornerRadius o;
    public a p;

    /* loaded from: classes2.dex */
    public interface a {
        void a(GiftBatchItemEntity giftBatchItemEntity);
    }

    public GiftNumPopDialog(Fragment fragment) {
        super(fragment);
        r();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        GiftBatchItemEntity giftBatchItemEntity = (GiftBatchItemEntity) baseQuickAdapter.getItem(i2);
        if (giftBatchItemEntity != null) {
            this.m.a(i2);
            if (this.p != null) {
                a();
                this.p.a(giftBatchItemEntity);
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        return a(R$layout.fq_dialog_pop_gift_num_choose);
    }

    public final void r() {
        this.n = new ArrayList();
        this.l = (RecyclerView) b(R$id.fq_rv_num_list);
        this.m = new GiftNumAdapter(R$layout.fq_item_gift_num, this.n);
        this.l.setLayoutManager(new LinearLayoutManager(b()));
        this.o = new RecyclerViewCornerRadius();
        this.o.a((int) e0.a(10.0f));
        this.l.addItemDecoration(this.o);
        this.m.bindToRecyclerView(this.l);
        this.l.setAdapter(this.m);
        this.m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.e0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                GiftNumPopDialog.this.a(baseQuickAdapter, view, i2);
            }
        });
    }

    public void a(List<GiftBatchItemEntity> list) {
        RecyclerView recyclerView;
        if (list != null && !list.isEmpty()) {
            this.n.clear();
            this.n.addAll(list);
            this.n.add(new GiftBatchItemEntity("一心一意", 1));
            this.m.a(-1);
            RecyclerViewCornerRadius recyclerViewCornerRadius = this.o;
            if (recyclerViewCornerRadius != null && (recyclerView = this.l) != null) {
                recyclerViewCornerRadius.b(recyclerView);
            }
        }
    }

    public GiftNumPopDialog a(a aVar) {
        this.p = aVar;
        return this;
    }
}

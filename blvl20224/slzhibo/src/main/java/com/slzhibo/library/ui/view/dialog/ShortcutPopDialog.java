package com.slzhibo.library.ui.view.dialog;

import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.db.ShortcutItemEntity;
import com.slzhibo.library.ui.adapter.ShortcutItemAdapter;
import com.slzhibo.library.ui.view.dialog.ShortcutPopDialog;
import com.slzhibo.library.ui.view.divider.RVDividerListShortcutMsg;
import com.slzhibo.library.ui.view.widget.MaxHeightRecyclerView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public class ShortcutPopDialog extends BasePopupWindow {
    public MaxHeightRecyclerView l;
    public ShortcutItemAdapter m;
    public a n;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void a(ShortcutItemEntity shortcutItemEntity);
    }

    public ShortcutPopDialog(Fragment fragment) {
        super(fragment);
        r();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        ShortcutItemEntity shortcutItemEntity = (ShortcutItemEntity) baseQuickAdapter.getItem(i2);
        if (shortcutItemEntity != null && this.n != null) {
            a();
            this.n.a(shortcutItemEntity);
        }
    }

    public /* synthetic */ void e(View view) {
        if (this.n != null) {
            a();
            this.n.a();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        return a(R$layout.fq_dialog_pop_shortcut);
    }

    public final void r() {
        k(true);
        this.l = (MaxHeightRecyclerView) b(R$id.rv_shortcut_list);
        this.m = new ShortcutItemAdapter(R$layout.fq_item_shortcut);
        this.l.setLayoutManager(new LinearLayoutManager(b()));
        this.l.addItemDecoration(new RVDividerListShortcutMsg(b(), R$color.fq_msg_1AFFFFFF));
        View inflate = LayoutInflater.from(b()).inflate(R$layout.fq_item_add_shortcut, (ViewGroup) null, false);
        this.m.addFooterView(inflate);
        this.m.bindToRecyclerView(this.l);
        this.l.setAdapter(this.m);
        this.m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.t2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                ShortcutPopDialog.this.a(baseQuickAdapter, view, i2);
            }
        });
        inflate.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortcutPopDialog.this.e(view);
            }
        });
    }

    public void a(List<ShortcutItemEntity> list) {
        ShortcutItemAdapter shortcutItemAdapter = this.m;
        if (shortcutItemAdapter != null) {
            shortcutItemAdapter.setNewData(list);
            ((LinearLayoutManager) this.l.getLayoutManager()).scrollToPositionWithOffset(0, 0);
        }
    }

    public void a(ShortcutItemEntity shortcutItemEntity) {
        ShortcutItemAdapter shortcutItemAdapter = this.m;
        if (shortcutItemAdapter != null) {
            shortcutItemAdapter.a(shortcutItemEntity);
            ((LinearLayoutManager) this.l.getLayoutManager()).scrollToPositionWithOffset(0, 0);
        }
    }

    public ShortcutPopDialog a(a aVar) {
        this.n = aVar;
        return this;
    }
}

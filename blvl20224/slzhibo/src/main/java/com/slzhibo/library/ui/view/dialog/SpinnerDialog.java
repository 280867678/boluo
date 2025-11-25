package com.slzhibo.library.ui.view.dialog;

import android.graphics.Color;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.e0;
import java.util.List;

/* loaded from: classes2.dex */
public class SpinnerDialog extends BasePopupWindow {
    public RecyclerView l;
    public c m;
    public RecyclerViewCornerRadius n;
    public b o;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            SpinnerDialog.this.m.a(i2);
            if (SpinnerDialog.this.o != null) {
                SpinnerDialog.this.a();
                SpinnerDialog.this.o.a((String) baseQuickAdapter.getItem(i2), i2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(String str, int i2);
    }

    public SpinnerDialog(Fragment fragment, List<String> list) {
        super(fragment);
        a(list);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        return a(R$layout.fq_dialog_pay_spinner);
    }

    public String r() {
        return this.m.getItem(0);
    }

    public void s(int i2) {
        this.m.a(i2);
    }

    public void setOnSpinnerItemClickListener(b bVar) {
        this.o = bVar;
    }

    public final void a(List<String> list) {
        this.l = (RecyclerView) b(R$id.rv_spinner);
        this.m = new c(this, list);
        this.l.setLayoutManager(new LinearLayoutManager(b()));
        this.n = new RecyclerViewCornerRadius();
        this.n.a((int) e0.a(10.0f));
        this.l.addItemDecoration(this.n);
        this.m.bindToRecyclerView(this.l);
        this.l.setAdapter(this.m);
        this.n.a(this.l);
        this.m.setOnItemClickListener(new a());
    }

    /* loaded from: classes2.dex */
    public class c extends BaseQuickAdapter<String, BaseViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public int f4479a = -1;

        public c(SpinnerDialog spinnerDialog, List<String> list) {
            super(R$layout.fq_item_list_spinner_pay, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, String str) {
            baseViewHolder.setText(R$id.tv_spinner_item, str);
            int i2 = -1;
            baseViewHolder.setBackgroundColor(R$id.rl_spinner_bg, baseViewHolder.getLayoutPosition() == this.f4479a ? Color.parseColor("#FF5252") : -1);
            int i3 = R$id.tv_spinner_item;
            if (baseViewHolder.getLayoutPosition() != this.f4479a) {
                i2 = Color.parseColor("#292F37");
            }
            baseViewHolder.setTextColor(i3, i2);
        }

        public void a(int i2) {
            this.f4479a = i2;
            notifyDataSetChanged();
        }
    }
}

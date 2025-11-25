package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.SearchAllAnchorAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerRecommendSearchGrid;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchAllHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f4823b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f4824c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f4825d;

    /* renamed from: e  reason: collision with root package name */
    public SearchAllAnchorAdapter f4826e;

    /* renamed from: f  reason: collision with root package name */
    public b f4827f;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            if (SearchAllHeadView.this.f4827f != null) {
                SearchAllHeadView.this.f4827f.a((AnchorEntity) baseQuickAdapter.getItem(i2), i2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(AnchorEntity anchorEntity, int i2);
    }

    public SearchAllHeadView(Context context) {
        this(context, null);
    }

    public final void b() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_search_all, this);
        this.f4825d = (RecyclerView) findViewById(R$id.recycler_view);
        this.f4824c = (LinearLayout) findViewById(R$id.ll_live_bg);
        this.f4823b = (LinearLayout) findViewById(R$id.ll_anchor_bg);
        a();
    }

    public boolean c() {
        SearchAllAnchorAdapter searchAllAnchorAdapter = this.f4826e;
        return searchAllAnchorAdapter != null && searchAllAnchorAdapter.getData().size() > 0;
    }

    public b getAnchorItemClickListener() {
        return this.f4827f;
    }

    public void setAnchorItemClickListener(b bVar) {
        this.f4827f = bVar;
    }

    public void setHideAnchorBg(boolean z) {
        int i2 = 8;
        this.f4823b.setVisibility(z ? 8 : 0);
        RecyclerView recyclerView = this.f4825d;
        if (!z) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
    }

    public void setHideLiveBg(boolean z) {
        this.f4824c.setVisibility(z ? 4 : 0);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        this.f4825d.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.f4825d.addItemDecoration(new RVDividerRecommendSearchGrid(getContext(), R$color.fq_colorWhite));
        this.f4826e = new SearchAllAnchorAdapter(R$layout.fq_item_list_search_anchor);
        this.f4825d.setAdapter(this.f4826e);
        this.f4826e.bindToRecyclerView(this.f4825d);
        this.f4826e.setOnItemClickListener(new a());
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        b();
    }

    public void a(List<AnchorEntity> list, String str) {
        this.f4826e.a(str);
        if (list.size() > 3) {
            this.f4826e.setNewData(list.subList(0, 3));
        } else {
            this.f4826e.setNewData(list);
        }
    }
}

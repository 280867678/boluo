package com.slzhibo.library.ui.view.headview;

import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
    private SearchAllAnchorAdapter adapter;
    private AnchorItemClickListener anchorItemClickListener;
    private LinearLayout llAnchorBg;
    private LinearLayout llLiveBg;
    private RecyclerView recyclerView;

    /* loaded from: classes2.dex */
    public interface AnchorItemClickListener {
        void onAnchorItemClickListener(AnchorEntity anchorEntity, int i);
    }

    public SearchAllHeadView(Context context) {
        this(context, null);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchAllHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_search_all, this);
        this.recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        this.llLiveBg = (LinearLayout) findViewById(R$id.ll_live_bg);
        this.llAnchorBg = (LinearLayout) findViewById(R$id.ll_anchor_bg);
        initAdapter();
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.recyclerView.addItemDecoration(new RVDividerRecommendSearchGrid(getContext(), R$color.fq_colorWhite));
        this.adapter = new SearchAllAnchorAdapter(R$layout.fq_item_list_search_anchor);
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.headview.SearchAllHeadView.1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (SearchAllHeadView.this.anchorItemClickListener != null) {
                    SearchAllHeadView.this.anchorItemClickListener.onAnchorItemClickListener((AnchorEntity) baseQuickAdapter.getItem(i), i);
                }
            }
        });
    }

    public void initData(List<AnchorEntity> list, String str) {
        this.adapter.setKeyword(str);
        if (list.size() > 3) {
            this.adapter.setNewData(list.subList(0, 3));
        } else {
            this.adapter.setNewData(list);
        }
    }

    public void setHideLiveBg(boolean z) {
        this.llLiveBg.setVisibility(z ? View.INVISIBLE : View.VISIBLE);
    }

    @SuppressLint("WrongConstant")
    public void setHideAnchorBg(boolean z) {
        int i = 8;
        this.llAnchorBg.setVisibility(z ? View.GONE : View.VISIBLE);
        RecyclerView recyclerView = this.recyclerView;
        if (!z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }

    public boolean isAnchorListData() {
        SearchAllAnchorAdapter searchAllAnchorAdapter = this.adapter;
        return searchAllAnchorAdapter != null && searchAllAnchorAdapter.getData().size() > 0;
    }

    public AnchorItemClickListener getAnchorItemClickListener() {
        return this.anchorItemClickListener;
    }

    public void setAnchorItemClickListener(AnchorItemClickListener anchorItemClickListener) {
        this.anchorItemClickListener = anchorItemClickListener;
    }
}

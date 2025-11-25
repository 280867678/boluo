package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.db.SearchKeywordEntity;
import com.slzhibo.library.ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.ui.view.widget.tagview.TagView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchHistoryHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TagContainerLayout f4829b;

    /* renamed from: c  reason: collision with root package name */
    public TagContainerLayout f4830c;

    public SearchHistoryHeadView(Context context) {
        this(context, null);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_search_history, this);
        this.f4829b = (TagContainerLayout) findViewById(R$id.tag_hot);
        this.f4830c = (TagContainerLayout) findViewById(R$id.tag_history);
    }

    public void b(List<LabelEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (LabelEntity labelEntity : list) {
                arrayList.add(labelEntity.keyword);
            }
            this.f4829b.setTags(arrayList);
        }
    }

    public void setOnTagClickListener(TagView.c cVar, TagView.c cVar2) {
        if (cVar != null) {
            this.f4829b.setOnTagClickListener(cVar);
        }
        if (cVar2 != null) {
            this.f4830c.setOnTagClickListener(cVar2);
        }
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(List<SearchKeywordEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (SearchKeywordEntity searchKeywordEntity : list) {
                arrayList.add(searchKeywordEntity.getKeyword());
            }
            this.f4830c.setTags(arrayList);
        }
    }
}

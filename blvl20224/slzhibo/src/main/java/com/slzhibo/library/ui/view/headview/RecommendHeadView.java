package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class RecommendHeadView extends LinearLayout {
    public RecommendHeadView(Context context) {
        this(context, null);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_recommend, this);
        TextView textView = (TextView) findViewById(R$id.tv_your_recommend);
    }

    public RecommendHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecommendHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}

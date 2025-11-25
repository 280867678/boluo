package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class AttentionEmptyView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4690b;

    public AttentionEmptyView(Context context) {
        this(context, null);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_attention, this);
        this.f4690b = (TextView) findViewById(R$id.tv_your_recommend);
    }

    public AttentionEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AttentionEmptyView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(boolean z) {
        this.f4690b.setVisibility(z ? 4 : 0);
    }
}

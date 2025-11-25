package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class HJProductListEmptyView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public View f4691b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4692c;

    public HJProductListEmptyView(Context context) {
        this(context, true);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_hj_product, this);
        this.f4691b = findViewById(R$id.tv_add_product);
        this.f4691b.setVisibility(this.f4692c ? 0 : 8);
    }

    public void setAddProductClickListener(OnClickListener onClickListener) {
        this.f4691b.setOnClickListener(onClickListener);
    }

    public HJProductListEmptyView(Context context, boolean z) {
        this(context, null, z);
    }

    public HJProductListEmptyView(Context context, AttributeSet attributeSet, boolean z) {
        this(context, attributeSet, 0, z);
    }

    public HJProductListEmptyView(Context context, AttributeSet attributeSet, int i2, boolean z) {
        super(context, attributeSet, i2);
        this.f4692c = z;
        a();
    }
}

package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class HJProductListHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4745b;

    public HJProductListHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_hj_product_list, this);
        this.f4745b = (TextView) findViewById(R$id.tv_publication_num);
    }

    public HJProductListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(int i2) {
        this.f4745b.setText(getContext().getString(R$string.fq_hj_anchor_publication, String.valueOf(i2)));
    }
}

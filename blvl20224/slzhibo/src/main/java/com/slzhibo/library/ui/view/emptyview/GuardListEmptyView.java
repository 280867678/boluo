package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class GuardListEmptyView extends LinearLayout {
    public GuardListEmptyView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_empty_view_guard_list, this);
    }

    public GuardListEmptyView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}

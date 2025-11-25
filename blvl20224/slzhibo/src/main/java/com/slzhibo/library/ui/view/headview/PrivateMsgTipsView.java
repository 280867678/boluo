package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class PrivateMsgTipsView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public boolean f4814b;

    public PrivateMsgTipsView(Context context, boolean z) {
        super(context);
        this.f4814b = false;
        this.f4814b = z;
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_private_msg_tips, this);
        TextView textView = (TextView) findViewById(R$id.tv_tips);
        if (!this.f4814b) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public PrivateMsgTipsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4814b = false;
        a(context);
    }
}

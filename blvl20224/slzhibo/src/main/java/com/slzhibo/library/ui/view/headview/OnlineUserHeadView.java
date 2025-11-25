package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class OnlineUserHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4805b;

    public OnlineUserHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_online_user, this);
        this.f4805b = (TextView) findViewById(R$id.tv_guard_number);
    }

    public OnlineUserHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(String str) {
        this.f4805b.setText(str);
    }
}

package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class YYLinkEmptyView extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4702b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4703c;

    /* renamed from: d  reason: collision with root package name */
    public int f4704d;

    public YYLinkEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public final void a() {
        FrameLayout.inflate(getContext(), R$layout.fq_layout_empty_view_yy_apply, this);
        this.f4702b = (TextView) findViewById(R$id.tv_empty_tips);
        this.f4703c = (TextView) findViewById(R$id.tv_tips);
        a(this.f4704d);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.f4704d = i3;
        a();
    }

    public void a(int i2) {
        Drawable drawable;
        this.f4704d = i2;
        this.f4702b.setText(this.f4704d == 62 ? R$string.fq_yy_link_one_mode_empty_tips : R$string.fq_yy_link_empty_tips);
        TextView textView = this.f4703c;
        int i3 = this.f4704d;
        textView.setVisibility((i3 == 61 || i3 == 62) ? 4 : 0);
        switch (i2) {
            case 60:
            case 61:
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.fq_ic_yy_link_list_default);
                break;
            case 62:
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.fq_ic_yy_link_list_default_one);
                break;
            default:
                drawable = null;
                break;
        }
        this.f4702b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }
}

package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class RecyclerWearCenterEmptyView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4699b;

    /* renamed from: c  reason: collision with root package name */
    public int f4700c;

    /* renamed from: d  reason: collision with root package name */
    public Context f4701d;

    public RecyclerWearCenterEmptyView(Context context) {
        this(context, null, 0);
    }

    private String getEmptyText() {
        int i2 = this.f4700c;
        if (i2 != 47) {
            return i2 != 48 ? "" : this.f4701d.getString(R$string.fq_achieve_no_speak_prefix);
        }
        return this.f4701d.getString(R$string.fq_achieve_no_speak_medal);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_achieve_layout_empty_view_wear_center, this);
        this.f4699b = (TextView) findViewById(R$id.tv_empty_text);
        this.f4699b.setText(getEmptyText());
        this.f4699b.setTextColor(ContextCompat.getColor(this.f4701d, R$color.fq_achieve_gray_878787));
        b();
    }

    public final void b() {
        Drawable drawable;
        int i2 = this.f4700c;
        if (i2 != 47) {
            drawable = i2 != 48 ? null : ContextCompat.getDrawable(this.f4701d, R$drawable.fq_ic_achieve_empty_speak_prefix);
        } else {
            drawable = ContextCompat.getDrawable(this.f4701d, R$drawable.fq_ic_achieve_empty_speak_icon);
        }
        this.f4699b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public RecyclerWearCenterEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.f4701d = context;
        this.f4700c = i3;
        a();
    }
}

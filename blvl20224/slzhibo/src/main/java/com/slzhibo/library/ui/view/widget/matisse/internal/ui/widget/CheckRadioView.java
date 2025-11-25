package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.content.res.ResourcesCompat;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;

/* loaded from: classes2.dex */
public class CheckRadioView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public Drawable f5396b;

    /* renamed from: c  reason: collision with root package name */
    public int f5397c;

    /* renamed from: d  reason: collision with root package name */
    public int f5398d;

    public CheckRadioView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        this.f5397c = ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme());
        this.f5398d = ResourcesCompat.getColor(getResources(), R$color.zhihu_check_original_radio_disable, getContext().getTheme());
        setChecked(false);
    }

    public void setChecked(boolean z) {
        if (z) {
            setImageResource(R$drawable.fq_ic_matisse_preview_radio_on);
            this.f5396b = getDrawable();
            this.f5396b.setColorFilter(this.f5397c, PorterDuff.Mode.SRC_IN);
            return;
        }
        setImageResource(R$drawable.fq_ic_matisse_preview_radio_off);
        this.f5396b = getDrawable();
        this.f5396b.setColorFilter(this.f5398d, PorterDuff.Mode.SRC_IN);
    }

    public void setColor(int i2) {
        if (this.f5396b == null) {
            this.f5396b = getDrawable();
        }
        this.f5396b.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
    }

    public CheckRadioView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}

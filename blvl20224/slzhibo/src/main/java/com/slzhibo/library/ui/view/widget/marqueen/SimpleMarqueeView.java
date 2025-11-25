package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.v.a;
import e.t.a.h.f.k.v.c.c;

/* loaded from: classes2.dex */
public class SimpleMarqueeView<E> extends MarqueeView<TextView, E> {

    /* renamed from: h  reason: collision with root package name */
    public ColorStateList f5323h;

    /* renamed from: i  reason: collision with root package name */
    public float f5324i;
    public int j;
    public boolean k;
    public TextUtils.TruncateAt l;

    public SimpleMarqueeView(Context context) {
        this(context, null);
    }

    private void a(AttributeSet attributeSet) {
        int i2 = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SimpleMarqueeView, 0, 0);
            this.f5323h = obtainStyledAttributes.getColorStateList(R$styleable.SimpleMarqueeView_smvTextColor);
            if (obtainStyledAttributes.hasValue(R$styleable.SimpleMarqueeView_smvTextSize)) {
                this.f5324i = obtainStyledAttributes.getDimension(R$styleable.SimpleMarqueeView_smvTextSize, this.f5324i);
                this.f5324i = c.a(getContext(), this.f5324i);
            }
            this.j = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextGravity, this.j);
            this.k = obtainStyledAttributes.getBoolean(R$styleable.SimpleMarqueeView_smvTextSingleLine, this.k);
            i2 = obtainStyledAttributes.getInt(R$styleable.SimpleMarqueeView_smvTextEllipsize, -1);
            obtainStyledAttributes.recycle();
        }
        if (this.k && i2 < 0) {
            i2 = 3;
        }
        if (i2 == 1) {
            this.l = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            this.l = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            this.l = TextUtils.TruncateAt.END;
        }
    }

    public void setTextColor(@ColorInt int i2) {
        setTextColor(ColorStateList.valueOf(i2));
    }

    public void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
            this.l = truncateAt;
            a<T, E> aVar = this.f5313b;
            if (aVar != 0) {
                for (TextView textView : aVar.b()) {
                    textView.setEllipsize(truncateAt);
                }
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }

    public void setTextGravity(int i2) {
        this.j = i2;
        a<T, E> aVar = this.f5313b;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setGravity(this.j);
            }
        }
    }

    public void setTextSingleLine(boolean z) {
        this.k = z;
        a<T, E> aVar = this.f5313b;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setSingleLine(this.k);
            }
        }
    }

    public void setTextSize(float f2) {
        this.f5324i = f2;
        a<T, E> aVar = this.f5313b;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setTextSize(f2);
            }
        }
    }

    public SimpleMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5323h = null;
        this.f5324i = 15.0f;
        this.j = 0;
        this.k = false;
        a(attributeSet);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f5323h = colorStateList;
        a<T, E> aVar = this.f5313b;
        if (aVar != 0) {
            for (TextView textView : aVar.b()) {
                textView.setTextColor(this.f5323h);
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.marqueen.MarqueeView
    public void a() {
        super.a();
        for (TextView textView : this.f5313b.b()) {
            textView.setTextSize(this.f5324i);
            textView.setGravity(this.j);
            ColorStateList colorStateList = this.f5323h;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            textView.setSingleLine(this.k);
            textView.setEllipsize(this.l);
        }
    }
}

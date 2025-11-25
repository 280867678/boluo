package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.ColorInt;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.marqueen.utli.Util;

public class SimpleMarqueeView<E> extends MarqueeView<TextView, E> {
    private ColorStateList smvTextColor;
    private TextUtils.TruncateAt smvTextEllipsize;
    private int smvTextGravity;
    private boolean smvTextSingleLine;
    private float smvTextSize;

    public SimpleMarqueeView(Context context) {
        this(context, null);
    }

    public SimpleMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.smvTextColor = null;
        this.smvTextSize = 15.0f;
        this.smvTextGravity = 0;
        this.smvTextSingleLine = false;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        int i = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.SimpleMarqueeView, 0, 0);
            this.smvTextColor = obtainStyledAttributes.getColorStateList(R.styleable.SimpleMarqueeView_smvTextColor);
            if (obtainStyledAttributes.hasValue(R.styleable.SimpleMarqueeView_smvTextSize)) {
                this.smvTextSize = obtainStyledAttributes.getDimension(R.styleable.SimpleMarqueeView_smvTextSize, this.smvTextSize);
                this.smvTextSize = (float) Util.px2Sp(getContext(), this.smvTextSize);
            }
            this.smvTextGravity = obtainStyledAttributes.getInt(R.styleable.SimpleMarqueeView_smvTextGravity, this.smvTextGravity);
            this.smvTextSingleLine = obtainStyledAttributes.getBoolean(R.styleable.SimpleMarqueeView_smvTextSingleLine, this.smvTextSingleLine);
            i = obtainStyledAttributes.getInt(R.styleable.SimpleMarqueeView_smvTextEllipsize, -1);
            obtainStyledAttributes.recycle();
        }
        if (this.smvTextSingleLine && i < 0) {
            i = 3;
        }
        if (i == 1) {
            this.smvTextEllipsize = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            this.smvTextEllipsize = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            this.smvTextEllipsize = TextUtils.TruncateAt.END;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.marqueen.MarqueeView
    public void refreshChildViews() {
        super.refreshChildViews();
        for (T t : this.factory.getMarqueeViews()) {
            t.setTextSize(this.smvTextSize);
            t.setGravity(this.smvTextGravity);
            ColorStateList colorStateList = this.smvTextColor;
            if (colorStateList != null) {
                t.setTextColor(colorStateList);
            }
            t.setSingleLine(this.smvTextSingleLine);
            t.setEllipsize(this.smvTextEllipsize);
        }
    }

    public void setTextSize(float f) {
        this.smvTextSize = f;
        MarqueeFactory<T, E> marqueeFactory = this.factory;
        if (marqueeFactory != null) {
            for (T t : marqueeFactory.getMarqueeViews()) {
                t.setTextSize(f);
            }
        }
    }

    public void setTextColor(@ColorInt int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.smvTextColor = colorStateList;
        MarqueeFactory<T, E> marqueeFactory = this.factory;
        if (marqueeFactory != null) {
            for (T t : marqueeFactory.getMarqueeViews()) {
                t.setTextColor(this.smvTextColor);
            }
        }
    }

    public void setTextGravity(int i) {
        this.smvTextGravity = i;
        MarqueeFactory<T, E> marqueeFactory = this.factory;
        if (marqueeFactory != null) {
            for (T t : marqueeFactory.getMarqueeViews()) {
                t.setGravity(this.smvTextGravity);
            }
        }
    }

    public void setTextSingleLine(boolean z) {
        this.smvTextSingleLine = z;
        MarqueeFactory<T, E> marqueeFactory = this.factory;
        if (marqueeFactory != null) {
            for (T t : marqueeFactory.getMarqueeViews()) {
                t.setSingleLine(this.smvTextSingleLine);
            }
        }
    }

    public void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
            this.smvTextEllipsize = truncateAt;
            MarqueeFactory<T, E> marqueeFactory = this.factory;
            if (marqueeFactory != null) {
                for (T t : marqueeFactory.getMarqueeViews()) {
                    t.setEllipsize(truncateAt);
                }
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }
}

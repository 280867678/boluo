package com.slzhibo.library.utils.ucrop.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.utils.ucrop.model.AspectRatio;
import java.util.Locale;

/* loaded from: classes2.dex */
public class AspectRatioTextView extends TextView {
    public float mAspectRatio;
    public String mAspectRatioTitle;
    public float mAspectRatioX;
    public float mAspectRatioY;
    public final Rect mCanvasClipBounds;
    public Paint mDotPaint;
    public int mDotSize;

    public AspectRatioTextView(Context context) {
        this(context, null);
    }

    private void applyActiveColor(@ColorInt int i2) {
        Paint paint = this.mDotPaint;
        if (paint != null) {
            paint.setColor(i2);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{16842913}, new int[]{0}}, new int[]{i2, ContextCompat.getColor(getContext(), R$color.fq_base_ucrop_color_widget)}));
    }

    private void init(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.mAspectRatioTitle = typedArray.getString(R$styleable.fq_base_ucrop_AspectRatioTextView_fq_base_ucrop_artv_ratio_title);
        this.mAspectRatioX = typedArray.getFloat(R$styleable.fq_base_ucrop_AspectRatioTextView_fq_base_ucrop_artv_ratio_x, 0.0f);
        this.mAspectRatioY = typedArray.getFloat(R$styleable.fq_base_ucrop_AspectRatioTextView_fq_base_ucrop_artv_ratio_y, 0.0f);
        float f2 = this.mAspectRatioX;
        if (f2 != 0.0f) {
            float f3 = this.mAspectRatioY;
            if (f3 != 0.0f) {
                this.mAspectRatio = f2 / f3;
                this.mDotSize = getContext().getResources().getDimensionPixelSize(R$dimen.fq_base_ucrop_size_dot_scale_text_view);
                this.mDotPaint = new Paint(1);
                this.mDotPaint.setStyle(Paint.Style.FILL);
                setTitle();
                applyActiveColor(getResources().getColor(R$color.fq_base_ucrop_color_widget_active));
                typedArray.recycle();
            }
        }
        this.mAspectRatio = 0.0f;
        this.mDotSize = getContext().getResources().getDimensionPixelSize(R$dimen.fq_base_ucrop_size_dot_scale_text_view);
        this.mDotPaint = new Paint(1);
        this.mDotPaint.setStyle(Paint.Style.FILL);
        setTitle();
        applyActiveColor(getResources().getColor(R$color.fq_base_ucrop_color_widget_active));
        typedArray.recycle();
    }

    private void setTitle() {
        if (!TextUtils.isEmpty(this.mAspectRatioTitle)) {
            setText(this.mAspectRatioTitle);
        } else {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.mAspectRatioX), Integer.valueOf((int) this.mAspectRatioY)));
        }
    }

    private void toggleAspectRatio() {
        if (this.mAspectRatio != 0.0f) {
            float f2 = this.mAspectRatioX;
            this.mAspectRatioX = this.mAspectRatioY;
            this.mAspectRatioY = f2;
            this.mAspectRatio = this.mAspectRatioX / this.mAspectRatioY;
        }
    }

    public float getAspectRatio(boolean z) {
        if (z) {
            toggleAspectRatio();
            setTitle();
        }
        return this.mAspectRatio;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.mCanvasClipBounds);
            Rect rect = this.mCanvasClipBounds;
            int i2 = rect.bottom;
            int i3 = this.mDotSize;
            canvas.drawCircle((rect.right - rect.left) / 2.0f, i2 - i3, i3 / 2, this.mDotPaint);
        }
    }

    public void setActiveColor(@ColorInt int i2) {
        applyActiveColor(i2);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.mAspectRatioTitle = aspectRatio.getAspectRatioTitle();
        this.mAspectRatioX = aspectRatio.getAspectRatioX();
        this.mAspectRatioY = aspectRatio.getAspectRatioY();
        float f2 = this.mAspectRatioX;
        if (f2 != 0.0f) {
            float f3 = this.mAspectRatioY;
            if (f3 != 0.0f) {
                this.mAspectRatio = f2 / f3;
                setTitle();
            }
        }
        this.mAspectRatio = 0.0f;
        setTitle();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mCanvasClipBounds = new Rect();
        init(context.obtainStyledAttributes(attributeSet, R$styleable.fq_base_ucrop_AspectRatioTextView));
    }

    @TargetApi(21)
    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.mCanvasClipBounds = new Rect();
        init(context.obtainStyledAttributes(attributeSet, R$styleable.fq_base_ucrop_AspectRatioTextView));
    }
}

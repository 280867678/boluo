package com.slzhibo.library.ui.view.widget;



import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

//import com.example.boluouitest2zhibo.R;
import com.slzhibo.library.R;

/* renamed from: com.slzhibo.library.ui.view.widget.RoundRelativeLayout */
/* loaded from: classes2.dex */
public class RoundRelativeLayout extends RelativeLayout {

    /* renamed from: b */
    public Path f8144b;

    /* renamed from: c */
    public Paint f8145c;

    /* renamed from: d */
    public RectF f8146d;

    /* renamed from: e */
    public float f8147e;

    /* renamed from: f */
    public boolean f8148f;

    public RoundRelativeLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14329a(Canvas canvas) {
        canvas.saveLayer(this.f8146d, null, Canvas.ALL_SAVE_FLAG);
        super.dispatchDraw(canvas);
        canvas.drawPath(m14330a(), this.f8145c);
        canvas.restore();
    }

    /* renamed from: b */
    public final void m14328b(Canvas canvas) {
        canvas.save();
        canvas.clipPath(m14330a());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* renamed from: c */
    public final void m14327c(Canvas canvas) {
        if (this.f8148f) {
            canvas.saveLayer(this.f8146d, null, Canvas.ALL_SAVE_FLAG);
            super.draw(canvas);
            canvas.drawPath(m14330a(), this.f8145c);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    /* renamed from: d */
    public final void m14326d(Canvas canvas) {
        if (this.f8148f) {
            canvas.save();
            canvas.clipPath(m14330a());
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            m14328b(canvas);
        } else {
            m14329a(canvas);
        }
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            m14326d(canvas);
        } else {
            m14327c(canvas);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8146d.set(0.0f, 0.0f, i, i2);
    }

    public void setRadius(float f) {
        this.f8147e = f;
        postInvalidate();
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundRelativeLayout);
        this.f8147e = obtainStyledAttributes.getDimension(R.styleable.RoundRelativeLayout_rlRadius, 0.0f);
        this.f8148f = obtainStyledAttributes.getBoolean(R.styleable.RoundRelativeLayout_rlClipBackground, true);
        obtainStyledAttributes.recycle();
        this.f8144b = new Path();
        this.f8145c = new Paint();
        this.f8145c.setAntiAlias(true);
        this.f8145c.setDither(true);
        this.f8146d = new RectF();
        this.f8145c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    /* renamed from: a */
    public final Path m14330a() {
        this.f8144b.reset();
        Path path = this.f8144b;
        RectF rectF = this.f8146d;
        float f = this.f8147e;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        return this.f8144b;
    }
}


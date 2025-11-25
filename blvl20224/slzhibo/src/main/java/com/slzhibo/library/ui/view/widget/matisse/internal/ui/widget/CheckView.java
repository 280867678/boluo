package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.v4.content.res.ResourcesCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;

/* loaded from: classes2.dex */
public class CheckView extends View {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5399b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5400c;

    /* renamed from: d  reason: collision with root package name */
    public int f5401d;

    /* renamed from: e  reason: collision with root package name */
    public Paint f5402e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f5403f;

    /* renamed from: g  reason: collision with root package name */
    public TextPaint f5404g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f5405h;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f5406i;
    public float j;
    public Rect k;
    public boolean l = true;

    public CheckView(Context context) {
        super(context);
        a(context);
    }

    private Rect getCheckRect() {
        if (this.k == null) {
            float f2 = this.j;
            int i2 = (int) (((f2 * 48.0f) / 2.0f) - ((16.0f * f2) / 2.0f));
            float f3 = i2;
            this.k = new Rect(i2, i2, (int) ((f2 * 48.0f) - f3), (int) ((f2 * 48.0f) - f3));
        }
        return this.k;
    }

    public final void a(Context context) {
        this.j = context.getResources().getDisplayMetrics().density;
        this.f5402e = new Paint();
        this.f5402e.setAntiAlias(true);
        this.f5402e.setStyle(Paint.Style.STROKE);
        this.f5402e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.f5402e.setStrokeWidth(this.j * 3.0f);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_checkCircle_borderColor});
        int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_borderColor, getContext().getTheme()));
        obtainStyledAttributes.recycle();
        this.f5402e.setColor(color);
        this.f5406i = ResourcesCompat.getDrawable(context.getResources(), R$drawable.fq_ic_matisse_check_white_18dp, context.getTheme());
    }

    public final void b() {
        if (this.f5405h == null) {
            this.f5405h = new Paint();
            this.f5405h.setAntiAlias(true);
            Paint paint = this.f5405h;
            float f2 = this.j;
            paint.setShader(new RadialGradient((f2 * 48.0f) / 2.0f, (48.0f * f2) / 2.0f, 19.0f * f2, new int[]{Color.parseColor("#00000000"), Color.parseColor("#0D000000"), Color.parseColor("#0D000000"), Color.parseColor("#00000000")}, new float[]{0.21052632f, 0.5263158f, 0.68421054f, 1.0f}, Shader.TileMode.CLAMP));
        }
    }

    public final void c() {
        if (this.f5404g == null) {
            this.f5404g = new TextPaint();
            this.f5404g.setAntiAlias(true);
            this.f5404g.setColor(-1);
            this.f5404g.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            this.f5404g.setTextSize(this.j * 12.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b();
        float f2 = this.j;
        canvas.drawCircle((f2 * 48.0f) / 2.0f, (f2 * 48.0f) / 2.0f, f2 * 19.0f, this.f5405h);
        float f3 = this.j;
        canvas.drawCircle((f3 * 48.0f) / 2.0f, (f3 * 48.0f) / 2.0f, f3 * 11.5f, this.f5402e);
        if (this.f5399b) {
            if (this.f5401d != Integer.MIN_VALUE) {
                a();
                float f4 = this.j;
                canvas.drawCircle((f4 * 48.0f) / 2.0f, (48.0f * f4) / 2.0f, f4 * 11.0f, this.f5403f);
                c();
                String valueOf = String.valueOf(this.f5401d);
                canvas.drawText(valueOf, ((int) (canvas.getWidth() - this.f5404g.measureText(valueOf))) / 2, ((int) ((canvas.getHeight() - this.f5404g.descent()) - this.f5404g.ascent())) / 2, this.f5404g);
            }
        } else if (this.f5400c) {
            a();
            float f5 = this.j;
            canvas.drawCircle((f5 * 48.0f) / 2.0f, (48.0f * f5) / 2.0f, f5 * 11.0f, this.f5403f);
            this.f5406i.setBounds(getCheckRect());
            this.f5406i.draw(canvas);
        }
        setAlpha(this.l ? 1.0f : 0.5f);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec((int) (this.j * 48.0f), AntiCollisionHashMap.MAXIMUM_CAPACITY);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setChecked(boolean z) {
        if (!this.f5399b) {
            this.f5400c = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public void setCheckedNum(int i2) {
        if (!this.f5399b) {
            throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
        } else if (i2 == Integer.MIN_VALUE || i2 > 0) {
            this.f5401d = i2;
            invalidate();
        } else {
            throw new IllegalArgumentException("checked num can't be negative.");
        }
    }

    public void setCountable(boolean z) {
        this.f5399b = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.l != z) {
            this.l = z;
            invalidate();
        }
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public CheckView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public final void a() {
        if (this.f5403f == null) {
            this.f5403f = new Paint();
            this.f5403f.setAntiAlias(true);
            this.f5403f.setStyle(Paint.Style.FILL);
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_checkCircle_backgroundColor});
            int color = obtainStyledAttributes.getColor(0, ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme()));
            obtainStyledAttributes.recycle();
            this.f5403f.setColor(color);
        }
    }
}

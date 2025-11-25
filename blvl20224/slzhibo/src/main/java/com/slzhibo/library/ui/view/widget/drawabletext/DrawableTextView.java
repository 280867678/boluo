package com.slzhibo.library.ui.view.widget.drawabletext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class DrawableTextView extends AppCompatTextView {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5123b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f5124c;

    /* renamed from: d  reason: collision with root package name */
    public HashMap<String, b> f5125d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    public Runnable f5126e = new a();

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DrawableTextView.this.f5124c == null) {
                return;
            }
            if ((DrawableTextView.this.f5124c instanceof GradientDrawable) || (DrawableTextView.this.f5124c instanceof StateListDrawable)) {
                DrawableTextView.this.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public Shader f5128a;

        /* renamed from: b  reason: collision with root package name */
        public int f5129b;

        public b(DrawableTextView drawableTextView, Shader shader, int i2) {
            this.f5128a = shader;
            this.f5129b = i2;
        }

        public Shader a(int i2) {
            if (i2 != this.f5129b) {
                return null;
            }
            return this.f5128a;
        }
    }

    public DrawableTextView(Context context) {
        super(context);
        new RectF();
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    private Shader getCachedShader() {
        b bVar = this.f5125d.get(this.f5124c.getClass().getName());
        if (this.f5124c == null || bVar == null) {
            return null;
        }
        return bVar.a(getMeasuredWidth());
    }

    private void setGradientColor(GradientDrawable gradientDrawable) {
        int[] a2 = e.t.a.h.f.k.o.a.a(gradientDrawable);
        boolean z = false;
        if (getMeasuredWidth() == 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            measure(makeMeasureSpec, makeMeasureSpec);
        }
        if (getMeasuredWidth() != 0 && a2 != null && a2.length > 0) {
            int[] iArr = a2.length == 1 ? new int[]{a2[0], a2[0]} : a2;
            TextPaint paint = getPaint();
            float measuredWidth = getMeasuredWidth();
            if (iArr.length == 3) {
                z = true;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, e.t.a.h.f.k.o.a.a(gradientDrawable, z), Shader.TileMode.CLAMP);
            paint.setShader(linearGradient);
            this.f5125d.put(gradientDrawable.getClass().getName(), new b(this, linearGradient, getMeasuredWidth()));
        }
    }

    private void setTextDrawableInner(Drawable drawable) {
        this.f5124c = drawable;
        Drawable drawable2 = this.f5124c;
        if (drawable2 instanceof StateListDrawable) {
            drawable2.setState(getDrawableState());
            Drawable current = this.f5124c.getCurrent();
            Shader cachedShader = getCachedShader();
            if (cachedShader != null) {
                setTextColor(-16777216);
                getPaint().setShader(cachedShader);
            } else if (current instanceof ColorDrawable) {
                getPaint().setShader(null);
                setTextColor(((ColorDrawable) current).getColor());
            } else if (current instanceof GradientDrawable) {
                setTextColor(-16777216);
                setGradientColor((GradientDrawable) current);
            } else if (current instanceof BitmapDrawable) {
                setTextColor(-16777216);
                TextPaint paint = getPaint();
                Shader a2 = a((BitmapDrawable) current);
                paint.setShader(a2);
                this.f5125d.put(current.getClass().getName(), new b(this, a2, getMeasuredWidth()));
            }
        } else if (drawable2 instanceof GradientDrawable) {
            setTextColor(-16777216);
            Shader cachedShader2 = getCachedShader();
            if (cachedShader2 != null) {
                getPaint().setShader(cachedShader2);
            } else {
                setGradientColor((GradientDrawable) this.f5124c);
            }
        } else if (drawable2 instanceof BitmapDrawable) {
            this.f5125d.put(this.f5124c.getClass().getName(), new b(this, a((BitmapDrawable) drawable2), getMeasuredWidth()));
        }
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (getMeasuredWidth() != 0 && !this.f5123b && this.f5124c != null) {
            a();
            this.f5123b = true;
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean isPressed = isPressed();
        super.setPressed(z);
        if (isPressed != z) {
            a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        boolean isSelected = isSelected();
        super.setSelected(z);
        if (isSelected != z) {
            a();
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        post(this.f5126e);
    }

    public void setTextDrawable(Drawable drawable) {
        this.f5124c = drawable;
        this.f5125d.clear();
        setTextDrawableInner(drawable);
    }

    public final void a() {
        setTextDrawableInner(this.f5124c);
    }

    public final Shader a(BitmapDrawable bitmapDrawable) {
        setTextColor(-16777216);
        TextPaint paint = getPaint();
        Bitmap bitmap = bitmapDrawable.getBitmap();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        paint.setShader(bitmapShader);
        return bitmapShader;
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new RectF();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DrawableTextView);
            this.f5124c = obtainStyledAttributes.getDrawable(R$styleable.DrawableTextView_textDrawable);
            obtainStyledAttributes.recycle();
        }
    }
}

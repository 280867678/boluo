package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MicVoiceView extends View {

    /* renamed from: b  reason: collision with root package name */
    public int f4923b;

    /* renamed from: c  reason: collision with root package name */
    public float f4924c;

    /* renamed from: d  reason: collision with root package name */
    public float f4925d;

    /* renamed from: e  reason: collision with root package name */
    public float f4926e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4927f;

    /* renamed from: g  reason: collision with root package name */
    public List<Integer> f4928g;

    /* renamed from: h  reason: collision with root package name */
    public List<Float> f4929h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f4930i;
    public boolean j;
    public boolean k;
    public boolean l;

    public MicVoiceView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f4930i = new Paint();
        this.f4930i.setAntiAlias(true);
        this.f4929h.clear();
        this.f4928g.clear();
        this.j = true;
        this.k = true;
        this.l = true;
        this.f4929h.add(Float.valueOf(0.0f));
        this.f4928g.add(255);
        this.f4927f = false;
    }

    public void b() {
        if (!this.f4927f) {
            this.f4927f = true;
            invalidate();
        }
    }

    public void c() {
        this.f4927f = false;
        this.f4929h.clear();
        this.f4928g.clear();
        this.f4928g.add(255);
        this.f4929h.add(Float.valueOf(0.0f));
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f4930i.setColor(this.f4923b);
        for (int i2 = 0; i2 < this.f4928g.size(); i2++) {
            if (i2 == 0) {
                this.f4930i.setStyle(Paint.Style.STROKE);
                this.f4930i.setStrokeWidth(2.0f);
            } else {
                this.f4930i.setStyle(Paint.Style.FILL);
            }
            this.f4930i.setAlpha(this.f4928g.get(i2).intValue());
            Float f2 = this.f4929h.get(i2);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f4924c + f2.floatValue(), this.f4930i);
            this.f4929h.set(i2, Float.valueOf(f2.floatValue() + this.f4926e));
            this.f4928g.set(i2, Integer.valueOf(255.0f - ((this.f4929h.get(i2).floatValue() / this.f4925d) * 255.0f) > 0.0f ? (int) (255.0f - ((this.f4929h.get(i2).floatValue() / this.f4925d) * 255.0f)) : 1));
            if (i2 == 0 && f2.floatValue() >= this.f4925d * 0.75f && this.f4928g.size() > 1 && this.j) {
                this.f4928g.set(1, 255);
                this.f4929h.set(1, Float.valueOf(0.0f));
                this.j = false;
                this.k = true;
            }
            if (i2 == 1 && f2.floatValue() >= this.f4925d * 0.5f && this.f4928g.size() > 2 && this.k) {
                this.k = false;
                this.l = true;
                this.f4928g.set(2, 255);
                this.f4929h.set(2, Float.valueOf(0.0f));
            }
            if (i2 == 2 && f2.floatValue() >= this.f4925d && this.l) {
                this.l = false;
                this.j = true;
                this.f4928g.set(0, 255);
                this.f4929h.set(0, Float.valueOf(0.0f));
            }
        }
        if (this.f4929h.size() < 3) {
            List<Float> list = this.f4929h;
            if (list.get(list.size() - 1).floatValue() > this.f4925d * 0.75f) {
                this.f4928g.add(255);
                this.f4929h.add(Float.valueOf(0.0f));
            }
        }
        if (this.f4927f) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f4925d = (i2 / 2) - this.f4924c;
    }

    public void setColor(int i2) {
        this.f4923b = i2;
    }

    public void setCoreRadius(int i2) {
        this.f4924c = i2;
    }

    public void setMaxWidth(int i2) {
        this.f4925d = i2;
    }

    public MicVoiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public MicVoiceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4923b = -1;
        this.f4924c = 50.0f;
        this.f4925d = 255.0f;
        this.f4926e = 1.0f;
        this.f4928g = new ArrayList();
        this.f4929h = new ArrayList();
        a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MicVoiceView, i2, 0);
        this.f4923b = obtainStyledAttributes.getColor(R$styleable.MicVoiceView_diffuse_color, this.f4923b);
        this.f4924c = obtainStyledAttributes.getDimension(R$styleable.MicVoiceView_diffuse_coreRadius, this.f4924c);
        this.f4926e = obtainStyledAttributes.getFloat(R$styleable.MicVoiceView_diffuse_speed, this.f4926e);
        obtainStyledAttributes.recycle();
    }
}

package com.slzhibo.library.ui.view.widget.svga;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import e.t.a.h.f.k.b0.e;
import g.m.k;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.Map;
import kotlin.TypeCastException;

/* compiled from: SVGAImageView.kt */
/* loaded from: classes2.dex */
public class SVGAImageView extends ImageView {

    /* renamed from: b  reason: collision with root package name */
    public final String f5580b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5581c;

    /* renamed from: d  reason: collision with root package name */
    public int f5582d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5583e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5584f;

    /* renamed from: g  reason: collision with root package name */
    public FillMode f5585g;

    /* renamed from: h  reason: collision with root package name */
    public e.t.a.h.f.k.b0.b f5586h;

    /* renamed from: i  reason: collision with root package name */
    public ValueAnimator f5587i;
    public e.t.a.h.f.k.b0.c j;
    public boolean k;
    public boolean l;
    public final a m;
    public final b n;
    public int o;
    public int p;

    /* compiled from: SVGAImageView.kt */
    /* loaded from: classes2.dex */
    public enum FillMode {
        Backward,
        Forward
    }

    /* compiled from: SVGAImageView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<SVGAImageView> f5588b;

        public a(SVGAImageView sVGAImageView) {
            g.i.b.d.b(sVGAImageView, "view");
            this.f5588b = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SVGAImageView sVGAImageView = this.f5588b.get();
            if (sVGAImageView != null) {
                sVGAImageView.f5581c = false;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SVGAImageView sVGAImageView = this.f5588b.get();
            if (sVGAImageView != null) {
                sVGAImageView.a(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            e.t.a.h.f.k.b0.b callback;
            SVGAImageView sVGAImageView = this.f5588b.get();
            if (sVGAImageView != null && (callback = sVGAImageView.getCallback()) != null) {
                callback.b();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SVGAImageView sVGAImageView = this.f5588b.get();
            if (sVGAImageView != null) {
                sVGAImageView.f5581c = true;
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<SVGAImageView> f5589b;

        public b(SVGAImageView sVGAImageView) {
            g.i.b.d.b(sVGAImageView, "view");
            this.f5589b = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SVGAImageView sVGAImageView = this.f5589b.get();
            if (sVGAImageView != null) {
                sVGAImageView.a(valueAnimator);
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* loaded from: classes2.dex */
    public static final class c implements SVGAParser.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ WeakReference f5590a;

        public c(WeakReference weakReference) {
            this.f5590a = weakReference;
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            g.i.b.d.b(sVGAVideoEntity, "videoItem");
            SVGAImageView sVGAImageView = (SVGAImageView) this.f5590a.get();
            if (sVGAImageView != null) {
                sVGAImageView.a(sVGAVideoEntity);
            }
        }
    }

    /* compiled from: SVGAImageView.kt */
    /* loaded from: classes2.dex */
    public static final class d implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ SVGAVideoEntity f5592c;

        public d(SVGAVideoEntity sVGAVideoEntity) {
            this.f5592c = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5592c.a(SVGAImageView.this.k);
            SVGAImageView.this.setVideoItem(this.f5592c);
            e.t.a.h.f.k.b0.d sVGADrawable = SVGAImageView.this.getSVGADrawable();
            if (sVGADrawable != null) {
                ScaleType scaleType = SVGAImageView.this.getScaleType();
                g.i.b.d.a((Object) scaleType, "scaleType");
                sVGADrawable.a(scaleType);
            }
            if (SVGAImageView.this.l) {
                SVGAImageView.this.e();
            }
        }
    }

    public SVGAImageView(Context context) {
        this(context, null, 0, 6, null);
    }

    public SVGAImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i2, int i3, g.i.b.b bVar) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e.t.a.h.f.k.b0.d getSVGADrawable() {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof e.t.a.h.f.k.b0.d)) {
            drawable = null;
        }
        return (e.t.a.h.f.k.b0.d) drawable;
    }

    public final void d() {
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.a(false);
            ScaleType scaleType = getScaleType();
            g.i.b.d.a((Object) scaleType, "scaleType");
            sVGADrawable.a(scaleType);
        }
    }

    public final void e() {
        b(null, false);
    }

    public final void f() {
        a(this.f5583e);
    }

    public final e.t.a.h.f.k.b0.b getCallback() {
        return this.f5586h;
    }

    public final boolean getClearsAfterDetached() {
        return this.f5584f;
    }

    public final boolean getClearsAfterStop() {
        return this.f5583e;
    }

    public final FillMode getFillMode() {
        return this.f5585g;
    }

    public final int getLoops() {
        return this.f5582d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(true);
        if (this.f5584f) {
            a();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e.t.a.h.f.k.b0.c cVar;
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable == null) {
            return false;
        }
        for (Map.Entry<String, int[]> entry : sVGADrawable.c().j().entrySet()) {
            String key = entry.getKey();
            int[] value = entry.getValue();
            if (motionEvent.getX() >= value[0] && motionEvent.getX() <= value[2] && motionEvent.getY() >= value[1] && motionEvent.getY() <= value[3] && (cVar = this.j) != null) {
                cVar.a(key);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setCallback(e.t.a.h.f.k.b0.b bVar) {
        this.f5586h = bVar;
    }

    public final void setClearsAfterDetached(boolean z) {
        this.f5584f = z;
    }

    public final void setClearsAfterStop(boolean z) {
        this.f5583e = z;
    }

    public final void setFillMode(FillMode fillMode) {
        g.i.b.d.b(fillMode, "<set-?>");
        this.f5585g = fillMode;
    }

    public final void setLoops(int i2) {
        this.f5582d = i2;
    }

    public final void setOnAnimKeyClickListener(e.t.a.h.f.k.b0.c cVar) {
        g.i.b.d.b(cVar, "clickListener");
        this.j = cVar;
    }

    public final void setVideoItem(SVGAVideoEntity sVGAVideoEntity) {
        setVideoItem(sVGAVideoEntity, new e());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        g.i.b.d.b(context, "context");
        this.f5580b = "SVGAImageView";
        this.f5583e = true;
        this.f5584f = true;
        this.f5585g = FillMode.Forward;
        this.k = true;
        this.l = true;
        this.m = new a(this);
        this.n = new b(this);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        if (attributeSet != null) {
            a(attributeSet);
        }
    }

    public final void b(e.t.a.h.f.k.b0.j.b bVar, boolean z) {
        a(false);
        a(bVar, z);
    }

    public final boolean c() {
        return this.f5581c;
    }

    public final void setVideoItem(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        if (sVGAVideoEntity == null) {
            setImageDrawable(null);
            return;
        }
        if (eVar == null) {
            eVar = new e();
        }
        e.t.a.h.f.k.b0.d dVar = new e.t.a.h.f.k.b0.d(sVGAVideoEntity, eVar);
        dVar.a(this.f5583e);
        setImageDrawable(dVar);
    }

    public final double b() {
        Field declaredField;
        try {
            Class<?> cls = Class.forName("android.animation.ValueAnimator");
            if (cls == null || (declaredField = cls.getDeclaredField("sDurationScale")) == null) {
                return 1.0d;
            }
            declaredField.setAccessible(true);
            double d2 = declaredField.getFloat(cls);
            if (d2 == 0.0d) {
                try {
                    declaredField.setFloat(cls, 1.0f);
                    e.t.a.h.f.k.b0.j.f.c.f13219a.c(this.f5580b, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                    return 1.0d;
                } catch (Exception unused) {
                }
            }
            return d2;
        } catch (Exception unused2) {
            return 1.0d;
        }
    }

    public final void a(AttributeSet attributeSet) {
        Context context = getContext();
        g.i.b.d.a((Object) context, "context");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.fq_base_SVGAImageView, 0, 0);
        g.i.b.d.a((Object) obtainStyledAttributes, "context.theme.obtainStyl…base_SVGAImageView, 0, 0)");
        this.f5582d = obtainStyledAttributes.getInt(R$styleable.fq_base_SVGAImageView_fq_base_loopCount, 0);
        this.f5583e = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_clearsAfterStop, true);
        this.k = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_antiAlias, true);
        this.l = obtainStyledAttributes.getBoolean(R$styleable.fq_base_SVGAImageView_fq_base_autoPlay, true);
        String string = obtainStyledAttributes.getString(R$styleable.fq_base_SVGAImageView_fq_base_fillMode);
        if (string != null) {
            if (g.i.b.d.a((Object) string, (Object) "0")) {
                this.f5585g = FillMode.Backward;
            } else if (g.i.b.d.a((Object) string, (Object) "1")) {
                this.f5585g = FillMode.Forward;
            }
        }
        String string2 = obtainStyledAttributes.getString(R$styleable.fq_base_SVGAImageView_fq_base_source);
        if (string2 != null) {
            g.i.b.d.a((Object) string2, "it");
            a(string2);
        }
        obtainStyledAttributes.recycle();
    }

    public final void a(String str) {
        WeakReference<SVGAImageView> weakReference = new WeakReference<>(this);
        SVGAParser sVGAParser = new SVGAParser(getContext());
        if (k.b(str, "http://", false, 2, null) || k.b(str, "https://", false, 2, null)) {
            sVGAParser.a(new URL(str), a(weakReference));
        } else {
            sVGAParser.b(str, a(weakReference));
        }
    }

    public final SVGAParser.c a(WeakReference<SVGAImageView> weakReference) {
        return new c(weakReference);
    }

    public final void a(SVGAVideoEntity sVGAVideoEntity) {
        post(new d(sVGAVideoEntity));
    }

    public final void a(e.t.a.h.f.k.b0.j.b bVar, boolean z) {
        e.t.a.h.f.k.b0.j.f.c.f13219a.c(this.f5580b, "================ start animation ================");
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            d();
            if (bVar == null) {
                this.o = Math.max(0, 0);
                SVGAVideoEntity d2 = sVGADrawable.d();
                int e2 = d2.e() - 1;
                if (bVar != null) {
                    bVar.b();
                    throw null;
                } else if (bVar == null) {
                    this.p = Math.min(e2, (Integer.MAX_VALUE + 0) - 1);
                    ValueAnimator ofInt = ValueAnimator.ofInt(this.o, this.p);
                    g.i.b.d.a((Object) ofInt, "animator");
                    ofInt.setInterpolator(new LinearInterpolator());
                    double d3 = ((this.p - this.o) + 1) * (1000 / d2.d());
                    double b2 = b();
                    Double.isNaN(d3);
                    ofInt.setDuration((long) (d3 / b2));
                    int i2 = this.f5582d;
                    ofInt.setRepeatCount(i2 <= 0 ? 99999 : i2 - 1);
                    ofInt.addUpdateListener(this.n);
                    ofInt.addListener(this.m);
                    if (z) {
                        ofInt.reverse();
                    } else {
                        ofInt.start();
                    }
                    this.f5587i = ofInt;
                } else {
                    bVar.a();
                    throw null;
                }
            } else {
                bVar.b();
                throw null;
            }
        }
    }

    public final void a(ValueAnimator valueAnimator) {
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            if (animatedValue != null) {
                sVGADrawable.a(((Integer) animatedValue).intValue());
                double b2 = sVGADrawable.b() + 1;
                double e2 = sVGADrawable.d().e();
                Double.isNaN(b2);
                Double.isNaN(e2);
                double d2 = b2 / e2;
                e.t.a.h.f.k.b0.b bVar = this.f5586h;
                if (bVar != null) {
                    bVar.a(sVGADrawable.b(), d2);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    public final void a(Animator animator) {
        this.f5581c = false;
        f();
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (!this.f5583e && sVGADrawable != null) {
            FillMode fillMode = this.f5585g;
            if (fillMode == FillMode.Backward) {
                sVGADrawable.a(this.o);
            } else if (fillMode == FillMode.Forward) {
                sVGADrawable.a(this.p);
            }
        }
        if (this.f5583e) {
            if (animator == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.animation.ValueAnimator");
            } else if (((ValueAnimator) animator).getRepeatCount() <= 0) {
                a();
            }
        }
        e.t.a.h.f.k.b0.b bVar = this.f5586h;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void a() {
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.a(true);
        }
        e.t.a.h.f.k.b0.d sVGADrawable2 = getSVGADrawable();
        if (sVGADrawable2 != null) {
            sVGADrawable2.a();
        }
        setImageDrawable(null);
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.f5587i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f5587i;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f5587i;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        e.t.a.h.f.k.b0.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.a(z);
        }
    }
}

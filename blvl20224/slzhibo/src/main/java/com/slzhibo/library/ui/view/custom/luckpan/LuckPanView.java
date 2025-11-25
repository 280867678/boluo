package com.slzhibo.library.ui.view.custom.luckpan;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.custom.luckpan.LuckPanView;
import java.util.List;

/* loaded from: classes2.dex */
public class LuckPanView extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public WheelSurfPanView f4037b;

    /* renamed from: c  reason: collision with root package name */
    public ArcProgress f4038c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4039d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f4040e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4041f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.a.y1.c f4042g;

    /* renamed from: h  reason: collision with root package name */
    public float f4043h;

    /* renamed from: i  reason: collision with root package name */
    public float f4044i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public List<Integer> n;
    public boolean o;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f4045b;

        /* renamed from: com.slzhibo.library.ui.view.custom.luckpan.LuckPanView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0030a implements Runnable {
            public RunnableC0030a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LuckPanView.this.m = false;
                LuckPanView.this.f4037b.d();
                LuckPanView.this.f4041f.setImageResource(R$drawable.fq_ic_lottery_turntable_start_lottery_word);
                if (LuckPanView.this.f4042g != null) {
                    LuckPanView.this.f4042g.a(a.this.f4045b, "");
                }
            }
        }

        public a(int i2) {
            this.f4045b = i2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            LuckPanView.this.post(new RunnableC0030a());
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f4048b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ float f4049c;

        public b(LuckPanView luckPanView, View view, float f2) {
            this.f4048b = view;
            this.f4049c = f2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(19)
        public void onGlobalLayout() {
            this.f4048b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            float f2 = this.f4049c;
            double d2 = f2;
            Double.isNaN(d2);
            double d3 = f2;
            Double.isNaN(d3);
            Double.isNaN(r1);
            Double.isNaN(r0);
            ViewGroup.LayoutParams layoutParams = this.f4048b.getLayoutParams();
            layoutParams.width = (int) (d2 * 0.25d);
            layoutParams.height = (int) (((d3 * 0.25d) * r1) / r0);
            this.f4048b.setLayoutParams(layoutParams);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: b  reason: collision with root package name */
        public String[] f4051b;

        /* renamed from: c  reason: collision with root package name */
        public String[] f4052c;

        /* renamed from: d  reason: collision with root package name */
        public List<Bitmap> f4053d;

        /* renamed from: e  reason: collision with root package name */
        public Integer[] f4054e;

        /* renamed from: h  reason: collision with root package name */
        public int f4057h;

        /* renamed from: i  reason: collision with root package name */
        public List<Integer> f4058i;

        /* renamed from: a  reason: collision with root package name */
        public int f4050a = 0;

        /* renamed from: f  reason: collision with root package name */
        public Integer f4055f = 0;

        /* renamed from: g  reason: collision with root package name */
        public int f4056g = -1;

        public final c a() {
            return this;
        }

        public final c a(String[] strArr) {
            this.f4052c = strArr;
            return this;
        }

        public final c b(String[] strArr) {
            this.f4051b = strArr;
            return this;
        }

        public final c c(int i2) {
            this.f4050a = i2;
            return this;
        }

        public final c a(Integer[] numArr) {
            this.f4054e = numArr;
            return this;
        }

        public final c b(List<Bitmap> list) {
            this.f4053d = list;
            return this;
        }

        public final c a(List<Integer> list) {
            this.f4058i = list;
            return this;
        }

        public c b(int i2) {
            this.f4056g = i2;
            return this;
        }

        public c a(int i2) {
            this.f4057h = i2;
            return this;
        }
    }

    public LuckPanView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(FrameLayout.getDefaultSize(0, i2), FrameLayout.getDefaultSize(0, i3));
        int measuredHeight = getMeasuredHeight();
        if (this.o) {
            this.o = false;
            float f2 = measuredHeight;
            a(this.f4039d, f2);
            a(this.f4040e, f2);
            a(this.f4041f, f2);
        }
        super.onMeasure(i2, i3);
    }

    public void setConfig(c cVar) {
        this.n = cVar.f4058i;
        if (cVar.f4054e != null) {
            this.f4037b.setmColors(cVar.f4054e);
        }
        if (cVar.f4051b != null) {
            this.f4037b.setNum(cVar.f4051b);
        }
        if (cVar.f4052c != null) {
            this.f4037b.setName(cVar.f4052c);
        }
        if (cVar.f4055f.intValue() != 0) {
            this.f4037b.setmHuanImgRes(cVar.f4055f);
        }
        if (cVar.f4053d != null) {
            this.f4037b.setmIcons(cVar.f4053d);
        }
        if (cVar.f4055f.intValue() != 0) {
            this.f4037b.setmHuanImgRes(cVar.f4055f);
        }
        if (cVar.f4050a != 0) {
            this.f4037b.setmTypeNum(cVar.f4050a);
        }
        this.f4037b.setBoomStatus(a(cVar.f4058i, cVar.f4056g));
        this.f4037b.setBoomMultiple(cVar.f4057h);
        this.f4037b.b();
    }

    public void setProgress(float f2) {
        if (f2 > 400.0f) {
            f2 = 400.0f;
        }
        this.f4038c.setProgress(f2);
        if (f2 == 0.0f) {
            this.f4037b.a(false);
            this.f4039d.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_begin);
            this.f4040e.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_red);
        }
    }

    public void setRotateListener(e.t.a.h.f.a.y1.c cVar) {
        this.f4037b.setRotateListener(cVar);
        this.f4042g = cVar;
    }

    public LuckPanView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(int i2) {
        float f2 = this.f4043h;
        float f3 = (this.l * 360) + (i2 * f2);
        float f4 = this.f4044i;
        float f5 = (int) ((f3 + f4) - (this.j * f2));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f4039d, "rotation", f4, f5);
        this.f4044i = f5;
        this.j = i2;
        ofFloat.setDuration(4000L);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.5f));
        ofFloat.addListener(new a(i2));
        ofFloat.start();
        this.m = true;
    }

    public void c() {
        this.f4037b.a(true);
        this.f4039d.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_begin_boom);
        this.f4040e.setImageResource(R$drawable.fq_ic_lottery_turntable_centre_red_boom);
    }

    public LuckPanView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4044i = 0.0f;
        this.j = 0;
        this.k = 9;
        this.l = 5;
        this.o = true;
        a(context);
    }

    public final void a(Context context) {
        FrameLayout.inflate(context, R$layout.fq_luck_pan_view, this);
        this.f4037b = (WheelSurfPanView) findViewById(R$id.pan_view);
        this.f4038c = (ArcProgress) findViewById(R$id.arc_progress);
        this.f4039d = (ImageView) findViewById(R$id.iv_start);
        this.f4038c.setMax(400);
        this.f4040e = (ImageView) findViewById(R$id.iv_red);
        this.f4041f = (ImageView) findViewById(R$id.iv_text);
        this.f4039d.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.y1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckPanView.this.a(view);
            }
        });
        double d2 = this.k;
        Double.isNaN(d2);
        this.f4043h = (float) (360.0d / d2);
    }

    public void b() {
        this.f4044i = 0.0f;
        this.j = 0;
        this.f4039d.setRotation(0.0f);
        setProgress(0.0f);
    }

    public /* synthetic */ void a(View view) {
        e.t.a.h.f.a.y1.c cVar;
        if (!this.m && (cVar = this.f4042g) != null) {
            cVar.a();
        }
    }

    public void a(int i2) {
        this.f4037b.c();
        this.f4041f.setImageResource(R$drawable.fq_ic_lottery_turntable_waiting_lottery_word);
        b(a(this.n, i2));
    }

    public void a() {
        WheelSurfPanView wheelSurfPanView = this.f4037b;
        if (wheelSurfPanView != null) {
            wheelSurfPanView.a();
        }
        if (this.f4042g != null) {
            this.f4042g = null;
        }
    }

    public final void a(View view, float f2) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new b(this, view, f2));
    }

    public final int a(List<Integer> list, int i2) {
        return list.indexOf(Integer.valueOf(i2));
    }
}

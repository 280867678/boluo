package com.slzhibo.library.ui.view.widget.pop.blur;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class BlurImageView extends ImageView {

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f5482b;

    /* renamed from: c  reason: collision with root package name */
    public e.t.a.h.f.k.y.b.c f5483c;

    /* renamed from: d  reason: collision with root package name */
    public AtomicBoolean f5484d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f5485e;

    /* renamed from: f  reason: collision with root package name */
    public long f5486f;

    /* renamed from: g  reason: collision with root package name */
    public h f5487g;

    /* renamed from: h  reason: collision with root package name */
    public h f5488h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5489i;
    public int j;
    public int k;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.b(blurImageView.f5486f);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.f5485e = false;
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BlurImageView.this.f5485e = false;
        }
    }

    /* loaded from: classes2.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes2.dex */
    public class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Bitmap f5495b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f5496c;

        public f(Bitmap bitmap, boolean z) {
            this.f5495b = bitmap;
            this.f5496c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.a(this.f5495b, this.f5496c);
        }
    }

    /* loaded from: classes2.dex */
    public class g implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Bitmap f5498b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f5499c;

        public g(Bitmap bitmap, boolean z) {
            this.f5498b = bitmap;
            this.f5499c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurImageView.this.a(this.f5498b, this.f5499c);
        }
    }

    /* loaded from: classes2.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        public Runnable f5501a;

        /* renamed from: b  reason: collision with root package name */
        public final long f5502b = System.currentTimeMillis();

        public h(Runnable runnable, long j) {
            this.f5501a = runnable;
        }

        public void a() {
            Runnable runnable = this.f5501a;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.f5501a = null;
        }

        public void b() {
            Runnable runnable = this.f5501a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        public boolean c() {
            return System.currentTimeMillis() - this.f5502b > 1000;
        }

        public void d() {
            if (c()) {
                PopupLog.b("BlurImageView", "模糊超时");
                a();
                return;
            }
            Runnable runnable = this.f5501a;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public int f5504b;

        /* renamed from: c  reason: collision with root package name */
        public int f5505c;

        /* renamed from: d  reason: collision with root package name */
        public Bitmap f5506d;

        public i(View view) {
            this.f5504b = view.getWidth();
            this.f5505c = view.getHeight();
            this.f5506d = e.t.a.h.f.k.y.b.a.a(view, BlurImageView.this.f5483c.d(), BlurImageView.this.f5483c.i(), BlurImageView.this.j, BlurImageView.this.k);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlurImageView.this.f5482b || BlurImageView.this.f5483c == null) {
                PopupLog.b("BlurImageView", "放弃模糊，可能是已经移除了布局");
                return;
            }
            PopupLog.c("BlurImageView", "子线程模糊执行");
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.b(e.t.a.h.f.k.y.b.a.a(blurImageView.getContext(), this.f5506d, this.f5504b, this.f5505c, BlurImageView.this.f5483c.e()), false);
        }
    }

    public BlurImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5489i = true;
        h hVar = this.f5488h;
        if (hVar != null) {
            hVar.b();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5482b = true;
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void c(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new b());
        ofInt.addUpdateListener(new c());
        ofInt.start();
    }

    public void d() {
        e.t.a.h.f.k.y.b.c cVar = this.f5483c;
        if (cVar != null) {
            a(cVar, true);
        }
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5482b = false;
        this.f5484d = new AtomicBoolean(false);
        this.f5485e = false;
        this.f5489i = false;
        b();
    }

    public final void b() {
        setFocusable(false);
        setFocusableInTouchMode(false);
        setScaleType(ScaleType.MATRIX);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(null);
        } else {
            setBackgroundDrawable(null);
        }
    }

    public BlurImageView a(int i2) {
        this.j = i2;
        return this;
    }

    public final void d(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new d());
        ofInt.addUpdateListener(new e());
        ofInt.start();
    }

    public void a(e.t.a.h.f.k.y.b.c cVar) {
        a(cVar, false);
    }

    public final void a(e.t.a.h.f.k.y.b.c cVar, boolean z) {
        if (cVar != null) {
            this.f5483c = cVar;
            View f2 = cVar.f();
            if (f2 == null) {
                PopupLog.b("BlurImageView", "模糊锚点View为空，放弃模糊操作...");
                a();
            } else if (!cVar.h() || z) {
                try {
                    PopupLog.c("BlurImageView", "主线程blur");
                    if (!e.t.a.h.f.k.y.b.a.a()) {
                        PopupLog.b("BlurImageView", "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
                    }
                    b(e.t.a.h.f.k.y.b.a.a(getContext(), f2, cVar.d(), cVar.e(), cVar.i(), this.j, this.k), z);
                } catch (Exception e2) {
                    PopupLog.b("BlurImageView", "模糊异常", e2);
                    e2.printStackTrace();
                    a();
                }
            } else {
                PopupLog.c("BlurImageView", "子线程blur");
                a(f2);
            }
        }
    }

    public final boolean c() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public BlurImageView b(int i2) {
        this.k = i2;
        return this;
    }

    public void b(long j) {
        this.f5486f = j;
        if (this.f5484d.get()) {
            h hVar = this.f5487g;
            if (hVar != null) {
                hVar.a();
                this.f5487g = null;
            }
            if (!this.f5485e) {
                PopupLog.c("BlurImageView", "开始模糊alpha动画");
                this.f5485e = true;
                if (j > 0) {
                    c(j);
                } else if (j == -2) {
                    e.t.a.h.f.k.y.b.c cVar = this.f5483c;
                    c(cVar == null ? 500L : cVar.b());
                } else {
                    setImageAlpha(255);
                }
            }
        } else if (this.f5487g == null) {
            this.f5487g = new h(new a(), 0L);
            PopupLog.b("BlurImageView", "缓存模糊动画，等待模糊完成");
        }
    }

    public void a(long j) {
        this.f5485e = false;
        PopupLog.c("BlurImageView", "dismiss模糊imageview alpha动画");
        if (j > 0) {
            d(j);
        } else if (j == -2) {
            e.t.a.h.f.k.y.b.c cVar = this.f5483c;
            d(cVar == null ? 500L : cVar.c());
        } else {
            setImageAlpha(0);
        }
    }

    public final void b(Bitmap bitmap, boolean z) {
        if (c()) {
            a(bitmap, z);
        } else if (!this.f5489i) {
            this.f5488h = new h(new f(bitmap, z), 0L);
        } else {
            post(new g(bitmap, z));
        }
    }

    public final void a(View view) {
        e.t.a.h.f.k.y.b.d.a.a(new i(view));
    }

    public final void a(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            PopupLog.a((Object) ("bitmap: 【" + bitmap.getWidth() + "," + bitmap.getHeight() + "】"));
        }
        setImageAlpha(z ? 255 : 0);
        setImageBitmap(bitmap);
        e.t.a.h.f.k.y.b.c cVar = this.f5483c;
        if (cVar != null && !cVar.i()) {
            View f2 = cVar.f();
            if (f2 != null) {
                Rect rect = new Rect();
                f2.getGlobalVisibleRect(rect);
                Matrix imageMatrix = getImageMatrix();
                imageMatrix.setTranslate(rect.left, rect.top);
                setImageMatrix(imageMatrix);
            } else {
                return;
            }
        }
        this.f5484d.compareAndSet(false, true);
        PopupLog.c("BlurImageView", "设置成功：" + this.f5484d.get());
        if (this.f5487g != null) {
            PopupLog.c("BlurImageView", "恢复缓存动画");
            this.f5487g.d();
        }
        h hVar = this.f5488h;
        if (hVar != null) {
            hVar.a();
            this.f5488h = null;
        }
    }

    public void a() {
        setImageBitmap(null);
        this.f5482b = true;
        if (this.f5483c != null) {
            this.f5483c = null;
        }
        h hVar = this.f5487g;
        if (hVar != null) {
            hVar.a();
            this.f5487g = null;
        }
        this.f5484d.set(false);
        this.f5485e = false;
        this.f5486f = 0L;
    }
}

package com.comod.baselib.view.floatball.menu;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class FloatMenu extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public MenuLayout f1037b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f1038c;

    /* renamed from: d  reason: collision with root package name */
    public int f1039d;

    /* renamed from: e  reason: collision with root package name */
    public int f1040e;

    /* renamed from: f  reason: collision with root package name */
    public int f1041f;

    /* renamed from: h  reason: collision with root package name */
    public e.f.a.e.c.a f1043h;

    /* renamed from: i  reason: collision with root package name */
    public WindowManager.LayoutParams f1044i;
    public int k;
    public e.f.a.e.c.d.a l;

    /* renamed from: g  reason: collision with root package name */
    public int f1042g = 250;
    public boolean j = false;
    public boolean m = true;

    /* loaded from: classes.dex */
    public class a implements OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatMenu.this.a();
        }
    }

    /* loaded from: classes.dex */
    public class b implements OnKeyListener {
        public b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i2, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || i2 != 4) {
                return false;
            }
            FloatMenu.this.f1043h.b();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f1047b;

        public c(int i2) {
            this.f1047b = i2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FloatMenu.this.f1037b.a(FloatMenu.this.f1039d, this.f1047b);
            FloatMenu.this.removeViewTreeObserver(this);
        }
    }

    /* loaded from: classes.dex */
    public class d implements OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.f.a.e.c.d.b f1049b;

        public d(e.f.a.e.c.d.b bVar) {
            this.f1049b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!FloatMenu.this.f1037b.d()) {
                this.f1049b.a();
            }
        }
    }

    public FloatMenu(Context context, e.f.a.e.c.a aVar, e.f.a.e.c.d.a aVar2) {
        super(context);
        this.f1043h = aVar;
        if (aVar2 != null) {
            this.l = aVar2;
            e.f.a.e.c.d.a aVar3 = this.l;
            this.f1040e = aVar3.f8752b;
            this.f1041f = aVar3.f8751a;
            c(context);
            this.f1037b.setChildSize(this.f1040e);
        }
    }

    public final void d(Context context) {
        this.f1044i = e.f.a.e.c.b.a(context, this.m);
    }

    public int getSize() {
        return this.f1041f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getRawX();
        motionEvent.getRawY();
        if (action != 0 && ((action == 1 || (action != 2 && (action == 3 || action == 4))) && this.f1037b.b())) {
            b(this.f1042g);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeViewTreeObserver(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (Build.VERSION.SDK_INT < 16) {
            getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        } else {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public void a(WindowManager windowManager) {
        if (!this.j) {
            this.k = this.f1043h.d();
            WindowManager.LayoutParams layoutParams = this.f1044i;
            e.f.a.e.c.a aVar = this.f1043h;
            layoutParams.x = aVar.j;
            layoutParams.y = aVar.k - (this.f1041f / 2);
            this.f1039d = a(layoutParams);
            a(this.f1039d);
            b(this.f1042g);
            windowManager.addView(this, this.f1044i);
            this.j = true;
        }
    }

    public void b(WindowManager windowManager) {
        if (this.j) {
            b(0);
            this.f1037b.setVisibility(8);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.j = false;
        }
    }

    public final void c(Context context) {
        d(context);
        WindowManager.LayoutParams layoutParams = this.f1044i;
        int i2 = this.f1041f;
        layoutParams.height = i2;
        layoutParams.width = i2;
        b(context);
        a(context);
        this.f1038c.setOnClickListener(new a());
        if (this.m) {
            setOnKeyListener(new b());
            setFocusableInTouchMode(true);
        }
    }

    public final void b(Context context) {
        this.f1037b = new MenuLayout(context);
        int i2 = this.f1041f;
        addView(this.f1037b, new ViewGroup.LayoutParams(i2, i2));
        this.f1037b.setVisibility(4);
    }

    public final void a(Context context) {
        this.f1038c = new ImageView(context);
        int i2 = this.k;
        addView(this.f1038c, new LayoutParams(i2, i2));
    }

    public void c() {
        this.f1037b.removeAllViews();
    }

    public void b() {
        this.f1043h.j();
        this.f1037b.setExpand(false);
    }

    public void a() {
        if (this.f1037b.b()) {
            b(this.f1042g);
        }
    }

    public final void b(int i2) {
        if (this.f1037b.b() || i2 > 0) {
            this.f1037b.setVisibility(0);
            if (getWidth() == 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new c(i2));
            } else {
                this.f1037b.a(this.f1039d, i2);
            }
        }
    }

    public void a(e.f.a.e.c.d.b bVar) {
        if (this.l != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundDrawable(bVar.f8753a);
            this.f1037b.addView(imageView);
            imageView.setOnClickListener(new d(bVar));
        }
    }

    public void a(int i2) {
        LayoutParams layoutParams = (LayoutParams) this.f1037b.getLayoutParams();
        LayoutParams layoutParams2 = (LayoutParams) this.f1038c.getLayoutParams();
        switch (i2) {
            case 1:
                layoutParams2.gravity = 51;
                layoutParams.gravity = 51;
                this.f1037b.setArc(0.0f, 90.0f, i2);
                break;
            case 2:
                layoutParams2.gravity = 49;
                layoutParams.gravity = 49;
                this.f1037b.setArc(0.0f, 180.0f, i2);
                break;
            case 3:
                layoutParams2.gravity = 53;
                layoutParams.gravity = 53;
                this.f1037b.setArc(90.0f, 180.0f, i2);
                break;
            case 4:
                layoutParams2.gravity = 19;
                layoutParams.gravity = 19;
                this.f1037b.setArc(270.0f, 450.0f, i2);
                break;
            case 5:
                layoutParams2.gravity = 17;
                layoutParams.gravity = 17;
                this.f1037b.setArc(0.0f, 360.0f, i2);
                break;
            case 6:
                layoutParams2.gravity = 21;
                layoutParams.gravity = 21;
                this.f1037b.setArc(90.0f, 270.0f, i2);
                break;
            case 7:
                layoutParams2.gravity = 83;
                layoutParams.gravity = 83;
                this.f1037b.setArc(270.0f, 360.0f, i2);
                break;
            case 8:
                layoutParams2.gravity = 81;
                layoutParams.gravity = 81;
                this.f1037b.setArc(180.0f, 360.0f, i2);
                break;
            case 9:
                layoutParams2.gravity = 85;
                layoutParams.gravity = 85;
                this.f1037b.setArc(180.0f, 270.0f, i2);
                break;
        }
        this.f1038c.setLayoutParams(layoutParams2);
        this.f1037b.setLayoutParams(layoutParams);
    }

    public int a(WindowManager.LayoutParams layoutParams) {
        int i2 = this.k / 2;
        e.f.a.e.c.a aVar = this.f1043h;
        int i3 = aVar.f8742a;
        int i4 = aVar.f8743b;
        int i5 = aVar.k + i2;
        int i6 = aVar.j;
        int i7 = 6;
        if (i6 <= i3 / 3) {
            i6 = 0;
            int i8 = this.f1041f;
            if (i5 <= i8 / 2) {
                i7 = 1;
                i5 -= i2;
            } else if (i5 > i4 - (i8 / 2)) {
                i7 = 7;
                i5 = (i5 - i8) + i2;
            } else {
                i7 = 4;
                i5 -= i8 / 2;
            }
        } else if (i6 >= (i3 * 2) / 3) {
            int i9 = this.f1041f;
            int i10 = i3 - i9;
            if (i5 <= i9 / 2) {
                i5 -= i2;
                i6 = i10;
                i7 = 3;
            } else {
                if (i5 > i4 - (i9 / 2)) {
                    i7 = 9;
                    i5 = (i5 - i9) + i2;
                } else {
                    i5 -= i9 / 2;
                }
                i6 = i10;
            }
        }
        layoutParams.x = i6;
        layoutParams.y = i5;
        return i7;
    }
}

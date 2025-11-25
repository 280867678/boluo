package com.comod.baselib.view.floatball.floatball;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import e.f.a.e.c.b;

/* loaded from: classes.dex */
public class StatusBarView extends View {

    /* renamed from: b  reason: collision with root package name */
    public e.f.a.e.c.a f1032b;

    /* renamed from: c  reason: collision with root package name */
    public WindowManager.LayoutParams f1033c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1034d;

    /* renamed from: e  reason: collision with root package name */
    public OnLayoutChangeListener f1035e = new a();

    /* loaded from: classes.dex */
    public class a implements OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            StatusBarView.this.f1032b.i();
        }
    }

    public StatusBarView(Context context, e.f.a.e.c.a aVar) {
        super(context);
        this.f1032b = aVar;
        this.f1033c = b.b(context);
    }

    public void b(WindowManager windowManager) {
        if (this.f1034d) {
            this.f1034d = false;
            removeOnLayoutChangeListener(this.f1035e);
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
        }
    }

    public int getStatusBarHeight() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationInWindow(iArr);
        getLocationOnScreen(iArr2);
        return iArr2[1] - iArr[1];
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void a(WindowManager windowManager) {
        if (!this.f1034d) {
            addOnLayoutChangeListener(this.f1035e);
            windowManager.addView(this, this.f1033c);
            this.f1034d = true;
        }
    }
}

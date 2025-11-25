package com.comod.baselib.view.floatball.floatball;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class FloatBallCfg {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f1027a;

    /* renamed from: b  reason: collision with root package name */
    public int f1028b;

    /* renamed from: c  reason: collision with root package name */
    public Gravity f1029c;

    /* renamed from: d  reason: collision with root package name */
    public int f1030d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1031e;

    /* loaded from: classes.dex */
    public enum Gravity {
        LEFT_TOP(51),
        LEFT_CENTER(19),
        LEFT_BOTTOM(83),
        RIGHT_TOP(53),
        RIGHT_CENTER(21),
        RIGHT_BOTTOM(85);
        
        public int mValue;

        Gravity(int i2) {
            this.mValue = i2;
        }

        public int getGravity() {
            return this.mValue;
        }
    }

    public FloatBallCfg(int i2, Drawable drawable, Gravity gravity) {
        this(i2, drawable, gravity, 0);
    }

    public void a(boolean z) {
        this.f1031e = z;
    }

    public FloatBallCfg(int i2, Drawable drawable, Gravity gravity, int i3) {
        this.f1030d = 0;
        this.f1031e = true;
        this.f1028b = i2;
        this.f1027a = drawable;
        this.f1029c = gravity;
        this.f1030d = i3;
    }
}

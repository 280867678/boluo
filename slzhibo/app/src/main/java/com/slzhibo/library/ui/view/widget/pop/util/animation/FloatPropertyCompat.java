package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.util.Property;

/* loaded from: classes11.dex */
public abstract class FloatPropertyCompat<T> extends Property<T, Float> {
    public abstract void setValue(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Float f) {
        set2((FloatPropertyCompat<T>) obj, f);
    }

    public FloatPropertyCompat(String str) {
        super(Float.class, str);
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public final void set2(T t, Float f) {
        setValue(t, f.floatValue());
    }
}

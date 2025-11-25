package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class CommonPagerTitleView extends FrameLayout implements e.t.a.h.f.k.u.e.c.a.b {

    /* renamed from: b  reason: collision with root package name */
    public b f5304b;

    /* renamed from: c  reason: collision with root package name */
    public a f5305c;

    /* loaded from: classes2.dex */
    public interface a {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i2, int i3);

        void a(int i2, int i3, float f2, boolean z);

        void b(int i2, int i3);

        void b(int i2, int i3, float f2, boolean z);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3) {
        b bVar = this.f5304b;
        if (bVar != null) {
            bVar.a(i2, i3);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3) {
        b bVar = this.f5304b;
        if (bVar != null) {
            bVar.b(i2, i3);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentBottom() {
        a aVar = this.f5305c;
        if (aVar != null) {
            return aVar.getContentBottom();
        }
        return getBottom();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentLeft() {
        a aVar = this.f5305c;
        if (aVar != null) {
            return aVar.getContentLeft();
        }
        return getLeft();
    }

    public a getContentPositionDataProvider() {
        return this.f5305c;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentRight() {
        a aVar = this.f5305c;
        if (aVar != null) {
            return aVar.getContentRight();
        }
        return getRight();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentTop() {
        a aVar = this.f5305c;
        if (aVar != null) {
            return aVar.getContentTop();
        }
        return getTop();
    }

    public b getOnPagerTitleChangeListener() {
        return this.f5304b;
    }

    public void setContentPositionDataProvider(a aVar) {
        this.f5305c = aVar;
    }

    public void setContentView(View view) {
        setContentView(view, null);
    }

    public void setOnPagerTitleChangeListener(b bVar) {
        this.f5304b = bVar;
    }

    public void setContentView(View view, LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        b bVar = this.f5304b;
        if (bVar != null) {
            bVar.a(i2, i3, f2, z);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        b bVar = this.f5304b;
        if (bVar != null) {
            bVar.b(i2, i3, f2, z);
        }
    }

    public void setContentView(int i2) {
        setContentView(LayoutInflater.from(getContext()).inflate(i2, (ViewGroup) null), null);
    }
}

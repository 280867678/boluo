package com.slzhibo.library.ui.view.divider;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public class RecyclerViewCornerRadius extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public RectF f4680a;

    /* renamed from: b  reason: collision with root package name */
    public Path f4681b;

    /* renamed from: c  reason: collision with root package name */
    public int f4682c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f4683d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f4684e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f4685f = 0;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ RecyclerView f4686b;

        public a(RecyclerView recyclerView) {
            this.f4686b = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerViewCornerRadius.this.f4680a = new RectF(0.0f, 0.0f, this.f4686b.getMeasuredWidth(), this.f4686b.getMeasuredHeight());
            RecyclerViewCornerRadius.this.f4681b = new Path();
            RecyclerViewCornerRadius.this.f4681b.reset();
            RecyclerViewCornerRadius.this.f4681b.addRoundRect(RecyclerViewCornerRadius.this.f4680a, new float[]{RecyclerViewCornerRadius.this.f4682c, RecyclerViewCornerRadius.this.f4682c, RecyclerViewCornerRadius.this.f4683d, RecyclerViewCornerRadius.this.f4683d, RecyclerViewCornerRadius.this.f4684e, RecyclerViewCornerRadius.this.f4684e, 0.0f, 0.0f}, Path.Direction.CCW);
            this.f4686b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ RecyclerView f4688b;

        public b(RecyclerView recyclerView) {
            this.f4688b = recyclerView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerViewCornerRadius.this.f4680a = new RectF(0.0f, 0.0f, this.f4688b.getMeasuredWidth(), this.f4688b.getMeasuredHeight());
            RecyclerViewCornerRadius.this.f4681b = new Path();
            RecyclerViewCornerRadius.this.f4681b.reset();
            RecyclerViewCornerRadius.this.f4681b.addRoundRect(RecyclerViewCornerRadius.this.f4680a, new float[]{RecyclerViewCornerRadius.this.f4682c, RecyclerViewCornerRadius.this.f4682c, RecyclerViewCornerRadius.this.f4683d, RecyclerViewCornerRadius.this.f4683d, RecyclerViewCornerRadius.this.f4684e, RecyclerViewCornerRadius.this.f4684e, RecyclerViewCornerRadius.this.f4685f, RecyclerViewCornerRadius.this.f4685f}, Path.Direction.CCW);
            this.f4688b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.clipRect(this.f4680a);
        if (Build.VERSION.SDK_INT >= 28) {
            canvas.clipPath(this.f4681b);
        } else {
            canvas.clipPath(this.f4681b, Region.Op.REPLACE);
        }
    }

    public void b(RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new a(recyclerView));
    }

    public void a(RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new b(recyclerView));
    }

    public void a(int i2) {
        this.f4682c = i2;
        this.f4683d = i2;
        this.f4684e = i2;
        this.f4685f = i2;
    }
}

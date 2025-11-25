package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.p.a;
import e.t.a.h.f.k.p.b;
import e.t.a.h.f.k.p.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements a {

    /* renamed from: b  reason: collision with root package name */
    public int f5133b;

    /* renamed from: c  reason: collision with root package name */
    public int f5134c;

    /* renamed from: d  reason: collision with root package name */
    public int f5135d;

    /* renamed from: e  reason: collision with root package name */
    public int f5136e;

    /* renamed from: f  reason: collision with root package name */
    public int f5137f;

    /* renamed from: g  reason: collision with root package name */
    public int f5138g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public Drawable f5139h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public Drawable f5140i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int[] n;
    public SparseIntArray o;
    public c p;
    public List<b> q;
    public c.b r;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(View view) {
        return 0;
    }

    @Override // e.t.a.h.f.k.p.a
    public View a(int i2) {
        return d(i2);
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(int i2, View view) {
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.o == null) {
            this.o = new SparseIntArray(getChildCount());
        }
        this.n = this.p.a(view, i2, layoutParams, this.o);
        super.addView(view, i2, layoutParams);
    }

    @Override // e.t.a.h.f.k.p.a
    public View b(int i2) {
        return getChildAt(i2);
    }

    public final void c(int i2, int i3) {
        this.q.clear();
        this.r.a();
        this.p.a(this.r, i2, i3);
        this.q = this.r.f13544a;
        this.p.a(i2, i3);
        if (this.f5136e == 3) {
            for (b bVar : this.q) {
                int i4 = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < bVar.f13537h; i5++) {
                    View d2 = d(bVar.o + i5);
                    if (!(d2 == null || d2.getVisibility() == 8)) {
                        LayoutParams layoutParams = (LayoutParams) d2.getLayoutParams();
                        if (this.f5134c != 2) {
                            i4 = Math.max(i4, d2.getMeasuredHeight() + Math.max(bVar.l - d2.getBaseline(), ((MarginLayoutParams) layoutParams).topMargin) + ((MarginLayoutParams) layoutParams).bottomMargin);
                        } else {
                            i4 = Math.max(i4, d2.getMeasuredHeight() + ((MarginLayoutParams) layoutParams).topMargin + Math.max((bVar.l - d2.getMeasuredHeight()) + d2.getBaseline(), ((MarginLayoutParams) layoutParams).bottomMargin));
                        }
                    }
                }
                bVar.f13536g = i4;
            }
        }
        this.p.a(i2, i3, getPaddingTop() + getPaddingBottom());
        this.p.a();
        a(this.f5133b, i2, i3, this.r.f13545b);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public View d(int i2) {
        if (i2 < 0) {
            return null;
        }
        int[] iArr = this.n;
        if (i2 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }

    public final boolean e(int i2) {
        if (i2 < 0 || i2 >= this.q.size()) {
            return false;
        }
        return c(i2) ? a() ? (this.j & 1) != 0 : (this.k & 1) != 0 : a() ? (this.j & 2) != 0 : (this.k & 2) != 0;
    }

    public final boolean f(int i2) {
        if (i2 < 0 || i2 >= this.q.size()) {
            return false;
        }
        for (int i3 = i2 + 1; i3 < this.q.size(); i3++) {
            if (this.q.get(i3).c() > 0) {
                return false;
            }
        }
        return a() ? (this.j & 4) != 0 : (this.k & 4) != 0;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getAlignContent() {
        return this.f5137f;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getAlignItems() {
        return this.f5136e;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f5139h;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f5140i;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexDirection() {
        return this.f5133b;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.q.size());
        for (b bVar : this.q) {
            if (bVar.c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // e.t.a.h.f.k.p.a
    public List<b> getFlexLinesInternal() {
        return this.q;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexWrap() {
        return this.f5134c;
    }

    public int getJustifyContent() {
        return this.f5135d;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getLargestMainSize() {
        int i2 = Integer.MIN_VALUE;
        for (b bVar : this.q) {
            i2 = Math.max(i2, bVar.f13534e);
        }
        return i2;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getMaxLine() {
        return this.f5138g;
    }

    public int getShowDividerHorizontal() {
        return this.j;
    }

    public int getShowDividerVertical() {
        return this.k;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getSumOfCrossSize() {
        int i2;
        int i3;
        int size = this.q.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = this.q.get(i5);
            if (e(i5)) {
                if (a()) {
                    i3 = this.l;
                } else {
                    i3 = this.m;
                }
                i4 += i3;
            }
            if (f(i5)) {
                if (a()) {
                    i2 = this.l;
                } else {
                    i2 = this.m;
                }
                i4 += i2;
            }
            i4 += bVar.f13536g;
        }
        return i4;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f5140i != null || this.f5139h != null) {
            if (this.j != 0 || this.k != 0) {
                int layoutDirection = ViewCompat.getLayoutDirection(this);
                int i2 = this.f5133b;
                boolean z = false;
                boolean z2 = true;
                if (i2 == 0) {
                    boolean z3 = layoutDirection == 1;
                    if (this.f5134c == 2) {
                        z = true;
                    }
                    a(canvas, z3, z);
                } else if (i2 == 1) {
                    boolean z4 = layoutDirection != 1;
                    if (this.f5134c == 2) {
                        z = true;
                    }
                    a(canvas, z4, z);
                } else if (i2 == 2) {
                    if (layoutDirection != 1) {
                        z2 = false;
                    }
                    if (this.f5134c == 2) {
                        z2 = !z2;
                    }
                    b(canvas, z2, false);
                } else if (i2 == 3) {
                    if (layoutDirection == 1) {
                        z = true;
                    }
                    if (this.f5134c == 2) {
                        z = !z;
                    }
                    b(canvas, z, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i6 = this.f5133b;
        boolean z2 = false;
        if (i6 == 0) {
            a(layoutDirection == 1, i2, i3, i4, i5);
        } else if (i6 == 1) {
            a(layoutDirection != 1, i2, i3, i4, i5);
        } else if (i6 == 2) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            a(this.f5134c == 2 ? !z2 : z2, false, i2, i3, i4, i5);
        } else if (i6 == 3) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            a(this.f5134c == 2 ? !z2 : z2, true, i2, i3, i4, i5);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f5133b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.o == null) {
            this.o = new SparseIntArray(getChildCount());
        }
        if (this.p.b(this.o)) {
            this.n = this.p.a(this.o);
        }
        int i4 = this.f5133b;
        if (i4 == 0 || i4 == 1) {
            c(i2, i3);
        } else if (i4 == 2 || i4 == 3) {
            d(i2, i3);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f5133b);
        }
    }

    public void setAlignContent(int i2) {
        if (this.f5137f != i2) {
            this.f5137f = i2;
            requestLayout();
        }
    }

    public void setAlignItems(int i2) {
        if (this.f5136e != i2) {
            this.f5136e = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable != this.f5139h) {
            this.f5139h = drawable;
            if (drawable != null) {
                this.l = drawable.getIntrinsicHeight();
            } else {
                this.l = 0;
            }
            b();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable != this.f5140i) {
            this.f5140i = drawable;
            if (drawable != null) {
                this.m = drawable.getIntrinsicWidth();
            } else {
                this.m = 0;
            }
            b();
            requestLayout();
        }
    }

    public void setFlexDirection(int i2) {
        if (this.f5133b != i2) {
            this.f5133b = i2;
            requestLayout();
        }
    }

    @Override // e.t.a.h.f.k.p.a
    public void setFlexLines(List<b> list) {
        this.q = list;
    }

    public void setFlexWrap(int i2) {
        if (this.f5134c != i2) {
            this.f5134c = i2;
            requestLayout();
        }
    }

    public void setJustifyContent(int i2) {
        if (this.f5135d != i2) {
            this.f5135d = i2;
            requestLayout();
        }
    }

    public void setMaxLine(int i2) {
        if (this.f5138g != i2) {
            this.f5138g = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.j) {
            this.j = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.k) {
            this.k = i2;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int mode = MeasureSpec.getMode(i3);
        int size = MeasureSpec.getSize(i3);
        int mode2 = MeasureSpec.getMode(i4);
        int size2 = MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            i6 = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            i7 = getLargestMainSize();
        } else if (i2 == 2 || i2 == 3) {
            i6 = getLargestMainSize();
            i7 = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + i2);
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < i7) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            } else {
                size = i7;
            }
            i8 = View.resolveSizeAndState(size, i3, i5);
        } else if (mode == 0) {
            i8 = View.resolveSizeAndState(i7, i3, i5);
        } else if (mode == 1073741824) {
            if (size < i7) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            }
            i8 = View.resolveSizeAndState(size, i3, i5);
        } else {
            throw new IllegalStateException("Unknown width mode is set: " + mode);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < i6) {
                i5 = View.combineMeasuredStates(i5, 256);
                i6 = size2;
            }
            i9 = View.resolveSizeAndState(i6, i4, i5);
        } else if (mode2 == 0) {
            i9 = View.resolveSizeAndState(i6, i4, i5);
        } else if (mode2 == 1073741824) {
            if (size2 < i6) {
                i5 = View.combineMeasuredStates(i5, 256);
            }
            i9 = View.resolveSizeAndState(size2, i4, i5);
        } else {
            throw new IllegalStateException("Unknown height mode is set: " + mode2);
        }
        setMeasuredDimension(i8, i9);
    }

    public final void b(Canvas canvas, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.q.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.q.get(i6);
            for (int i7 = 0; i7 < bVar.f13537h; i7++) {
                int i8 = bVar.o + i7;
                View d2 = d(i8);
                if (!(d2 == null || d2.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) d2.getLayoutParams();
                    if (b(i8, i7)) {
                        if (z2) {
                            i5 = d2.getBottom() + ((MarginLayoutParams) layoutParams).bottomMargin;
                        } else {
                            i5 = (d2.getTop() - ((MarginLayoutParams) layoutParams).topMargin) - this.l;
                        }
                        a(canvas, bVar.f13530a, i5, bVar.f13536g);
                    }
                    if (i7 == bVar.f13537h - 1 && (this.j & 4) > 0) {
                        if (z2) {
                            i4 = (d2.getTop() - ((MarginLayoutParams) layoutParams).topMargin) - this.l;
                        } else {
                            i4 = d2.getBottom() + ((MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        a(canvas, bVar.f13530a, i4, bVar.f13536g);
                    }
                }
            }
            if (e(i6)) {
                if (z) {
                    i3 = bVar.f13532c;
                } else {
                    i3 = bVar.f13530a - this.m;
                }
                b(canvas, i3, paddingTop, max);
            }
            if (f(i6) && (this.k & 4) > 0) {
                if (z) {
                    i2 = bVar.f13530a - this.m;
                } else {
                    i2 = bVar.f13532c;
                }
                b(canvas, i2, paddingTop, max);
            }
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5138g = -1;
        this.p = new c(this);
        this.q = new ArrayList();
        this.r = new c.b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FQ_FlexboxLayout, i2, 0);
        this.f5133b = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_flexDirection, 0);
        this.f5134c = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_flexWrap, 0);
        this.f5135d = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_justifyContent, 0);
        this.f5136e = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_alignItems, 4);
        this.f5137f = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_alignContent, 5);
        this.f5138g = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_maxLine, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i3 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDivider, 0);
        if (i3 != 0) {
            this.k = i3;
            this.j = i3;
        }
        int i4 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDividerVertical, 0);
        if (i4 != 0) {
            this.k = i4;
        }
        int i5 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDividerHorizontal, 0);
        if (i5 != 0) {
            this.j = i5;
        }
        obtainStyledAttributes.recycle();
    }

    public final void d(int i2, int i3) {
        this.q.clear();
        this.r.a();
        this.p.b(this.r, i2, i3);
        this.q = this.r.f13544a;
        this.p.a(i2, i3);
        this.p.a(i2, i3, getPaddingLeft() + getPaddingRight());
        this.p.a();
        a(this.f5133b, i2, i3, this.r.f13545b);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof MarginLayoutParams) {
            return new LayoutParams((MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // e.t.a.h.f.k.p.a
    public boolean a() {
        int i2 = this.f5133b;
        return i2 == 0 || i2 == 1;
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends MarginLayoutParams implements FlexItem {
        public static final Creator<LayoutParams> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f5141b;

        /* renamed from: c  reason: collision with root package name */
        public float f5142c;

        /* renamed from: d  reason: collision with root package name */
        public float f5143d;

        /* renamed from: e  reason: collision with root package name */
        public int f5144e;

        /* renamed from: f  reason: collision with root package name */
        public float f5145f;

        /* renamed from: g  reason: collision with root package name */
        public int f5146g;

        /* renamed from: h  reason: collision with root package name */
        public int f5147h;

        /* renamed from: i  reason: collision with root package name */
        public int f5148i;
        public int j;
        public boolean k;

        /* loaded from: classes2.dex */
        public static class a implements Creator<LayoutParams> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams[] newArray(int i2) {
                return new LayoutParams[i2];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5141b = 1;
            this.f5142c = 0.0f;
            this.f5143d = 1.0f;
            this.f5144e = -1;
            this.f5145f = -1.0f;
            this.f5148i = ViewCompat.MEASURED_SIZE_MASK;
            this.j = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FQ_FlexboxLayout_Layout);
            this.f5141b = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_order, 1);
            this.f5142c = obtainStyledAttributes.getFloat(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexGrow, 0.0f);
            this.f5143d = obtainStyledAttributes.getFloat(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexShrink, 1.0f);
            this.f5144e = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_alignSelf, -1);
            this.f5145f = obtainStyledAttributes.getFraction(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f5146g = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_minWidth, 0);
            this.f5147h = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_minHeight, 0);
            this.f5148i = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_maxWidth, ViewCompat.MEASURED_SIZE_MASK);
            this.j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_maxHeight, ViewCompat.MEASURED_SIZE_MASK);
            this.k = obtainStyledAttributes.getBoolean(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_wrapBefore, false);
            obtainStyledAttributes.recycle();
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int a() {
            return this.f5144e;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float b() {
            return this.f5143d;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int c() {
            return this.f5146g;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int d() {
            return ((MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int e() {
            return ((MarginLayoutParams) this).leftMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int f() {
            return ((MarginLayoutParams) this).topMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float g() {
            return this.f5142c;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getHeight() {
            return ((MarginLayoutParams) this).height;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getOrder() {
            return this.f5141b;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getWidth() {
            return ((MarginLayoutParams) this).width;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float h() {
            return this.f5145f;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int i() {
            return ((MarginLayoutParams) this).rightMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int j() {
            return this.f5147h;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public boolean k() {
            return this.k;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int l() {
            return this.j;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int m() {
            return this.f5148i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f5141b);
            parcel.writeFloat(this.f5142c);
            parcel.writeFloat(this.f5143d);
            parcel.writeInt(this.f5144e);
            parcel.writeFloat(this.f5145f);
            parcel.writeInt(this.f5146g);
            parcel.writeInt(this.f5147h);
            parcel.writeInt(this.f5148i);
            parcel.writeInt(this.j);
            parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
            parcel.writeInt(((MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((MarginLayoutParams) this).topMargin);
            parcel.writeInt(((MarginLayoutParams) this).height);
            parcel.writeInt(((MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((MarginLayoutParams) layoutParams);
            this.f5141b = 1;
            this.f5142c = 0.0f;
            this.f5143d = 1.0f;
            this.f5144e = -1;
            this.f5145f = -1.0f;
            this.f5148i = ViewCompat.MEASURED_SIZE_MASK;
            this.j = ViewCompat.MEASURED_SIZE_MASK;
            this.f5141b = layoutParams.f5141b;
            this.f5142c = layoutParams.f5142c;
            this.f5143d = layoutParams.f5143d;
            this.f5144e = layoutParams.f5144e;
            this.f5145f = layoutParams.f5145f;
            this.f5146g = layoutParams.f5146g;
            this.f5147h = layoutParams.f5147h;
            this.f5148i = layoutParams.f5148i;
            this.j = layoutParams.j;
            this.k = layoutParams.k;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5141b = 1;
            this.f5142c = 0.0f;
            this.f5143d = 1.0f;
            this.f5144e = -1;
            this.f5145f = -1.0f;
            this.f5148i = ViewCompat.MEASURED_SIZE_MASK;
            this.j = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5141b = 1;
            this.f5142c = 0.0f;
            this.f5143d = 1.0f;
            this.f5144e = -1;
            this.f5145f = -1.0f;
            this.f5148i = ViewCompat.MEASURED_SIZE_MASK;
            this.j = ViewCompat.MEASURED_SIZE_MASK;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f5141b = 1;
            this.f5142c = 0.0f;
            this.f5143d = 1.0f;
            this.f5144e = -1;
            this.f5145f = -1.0f;
            this.f5148i = ViewCompat.MEASURED_SIZE_MASK;
            this.j = ViewCompat.MEASURED_SIZE_MASK;
            this.f5141b = parcel.readInt();
            this.f5142c = parcel.readFloat();
            this.f5143d = parcel.readFloat();
            this.f5144e = parcel.readInt();
            this.f5145f = parcel.readFloat();
            this.f5146g = parcel.readInt();
            this.f5147h = parcel.readInt();
            this.f5148i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readByte() != 0 ? true : z;
            ((MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((MarginLayoutParams) this).topMargin = parcel.readInt();
            ((MarginLayoutParams) this).height = parcel.readInt();
            ((MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayout.a(boolean, int, int, int, int):void");
    }

    public final void b(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.f5140i;
        if (drawable != null) {
            drawable.setBounds(i2, i3, this.m + i2, i4 + i3);
            this.f5140i.draw(canvas);
        }
    }

    public final boolean c(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.q.get(i3).c() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // e.t.a.h.f.k.p.a
    public int b(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    public final void b() {
        if (this.f5139h == null && this.f5140i == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    public final boolean b(int i2, int i3) {
        return a(i2, i3) ? a() ? (this.k & 1) != 0 : (this.j & 1) != 0 : a() ? (this.k & 2) != 0 : (this.j & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayout.a(boolean, boolean, int, int, int, int):void");
    }

    public final void a(Canvas canvas, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.q.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.q.get(i6);
            for (int i7 = 0; i7 < bVar.f13537h; i7++) {
                int i8 = bVar.o + i7;
                View d2 = d(i8);
                if (!(d2 == null || d2.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) d2.getLayoutParams();
                    if (b(i8, i7)) {
                        if (z) {
                            i5 = d2.getRight() + ((MarginLayoutParams) layoutParams).rightMargin;
                        } else {
                            i5 = (d2.getLeft() - ((MarginLayoutParams) layoutParams).leftMargin) - this.m;
                        }
                        b(canvas, i5, bVar.f13531b, bVar.f13536g);
                    }
                    if (i7 == bVar.f13537h - 1 && (this.k & 4) > 0) {
                        if (z) {
                            i4 = (d2.getLeft() - ((MarginLayoutParams) layoutParams).leftMargin) - this.m;
                        } else {
                            i4 = d2.getRight() + ((MarginLayoutParams) layoutParams).rightMargin;
                        }
                        b(canvas, i4, bVar.f13531b, bVar.f13536g);
                    }
                }
            }
            if (e(i6)) {
                if (z2) {
                    i3 = bVar.f13533d;
                } else {
                    i3 = bVar.f13531b - this.l;
                }
                a(canvas, paddingLeft, i3, max);
            }
            if (f(i6) && (this.j & 4) > 0) {
                if (z2) {
                    i2 = bVar.f13531b - this.l;
                } else {
                    i2 = bVar.f13533d;
                }
                a(canvas, paddingLeft, i2, max);
            }
        }
    }

    public final void a(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.f5139h;
        if (drawable != null) {
            drawable.setBounds(i2, i3, i4 + i2, this.l + i3);
            this.f5139h.draw(canvas);
        }
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(View view, int i2, int i3) {
        int i4;
        int i5 = 0;
        if (a()) {
            if (b(i2, i3)) {
                i5 = 0 + this.m;
            }
            if ((this.k & 4) <= 0) {
                return i5;
            }
            i4 = this.m;
        } else {
            if (b(i2, i3)) {
                i5 = 0 + this.l;
            }
            if ((this.j & 4) <= 0) {
                return i5;
            }
            i4 = this.l;
        }
        return i5 + i4;
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(b bVar) {
        if (a()) {
            if ((this.k & 4) > 0) {
                int i2 = bVar.f13534e;
                int i3 = this.m;
                bVar.f13534e = i2 + i3;
                bVar.f13535f += i3;
            }
        } else if ((this.j & 4) > 0) {
            int i4 = bVar.f13534e;
            int i5 = this.l;
            bVar.f13534e = i4 + i5;
            bVar.f13535f += i5;
        }
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(View view, int i2, int i3, b bVar) {
        if (!b(i2, i3)) {
            return;
        }
        if (a()) {
            int i4 = bVar.f13534e;
            int i5 = this.m;
            bVar.f13534e = i4 + i5;
            bVar.f13535f += i5;
            return;
        }
        int i6 = bVar.f13534e;
        int i7 = this.l;
        bVar.f13534e = i6 + i7;
        bVar.f13535f += i7;
    }

    public final boolean a(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View d2 = d(i2 - i4);
            if (!(d2 == null || d2.getVisibility() == 8)) {
                return false;
            }
        }
        return true;
    }
}

package com.slzhibo.library.ui.view.widget.tagview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.support.annotation.DrawableRes;
import android.support.v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.tagview.ColorFactory;
import com.slzhibo.library.ui.view.widget.tagview.TagView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class TagContainerLayout extends ViewGroup {
    public List<String> A;
    public int B;
    public boolean C;
    public int D;
    public float E;
    public TagView.c F;
    public boolean G;
    public Paint H;
    public RectF I;
    public ViewDragHelper J;
    public List<View> K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public float R;
    public float S;
    public int T;
    public float U;
    public int V;

    /* renamed from: b  reason: collision with root package name */
    public int f5678b;

    /* renamed from: c  reason: collision with root package name */
    public List<int[]> f5679c;

    /* renamed from: d  reason: collision with root package name */
    public int f5680d;

    /* renamed from: e  reason: collision with root package name */
    public float f5681e;

    /* renamed from: f  reason: collision with root package name */
    public float f5682f;

    /* renamed from: g  reason: collision with root package name */
    public float f5683g;

    /* renamed from: h  reason: collision with root package name */
    public int f5684h;

    /* renamed from: i  reason: collision with root package name */
    public int f5685i;
    public int j;
    public int k;
    public int l;
    public int m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public Typeface x;
    public boolean y;
    public boolean z;

    /* loaded from: classes2.dex */
    public class b extends ViewDragHelper.Callback {
        public b() {
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i2, int i3) {
            int paddingLeft = TagContainerLayout.this.getPaddingLeft();
            return Math.min(Math.max(i2, paddingLeft), (TagContainerLayout.this.getWidth() - view.getWidth()) - TagContainerLayout.this.getPaddingRight());
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i2, int i3) {
            int paddingTop = TagContainerLayout.this.getPaddingTop();
            return Math.min(Math.max(i2, paddingTop), (TagContainerLayout.this.getHeight() - view.getHeight()) - TagContainerLayout.this.getPaddingBottom());
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredWidth() - view.getMeasuredWidth();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredHeight() - view.getMeasuredHeight();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i2) {
            super.onViewDragStateChanged(i2);
            TagContainerLayout.this.D = i2;
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f2, float f3) {
            super.onViewReleased(view, f2, f3);
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(false);
            int[] a2 = TagContainerLayout.this.a(view);
            TagContainerLayout.this.a(view, TagContainerLayout.this.a(a2[0], a2[1]), ((Integer) view.getTag()).intValue());
            TagContainerLayout.this.J.settleCapturedViewAt(a2[0], a2[1]);
            TagContainerLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i2) {
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(true);
            return TagContainerLayout.this.C;
        }
    }

    public TagContainerLayout(Context context) {
        this(context, null);
    }

    public final void c() {
        if (this.A != null) {
            e();
            if (this.A.size() != 0) {
                for (int i2 = 0; i2 < this.A.size(); i2++) {
                    b(this.A.get(i2), this.K.size());
                }
                postInvalidate();
                return;
            }
            return;
        }
        throw new RuntimeException("NullPointer exception!");
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.J.continueSettling(true)) {
            requestLayout();
        }
    }

    public final int[] d() {
        int i2 = this.M;
        if (i2 == 0) {
            return ColorFactory.a();
        }
        if (i2 == 2) {
            return ColorFactory.a(ColorFactory.PURE_COLOR.TEAL);
        }
        return i2 == 1 ? ColorFactory.a(ColorFactory.PURE_COLOR.CYAN) : new int[]{this.u, this.t, this.w, this.v};
    }

    public void e() {
        this.K.clear();
        removeAllViews();
        postInvalidate();
    }

    public int getBackgroundColor() {
        return this.j;
    }

    public int getBorderColor() {
        return this.f5685i;
    }

    public float getBorderRadius() {
        return this.f5682f;
    }

    public float getBorderWidth() {
        return this.f5681e;
    }

    public float getCrossAreaPadding() {
        return this.S;
    }

    public float getCrossAreaWidth() {
        return this.R;
    }

    public int getCrossColor() {
        return this.T;
    }

    public float getCrossLineWidth() {
        return this.U;
    }

    public int getDefaultImageDrawableID() {
        return this.B;
    }

    public boolean getDragEnable() {
        return this.C;
    }

    public int getGravity() {
        return this.k;
    }

    public int getHorizontalInterval() {
        return this.f5680d;
    }

    public boolean getIsTagViewClickable() {
        return this.y;
    }

    public boolean getIsTagViewSelectable() {
        return this.z;
    }

    public int getMaxLines() {
        return this.l;
    }

    public int getRippleAlpha() {
        return this.P;
    }

    public int getRippleColor() {
        return this.O;
    }

    public int getRippleDuration() {
        return this.N;
    }

    public List<Integer> getSelectedTagViewPositions() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.K.size(); i2++) {
            if (((TagView) this.K.get(i2)).getIsViewSelected()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public List<String> getSelectedTagViewText() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.K.size(); i2++) {
            TagView tagView = (TagView) this.K.get(i2);
            if (tagView.getIsViewSelected()) {
                arrayList.add(tagView.getText());
            }
        }
        return arrayList;
    }

    public float getSensitivity() {
        return this.f5683g;
    }

    public int getTagBackgroundColor() {
        return this.u;
    }

    public int getTagBackgroundResource() {
        return this.V;
    }

    public float getTagBdDistance() {
        return this.E;
    }

    public int getTagBorderColor() {
        return this.t;
    }

    public float getTagBorderRadius() {
        return this.o;
    }

    public float getTagBorderWidth() {
        return this.n;
    }

    public int getTagHorizontalPadding() {
        return this.r;
    }

    public int getTagMaxLength() {
        return this.m;
    }

    public int getTagTextColor() {
        return this.w;
    }

    public int getTagTextDirection() {
        return this.q;
    }

    public float getTagTextSize() {
        return this.p;
    }

    public Typeface getTagTypeface() {
        return this.x;
    }

    public int getTagVerticalPadding() {
        return this.s;
    }

    public int getTagViewState() {
        return this.D;
    }

    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.K) {
            if (view instanceof TagView) {
                arrayList.add(((TagView) view).getText());
            }
        }
        return arrayList;
    }

    public int getTheme() {
        return this.M;
    }

    public int getVerticalInterval() {
        return this.f5678b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.H.setStyle(Paint.Style.FILL);
        this.H.setColor(this.j);
        RectF rectF = this.I;
        float f2 = this.f5682f;
        canvas.drawRoundRect(rectF, f2, f2, this.H);
        this.H.setStyle(Paint.Style.STROKE);
        this.H.setStrokeWidth(this.f5681e);
        this.H.setColor(this.f5685i);
        RectF rectF2 = this.I;
        float f3 = this.f5682f;
        canvas.drawRoundRect(rectF2, f3, f3, this.H);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.J.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredWidth2 = getMeasuredWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingLeft = getPaddingLeft();
            this.L = new int[childCount * 2];
            int i6 = paddingTop;
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int i9 = this.k;
                    if (i9 == 5) {
                        if (measuredWidth2 - measuredWidth3 < getPaddingLeft()) {
                            measuredWidth2 = getMeasuredWidth() - getPaddingRight();
                            i6 += this.f5684h + this.f5678b;
                        }
                        int[] iArr = this.L;
                        int i10 = i8 * 2;
                        iArr[i10] = measuredWidth2 - measuredWidth3;
                        iArr[i10 + 1] = i6;
                        measuredWidth2 -= measuredWidth3 + this.f5680d;
                    } else if (i9 == 17) {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            int i11 = i8 - 1;
                            int measuredWidth4 = ((getMeasuredWidth() - this.L[i11 * 2]) - getChildAt(i11).getMeasuredWidth()) - getPaddingRight();
                            while (i7 < i8) {
                                int[] iArr2 = this.L;
                                int i12 = i7 * 2;
                                iArr2[i12] = iArr2[i12] + (measuredWidth4 / 2);
                                i7++;
                            }
                            paddingLeft = getPaddingLeft();
                            i6 += this.f5684h + this.f5678b;
                            i7 = i8;
                        }
                        int[] iArr3 = this.L;
                        int i13 = i8 * 2;
                        iArr3[i13] = paddingLeft;
                        iArr3[i13 + 1] = i6;
                        paddingLeft += measuredWidth3 + this.f5680d;
                        if (i8 == childCount - 1) {
                            int measuredWidth5 = ((getMeasuredWidth() - this.L[i13]) - childAt.getMeasuredWidth()) - getPaddingRight();
                            for (int i14 = i7; i14 < childCount; i14++) {
                                int[] iArr4 = this.L;
                                int i15 = i14 * 2;
                                iArr4[i15] = iArr4[i15] + (measuredWidth5 / 2);
                            }
                        }
                    } else {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            paddingLeft = getPaddingLeft();
                            i6 += this.f5684h + this.f5678b;
                        }
                        int[] iArr5 = this.L;
                        int i16 = i8 * 2;
                        iArr5[i16] = paddingLeft;
                        iArr5[i16 + 1] = i6;
                        paddingLeft += measuredWidth3 + this.f5680d;
                    }
                }
            }
            for (int i17 = 0; i17 < this.L.length / 2; i17++) {
                View childAt2 = getChildAt(i17);
                int[] iArr6 = this.L;
                int i18 = i17 * 2;
                int i19 = i18 + 1;
                childAt2.layout(iArr6[i18], iArr6[i19], iArr6[i18] + childAt2.getMeasuredWidth(), this.L[i19] + this.f5684h);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        measureChildren(i2, i3);
        int childCount = getChildCount();
        int a2 = childCount == 0 ? 0 : a(childCount);
        int size = MeasureSpec.getSize(i2);
        int size2 = MeasureSpec.getSize(i3);
        int mode = MeasureSpec.getMode(i3);
        if (childCount == 0) {
            setMeasuredDimension(0, 0);
        } else if (mode == Integer.MIN_VALUE || mode == 0) {
            int i4 = this.f5678b;
            setMeasuredDimension(size, (((this.f5684h + i4) * a2) - i4) + getPaddingTop() + getPaddingBottom());
        } else {
            setMeasuredDimension(size, size2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.I.set(0.0f, 0.0f, i2, i3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.J.processTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.j = i2;
    }

    public void setBorderColor(int i2) {
        this.f5685i = i2;
    }

    public void setBorderRadius(float f2) {
        this.f5682f = f2;
    }

    public void setBorderWidth(float f2) {
        this.f5681e = f2;
    }

    public void setCrossAreaPadding(float f2) {
        this.S = f2;
    }

    public void setCrossAreaWidth(float f2) {
        this.R = f2;
    }

    public void setCrossColor(int i2) {
        this.T = i2;
    }

    public void setCrossLineWidth(float f2) {
        this.U = f2;
    }

    public void setDefaultImageDrawableID(int i2) {
        this.B = i2;
    }

    public void setDragEnable(boolean z) {
        this.C = z;
    }

    public void setEnableCross(boolean z) {
        this.Q = z;
    }

    public void setGravity(int i2) {
        this.k = i2;
    }

    public void setHorizontalInterval(float f2) {
        this.f5680d = (int) e.t.a.h.f.k.c0.a.a(getContext(), f2);
        postInvalidate();
    }

    public void setIsTagViewClickable(boolean z) {
        this.y = z;
    }

    public void setIsTagViewSelectable(boolean z) {
        this.z = z;
    }

    public void setMaxLines(int i2) {
        this.l = i2;
        postInvalidate();
    }

    public void setOnTagClickListener(TagView.c cVar) {
        this.F = cVar;
        b();
    }

    public void setRippleAlpha(int i2) {
        this.P = i2;
    }

    public void setRippleColor(int i2) {
        this.O = i2;
    }

    public void setRippleDuration(int i2) {
        this.N = i2;
    }

    public void setSensitivity(float f2) {
        this.f5683g = f2;
    }

    public void setTagBackgroundColor(int i2) {
        this.u = i2;
    }

    public void setTagBackgroundResource(@DrawableRes int i2) {
        this.V = i2;
    }

    public void setTagBdDistance(float f2) {
        this.E = e.t.a.h.f.k.c0.a.a(getContext(), f2);
    }

    public void setTagBorderColor(int i2) {
        this.t = i2;
    }

    public void setTagBorderRadius(float f2) {
        this.o = f2;
    }

    public void setTagBorderWidth(float f2) {
        this.n = f2;
    }

    public void setTagHorizontalPadding(int i2) {
        int a2 = a();
        if (i2 < a2) {
            i2 = a2;
        }
        this.r = i2;
    }

    public void setTagMaxLength(int i2) {
        if (i2 < 3) {
            i2 = 3;
        }
        this.m = i2;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.G = z;
    }

    public void setTagTextColor(int i2) {
        this.w = i2;
    }

    public void setTagTextDirection(int i2) {
        this.q = i2;
    }

    public void setTagTextSize(float f2) {
        this.p = f2;
    }

    public void setTagTypeface(Typeface typeface) {
        this.x = typeface;
    }

    public void setTagVerticalPadding(int i2) {
        int a2 = a();
        if (i2 < a2) {
            i2 = a2;
        }
        this.s = i2;
    }

    public void setTags(List<String> list) {
        this.A = list;
        c();
    }

    public void setTheme(int i2) {
        this.M = i2;
    }

    public void setVerticalInterval(float f2) {
        this.f5678b = (int) e.t.a.h.f.k.c0.a.a(getContext(), f2);
        postInvalidate();
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b(String str, int i2) {
        TagView tagView;
        if (i2 < 0 || i2 > this.K.size()) {
            throw new RuntimeException("Illegal position!");
        }
        if (this.B != -1) {
            tagView = new TagView(getContext(), str, this.B);
        } else {
            tagView = new TagView(getContext(), str);
        }
        a(tagView, i2);
        this.K.add(i2, tagView);
        if (i2 < this.K.size()) {
            for (int i3 = i2; i3 < this.K.size(); i3++) {
                this.K.get(i3).setTag(Integer.valueOf(i3));
            }
        } else {
            tagView.setTag(Integer.valueOf(i2));
        }
        addView(tagView, i2);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5681e = 0.5f;
        this.f5682f = 10.0f;
        this.f5683g = 1.0f;
        this.f5685i = Color.parseColor("#22FF0000");
        this.j = Color.parseColor("#11FF0000");
        this.k = 3;
        this.l = 0;
        this.m = 23;
        this.n = 0.5f;
        this.o = 15.0f;
        this.p = 14.0f;
        this.q = 3;
        this.r = 10;
        this.s = 8;
        this.t = Color.parseColor("#88F44336");
        this.u = Color.parseColor("#33F44336");
        this.v = Color.parseColor("#33FF7669");
        this.w = Color.parseColor("#FF666666");
        this.x = Typeface.DEFAULT;
        this.B = -1;
        this.D = 0;
        this.E = 2.75f;
        this.G = false;
        this.M = 1;
        this.N = 1000;
        this.P = 128;
        this.Q = false;
        this.R = 0.0f;
        this.S = 10.0f;
        this.T = -16777216;
        this.U = 1.0f;
        a(context, attributeSet, i2);
    }

    public void setTags(List<String> list, List<int[]> list2) {
        this.A = list;
        this.f5679c = list2;
        c();
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AndroidTagView, i2, 0);
        this.f5678b = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_vertical_interval, e.t.a.h.f.k.c0.a.a(context, 5.0f));
        this.f5680d = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_horizontal_interval, e.t.a.h.f.k.c0.a.a(context, 5.0f));
        this.f5681e = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_container_border_width, e.t.a.h.f.k.c0.a.a(context, this.f5681e));
        this.f5682f = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_container_border_radius, e.t.a.h.f.k.c0.a.a(context, this.f5682f));
        this.E = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_bd_distance, e.t.a.h.f.k.c0.a.a(context, this.E));
        this.f5685i = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_container_border_color, this.f5685i);
        this.j = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_container_background_color, this.j);
        this.C = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_container_enable_drag, false);
        this.f5683g = obtainStyledAttributes.getFloat(R$styleable.AndroidTagView_container_drag_sensitivity, this.f5683g);
        this.k = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_container_gravity, this.k);
        this.l = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_container_max_lines, this.l);
        this.m = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_max_length, this.m);
        this.M = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_theme, this.M);
        this.n = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_border_width, e.t.a.h.f.k.c0.a.a(context, this.n));
        this.o = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_corner_radius, e.t.a.h.f.k.c0.a.a(context, this.o));
        this.r = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_horizontal_padding, e.t.a.h.f.k.c0.a.a(context, this.r));
        this.s = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_vertical_padding, e.t.a.h.f.k.c0.a.a(context, this.s));
        this.p = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_text_size, e.t.a.h.f.k.c0.a.b(context, this.p));
        this.t = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_border_color, this.t);
        this.u = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_background_color, this.u);
        this.w = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_text_color, this.w);
        this.q = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_text_direction, this.q);
        this.y = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_clickable, false);
        this.z = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_selectable, false);
        this.O = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_ripple_color, Color.parseColor("#EEEEEE"));
        this.P = obtainStyledAttributes.getInteger(R$styleable.AndroidTagView_tag_ripple_alpha, this.P);
        this.N = obtainStyledAttributes.getInteger(R$styleable.AndroidTagView_tag_ripple_duration, this.N);
        this.Q = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_enable_cross, this.Q);
        this.R = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_width, e.t.a.h.f.k.c0.a.a(context, this.R));
        this.S = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_area_padding, e.t.a.h.f.k.c0.a.a(context, this.S));
        this.T = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_cross_color, this.T);
        this.U = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_line_width, e.t.a.h.f.k.c0.a.a(context, this.U));
        this.G = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_support_letters_rlt, this.G);
        this.V = obtainStyledAttributes.getResourceId(R$styleable.AndroidTagView_tag_background, this.V);
        obtainStyledAttributes.recycle();
        this.H = new Paint(1);
        this.I = new RectF();
        this.K = new ArrayList();
        this.J = ViewDragHelper.create(this, this.f5683g, new b());
        setWillNotDraw(false);
        setTagMaxLength(this.m);
        setTagHorizontalPadding(this.r);
        setTagVerticalPadding(this.s);
        if (isInEditMode()) {
            a("sample tag");
        }
    }

    public void setTags(String... strArr) {
        this.A = Arrays.asList(strArr);
        c();
    }

    public final void b() {
        Iterator<View> it = this.K.iterator();
        while (it.hasNext()) {
            ((TagView) it.next()).setOnTagClickListener(this.F);
        }
    }

    public final int a(int i2) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i3 = 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth2 = childAt.getMeasuredWidth() + this.f5680d;
            int measuredHeight = childAt.getMeasuredHeight();
            if (i5 != 0) {
                measuredHeight = Math.min(this.f5684h, measuredHeight);
            }
            this.f5684h = measuredHeight;
            i4 += measuredWidth2;
            if (i4 - this.f5680d > measuredWidth) {
                i3++;
                i4 = measuredWidth2;
            }
        }
        int i6 = this.l;
        return i6 <= 0 ? i3 : i6;
    }

    public final void a(TagView tagView, int i2) {
        int[] iArr;
        List<int[]> list = this.f5679c;
        if (list == null || list.size() <= 0) {
            iArr = d();
        } else if (this.f5679c.size() != this.A.size() || this.f5679c.get(i2).length < 4) {
            throw new RuntimeException("Illegal color list!");
        } else {
            iArr = this.f5679c.get(i2);
        }
        tagView.setTagBackgroundColor(iArr[0]);
        tagView.setTagBorderColor(iArr[1]);
        tagView.setTagTextColor(iArr[2]);
        tagView.setTagSelectedBackgroundColor(iArr[3]);
        tagView.setTagMaxLength(this.m);
        tagView.setTextDirection(this.q);
        tagView.setTypeface(this.x);
        tagView.setBorderWidth(this.n);
        tagView.setBorderRadius(this.o);
        tagView.setTextSize(this.p);
        tagView.setHorizontalPadding(this.r);
        tagView.setVerticalPadding(this.s);
        tagView.setIsViewClickable(this.y);
        tagView.setIsViewSelectable(this.z);
        tagView.setBdDistance(this.E);
        tagView.setOnTagClickListener(this.F);
        tagView.setRippleAlpha(this.P);
        tagView.setRippleColor(this.O);
        tagView.setRippleDuration(this.N);
        tagView.setEnableCross(this.Q);
        tagView.setCrossAreaWidth(this.R);
        tagView.setCrossAreaPadding(this.S);
        tagView.setCrossColor(this.T);
        tagView.setCrossLineWidth(this.U);
        tagView.setTagSupportLettersRTL(this.G);
        tagView.setBackgroundResource(this.V);
    }

    public final int[] a(View view) {
        int left = view.getLeft();
        int top = view.getTop();
        int i2 = this.L[((Integer) view.getTag()).intValue() * 2];
        int i3 = this.L[(((Integer) view.getTag()).intValue() * 2) + 1];
        int abs = Math.abs(top - i3);
        int i4 = i3;
        int i5 = 0;
        while (true) {
            int[] iArr = this.L;
            if (i5 >= iArr.length / 2) {
                break;
            }
            int i6 = (i5 * 2) + 1;
            if (Math.abs(top - iArr[i6]) < abs) {
                int[] iArr2 = this.L;
                i4 = iArr2[i6];
                abs = Math.abs(top - iArr2[i6]);
            }
            i5++;
        }
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr3 = this.L;
            if (i7 >= iArr3.length / 2) {
                return new int[]{i2, i4};
            }
            int i10 = i7 * 2;
            if (iArr3[i10 + 1] == i4) {
                if (i8 == 0) {
                    i2 = iArr3[i10];
                    i9 = Math.abs(left - i2);
                } else if (Math.abs(left - iArr3[i10]) < i9) {
                    i2 = this.L[i10];
                    i9 = Math.abs(left - i2);
                }
                i8++;
            }
            i7++;
        }
    }

    public final int a(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.L;
            if (i4 >= iArr.length / 2) {
                return i5;
            }
            int i6 = i4 * 2;
            if (i2 == iArr[i6] && i3 == iArr[i6 + 1]) {
                i5 = i4;
            }
            i4++;
        }
    }

    public final void a(View view, int i2, int i3) {
        this.K.remove(i3);
        this.K.add(i2, view);
        for (View view2 : this.K) {
            view2.setTag(Integer.valueOf(this.K.indexOf(view2)));
        }
        removeViewAt(i3);
        addView(view, i2);
    }

    public final int a() {
        return (int) Math.ceil(this.n);
    }

    public void a(String str) {
        a(str, this.K.size());
    }

    public void a(String str, int i2) {
        b(str, i2);
        postInvalidate();
    }
}

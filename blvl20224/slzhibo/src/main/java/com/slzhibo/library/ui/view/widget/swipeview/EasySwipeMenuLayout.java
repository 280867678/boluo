package com.slzhibo.library.ui.view.widget.swipeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$styleable;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class EasySwipeMenuLayout extends ViewGroup {
    public static EasySwipeMenuLayout t;
    public static State u;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<View> f5667b;

    /* renamed from: c  reason: collision with root package name */
    public int f5668c;

    /* renamed from: d  reason: collision with root package name */
    public int f5669d;

    /* renamed from: e  reason: collision with root package name */
    public int f5670e;

    /* renamed from: f  reason: collision with root package name */
    public View f5671f;

    /* renamed from: g  reason: collision with root package name */
    public View f5672g;

    /* renamed from: h  reason: collision with root package name */
    public View f5673h;

    /* renamed from: i  reason: collision with root package name */
    public MarginLayoutParams f5674i;
    public boolean j;
    public PointF k;
    public PointF l;
    public float m;
    public boolean n;
    public boolean o;
    public int p;
    public Scroller q;
    public float r;
    public State s;

    public EasySwipeMenuLayout(Context context) {
        this(context, null);
    }

    public static State getStateCache() {
        return u;
    }

    public static EasySwipeMenuLayout getViewCache() {
        return t;
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        this.p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.q = new Scroller(context);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.EasySwipeMenuLayout, i2, 0);
        try {
            try {
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i3 = 0; i3 < indexCount; i3++) {
                    int index = obtainStyledAttributes.getIndex(i3);
                    if (index == R$styleable.EasySwipeMenuLayout_leftMenuView) {
                        this.f5668c = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_leftMenuView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_rightMenuView) {
                        this.f5669d = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_rightMenuView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_contentView) {
                        this.f5670e = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_contentView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_canLeftSwipe) {
                        this.n = obtainStyledAttributes.getBoolean(R$styleable.EasySwipeMenuLayout_canLeftSwipe, true);
                    } else if (index == R$styleable.EasySwipeMenuLayout_canRightSwipe) {
                        this.o = obtainStyledAttributes.getBoolean(R$styleable.EasySwipeMenuLayout_canRightSwipe, true);
                    } else if (index == R$styleable.EasySwipeMenuLayout_fraction) {
                        this.m = obtainStyledAttributes.getFloat(R$styleable.EasySwipeMenuLayout_fraction, 0.5f);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.q.computeScrollOffset()) {
            scrollTo(this.q.getCurrX(), this.q.getCurrY());
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
        if (r0 != 3) goto L_0x0138;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.swipeview.EasySwipeMenuLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    public float getFraction() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EasySwipeMenuLayout easySwipeMenuLayout = t;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.a(u);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        EasySwipeMenuLayout easySwipeMenuLayout = t;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.a(State.CLOSE);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r0 != 3) goto L_0x0029;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            if (r0 == 0) goto L_0x0029
            r1 = 1
            if (r0 == r1) goto L_0x001e
            r2 = 2
            if (r0 == r2) goto L_0x0010
            r2 = 3
            if (r0 == r2) goto L_0x001e
            goto L_0x0029
        L_0x0010:
            float r0 = r3.r
            float r0 = java.lang.Math.abs(r0)
            int r2 = r3.p
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0029
            return r1
        L_0x001e:
            boolean r0 = r3.j
            if (r0 == 0) goto L_0x0029
            r4 = 0
            r3.j = r4
            r4 = 0
            r3.r = r4
            return r1
        L_0x0029:
            boolean r4 = super.onInterceptTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.swipeview.EasySwipeMenuLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft() + 0;
        getPaddingLeft();
        int paddingTop = getPaddingTop() + 0;
        getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (this.f5671f == null && childAt.getId() == this.f5668c) {
                this.f5671f = childAt;
                this.f5671f.setClickable(true);
            } else if (this.f5672g == null && childAt.getId() == this.f5669d) {
                this.f5672g = childAt;
                this.f5672g.setClickable(true);
            } else if (this.f5673h == null && childAt.getId() == this.f5670e) {
                this.f5673h = childAt;
                this.f5673h.setClickable(true);
            }
        }
        View view = this.f5673h;
        if (view != null) {
            this.f5674i = (MarginLayoutParams) view.getLayoutParams();
            MarginLayoutParams marginLayoutParams = this.f5674i;
            int i7 = marginLayoutParams.topMargin + paddingTop;
            int i8 = marginLayoutParams.leftMargin;
            this.f5673h.layout(paddingLeft + i8, i7, paddingLeft + i8 + this.f5673h.getMeasuredWidth(), this.f5673h.getMeasuredHeight() + i7);
        }
        View view2 = this.f5671f;
        if (view2 != null) {
            MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view2.getLayoutParams();
            int i9 = marginLayoutParams2.topMargin + paddingTop;
            int i10 = marginLayoutParams2.rightMargin;
            this.f5671f.layout((0 - this.f5671f.getMeasuredWidth()) + marginLayoutParams2.leftMargin + i10, i9, 0 - i10, this.f5671f.getMeasuredHeight() + i9);
        }
        View view3 = this.f5672g;
        if (view3 != null) {
            MarginLayoutParams marginLayoutParams3 = (MarginLayoutParams) view3.getLayoutParams();
            int i11 = paddingTop + marginLayoutParams3.topMargin;
            int right = this.f5673h.getRight() + this.f5674i.rightMargin + marginLayoutParams3.leftMargin;
            this.f5672g.layout(right, i11, this.f5672g.getMeasuredWidth() + right, this.f5672g.getMeasuredHeight() + i11);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        super.onMeasure(i2, i3);
        setClickable(true);
        int childCount = getChildCount();
        boolean z = (MeasureSpec.getMode(i2) == 1073741824 && MeasureSpec.getMode(i3) == 1073741824) ? false : true;
        this.f5667b.clear();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i2, 0, i3, 0);
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                int max = Math.max(i7, childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                int max2 = Math.max(i8, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                i6 = ViewGroup.combineMeasuredStates(i6, childAt.getMeasuredState());
                if (z && (marginLayoutParams.width == -1 || marginLayoutParams.height == -1)) {
                    this.f5667b.add(childAt);
                }
                i7 = max;
                i8 = max2;
            }
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i7, getSuggestedMinimumWidth()), i2, i6), ViewGroup.resolveSizeAndState(Math.max(i8, getSuggestedMinimumHeight()), i3, i6 << 16));
        int size = this.f5667b.size();
        if (size > 1) {
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f5667b.get(i10);
                MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view.getLayoutParams();
                if (marginLayoutParams2.width == -1) {
                    i4 = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin), AntiCollisionHashMap.MAXIMUM_CAPACITY);
                } else {
                    i4 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width);
                }
                if (marginLayoutParams2.height == -1) {
                    i5 = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin), AntiCollisionHashMap.MAXIMUM_CAPACITY);
                } else {
                    i5 = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, marginLayoutParams2.height);
                }
                view.measure(i4, i5);
            }
        }
    }

    public void setCanLeftSwipe(boolean z) {
        this.n = z;
    }

    public void setCanRightSwipe(boolean z) {
        this.o = z;
    }

    public void setFraction(float f2) {
        this.m = f2;
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5667b = new ArrayList<>(1);
        this.m = 0.3f;
        this.n = true;
        this.o = true;
        a(context, attributeSet, i2);
    }

    public final void a(State state) {
        if (state == State.LEFTOPEN) {
            this.q.startScroll(getScrollX(), 0, this.f5671f.getLeft() - getScrollX(), 0);
            t = this;
            u = state;
        } else if (state == State.RIGHTOPEN) {
            t = this;
            this.q.startScroll(getScrollX(), 0, ((this.f5672g.getRight() - this.f5673h.getRight()) - this.f5674i.rightMargin) - getScrollX(), 0);
            u = state;
        } else {
            this.q.startScroll(getScrollX(), 0, -getScrollX(), 0);
            t = null;
            u = null;
        }
        invalidate();
    }

    public final State a(int i2) {
        View view;
        View view2;
        if (this.p >= Math.abs(this.r)) {
            return u;
        }
        Log.i("EasySwipeMenuLayout", ">>>finalyDistanceX:" + this.r);
        float f2 = this.r;
        if (f2 < 0.0f) {
            if (getScrollX() < 0 && (view2 = this.f5671f) != null && Math.abs(view2.getWidth() * this.m) < Math.abs(getScrollX())) {
                return State.LEFTOPEN;
            }
            if (getScrollX() > 0 && this.f5672g != null) {
                return State.CLOSE;
            }
        } else if (f2 > 0.0f) {
            if (getScrollX() > 0 && (view = this.f5672g) != null && Math.abs(view.getWidth() * this.m) < Math.abs(getScrollX())) {
                return State.RIGHTOPEN;
            }
            if (getScrollX() < 0 && this.f5671f != null) {
                return State.CLOSE;
            }
        }
        return State.CLOSE;
    }
}

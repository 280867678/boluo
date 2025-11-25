package com.slzhibo.library.ui.view.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.ParcelableCompat;
import android.support.v4.os.ParcelableCompatCreatorCallbacks;
import android.support.v4.view.AccessibilityDelegateCompat;
import android.support.v4.view.MotionEventCompat;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.VelocityTrackerCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewConfigurationCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.v4.view.accessibility.AccessibilityRecordCompat;
import android.support.v4.widget.EdgeEffectCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class VerticalViewPager extends ViewGroup {
    public static final int[] f0 = {16842931};
    public static final Comparator<d> g0 = new a();
    public static final Interpolator h0 = new b();
    public static final h i0 = new h();
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public VelocityTracker H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public EdgeEffectCompat N;
    public EdgeEffectCompat O;
    public boolean P;
    public boolean Q;
    public int R;
    public ViewPager.OnPageChangeListener S;
    public ViewPager.OnPageChangeListener T;
    public f U;
    public ViewPager.PageTransformer V;
    public Method W;
    public int a0;

    /* renamed from: b  reason: collision with root package name */
    public int f5002b;
    public ArrayList<View> b0;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<d> f5003c;
    public final Runnable c0;

    /* renamed from: d  reason: collision with root package name */
    public final d f5004d;
    public int d0;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f5005e;
    public int[] e0;

    /* renamed from: f  reason: collision with root package name */
    public PagerAdapter f5006f;

    /* renamed from: g  reason: collision with root package name */
    public int f5007g;

    /* renamed from: h  reason: collision with root package name */
    public int f5008h;

    /* renamed from: i  reason: collision with root package name */
    public Parcelable f5009i;
    public ClassLoader j;
    public Scroller k;
    public g l;
    public int m;
    public Drawable n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;

    /* loaded from: classes2.dex */
    public static class SavedState extends BaseSavedState {
        public static final Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new a());

        /* renamed from: b  reason: collision with root package name */
        public int f5016b;

        /* renamed from: c  reason: collision with root package name */
        public Parcelable f5017c;

        /* renamed from: d  reason: collision with root package name */
        public ClassLoader f5018d;

        /* loaded from: classes2.dex */
        public static class a implements ParcelableCompatCreatorCallbacks<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.support.v4.os.ParcelableCompatCreatorCallbacks
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.support.v4.os.ParcelableCompatCreatorCallbacks
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f5016b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f5016b);
            parcel.writeParcelable(this.f5017c, i2);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.f5016b = parcel.readInt();
            this.f5017c = parcel.readParcelable(classLoader);
            this.f5018d = classLoader;
        }
    }

    /* loaded from: classes2.dex */
    public static class a implements Comparator<d> {
        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f5021b - dVar2.f5021b;
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.setScrollState(0);
            VerticalViewPager.this.g();
        }
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public Object f5020a;

        /* renamed from: b  reason: collision with root package name */
        public int f5021b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f5022c;

        /* renamed from: d  reason: collision with root package name */
        public float f5023d;

        /* renamed from: e  reason: collision with root package name */
        public float f5024e;
    }

    /* loaded from: classes2.dex */
    public class e extends AccessibilityDelegateCompat {
        public e() {
        }

        public final boolean canScroll() {
            return VerticalViewPager.this.f5006f != null && VerticalViewPager.this.f5006f.getCount() > 1;
        }

        @Override // android.support.v4.view.AccessibilityDelegateCompat
        @SuppressLint({"WrongConstant"})
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            AccessibilityRecordCompat obtain = AccessibilityRecordCompat.obtain();
            obtain.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.f5006f != null) {
                obtain.setItemCount(VerticalViewPager.this.f5006f.getCount());
                obtain.setFromIndex(VerticalViewPager.this.f5007g);
                obtain.setToIndex(VerticalViewPager.this.f5007g);
            }
        }

        @Override // android.support.v4.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(canScroll());
            if (VerticalViewPager.this.c(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (VerticalViewPager.this.c(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        @Override // android.support.v4.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
            if (super.performAccessibilityAction(view, i2, bundle)) {
                return true;
            }
            if (i2 != 4096) {
                if (i2 != 8192 || !VerticalViewPager.this.c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.f5007g - 1);
                return true;
            } else if (!VerticalViewPager.this.c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.f5007g + 1);
                return true;
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    /* loaded from: classes2.dex */
    public class g extends DataSetObserver {
        public g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalViewPager.this.a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalViewPager.this.a();
        }

        public /* synthetic */ g(VerticalViewPager verticalViewPager, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static class h implements Comparator<View> {
        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f5010a;
            if (z != layoutParams2.f5010a) {
                return z ? 1 : -1;
            }
            return layoutParams.f5014e - layoutParams2.f5014e;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        this.f5003c = new ArrayList<>();
        this.f5004d = new d();
        this.f5005e = new Rect();
        this.f5008h = -1;
        this.f5009i = null;
        this.j = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.P = true;
        this.c0 = new c();
        this.d0 = 0;
        this.e0 = new int[2];
        d();
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i2) {
        if (this.d0 != i2) {
            this.d0 = i2;
            if (this.V != null) {
                b(i2 != 0);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = this.S;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrollStateChanged(i2);
            }
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        d b2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f5021b == this.f5007g) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if (((i3 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        d b2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f5021b == this.f5007g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f5010a |= false;
        if (!this.t) {
            super.addView(view, i2, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f5010a) {
            layoutParams2.f5013d = true;
            addViewInLayout(view, i2, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public final void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.k.isFinished() || !this.k.computeScrollOffset()) {
            a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.k.getCurrX();
        int currY = this.k.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!d(currY)) {
                this.k.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public void d() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.k = new Scroller(context, h0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.B = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.I = (int) (400.0f * f2);
        this.J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.N = new EdgeEffectCompat(context);
        this.O = new EdgeEffectCompat(context);
        this.K = (int) (25.0f * f2);
        this.L = (int) (2.0f * f2);
        this.z = (int) (f2 * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new e());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || a(keyEvent);
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        d b2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f5021b == this.f5007g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f5006f) != null && pagerAdapter.getCount() > 1)) {
            if (!this.N.isFinished()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.q * height);
                this.N.setSize(width, height);
                z = false | this.N.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.O.isFinished()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.r + 1.0f)) * height2);
                this.O.setSize(width2, height2);
                z |= this.O.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.N.finish();
            this.O.finish();
        }
        if (z) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        if (r10 == r11) goto L_0x0071;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r18) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.VerticalViewPager.e(int):void");
    }

    public boolean f() {
        int i2 = this.f5007g;
        if (i2 <= 0) {
            return false;
        }
        setCurrentItem(i2 - 1, true);
        return true;
    }

    public void g() {
        e(this.f5007g);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.f5006f;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        if (this.a0 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((LayoutParams) this.b0.get(i3).getLayoutParams()).f5015f;
    }

    public int getCurrentItem() {
        return this.f5007g;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.m;
    }

    public final void h() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i2).getLayoutParams()).f5010a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void i() {
        if (this.a0 != 0) {
            ArrayList<View> arrayList = this.b0;
            if (arrayList == null) {
                this.b0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.b0.add(getChildAt(i2));
            }
            Collections.sort(this.b0, i0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.c0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int height;
        float f2;
        super.onDraw(canvas);
        if (this.m > 0 && this.n != null && this.f5003c.size() > 0 && this.f5006f != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f3 = this.m / height2;
            int i2 = 0;
            d dVar = this.f5003c.get(0);
            float f4 = dVar.f5024e;
            int size = this.f5003c.size();
            int i3 = this.f5003c.get(size - 1).f5021b;
            for (int i4 = dVar.f5021b; i4 < i3; i4++) {
                while (i4 > dVar.f5021b && i2 < size) {
                    i2++;
                    dVar = this.f5003c.get(i2);
                }
                if (i4 == dVar.f5021b) {
                    float f5 = dVar.f5024e;
                    float f6 = dVar.f5023d;
                    f2 = (f5 + f6) * height2;
                    f4 = f5 + f6 + f3;
                } else {
                    float pageWidth = this.f5006f.getPageWidth(i4);
                    f2 = (f4 + pageWidth) * height2;
                    f4 += pageWidth + f3;
                }
                int i5 = this.m;
                if (i5 + f2 > scrollY) {
                    f3 = f3;
                    this.n.setBounds(this.o, (int) f2, this.p, (int) (i5 + f2 + 0.5f));
                    this.n.draw(canvas);
                } else {
                    f3 = f3;
                }
                if (f2 > scrollY + height) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.x = false;
            this.y = false;
            this.G = -1;
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.H = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.x) {
                return true;
            }
            if (this.y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = MotionEventCompat.getPointerId(motionEvent, 0);
            this.y = false;
            this.k.computeScrollOffset();
            if (this.d0 != 2 || Math.abs(this.k.getFinalY() - this.k.getCurrY()) <= this.L) {
                a(false);
                this.x = false;
            } else {
                this.k.abortAnimation();
                this.v = false;
                g();
                this.x = true;
                c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.G;
            if (i2 != -1) {
                int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i2);
                float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                float f2 = y2 - this.D;
                float abs = Math.abs(f2);
                float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                float abs2 = Math.abs(x2 - this.E);
                if (f2 == 0.0f || a(this.D, f2) || !a(this, false, (int) f2, (int) x2, (int) y2)) {
                    if (abs > this.B && abs * 0.5f > abs2) {
                        this.x = true;
                        c(true);
                        setScrollState(1);
                        this.D = f2 > 0.0f ? this.F + this.B : this.F - this.B;
                        this.C = x2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.B) {
                        this.y = true;
                    }
                    if (this.x && b(y2)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                } else {
                    this.C = x2;
                    this.D = y2;
                    this.y = true;
                    return false;
                }
            }
        } else if (action == 6) {
            a(motionEvent);
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        return this.x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        d b2;
        int i6;
        int i7;
        int childCount = getChildCount();
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int i10 = paddingRight;
        int i11 = 0;
        int i12 = paddingLeft;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f5010a) {
                    int i14 = layoutParams.f5011b;
                    int i15 = i14 & 7;
                    int i16 = i14 & 112;
                    if (i15 == 1) {
                        i6 = Math.max((i8 - childAt.getMeasuredWidth()) / 2, i12);
                    } else if (i15 == 3) {
                        i12 = childAt.getMeasuredWidth() + i12;
                        i6 = i12;
                    } else if (i15 != 5) {
                        i6 = i12;
                    } else {
                        i6 = (i8 - i10) - childAt.getMeasuredWidth();
                        i10 += childAt.getMeasuredWidth();
                    }
                    if (i16 == 16) {
                        i7 = Math.max((i9 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else if (i16 == 48) {
                        paddingTop = childAt.getMeasuredHeight() + paddingTop;
                        i7 = paddingTop;
                    } else if (i16 != 80) {
                        i7 = paddingTop;
                    } else {
                        i7 = (i9 - paddingBottom) - childAt.getMeasuredHeight();
                        paddingBottom += childAt.getMeasuredHeight();
                    }
                    int i17 = i7 + scrollY;
                    childAt.layout(i6, i17, childAt.getMeasuredWidth() + i6, i17 + childAt.getMeasuredHeight());
                    i11++;
                }
            }
        }
        int i18 = (i9 - paddingTop) - paddingBottom;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f5010a && (b2 = b(childAt2)) != null) {
                    float f2 = i18;
                    int i20 = ((int) (b2.f5024e * f2)) + paddingTop;
                    if (layoutParams2.f5013d) {
                        layoutParams2.f5013d = false;
                        childAt2.measure(MeasureSpec.makeMeasureSpec((i8 - i12) - i10, AntiCollisionHashMap.MAXIMUM_CAPACITY), MeasureSpec.makeMeasureSpec((int) (f2 * layoutParams2.f5012c), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    childAt2.layout(i12, i20, childAt2.getMeasuredWidth() + i12, childAt2.getMeasuredHeight() + i20);
                }
            }
        }
        this.o = i12;
        this.p = i8 - i10;
        this.R = i11;
        if (this.P) {
            z2 = false;
            a(this.f5007g, false, 0, false);
        } else {
            z2 = false;
        }
        this.P = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.VerticalViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        d b2;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i4 = 0;
            i3 = 1;
        } else {
            i4 = childCount - 1;
            i3 = -1;
        }
        while (i4 != i5) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f5021b == this.f5007g && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i4 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.f5006f;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.f5017c, savedState.f5018d);
            a(savedState.f5016b, false, true);
            return;
        }
        this.f5008h = savedState.f5016b;
        this.f5009i = savedState.f5017c;
        this.j = savedState.f5018d;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5016b = this.f5007g;
        PagerAdapter pagerAdapter = this.f5006f;
        if (pagerAdapter != null) {
            savedState.f5017c = pagerAdapter.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 != i5) {
            int i6 = this.m;
            a(i3, i5, i6, i6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        boolean z;
        boolean z2;
        if (this.M) {
            return true;
        }
        boolean z3 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f5006f) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.k.abortAnimation();
            this.v = false;
            g();
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = MotionEventCompat.getPointerId(motionEvent, 0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.x) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.G);
                    float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float abs = Math.abs(y2 - this.D);
                    float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(x2 - this.C);
                    if (abs > this.B && abs > abs2) {
                        this.x = true;
                        c(true);
                        float f2 = this.F;
                        this.D = y2 - f2 > 0.0f ? f2 + this.B : f2 - this.B;
                        this.C = x2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.x) {
                    z3 = false | b(MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.G)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    this.D = MotionEventCompat.getY(motionEvent, actionIndex);
                    this.G = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                } else if (action == 6) {
                    a(motionEvent);
                    this.D = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.G));
                }
            } else if (this.x) {
                a(this.f5007g, true, 0, false);
                this.G = -1;
                b();
                z = this.N.onRelease();
                z2 = this.O.onRelease();
                z3 = z | z2;
            }
        } else if (this.x) {
            VelocityTracker velocityTracker = this.H;
            velocityTracker.computeCurrentVelocity(1000, this.J);
            int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.G);
            this.v = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            d c2 = c();
            a(a(c2.f5021b, ((scrollY / clientHeight) - c2.f5024e) / c2.f5023d, yVelocity, (int) (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.G)) - this.F)), true, true, yVelocity);
            this.G = -1;
            b();
            z = this.N.onRelease();
            z2 = this.O.onRelease();
            z3 = z | z2;
        }
        if (z3) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f5006f;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.l);
            this.f5006f.startUpdate((ViewGroup) this);
            for (int i2 = 0; i2 < this.f5003c.size(); i2++) {
                d dVar = this.f5003c.get(i2);
                this.f5006f.destroyItem((ViewGroup) this, dVar.f5021b, dVar.f5020a);
            }
            this.f5006f.finishUpdate((ViewGroup) this);
            this.f5003c.clear();
            h();
            this.f5007g = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f5006f;
        this.f5006f = pagerAdapter;
        this.f5002b = 0;
        if (this.f5006f != null) {
            if (this.l == null) {
                this.l = new g(this, null);
            }
            this.f5006f.registerDataSetObserver(this.l);
            this.v = false;
            boolean z = this.P;
            this.P = true;
            this.f5002b = this.f5006f.getCount();
            if (this.f5008h >= 0) {
                this.f5006f.restoreState(this.f5009i, this.j);
                a(this.f5008h, false, true);
                this.f5008h = -1;
                this.f5009i = null;
                this.j = null;
            } else if (!z) {
                g();
            } else {
                requestLayout();
            }
        }
        f fVar = this.U;
        if (!(fVar == null || pagerAdapter3 == pagerAdapter)) {
            fVar.a(pagerAdapter3, pagerAdapter);
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.W == null) {
                try {
                    this.W = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    Log.e(ViewPager.TAG, "Can't find setChildrenDrawingOrderEnabled", e2);
                }
            }
            try {
                this.W.invoke(this, Boolean.valueOf(z));
            } catch (Exception e3) {
                Log.e(ViewPager.TAG, "Error changing children drawing order", e3);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.v = false;
        a(i2, !this.P, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w(ViewPager.TAG, "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.w) {
            this.w = i2;
            g();
        }
    }

    public void setOnAdapterChangeListener(f fVar) {
        this.U = fVar;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.S = onPageChangeListener;
    }

    public void setPageMargin(int i2) {
        int i3 = this.m;
        this.m = i2;
        int height = getHeight();
        a(height, height, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z, ViewPager.PageTransformer pageTransformer) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i2 = 1;
            boolean z2 = pageTransformer != null;
            boolean z3 = z2 != (this.V != null);
            this.V = pageTransformer;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i2 = 2;
                }
                this.a0 = i2;
            } else {
                this.a0 = 0;
            }
            if (z3) {
                g();
            }
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f5010a;

        /* renamed from: b  reason: collision with root package name */
        public int f5011b;

        /* renamed from: c  reason: collision with root package name */
        public float f5012c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public boolean f5013d;

        /* renamed from: e  reason: collision with root package name */
        public int f5014e;

        /* renamed from: f  reason: collision with root package name */
        public int f5015f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.f0);
            this.f5011b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    public d b(View view) {
        for (int i2 = 0; i2 < this.f5003c.size(); i2++) {
            d dVar = this.f5003c.get(i2);
            if (this.f5006f.isViewFromObject(view, dVar.f5020a)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void a(int i2, boolean z, boolean z2) {
        a(i2, z, z2, 0);
    }

    public final d c() {
        int i2;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f2 = clientHeight > 0 ? this.m / clientHeight : 0.0f;
        d dVar = null;
        int i3 = 0;
        boolean z = true;
        int i4 = -1;
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (i3 < this.f5003c.size()) {
            d dVar2 = this.f5003c.get(i3);
            if (!z && dVar2.f5021b != (i2 = i4 + 1)) {
                dVar2 = this.f5004d;
                dVar2.f5024e = f3 + f4 + f2;
                dVar2.f5021b = i2;
                dVar2.f5023d = this.f5006f.getPageWidth(dVar2.f5021b);
                i3--;
            }
            f3 = dVar2.f5024e;
            float f5 = dVar2.f5023d + f3 + f2;
            if (!z && scrollY < f3) {
                return dVar;
            }
            if (scrollY < f5 || i3 == this.f5003c.size() - 1) {
                return dVar2;
            }
            i4 = dVar2.f5021b;
            f4 = dVar2.f5023d;
            i3++;
            dVar = dVar2;
            z = false;
        }
        return dVar;
    }

    public void setCurrentItem(int i2, boolean z) {
        this.v = false;
        a(i2, z, false);
    }

    public void a(int i2, boolean z, boolean z2, int i3) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        PagerAdapter pagerAdapter = this.f5006f;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f5007g != i2 || this.f5003c.size() == 0) {
            boolean z3 = true;
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 >= this.f5006f.getCount()) {
                i2 = this.f5006f.getCount() - 1;
            }
            int i4 = this.w;
            int i5 = this.f5007g;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < this.f5003c.size(); i6++) {
                    this.f5003c.get(i6).f5022c = true;
                }
            }
            if (this.f5007g == i2) {
                z3 = false;
            }
            if (this.P) {
                this.f5007g = i2;
                if (z3 && (onPageChangeListener2 = this.S) != null) {
                    onPageChangeListener2.onPageSelected(i2);
                }
                if (z3 && (onPageChangeListener = this.T) != null) {
                    onPageChangeListener.onPageSelected(i2);
                }
                requestLayout();
                return;
            }
            e(i2);
            a(i2, z, i3, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    public d b(int i2) {
        for (int i3 = 0; i3 < this.f5003c.size(); i3++) {
            d dVar = this.f5003c.get(i3);
            if (dVar.f5021b == i2) {
                return dVar;
            }
        }
        return null;
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i2));
    }

    public final void b(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewCompat.setLayerType(getChildAt(i2), z ? 2 : 0, null);
        }
    }

    public final boolean b(float f2) {
        boolean z;
        float f3 = this.D - f2;
        this.D = f2;
        float scrollY = getScrollY() + f3;
        float clientHeight = getClientHeight();
        float f4 = this.q * clientHeight;
        float f5 = this.r * clientHeight;
        boolean z2 = false;
        d dVar = this.f5003c.get(0);
        ArrayList<d> arrayList = this.f5003c;
        boolean z3 = true;
        d dVar2 = arrayList.get(arrayList.size() - 1);
        if (dVar.f5021b != 0) {
            f4 = dVar.f5024e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (dVar2.f5021b != this.f5006f.getCount() - 1) {
            f5 = dVar2.f5024e * clientHeight;
            z3 = false;
        }
        if (scrollY < f4) {
            if (z) {
                z2 = this.N.onPull(Math.abs(f4 - scrollY) / clientHeight);
            }
            scrollY = f4;
        } else if (scrollY > f5) {
            if (z3) {
                z2 = this.O.onPull(Math.abs(scrollY - f5) / clientHeight);
            }
            scrollY = f5;
        }
        int i2 = (int) scrollY;
        this.C += scrollY - i2;
        scrollTo(getScrollX(), i2);
        d(i2);
        return z2;
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5003c = new ArrayList<>();
        this.f5004d = new d();
        this.f5005e = new Rect();
        this.f5008h = -1;
        this.f5009i = null;
        this.j = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.P = true;
        this.c0 = new c();
        this.d0 = 0;
        this.e0 = new int[2];
        d();
    }

    public boolean c(int i2) {
        if (this.f5006f == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i2 < 0 ? scrollY > ((int) (((float) clientHeight) * this.q)) : i2 > 0 && scrollY < ((int) (((float) clientHeight) * this.r));
    }

    public final boolean d(int i2) {
        if (this.f5003c.size() == 0) {
            this.Q = false;
            a(0, 0.0f, 0);
            if (this.Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        d c2 = c();
        int clientHeight = getClientHeight();
        int i3 = this.m;
        int i4 = clientHeight + i3;
        float f2 = clientHeight;
        int i5 = c2.f5021b;
        float f3 = ((i2 / f2) - c2.f5024e) / (c2.f5023d + (i3 / f2));
        this.Q = false;
        a(i5, f3, (int) (i4 * f3));
        if (this.Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final void a(int i2, boolean z, int i3, boolean z2) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        ViewPager.OnPageChangeListener onPageChangeListener3;
        ViewPager.OnPageChangeListener onPageChangeListener4;
        d b2 = b(i2);
        int clientHeight = b2 != null ? (int) (getClientHeight() * Math.max(this.q, Math.min(b2.f5024e, this.r))) : 0;
        if (z) {
            a(0, clientHeight, i3);
            if (z2 && (onPageChangeListener4 = this.S) != null) {
                onPageChangeListener4.onPageSelected(i2);
            }
            if (z2 && (onPageChangeListener3 = this.T) != null) {
                onPageChangeListener3.onPageSelected(i2);
                return;
            }
            return;
        }
        if (z2 && (onPageChangeListener2 = this.S) != null) {
            onPageChangeListener2.onPageSelected(i2);
        }
        if (z2 && (onPageChangeListener = this.T) != null) {
            onPageChangeListener.onPageSelected(i2);
        }
        a(false);
        scrollTo(0, clientHeight);
        d(clientHeight);
    }

    public final void b() {
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
    }

    public float a(float f2) {
        double d2;
        Double.isNaN(f2 - 0.5f);
        return (float) Math.sin((float) (d2 * 0.4712389167638204d));
    }

    public void a(int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i6 = i2 - scrollX;
        int i7 = i3 - scrollY;
        if (i6 == 0 && i7 == 0) {
            a(false);
            g();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i8 = clientHeight / 2;
        float f2 = clientHeight;
        float f3 = i8;
        float a2 = f3 + (a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2)) * f3);
        int abs = Math.abs(i4);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a2 / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f2 * this.f5006f.getPageWidth(this.f5007g)) + this.m)) + 1.0f) * 100.0f);
        }
        this.k.startScroll(scrollX, scrollY, i6, i7, Math.min(i5, 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public d a(int i2, int i3) {
        d dVar = new d();
        dVar.f5021b = i2;
        dVar.f5020a = this.f5006f.instantiateItem((ViewGroup) this, i2);
        dVar.f5023d = this.f5006f.getPageWidth(i2);
        if (i3 < 0 || i3 >= this.f5003c.size()) {
            this.f5003c.add(dVar);
        } else {
            this.f5003c.add(i3, dVar);
        }
        return dVar;
    }

    public void a() {
        int count = this.f5006f.getCount();
        this.f5002b = count;
        boolean z = this.f5003c.size() < (this.w * 2) + 1 && this.f5003c.size() < count;
        int i2 = this.f5007g;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < this.f5003c.size()) {
            d dVar = this.f5003c.get(i3);
            int itemPosition = this.f5006f.getItemPosition(dVar.f5020a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f5003c.remove(i3);
                    i3--;
                    if (!z2) {
                        this.f5006f.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f5006f.destroyItem((ViewGroup) this, dVar.f5021b, dVar.f5020a);
                    int i4 = this.f5007g;
                    if (i4 == dVar.f5021b) {
                        i2 = Math.max(0, Math.min(i4, count - 1));
                    }
                } else {
                    int i5 = dVar.f5021b;
                    if (i5 != itemPosition) {
                        if (i5 == this.f5007g) {
                            i2 = itemPosition;
                        }
                        dVar.f5021b = itemPosition;
                    }
                }
                z = true;
            }
            i3++;
        }
        if (z2) {
            this.f5006f.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f5003c, g0);
        if (z) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (!layoutParams.f5010a) {
                    layoutParams.f5012c = 0.0f;
                }
            }
            a(i2, false, true);
            requestLayout();
        }
    }

    public boolean e() {
        PagerAdapter pagerAdapter = this.f5006f;
        if (pagerAdapter == null || this.f5007g >= pagerAdapter.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.f5007g + 1, true);
        return true;
    }

    public final void a(d dVar, int i2, d dVar2) {
        int i3;
        int i4;
        d dVar3;
        d dVar4;
        int count = this.f5006f.getCount();
        int clientHeight = getClientHeight();
        float f2 = clientHeight > 0 ? this.m / clientHeight : 0.0f;
        if (dVar2 != null) {
            int i5 = dVar2.f5021b;
            int i6 = dVar.f5021b;
            if (i5 < i6) {
                int i7 = 0;
                float f3 = dVar2.f5024e + dVar2.f5023d + f2;
                while (true) {
                    i5++;
                    if (i5 > dVar.f5021b || i7 >= this.f5003c.size()) {
                        break;
                    }
                    d dVar5 = this.f5003c.get(i7);
                    while (true) {
                        dVar4 = dVar5;
                        if (i5 <= dVar4.f5021b || i7 >= this.f5003c.size() - 1) {
                            break;
                        }
                        i7++;
                        dVar5 = this.f5003c.get(i7);
                    }
                    while (i5 < dVar4.f5021b) {
                        f3 += this.f5006f.getPageWidth(i5) + f2;
                        i5++;
                    }
                    dVar4.f5024e = f3;
                    f3 += dVar4.f5023d + f2;
                }
            } else if (i5 > i6) {
                int size = this.f5003c.size() - 1;
                float f4 = dVar2.f5024e;
                while (true) {
                    i5--;
                    if (i5 < dVar.f5021b || size < 0) {
                        break;
                    }
                    d dVar6 = this.f5003c.get(size);
                    while (true) {
                        dVar3 = dVar6;
                        if (i5 >= dVar3.f5021b || size <= 0) {
                            break;
                        }
                        size--;
                        dVar6 = this.f5003c.get(size);
                    }
                    while (i5 > dVar3.f5021b) {
                        f4 -= this.f5006f.getPageWidth(i5) + f2;
                        i5--;
                    }
                    f4 -= dVar3.f5023d + f2;
                    dVar3.f5024e = f4;
                }
            }
        }
        int size2 = this.f5003c.size();
        float f5 = dVar.f5024e;
        int i8 = dVar.f5021b;
        int i9 = i8 - 1;
        this.q = i8 == 0 ? f5 : -3.4028235E38f;
        int i10 = count - 1;
        this.r = dVar.f5021b == i10 ? (dVar.f5024e + dVar.f5023d) - 1.0f : Float.MAX_VALUE;
        int i11 = i2 - 1;
        while (i11 >= 0) {
            d dVar7 = this.f5003c.get(i11);
            while (true) {
                i4 = dVar7.f5021b;
                if (i9 <= i4) {
                    break;
                }
                i9--;
                f5 -= this.f5006f.getPageWidth(i9) + f2;
            }
            f5 -= dVar7.f5023d + f2;
            dVar7.f5024e = f5;
            if (i4 == 0) {
                this.q = f5;
            }
            i11--;
            i9--;
        }
        float f6 = dVar.f5024e + dVar.f5023d + f2;
        int i12 = dVar.f5021b + 1;
        int i13 = i2 + 1;
        while (i13 < size2) {
            d dVar8 = this.f5003c.get(i13);
            while (true) {
                i3 = dVar8.f5021b;
                if (i12 >= i3) {
                    break;
                }
                i12++;
                f6 += this.f5006f.getPageWidth(i12) + f2;
            }
            if (i3 == i10) {
                this.r = (dVar8.f5023d + f6) - 1.0f;
            }
            dVar8.f5024e = f6;
            f6 += dVar8.f5023d + f2;
            i13++;
            i12++;
        }
    }

    public d a(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return b(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public final void a(int i2, int i3, int i4, int i5) {
        if (i3 <= 0 || this.f5003c.isEmpty()) {
            d b2 = b(this.f5007g);
            int min = (int) ((b2 != null ? Math.min(b2.f5024e, this.r) : 0.0f) * ((i2 - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                a(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i3 - getPaddingTop()) - getPaddingBottom()) + i5)) * (((i2 - getPaddingTop()) - getPaddingBottom()) + i4));
        scrollTo(getScrollX(), scrollY);
        if (!this.k.isFinished()) {
            this.k.startScroll(0, scrollY, 0, (int) (b(this.f5007g).f5024e * i2), this.k.getDuration() - this.k.timePassed());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.R
            r1 = 0
            if (r0 <= 0) goto L_0x0070
            int r0 = r11.getScrollY()
            int r2 = r11.getPaddingTop()
            int r3 = r11.getPaddingBottom()
            int r4 = r11.getHeight()
            int r5 = r11.getChildCount()
            r6 = r3
            r3 = r2
            r2 = 0
        L_0x001c:
            if (r2 >= r5) goto L_0x0070
            android.view.View r7 = r11.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            com.slzhibo.library.ui.view.widget.VerticalViewPager$LayoutParams r8 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.LayoutParams) r8
            boolean r9 = r8.f5010a
            if (r9 != 0) goto L_0x002d
            goto L_0x006d
        L_0x002d:
            int r8 = r8.f5011b
            r8 = r8 & 112(0x70, float:1.57E-43)
            r9 = 16
            if (r8 == r9) goto L_0x0052
            r9 = 48
            if (r8 == r9) goto L_0x004c
            r9 = 80
            if (r8 == r9) goto L_0x003f
            r8 = r3
            goto L_0x0061
        L_0x003f:
            int r8 = r4 - r6
            int r9 = r7.getMeasuredHeight()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredHeight()
            int r6 = r6 + r9
            goto L_0x005e
        L_0x004c:
            int r8 = r7.getHeight()
            int r8 = r8 + r3
            goto L_0x0061
        L_0x0052:
            int r8 = r7.getMeasuredHeight()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r3)
        L_0x005e:
            r10 = r8
            r8 = r3
            r3 = r10
        L_0x0061:
            int r3 = r3 + r0
            int r9 = r7.getTop()
            int r3 = r3 - r9
            if (r3 == 0) goto L_0x006c
            r7.offsetTopAndBottom(r3)
        L_0x006c:
            r3 = r8
        L_0x006d:
            int r2 = r2 + 1
            goto L_0x001c
        L_0x0070:
            android.support.v4.view.ViewPager$OnPageChangeListener r0 = r11.S
            if (r0 == 0) goto L_0x0077
            r0.onPageScrolled(r12, r13, r14)
        L_0x0077:
            android.support.v4.view.ViewPager$OnPageChangeListener r0 = r11.T
            if (r0 == 0) goto L_0x007e
            r0.onPageScrolled(r12, r13, r14)
        L_0x007e:
            android.support.v4.view.ViewPager$PageTransformer r12 = r11.V
            if (r12 == 0) goto L_0x00af
            int r12 = r11.getScrollY()
            int r13 = r11.getChildCount()
        L_0x008a:
            if (r1 >= r13) goto L_0x00af
            android.view.View r14 = r11.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r14.getLayoutParams()
            com.slzhibo.library.ui.view.widget.VerticalViewPager$LayoutParams r0 = (com.slzhibo.library.ui.view.widget.VerticalViewPager.LayoutParams) r0
            boolean r0 = r0.f5010a
            if (r0 == 0) goto L_0x009b
            goto L_0x00ac
        L_0x009b:
            int r0 = r14.getTop()
            int r0 = r0 - r12
            float r0 = (float) r0
            int r2 = r11.getClientHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            android.support.v4.view.ViewPager$PageTransformer r2 = r11.V
            r2.transformPage(r14, r0)
        L_0x00ac:
            int r1 = r1 + 1
            goto L_0x008a
        L_0x00af:
            r12 = 1
            r11.Q = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.VerticalViewPager.a(int, float, int):void");
    }

    public final void a(boolean z) {
        boolean z2 = this.d0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.k.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.k.getCurrX();
            int currY = this.k.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.v = false;
        boolean z3 = z2;
        for (int i2 = 0; i2 < this.f5003c.size(); i2++) {
            d dVar = this.f5003c.get(i2);
            if (dVar.f5022c) {
                dVar.f5022c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.postOnAnimation(this, this.c0);
        } else {
            this.c0.run();
        }
    }

    public final boolean a(float f2, float f3) {
        return (f2 < ((float) this.A) && f3 > 0.0f) || (f2 > ((float) (getHeight() - this.A)) && f3 < 0.0f);
    }

    public final int a(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.K || Math.abs(i3) <= this.I) {
            i2 = (int) (i2 + f2 + (i2 >= this.f5007g ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.f5003c.size() <= 0) {
            return i2;
        }
        ArrayList<d> arrayList = this.f5003c;
        return Math.max(this.f5003c.get(0).f5021b, Math.min(i2, arrayList.get(arrayList.size() - 1).f5021b));
    }

    public final void a(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.G) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.D = MotionEventCompat.getY(motionEvent, i2);
            this.G = MotionEventCompat.getPointerId(motionEvent, i2);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean a(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if ((childAt instanceof LYControlWindowView) && childAt.getVisibility() == 0) {
                    childAt.getLocationOnScreen(this.e0);
                    int[] iArr = this.e0;
                    int i6 = iArr[0];
                    int i7 = iArr[1];
                    int measuredWidth = childAt.getMeasuredWidth() + i6;
                    int measuredHeight = childAt.getMeasuredHeight() + i7;
                    if (i4 >= i7 && i4 <= measuredHeight && i3 >= i6 && i3 <= measuredWidth) {
                        return true;
                    }
                }
                int i8 = i4 + scrollY;
                if (i8 >= childAt.getTop() && i8 < childAt.getBottom() && (i5 = i3 + scrollX) >= childAt.getLeft() && i5 < childAt.getRight() && a(childAt, true, i2, i5 - childAt.getLeft(), i8 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.canScrollVertically(view, -i2);
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return a(17);
            }
            if (keyCode == 22) {
                return a(66);
            }
            if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (keyEvent.hasNoModifiers()) {
                    return a(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return a(1);
                }
            }
        }
        return false;
    }

    public boolean a(int i2) {
        boolean z;
        View findFocus = findFocus();
        boolean z2 = false;
        View view = null;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    } else if (parent == this) {
                        z = true;
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(ViewPager.TAG, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i2);
        if (findNextFocus == null || findNextFocus == view) {
            if (i2 == 33 || i2 == 1) {
                z2 = f();
            } else if (i2 == 130 || i2 == 2) {
                z2 = e();
            }
        } else if (i2 == 33) {
            int i3 = a(this.f5005e, findNextFocus).top;
            int i4 = a(this.f5005e, view).top;
            if (view == null || i3 < i4) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = f();
            }
        } else if (i2 == 130) {
            int i5 = a(this.f5005e, findNextFocus).bottom;
            int i6 = a(this.f5005e, view).bottom;
            if (view == null || i5 > i6) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = e();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return z2;
    }

    public final Rect a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}

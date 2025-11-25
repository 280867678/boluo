package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.LinearSmoothScroller;
import android.support.v7.widget.OrientationHelper;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import e.t.a.h.f.k.p.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements e.t.a.h.f.k.p.a, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect B = new Rect();
    public c.b A;

    /* renamed from: b  reason: collision with root package name */
    public int f5149b;

    /* renamed from: c  reason: collision with root package name */
    public int f5150c;

    /* renamed from: d  reason: collision with root package name */
    public int f5151d;

    /* renamed from: e  reason: collision with root package name */
    public int f5152e;

    /* renamed from: f  reason: collision with root package name */
    public int f5153f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5154g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5155h;

    /* renamed from: i  reason: collision with root package name */
    public List<e.t.a.h.f.k.p.b> f5156i;
    public final e.t.a.h.f.k.p.c j;
    public RecyclerView.Recycler k;
    public RecyclerView.State l;
    public c m;
    public b n;
    public OrientationHelper o;
    public OrientationHelper p;
    public SavedState q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public SparseArray<View> w;
    public final Context x;
    public View y;
    public int z;

    /* loaded from: classes2.dex */
    public static class SavedState implements Parcelable {
        public static final Creator<SavedState> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f5165b;

        /* renamed from: c  reason: collision with root package name */
        public int f5166c;

        /* loaded from: classes2.dex */
        public static class a implements Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final void n() {
            this.f5165b = -1;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f5165b + ", mAnchorOffset=" + this.f5166c + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f5165b);
            parcel.writeInt(this.f5166c);
        }

        public SavedState() {
        }

        public final boolean a(int i2) {
            int i3 = this.f5165b;
            return i3 >= 0 && i3 < i2;
        }

        public SavedState(Parcel parcel) {
            this.f5165b = parcel.readInt();
            this.f5166c = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f5165b = savedState.f5165b;
            this.f5166c = savedState.f5166c;
        }
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public int f5167a;

        /* renamed from: b  reason: collision with root package name */
        public int f5168b;

        /* renamed from: c  reason: collision with root package name */
        public int f5169c;

        /* renamed from: d  reason: collision with root package name */
        public int f5170d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f5171e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f5172f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f5173g;

        public b() {
            this.f5170d = 0;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f5167a + ", mFlexLinePosition=" + this.f5168b + ", mCoordinate=" + this.f5169c + ", mPerpendicularCoordinate=" + this.f5170d + ", mLayoutFromEnd=" + this.f5171e + ", mValid=" + this.f5172f + ", mAssignedFromSavedState=" + this.f5173g + '}';
        }

        public final void b() {
            this.f5167a = -1;
            this.f5168b = -1;
            this.f5169c = Integer.MIN_VALUE;
            boolean z = false;
            this.f5172f = false;
            this.f5173g = false;
            if (FlexboxLayoutManager.this.a()) {
                if (FlexboxLayoutManager.this.f5150c == 0) {
                    if (FlexboxLayoutManager.this.f5149b == 1) {
                        z = true;
                    }
                    this.f5171e = z;
                    return;
                }
                if (FlexboxLayoutManager.this.f5150c == 2) {
                    z = true;
                }
                this.f5171e = z;
            } else if (FlexboxLayoutManager.this.f5150c == 0) {
                if (FlexboxLayoutManager.this.f5149b == 3) {
                    z = true;
                }
                this.f5171e = z;
            } else {
                if (FlexboxLayoutManager.this.f5150c == 2) {
                    z = true;
                }
                this.f5171e = z;
            }
        }

        public final void a() {
            if (FlexboxLayoutManager.this.a() || !FlexboxLayoutManager.this.f5154g) {
                this.f5169c = this.f5171e ? FlexboxLayoutManager.this.o.getEndAfterPadding() : FlexboxLayoutManager.this.o.getStartAfterPadding();
            } else {
                this.f5169c = this.f5171e ? FlexboxLayoutManager.this.o.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.o.getStartAfterPadding();
            }
        }

        public final void a(View view) {
            if (FlexboxLayoutManager.this.a() || !FlexboxLayoutManager.this.f5154g) {
                if (this.f5171e) {
                    this.f5169c = FlexboxLayoutManager.this.o.getDecoratedEnd(view) + FlexboxLayoutManager.this.o.getTotalSpaceChange();
                } else {
                    this.f5169c = FlexboxLayoutManager.this.o.getDecoratedStart(view);
                }
            } else if (this.f5171e) {
                this.f5169c = FlexboxLayoutManager.this.o.getDecoratedStart(view) + FlexboxLayoutManager.this.o.getTotalSpaceChange();
            } else {
                this.f5169c = FlexboxLayoutManager.this.o.getDecoratedEnd(view);
            }
            this.f5167a = FlexboxLayoutManager.this.getPosition(view);
            int i2 = 0;
            this.f5173g = false;
            int[] iArr = FlexboxLayoutManager.this.j.f13541c;
            int i3 = this.f5167a;
            if (i3 == -1) {
                i3 = 0;
            }
            int i4 = iArr[i3];
            if (i4 != -1) {
                i2 = i4;
            }
            this.f5168b = i2;
            if (FlexboxLayoutManager.this.f5156i.size() > this.f5168b) {
                this.f5167a = ((e.t.a.h.f.k.p.b) FlexboxLayoutManager.this.f5156i.get(this.f5168b)).o;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public int f5175a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f5176b;

        /* renamed from: c  reason: collision with root package name */
        public int f5177c;

        /* renamed from: d  reason: collision with root package name */
        public int f5178d;

        /* renamed from: e  reason: collision with root package name */
        public int f5179e;

        /* renamed from: f  reason: collision with root package name */
        public int f5180f;

        /* renamed from: g  reason: collision with root package name */
        public int f5181g;

        /* renamed from: h  reason: collision with root package name */
        public int f5182h;

        /* renamed from: i  reason: collision with root package name */
        public int f5183i;
        public boolean j;

        public c() {
            this.f5182h = 1;
            this.f5183i = 1;
        }

        public static /* synthetic */ int e(c cVar) {
            int i2 = cVar.f5177c;
            cVar.f5177c = i2 + 1;
            return i2;
        }

        public static /* synthetic */ int f(c cVar) {
            int i2 = cVar.f5177c;
            cVar.f5177c = i2 - 1;
            return i2;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f5175a + ", mFlexLinePosition=" + this.f5177c + ", mPosition=" + this.f5178d + ", mOffset=" + this.f5179e + ", mScrollingOffset=" + this.f5180f + ", mLastScrollDelta=" + this.f5181g + ", mItemDirection=" + this.f5182h + ", mLayoutDirection=" + this.f5183i + '}';
        }

        public final boolean a(RecyclerView.State state, List<e.t.a.h.f.k.p.b> list) {
            int i2;
            int i3 = this.f5178d;
            return i3 >= 0 && i3 < state.getItemCount() && (i2 = this.f5177c) >= 0 && i2 < list.size();
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public static boolean isMeasurementUpToDate(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i2;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i2;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i2, int i3, RecyclerView.LayoutParams layoutParams) {
        return view.isLayoutRequested() || !isMeasurementCacheEnabled() || !isMeasurementUpToDate(view.getWidth(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).width) || !isMeasurementUpToDate(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(e.t.a.h.f.k.p.b bVar) {
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return !a() || getWidth() > this.y.getWidth();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return a() || getHeight() > this.y.getHeight();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        c();
        View c2 = c(itemCount);
        View d2 = d(itemCount);
        if (state.getItemCount() == 0 || c2 == null || d2 == null) {
            return 0;
        }
        return Math.min(this.o.getTotalSpace(), this.o.getDecoratedEnd(d2) - this.o.getDecoratedStart(c2));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View c2 = c(itemCount);
        View d2 = d(itemCount);
        if (!(state.getItemCount() == 0 || c2 == null || d2 == null)) {
            int position = getPosition(c2);
            int position2 = getPosition(d2);
            int abs = Math.abs(this.o.getDecoratedEnd(d2) - this.o.getDecoratedStart(c2));
            int[] iArr = this.j.f13541c;
            int i2 = iArr[position];
            if (!(i2 == 0 || i2 == -1)) {
                return Math.round((i2 * (abs / ((iArr[position2] - i2) + 1))) + (this.o.getStartAfterPadding() - this.o.getDecoratedStart(c2)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View c2 = c(itemCount);
        View d2 = d(itemCount);
        if (state.getItemCount() == 0 || c2 == null || d2 == null) {
            return 0;
        }
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.o.getDecoratedEnd(d2) - this.o.getDecoratedStart(c2)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // android.support.v7.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = i2 < getPosition(getChildAt(0)) ? -1 : 1;
        if (a()) {
            return new PointF(0.0f, i3);
        }
        return new PointF(i3, 0.0f);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final void ensureLayoutState() {
        if (this.m == null) {
            this.m = new c();
        }
    }

    public int findFirstVisibleItemPosition() {
        View a2 = a(0, getChildCount(), false);
        if (a2 == null) {
            return -1;
        }
        return getPosition(a2);
    }

    public int findLastVisibleItemPosition() {
        View a2 = a(getChildCount() - 1, -1, false);
        if (a2 == null) {
            return -1;
        }
        return getPosition(a2);
    }

    public final int fixLayoutEndGap(int i2, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i3;
        int endAfterPadding;
        if (!a() && this.f5154g) {
            int startAfterPadding = i2 - this.o.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            i3 = a(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.o.getEndAfterPadding() - i2;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            i3 = -a(-endAfterPadding2, recycler, state);
        }
        int i4 = i2 + i3;
        if (!z || (endAfterPadding = this.o.getEndAfterPadding() - i4) <= 0) {
            return i3;
        }
        this.o.offsetChildren(endAfterPadding);
        return endAfterPadding + i3;
    }

    public final int fixLayoutStartGap(int i2, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int i3;
        int startAfterPadding;
        if (a() || !this.f5154g) {
            int startAfterPadding2 = i2 - this.o.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            i3 = -a(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.o.getEndAfterPadding() - i2;
            if (endAfterPadding <= 0) {
                return 0;
            }
            i3 = a(-endAfterPadding, recycler, state);
        }
        int i4 = i2 + i3;
        if (!z || (startAfterPadding = i4 - this.o.getStartAfterPadding()) <= 0) {
            return i3;
        }
        this.o.offsetChildren(-startAfterPadding);
        return i3 - startAfterPadding;
    }

    public void g(int i2) {
        int i3 = this.f5152e;
        if (i3 != i2) {
            if (i3 == 4 || i2 == 4) {
                removeAllViews();
                b();
            }
            this.f5152e = i2;
            requestLayout();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // e.t.a.h.f.k.p.a
    public int getAlignContent() {
        return 5;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getAlignItems() {
        return this.f5152e;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexDirection() {
        return this.f5149b;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexItemCount() {
        return this.l.getItemCount();
    }

    @Override // e.t.a.h.f.k.p.a
    public List<e.t.a.h.f.k.p.b> getFlexLinesInternal() {
        return this.f5156i;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getFlexWrap() {
        return this.f5150c;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getLargestMainSize() {
        if (this.f5156i.size() == 0) {
            return 0;
        }
        int i2 = Integer.MIN_VALUE;
        int size = this.f5156i.size();
        for (int i3 = 0; i3 < size; i3++) {
            i2 = Math.max(i2, this.f5156i.get(i3).f13534e);
        }
        return i2;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getMaxLine() {
        return this.f5153f;
    }

    @Override // e.t.a.h.f.k.p.a
    public int getSumOfCrossSize() {
        int size = this.f5156i.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += this.f5156i.get(i3).f13536g;
        }
        return i2;
    }

    public void h(int i2) {
        if (this.f5149b != i2) {
            removeAllViews();
            this.f5149b = i2;
            this.o = null;
            this.p = null;
            b();
            requestLayout();
        }
    }

    public void i(int i2) {
        if (i2 != 2) {
            int i3 = this.f5150c;
            if (i3 != i2) {
                if (i3 == 0 || i2 == 0) {
                    removeAllViews();
                    b();
                }
                this.f5150c = i2;
                this.o = null;
                this.p = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    public void j(int i2) {
        if (this.f5151d != i2) {
            this.f5151d = i2;
            requestLayout();
        }
    }

    public final void k(int i2) {
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i2 < findLastVisibleItemPosition) {
            int childCount = getChildCount();
            this.j.d(childCount);
            this.j.e(childCount);
            this.j.c(childCount);
            if (i2 < this.j.f13541c.length) {
                this.z = i2;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    if (findFirstVisibleItemPosition > i2 || i2 > findLastVisibleItemPosition) {
                        this.r = getPosition(childClosestToStart);
                        if (a() || !this.f5154g) {
                            this.s = this.o.getDecoratedStart(childClosestToStart) - this.o.getStartAfterPadding();
                        } else {
                            this.s = this.o.getDecoratedEnd(childClosestToStart) + this.o.getEndPadding();
                        }
                    }
                }
            }
        }
    }

    public final void l(int i2) {
        int i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = true;
        if (a()) {
            int i4 = this.t;
            if (i4 == Integer.MIN_VALUE || i4 == width) {
                z = false;
            }
            i3 = this.m.f5176b ? this.x.getResources().getDisplayMetrics().heightPixels : this.m.f5175a;
        } else {
            int i5 = this.u;
            if (i5 == Integer.MIN_VALUE || i5 == height) {
                z = false;
            }
            if (this.m.f5176b) {
                i3 = this.x.getResources().getDisplayMetrics().widthPixels;
            } else {
                i3 = this.m.f5175a;
            }
        }
        this.t = width;
        this.u = height;
        if (this.z != -1 || (this.r == -1 && !z)) {
            int i6 = this.z;
            int min = i6 != -1 ? Math.min(i6, this.n.f5167a) : this.n.f5167a;
            this.A.a();
            if (a()) {
                if (this.f5156i.size() > 0) {
                    this.j.a(this.f5156i, min);
                    this.j.a(this.A, makeMeasureSpec, makeMeasureSpec2, i3, min, this.n.f5167a, this.f5156i);
                } else {
                    this.j.c(i2);
                    this.j.a(this.A, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.f5156i);
                }
            } else if (this.f5156i.size() > 0) {
                this.j.a(this.f5156i, min);
                this.j.a(this.A, makeMeasureSpec2, makeMeasureSpec, i3, min, this.n.f5167a, this.f5156i);
            } else {
                this.j.c(i2);
                this.j.c(this.A, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.f5156i);
            }
            this.f5156i = this.A.f13544a;
            this.j.b(makeMeasureSpec, makeMeasureSpec2, min);
            this.j.f(min);
        } else if (!this.n.f5171e) {
            this.f5156i.clear();
            this.A.a();
            if (a()) {
                this.j.b(this.A, makeMeasureSpec, makeMeasureSpec2, i3, this.n.f5167a, this.f5156i);
            } else {
                this.j.d(this.A, makeMeasureSpec, makeMeasureSpec2, i3, this.n.f5167a, this.f5156i);
            }
            this.f5156i = this.A.f13544a;
            this.j.a(makeMeasureSpec, makeMeasureSpec2);
            this.j.a();
            b bVar = this.n;
            bVar.f5168b = this.j.f13541c[bVar.f5167a];
            this.m.f5177c = this.n.f5168b;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.y = (View) recyclerView.getParent();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.v) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        k(i2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        super.onItemsMoved(recyclerView, i2, i3, i4);
        k(Math.min(i2, i3));
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        k(i2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        super.onItemsUpdated(recyclerView, i2, i3, obj);
        k(i2);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        int i3;
        this.k = recycler;
        this.l = state;
        int itemCount = state.getItemCount();
        if (itemCount != 0 || !state.isPreLayout()) {
            g();
            c();
            ensureLayoutState();
            this.j.d(itemCount);
            this.j.e(itemCount);
            this.j.c(itemCount);
            this.m.j = false;
            SavedState savedState = this.q;
            if (savedState != null && savedState.a(itemCount)) {
                this.r = this.q.f5165b;
            }
            if (!(this.n.f5172f && this.r == -1 && this.q == null)) {
                this.n.b();
                b(state, this.n);
                this.n.f5172f = true;
            }
            detachAndScrapAttachedViews(recycler);
            if (this.n.f5171e) {
                b(this.n, false, true);
            } else {
                a(this.n, false, true);
            }
            l(itemCount);
            if (this.n.f5171e) {
                a(recycler, state, this.m);
                i3 = this.m.f5179e;
                a(this.n, true, false);
                a(recycler, state, this.m);
                i2 = this.m.f5179e;
            } else {
                a(recycler, state, this.m);
                i2 = this.m.f5179e;
                b(this.n, true, false);
                a(recycler, state, this.m);
                i3 = this.m.f5179e;
            }
            if (getChildCount() <= 0) {
                return;
            }
            if (this.n.f5171e) {
                fixLayoutStartGap(i3 + fixLayoutEndGap(i2, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i2 + fixLayoutStartGap(i3, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.q = null;
        this.r = -1;
        this.s = Integer.MIN_VALUE;
        this.z = -1;
        this.n.b();
        this.w.clear();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.q = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.q;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState2.f5165b = getPosition(childClosestToStart);
            savedState2.f5166c = this.o.getDecoratedStart(childClosestToStart) - this.o.getStartAfterPadding();
        } else {
            savedState2.n();
        }
        return savedState2;
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i2, int i3) {
        while (i3 >= i2) {
            removeAndRecycleViewAt(i3, recycler);
            i3--;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!a()) {
            int a2 = a(i2, recycler, state);
            this.w.clear();
            return a2;
        }
        int f2 = f(i2);
        this.n.f5170d += f2;
        this.p.offsetChildren(-f2);
        return f2;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i2) {
        this.r = i2;
        this.s = Integer.MIN_VALUE;
        SavedState savedState = this.q;
        if (savedState != null) {
            savedState.n();
        }
        requestLayout();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (a()) {
            int a2 = a(i2, recycler, state);
            this.w.clear();
            return a2;
        }
        int f2 = f(i2);
        this.n.f5170d += f2;
        this.p.offsetChildren(-f2);
        return f2;
    }

    @Override // e.t.a.h.f.k.p.a
    public void setFlexLines(List<e.t.a.h.f.k.p.b> list) {
        this.f5156i = list;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i2) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i2);
        startSmoothScroll(linearSmoothScroller);
    }

    public FlexboxLayoutManager(Context context, int i2, int i3) {
        this.f5153f = -1;
        this.f5156i = new ArrayList();
        this.j = new e.t.a.h.f.k.p.c(this);
        this.n = new b();
        this.r = -1;
        this.s = Integer.MIN_VALUE;
        this.t = Integer.MIN_VALUE;
        this.u = Integer.MIN_VALUE;
        this.w = new SparseArray<>();
        this.z = -1;
        this.A = new c.b();
        h(i2);
        i(i3);
        g(4);
        setAutoMeasureEnabled(true);
        this.x = context;
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(View view, int i2, int i3) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (a()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // e.t.a.h.f.k.p.a
    public View b(int i2) {
        View view = this.w.get(i2);
        return view != null ? view : this.k.getViewForPosition(i2);
    }

    public final View c(int i2) {
        View c2 = c(0, getChildCount(), i2);
        if (c2 == null) {
            return null;
        }
        int i3 = this.j.f13541c[getPosition(c2)];
        if (i3 == -1) {
            return null;
        }
        return a(c2, this.f5156i.get(i3));
    }

    public List<e.t.a.h.f.k.p.b> d() {
        ArrayList arrayList = new ArrayList(this.f5156i.size());
        int size = this.f5156i.size();
        for (int i2 = 0; i2 < size; i2++) {
            e.t.a.h.f.k.p.b bVar = this.f5156i.get(i2);
            if (bVar.b() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public boolean e() {
        return this.f5154g;
    }

    public final void f() {
        int i2;
        if (a()) {
            i2 = getHeightMode();
        } else {
            i2 = getWidthMode();
        }
        this.m.f5176b = i2 == 0 || i2 == Integer.MIN_VALUE;
    }

    public final int e(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsUpdated(recyclerView, i2, i3);
        k(i2);
    }

    @Override // e.t.a.h.f.k.p.a
    public int b(int i2, int i3, int i4) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i3, i4, canScrollVertically());
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (a()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public int e(int i2) {
        return this.j.f13541c[i2];
    }

    public final int f(int i2) {
        int i3;
        boolean z = false;
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        c();
        boolean a2 = a();
        View view = this.y;
        int width = a2 ? view.getWidth() : view.getHeight();
        int width2 = a2 ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            z = true;
        }
        if (z) {
            int abs = Math.abs(i2);
            if (i2 < 0) {
                i3 = Math.min((width2 + this.n.f5170d) - width, abs);
            } else if (this.n.f5170d + i2 <= 0) {
                return i2;
            } else {
                i3 = this.n.f5170d;
            }
        } else if (i2 > 0) {
            return Math.min((width2 - this.n.f5170d) - width, i2);
        } else {
            if (this.n.f5170d + i2 >= 0) {
                return i2;
            }
            i3 = this.n.f5170d;
        }
        return -i3;
    }

    public final void g() {
        int layoutDirection = getLayoutDirection();
        int i2 = this.f5149b;
        boolean z = false;
        if (i2 == 0) {
            this.f5154g = layoutDirection == 1;
            if (this.f5150c == 2) {
                z = true;
            }
            this.f5155h = z;
        } else if (i2 == 1) {
            this.f5154g = layoutDirection != 1;
            if (this.f5150c == 2) {
                z = true;
            }
            this.f5155h = z;
        } else if (i2 == 2) {
            this.f5154g = layoutDirection == 1;
            if (this.f5150c == 2) {
                this.f5154g = !this.f5154g;
            }
            this.f5155h = false;
        } else if (i2 != 3) {
            this.f5154g = false;
            this.f5155h = false;
        } else {
            if (layoutDirection == 1) {
                z = true;
            }
            this.f5154g = z;
            if (this.f5150c == 2) {
                this.f5154g = !this.f5154g;
            }
            this.f5155h = true;
        }
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Creator<LayoutParams> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public float f5157b;

        /* renamed from: c  reason: collision with root package name */
        public float f5158c;

        /* renamed from: d  reason: collision with root package name */
        public int f5159d;

        /* renamed from: e  reason: collision with root package name */
        public float f5160e;

        /* renamed from: f  reason: collision with root package name */
        public int f5161f;

        /* renamed from: g  reason: collision with root package name */
        public int f5162g;

        /* renamed from: h  reason: collision with root package name */
        public int f5163h;

        /* renamed from: i  reason: collision with root package name */
        public int f5164i;
        public boolean j;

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
            this.f5157b = 0.0f;
            this.f5158c = 1.0f;
            this.f5159d = -1;
            this.f5160e = -1.0f;
            this.f5163h = ViewCompat.MEASURED_SIZE_MASK;
            this.f5164i = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int a() {
            return this.f5159d;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float b() {
            return this.f5158c;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int c() {
            return this.f5161f;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int d() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int e() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int f() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float g() {
            return this.f5157b;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public float h() {
            return this.f5160e;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int i() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int j() {
            return this.f5162g;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public boolean k() {
            return this.j;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int l() {
            return this.f5164i;
        }

        @Override // com.slzhibo.library.ui.view.widget.flexbox.FlexItem
        public int m() {
            return this.f5163h;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeFloat(this.f5157b);
            parcel.writeFloat(this.f5158c);
            parcel.writeInt(this.f5159d);
            parcel.writeFloat(this.f5160e);
            parcel.writeInt(this.f5161f);
            parcel.writeInt(this.f5162g);
            parcel.writeInt(this.f5163h);
            parcel.writeInt(this.f5164i);
            parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.f5157b = 0.0f;
            this.f5158c = 1.0f;
            this.f5159d = -1;
            this.f5160e = -1.0f;
            this.f5163h = ViewCompat.MEASURED_SIZE_MASK;
            this.f5164i = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f5157b = 0.0f;
            this.f5158c = 1.0f;
            this.f5159d = -1;
            this.f5160e = -1.0f;
            this.f5163h = ViewCompat.MEASURED_SIZE_MASK;
            this.f5164i = ViewCompat.MEASURED_SIZE_MASK;
            this.f5157b = parcel.readFloat();
            this.f5158c = parcel.readFloat();
            this.f5159d = parcel.readInt();
            this.f5160e = parcel.readFloat();
            this.f5161f = parcel.readInt();
            this.f5162g = parcel.readInt();
            this.f5163h = parcel.readInt();
            this.f5164i = parcel.readInt();
            this.j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public final void b(RecyclerView.State state, b bVar) {
        if (!a(state, bVar, this.q) && !a(state, bVar)) {
            bVar.a();
            bVar.f5167a = 0;
            bVar.f5168b = 0;
        }
    }

    public final View c(int i2, int i3, int i4) {
        c();
        ensureLayoutState();
        int startAfterPadding = this.o.getStartAfterPadding();
        int endAfterPadding = this.o.getEndAfterPadding();
        int i5 = i3 > i2 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            int position = getPosition(childAt);
            if (position >= 0 && position < i4) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.o.getDecoratedStart(childAt) >= startAfterPadding && this.o.getDecoratedEnd(childAt) <= endAfterPadding) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i2 += i5;
        }
        return view != null ? view : view2;
    }

    public final View d(int i2) {
        View c2 = c(getChildCount() - 1, -1, i2);
        if (c2 == null) {
            return null;
        }
        return b(c2, this.f5156i.get(this.j.f13541c[getPosition(c2)]));
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(View view, int i2, int i3, e.t.a.h.f.k.p.b bVar) {
        calculateItemDecorationsForChild(view, B);
        if (a()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            bVar.f13534e += leftDecorationWidth;
            bVar.f13535f += leftDecorationWidth;
            return;
        }
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        bVar.f13534e += topDecorationHeight;
        bVar.f13535f += topDecorationHeight;
    }

    public final boolean b(View view, int i2) {
        return (a() || !this.f5154g) ? this.o.getDecoratedEnd(view) <= i2 : this.o.getEnd() - this.o.getDecoratedStart(view) <= i2;
    }

    public final int d(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // e.t.a.h.f.k.p.a
    public View a(int i2) {
        return b(i2);
    }

    public final void b(RecyclerView.Recycler recycler, c cVar) {
        if (cVar.f5180f >= 0) {
            this.o.getEnd();
            int unused = cVar.f5180f;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i2 = childCount - 1;
                int i3 = this.j.f13541c[getPosition(getChildAt(i2))];
                if (i3 != -1) {
                    e.t.a.h.f.k.p.b bVar = this.f5156i.get(i3);
                    int i4 = childCount;
                    int i5 = i2;
                    while (i5 >= 0) {
                        View childAt = getChildAt(i5);
                        if (!a(childAt, cVar.f5180f)) {
                            break;
                        }
                        if (bVar.o == getPosition(childAt)) {
                            if (i3 <= 0) {
                                break;
                            }
                            i3 += cVar.f5183i;
                            bVar = this.f5156i.get(i3);
                            i4 = i5;
                        }
                        i5--;
                    }
                    i5 = i4;
                    recycleChildren(recycler, i5, i2);
                }
            }
        }
    }

    public final void c(RecyclerView.Recycler recycler, c cVar) {
        int childCount;
        if (cVar.f5180f >= 0 && (childCount = getChildCount()) != 0) {
            int i2 = this.j.f13541c[getPosition(getChildAt(0))];
            if (i2 != -1) {
                e.t.a.h.f.k.p.b bVar = this.f5156i.get(i2);
                int i3 = i2;
                int i4 = 0;
                int i5 = -1;
                while (i4 < childCount) {
                    View childAt = getChildAt(i4);
                    if (!b(childAt, cVar.f5180f)) {
                        break;
                    }
                    if (bVar.p == getPosition(childAt)) {
                        if (i3 >= this.f5156i.size() - 1) {
                            break;
                        }
                        i3 += cVar.f5183i;
                        bVar = this.f5156i.get(i3);
                        i5 = i4;
                    }
                    i4++;
                }
                i4 = i5;
                recycleChildren(recycler, 0, i4);
            }
        }
    }

    @Override // e.t.a.h.f.k.p.a
    public int a(int i2, int i3, int i4) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i3, i4, canScrollHorizontally());
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f5153f = -1;
        this.f5156i = new ArrayList();
        this.j = new e.t.a.h.f.k.p.c(this);
        this.n = new b();
        this.r = -1;
        this.s = Integer.MIN_VALUE;
        this.t = Integer.MIN_VALUE;
        this.u = Integer.MIN_VALUE;
        this.w = new SparseArray<>();
        this.z = -1;
        this.A = new c.b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i2, i3);
        int i4 = properties.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                if (properties.reverseLayout) {
                    h(3);
                } else {
                    h(2);
                }
            }
        } else if (properties.reverseLayout) {
            h(1);
        } else {
            h(0);
        }
        i(1);
        g(4);
        setAutoMeasureEnabled(true);
        this.x = context;
    }

    @Override // e.t.a.h.f.k.p.a
    public void a(int i2, View view) {
        this.w.put(i2, view);
    }

    public final boolean a(RecyclerView.State state, b bVar, SavedState savedState) {
        int i2;
        int i3;
        boolean z = false;
        if (!state.isPreLayout() && (i2 = this.r) != -1) {
            if (i2 < 0 || i2 >= state.getItemCount()) {
                this.r = -1;
                this.s = Integer.MIN_VALUE;
            } else {
                bVar.f5167a = this.r;
                bVar.f5168b = this.j.f13541c[bVar.f5167a];
                SavedState savedState2 = this.q;
                if (savedState2 != null && savedState2.a(state.getItemCount())) {
                    bVar.f5169c = this.o.getStartAfterPadding() + savedState.f5166c;
                    bVar.f5173g = true;
                    bVar.f5168b = -1;
                    return true;
                } else if (this.s == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.r);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if (this.r < getPosition(getChildAt(0))) {
                                z = true;
                            }
                            bVar.f5171e = z;
                        }
                        bVar.a();
                    } else if (this.o.getDecoratedMeasurement(findViewByPosition) > this.o.getTotalSpace()) {
                        bVar.a();
                        return true;
                    } else if (this.o.getDecoratedStart(findViewByPosition) - this.o.getStartAfterPadding() < 0) {
                        bVar.f5169c = this.o.getStartAfterPadding();
                        bVar.f5171e = false;
                        return true;
                    } else if (this.o.getEndAfterPadding() - this.o.getDecoratedEnd(findViewByPosition) < 0) {
                        bVar.f5169c = this.o.getEndAfterPadding();
                        bVar.f5171e = true;
                        return true;
                    } else {
                        if (bVar.f5171e) {
                            i3 = this.o.getDecoratedEnd(findViewByPosition) + this.o.getTotalSpaceChange();
                        } else {
                            i3 = this.o.getDecoratedStart(findViewByPosition);
                        }
                        bVar.f5169c = i3;
                    }
                    return true;
                } else {
                    if (a() || !this.f5154g) {
                        bVar.f5169c = this.o.getStartAfterPadding() + this.s;
                    } else {
                        bVar.f5169c = this.s - this.o.getEndPadding();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(e.t.a.h.f.k.p.b r22, c r23) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager.b(e.t.a.h.f.k.p.b, com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(e.t.a.h.f.k.p.b r26, c r27) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager.c(e.t.a.h.f.k.p.b, com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager$c):int");
    }

    public final boolean a(RecyclerView.State state, b bVar) {
        View view;
        int i2;
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        if (bVar.f5171e) {
            view = d(state.getItemCount());
        } else {
            view = c(state.getItemCount());
        }
        if (view == null) {
            return false;
        }
        bVar.a(view);
        if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
            if (this.o.getDecoratedStart(view) >= this.o.getEndAfterPadding() || this.o.getDecoratedEnd(view) < this.o.getStartAfterPadding()) {
                z = true;
            }
            if (z) {
                if (bVar.f5171e) {
                    i2 = this.o.getEndAfterPadding();
                } else {
                    i2 = this.o.getStartAfterPadding();
                }
                bVar.f5169c = i2;
            }
        }
        return true;
    }

    public final int a(RecyclerView.Recycler recycler, RecyclerView.State state, c cVar) {
        if (cVar.f5180f != Integer.MIN_VALUE) {
            if (cVar.f5175a < 0) {
                cVar.f5180f += cVar.f5175a;
            }
            a(recycler, cVar);
        }
        int i2 = cVar.f5175a;
        int i3 = cVar.f5175a;
        int i4 = 0;
        boolean a2 = a();
        while (true) {
            if ((i3 > 0 || this.m.f5176b) && cVar.a(state, this.f5156i)) {
                e.t.a.h.f.k.p.b bVar = this.f5156i.get(cVar.f5177c);
                cVar.f5178d = bVar.o;
                i4 += a(bVar, cVar);
                if (a2 || !this.f5154g) {
                    cVar.f5179e += bVar.a() * cVar.f5183i;
                } else {
                    cVar.f5179e -= bVar.a() * cVar.f5183i;
                }
                i3 -= bVar.a();
            }
        }
        cVar.f5175a -= i4;
        if (cVar.f5180f != Integer.MIN_VALUE) {
            cVar.f5180f += i4;
            if (cVar.f5175a < 0) {
                cVar.f5180f += cVar.f5175a;
            }
            a(recycler, cVar);
        }
        return i2 - cVar.f5175a;
    }

    public final void b(b bVar, boolean z, boolean z2) {
        if (z2) {
            f();
        } else {
            this.m.f5176b = false;
        }
        if (a() || !this.f5154g) {
            this.m.f5175a = bVar.f5169c - this.o.getStartAfterPadding();
        } else {
            this.m.f5175a = (this.y.getWidth() - bVar.f5169c) - this.o.getStartAfterPadding();
        }
        this.m.f5178d = bVar.f5167a;
        this.m.f5182h = 1;
        this.m.f5183i = -1;
        this.m.f5179e = bVar.f5169c;
        this.m.f5180f = Integer.MIN_VALUE;
        this.m.f5177c = bVar.f5168b;
        if (z && bVar.f5168b > 0 && this.f5156i.size() > bVar.f5168b) {
            c.f(this.m);
            this.m.f5178d -= this.f5156i.get(bVar.f5168b).b();
        }
    }

    public final void c() {
        if (this.o == null) {
            if (a()) {
                if (this.f5150c == 0) {
                    this.o = OrientationHelper.createHorizontalHelper(this);
                    this.p = OrientationHelper.createVerticalHelper(this);
                    return;
                }
                this.o = OrientationHelper.createVerticalHelper(this);
                this.p = OrientationHelper.createHorizontalHelper(this);
            } else if (this.f5150c == 0) {
                this.o = OrientationHelper.createVerticalHelper(this);
                this.p = OrientationHelper.createHorizontalHelper(this);
            } else {
                this.o = OrientationHelper.createHorizontalHelper(this);
                this.p = OrientationHelper.createVerticalHelper(this);
            }
        }
    }

    public final void a(RecyclerView.Recycler recycler, c cVar) {
        if (cVar.j) {
            if (cVar.f5183i == -1) {
                b(recycler, cVar);
            } else {
                c(recycler, cVar);
            }
        }
    }

    public final View b(View view, e.t.a.h.f.k.p.b bVar) {
        boolean a2 = a();
        int childCount = (getChildCount() - bVar.f13537h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f5154g || a2) {
                    if (this.o.getDecoratedEnd(view) >= this.o.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.o.getDecoratedStart(view) <= this.o.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final boolean a(View view, int i2) {
        return (a() || !this.f5154g) ? this.o.getDecoratedStart(view) >= this.o.getEnd() - i2 : this.o.getDecoratedEnd(view) <= i2;
    }

    public final int c(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    public final int a(e.t.a.h.f.k.p.b bVar, c cVar) {
        if (a()) {
            return b(bVar, cVar);
        }
        return c(bVar, cVar);
    }

    public final void b() {
        this.f5156i.clear();
        this.n.b();
        this.n.f5170d = 0;
    }

    @Override // e.t.a.h.f.k.p.a
    public boolean a() {
        int i2 = this.f5149b;
        return i2 == 0 || i2 == 1;
    }

    public final void a(b bVar, boolean z, boolean z2) {
        if (z2) {
            f();
        } else {
            this.m.f5176b = false;
        }
        if (a() || !this.f5154g) {
            this.m.f5175a = this.o.getEndAfterPadding() - bVar.f5169c;
        } else {
            this.m.f5175a = bVar.f5169c - getPaddingRight();
        }
        this.m.f5178d = bVar.f5167a;
        this.m.f5182h = 1;
        this.m.f5183i = 1;
        this.m.f5179e = bVar.f5169c;
        this.m.f5180f = Integer.MIN_VALUE;
        this.m.f5177c = bVar.f5168b;
        if (z && this.f5156i.size() > 1 && bVar.f5168b >= 0 && bVar.f5168b < this.f5156i.size() - 1) {
            c.e(this.m);
            this.m.f5178d += this.f5156i.get(bVar.f5168b).b();
        }
    }

    public final int b(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public final int a(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        c();
        int i3 = 1;
        this.m.j = true;
        boolean z = !a() && this.f5154g;
        if (!z ? i2 <= 0 : i2 >= 0) {
            i3 = -1;
        }
        int abs = Math.abs(i2);
        a(i3, abs);
        int a2 = this.m.f5180f + a(recycler, state, this.m);
        if (a2 < 0) {
            return 0;
        }
        if (z) {
            if (abs > a2) {
                i2 = (-i3) * a2;
            }
        } else if (abs > a2) {
            i2 = i3 * a2;
        }
        this.o.offsetChildren(-i2);
        this.m.f5181g = i2;
        return i2;
    }

    public final void a(int i2, int i3) {
        this.m.f5183i = i2;
        boolean a2 = a();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int i4 = 0;
        boolean z = !a2 && this.f5154g;
        if (i2 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.m.f5179e = this.o.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View b2 = b(childAt, this.f5156i.get(this.j.f13541c[position]));
            this.m.f5182h = 1;
            c cVar = this.m;
            cVar.f5178d = position + cVar.f5182h;
            if (this.j.f13541c.length <= this.m.f5178d) {
                this.m.f5177c = -1;
            } else {
                c cVar2 = this.m;
                cVar2.f5177c = this.j.f13541c[cVar2.f5178d];
            }
            if (z) {
                this.m.f5179e = this.o.getDecoratedStart(b2);
                this.m.f5180f = (-this.o.getDecoratedStart(b2)) + this.o.getStartAfterPadding();
                c cVar3 = this.m;
                if (cVar3.f5180f >= 0) {
                    i4 = this.m.f5180f;
                }
                cVar3.f5180f = i4;
            } else {
                this.m.f5179e = this.o.getDecoratedEnd(b2);
                this.m.f5180f = this.o.getDecoratedEnd(b2) - this.o.getEndAfterPadding();
            }
            if ((this.m.f5177c == -1 || this.m.f5177c > this.f5156i.size() - 1) && this.m.f5178d <= getFlexItemCount()) {
                int i5 = i3 - this.m.f5180f;
                this.A.a();
                if (i5 > 0) {
                    if (a2) {
                        this.j.a(this.A, makeMeasureSpec, makeMeasureSpec2, i5, this.m.f5178d, this.f5156i);
                    } else {
                        this.j.c(this.A, makeMeasureSpec, makeMeasureSpec2, i5, this.m.f5178d, this.f5156i);
                    }
                    this.j.b(makeMeasureSpec, makeMeasureSpec2, this.m.f5178d);
                    this.j.f(this.m.f5178d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.m.f5179e = this.o.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View a3 = a(childAt2, this.f5156i.get(this.j.f13541c[position2]));
            this.m.f5182h = 1;
            int i6 = this.j.f13541c[position2];
            if (i6 == -1) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.m.f5178d = position2 - this.f5156i.get(i6 - 1).b();
            } else {
                this.m.f5178d = -1;
            }
            this.m.f5177c = i6 > 0 ? i6 - 1 : 0;
            if (z) {
                this.m.f5179e = this.o.getDecoratedEnd(a3);
                this.m.f5180f = this.o.getDecoratedEnd(a3) - this.o.getEndAfterPadding();
                c cVar4 = this.m;
                if (cVar4.f5180f >= 0) {
                    i4 = this.m.f5180f;
                }
                cVar4.f5180f = i4;
            } else {
                this.m.f5179e = this.o.getDecoratedStart(a3);
                this.m.f5180f = (-this.o.getDecoratedStart(a3)) + this.o.getStartAfterPadding();
            }
        }
        c cVar5 = this.m;
        cVar5.f5175a = i3 - cVar5.f5180f;
    }

    public final View a(View view, e.t.a.h.f.k.p.b bVar) {
        boolean a2 = a();
        int i2 = bVar.f13537h;
        for (int i3 = 1; i3 < i2; i3++) {
            View childAt = getChildAt(i3);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.f5154g || a2) {
                    if (this.o.getDecoratedStart(view) <= this.o.getDecoratedStart(childAt)) {
                    }
                    view = childAt;
                } else {
                    if (this.o.getDecoratedEnd(view) >= this.o.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final boolean a(View view, boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int c2 = c(view);
        int e2 = e(view);
        int d2 = d(view);
        int b2 = b(view);
        return z ? (paddingLeft <= c2 && width >= d2) && (paddingTop <= e2 && height >= b2) : (c2 >= width || d2 >= paddingLeft) && (e2 >= height || b2 >= paddingTop);
    }

    public final View a(int i2, int i3, boolean z) {
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (a(childAt, z)) {
                return childAt;
            }
            i2 += i4;
        }
        return null;
    }
}

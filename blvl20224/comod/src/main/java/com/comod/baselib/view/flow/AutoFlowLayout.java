package com.comod.baselib.view.flow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.R$styleable;
import e.f.a.d.m0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AutoFlowLayout<T> extends ViewGroup {

    /* renamed from: d  reason: collision with root package name */
    public boolean f1061d;

    /* renamed from: f  reason: collision with root package name */
    public int f1063f;

    /* renamed from: g  reason: collision with root package name */
    public int f1064g;

    /* renamed from: h  reason: collision with root package name */
    public c f1065h;
    public boolean j;
    public View l;
    public e.f.a.e.d.a<T> n;
    public float o;
    public float p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public float u;
    public int v;
    public boolean w;
    public d x;

    /* renamed from: b  reason: collision with root package name */
    public List<List<View>> f1059b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public List<Integer> f1060c = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public List<Integer> f1062e = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public int f1066i = -1;
    public int k = 10;
    public List<View> m = new ArrayList();

    /* loaded from: classes.dex */
    public class a implements OnLongClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Integer f1067b;

        public a(Integer num) {
            this.f1067b = num;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (AutoFlowLayout.this.x == null) {
                return false;
            }
            AutoFlowLayout.this.x.a(((Integer) (this.f1067b.intValue() == -1 ? view.getTag() : this.f1067b)).intValue(), view);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class b implements OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Integer f1069b;

        public b(Integer num) {
            this.f1069b = num;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AutoFlowLayout.this.j) {
                if (AutoFlowLayout.this.m.contains(view)) {
                    AutoFlowLayout.this.m.remove(view);
                    view.setSelected(false);
                } else if (AutoFlowLayout.this.m.size() >= AutoFlowLayout.this.k) {
                    Context context = AutoFlowLayout.this.getContext();
                    m0.c(context, "最多可选择" + AutoFlowLayout.this.k + "个标签");
                    return;
                } else {
                    view.setSelected(true);
                    AutoFlowLayout.this.m.add(view);
                    AutoFlowLayout.this.l = view;
                }
            } else if (view.isSelected()) {
                view.setSelected(false);
            } else {
                if (AutoFlowLayout.this.l != null) {
                    AutoFlowLayout.this.l.setSelected(false);
                }
                view.setSelected(true);
                AutoFlowLayout.this.l = view;
            }
            if (AutoFlowLayout.this.f1065h != null) {
                AutoFlowLayout.this.f1065h.a(((Integer) (this.f1069b.intValue() == -1 ? view.getTag() : this.f1069b)).intValue(), view);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(int i2, View view);
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(int i2, View view);
    }

    public AutoFlowLayout(Context context) {
        super(context);
    }

    public final void c(int i2, int i3) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s && this.t) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.u);
            paint.setColor(this.v);
            for (int i2 = 0; i2 < this.r; i2++) {
                int i3 = 0;
                while (true) {
                    int i4 = this.q;
                    if (i3 < i4) {
                        View childAt = getChildAt((i4 * i2) + i3);
                        if (i3 == this.q - 1) {
                            if (i2 != this.r - 1) {
                                canvas.drawLine(childAt.getLeft() - (this.o / 2.0f), (this.p / 2.0f) + childAt.getBottom(), childAt.getRight(), (this.p / 2.0f) + childAt.getBottom(), paint);
                            }
                        } else if (i2 == this.r - 1) {
                            canvas.drawLine((this.o / 2.0f) + childAt.getRight(), childAt.getTop() - (this.p / 2.0f), (this.o / 2.0f) + childAt.getRight(), childAt.getBottom(), paint);
                        } else {
                            if (i3 == 0) {
                                canvas.drawLine(childAt.getLeft(), (this.p / 2.0f) + childAt.getBottom(), (this.o / 2.0f) + childAt.getRight(), (this.p / 2.0f) + childAt.getBottom(), paint);
                            } else {
                                canvas.drawLine(childAt.getLeft() - (this.o / 2.0f), (this.p / 2.0f) + childAt.getBottom(), (this.o / 2.0f) + childAt.getRight(), (this.p / 2.0f) + childAt.getBottom(), paint);
                            }
                            if (i2 == 0) {
                                canvas.drawLine((this.o / 2.0f) + childAt.getRight(), childAt.getTop(), (this.o / 2.0f) + childAt.getRight(), (this.p / 2.0f) + childAt.getBottom(), paint);
                            } else {
                                canvas.drawLine((this.o / 2.0f) + childAt.getRight(), childAt.getTop() - (this.p / 2.0f), (this.o / 2.0f) + childAt.getRight(), (this.p / 2.0f) + childAt.getBottom(), paint);
                            }
                        }
                        i3++;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new MarginLayoutParams(super.generateDefaultLayoutParams());
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    public List<View> getCheckedViews() {
        if (this.j) {
            return this.m;
        }
        this.m.add(this.l);
        return this.m;
    }

    public int getColumnNumbers() {
        return this.q;
    }

    public int getCutLineColor() {
        return this.v;
    }

    public float getCutLineWidth() {
        return this.u;
    }

    public float getHorizontalSpace() {
        return this.o;
    }

    public int getMaxLineNumbers() {
        return this.f1063f;
    }

    public int getRowNumbers() {
        return this.r;
    }

    public View getSelectedView() {
        return this.l;
    }

    public float getVerticalSpace() {
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.s) {
            c();
        } else {
            b();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.s) {
            b(i2, i3);
        } else {
            a(i2, i3);
        }
    }

    public void setAdapter(e.f.a.e.d.a<T> aVar) {
        this.n = aVar;
        if (this.n.a() != 0) {
            for (int i2 = 0; i2 < this.n.a(); i2++) {
                addView(this.n.a(i2));
            }
            requestLayout();
        }
    }

    public void setAllViews(List<View> list) {
        removeAllViews();
        if (!(list == null || list.size() == 0)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                addView(list.get(i2));
            }
            requestLayout();
        }
    }

    public void setColumnNumbers(int i2) {
        this.q = i2;
        requestLayout();
    }

    public void setCutLine(boolean z) {
        this.t = z;
        invalidate();
    }

    public void setCutLineColor(int i2) {
        this.v = i2;
        invalidate();
    }

    public void setCutLineWidth(float f2) {
        this.u = f2;
        invalidate();
    }

    public void setHorizontalSpace(int i2) {
        this.o = i2;
        requestLayout();
    }

    public void setLineCenter(boolean z) {
        this.w = z;
        requestLayout();
    }

    public void setMaxLines(int i2) {
        this.f1063f = i2;
        requestLayout();
    }

    public void setMultiChecked(boolean z) {
        this.j = z;
    }

    public void setOnItemClickListener(c cVar) {
        this.f1065h = cVar;
    }

    public void setOnLongItemClickListener(d dVar) {
        this.x = dVar;
    }

    public void setRowNumbers(int i2) {
        this.r = i2;
        requestLayout();
    }

    public void setSingleLine(boolean z) {
        this.f1061d = z;
        requestLayout();
    }

    public void setVerticalSpace(int i2) {
        this.p = i2;
        requestLayout();
    }

    public void setmMustCheckedNum(int i2) {
        this.k = i2;
    }

    public final void b(int i2, int i3) {
        int i4;
        int size = MeasureSpec.getSize(i2);
        int size2 = MeasureSpec.getSize(i3);
        int mode = MeasureSpec.getMode(i2);
        int mode2 = MeasureSpec.getMode(i3);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (this.r == 0) {
            this.r = getChildCount() % this.q == 0 ? getChildCount() / this.q : (getChildCount() / this.q) + 1;
        }
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i4 = this.r;
            if (i5 >= i4) {
                break;
            }
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int i11 = this.q;
                if (i8 < i11) {
                    View childAt = getChildAt((i11 * i5) + i8);
                    if (childAt != null) {
                        mode2 = mode2;
                        mode = mode;
                        if (childAt.getVisibility() != 8) {
                            measureChild(childAt, i2, i3);
                            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                            i9 += childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                            i10 = Math.max(i10, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                        }
                    } else {
                        mode = mode;
                        mode2 = mode2;
                    }
                    i8++;
                }
            }
            i6 = Math.max(i9, i6);
            i7 += i10;
            i5++;
        }
        int i12 = (int) (i6 + (this.o * (this.q - 1)) + paddingLeft + paddingRight);
        size2 = (int) (i7 + (this.p * (i4 - 1)) + paddingBottom + paddingTop);
        if (i12 > size) {
            i12 = size;
        }
        if (size2 > size2) {
            size2 = size2;
        }
        if (mode == 1073741824) {
            i12 = size;
        }
        if (mode2 != 1073741824) {
        }
        setMeasuredDimension(i12, size2);
    }

    public final void c() {
        int i2;
        int i3;
        this.m.clear();
        this.f1066i = -1;
        int width = getWidth();
        int height = getHeight();
        MarginLayoutParams marginLayoutParams = (MarginLayoutParams) getChildAt(0).getLayoutParams();
        float f2 = this.o;
        int paddingLeft = (((int) ((((width - getPaddingLeft()) - getPaddingRight()) - (f2 * (i2 - 1))) / this.q)) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
        float f3 = this.p;
        int paddingTop = (((int) ((((height - getPaddingTop()) - getPaddingBottom()) - (f3 * (i3 - 1))) / this.r)) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
        for (int i4 = 0; i4 < this.r; i4++) {
            int i5 = 0;
            while (true) {
                int i6 = this.q;
                if (i5 < i6) {
                    View childAt = getChildAt((i6 * i4) + i5);
                    if (childAt != null) {
                        this.f1066i++;
                        if (childAt.getVisibility() != 8) {
                            a(childAt, (Integer) (-1));
                            int i7 = marginLayoutParams.leftMargin;
                            int paddingLeft2 = ((int) (getPaddingLeft() + (i5 * (paddingLeft + this.o)))) + ((marginLayoutParams.rightMargin + i7) * i5) + i7;
                            int i8 = marginLayoutParams.topMargin;
                            int paddingTop2 = ((int) (getPaddingTop() + (i4 * (paddingTop + this.p)))) + ((marginLayoutParams.bottomMargin + i8) * i4) + i8;
                            childAt.layout(paddingLeft2, paddingTop2, paddingLeft2 + paddingLeft, paddingTop + paddingTop2);
                        }
                    }
                    i5++;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(LayoutParams layoutParams) {
        return new MarginLayoutParams(layoutParams);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AutoFlowLayout);
        this.f1061d = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_singleLine, false);
        this.f1063f = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_maxLines, Integer.MAX_VALUE);
        this.j = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_multiChecked, false);
        this.o = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_horizontalSpace, 0.0f);
        this.p = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_verticalSpace, 0.0f);
        this.q = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_columnNumbers, 0);
        this.r = obtainStyledAttributes.getInteger(R$styleable.AutoFlowLayout_rowNumbers, 0);
        this.v = obtainStyledAttributes.getColor(R$styleable.AutoFlowLayout_cutLineColor, getResources().getColor(17170432));
        this.u = obtainStyledAttributes.getDimension(R$styleable.AutoFlowLayout_cutLineWidth, 1.0f);
        this.t = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_cutLine, false);
        this.w = obtainStyledAttributes.getBoolean(R$styleable.AutoFlowLayout_lineCenter, false);
        if (this.q != 0) {
            this.s = true;
        }
        obtainStyledAttributes.recycle();
    }

    public AutoFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public AutoFlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }

    public final void a(int i2, int i3) {
        int i4 = 0;
        this.f1064g = 0;
        int size = MeasureSpec.getSize(i2);
        int size2 = MeasureSpec.getSize(i3);
        int mode = MeasureSpec.getMode(i2);
        int mode2 = MeasureSpec.getMode(i3);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int childCount = getChildCount();
        int i5 = 0;
        size = 0;
        while (true) {
            if (i4 >= childCount) {
                paddingTop = size2;
                break;
            }
            View childAt = getChildAt(i4);
            measureChild(childAt, i2, i3);
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
            paddingTop = size2;
            int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            int i6 = paddingLeft + measuredWidth;
            if (i6 > size) {
                size = Math.max(paddingLeft, measuredWidth);
                paddingTop += i5;
                this.f1064g++;
                if (this.f1064g >= this.f1063f) {
                    c(i4 + 1, childCount);
                    break;
                } else if (this.f1061d) {
                    c(i4 + 1, childCount);
                    break;
                } else {
                    i5 = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            } else {
                i5 = Math.max(i5, measuredHeight);
                paddingLeft = i6;
            }
            if (i4 == childCount - 1) {
                paddingTop += i5;
                size = Math.max(size, paddingLeft);
            }
            i4++;
            size2 = paddingTop;
        }
        if (mode != 1073741824) {
        }
        if (mode2 == 1073741824) {
        }
        setMeasuredDimension(size, paddingTop);
    }

    public final void b() {
        List<List<View>> list;
        this.f1066i = -1;
        this.f1064g = 0;
        this.f1059b.clear();
        this.f1062e.clear();
        this.f1060c.clear();
        this.m.clear();
        int width = getWidth();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        ArrayList arrayList2 = arrayList;
        int i2 = paddingTop;
        int i3 = paddingLeft;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (marginLayoutParams.leftMargin + measuredWidth + marginLayoutParams.rightMargin + getPaddingRight() + i3 > width) {
                this.f1062e.add(Integer.valueOf(i2));
                this.f1059b.add(arrayList2);
                this.f1060c.add(Integer.valueOf(marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + getPaddingRight() + i3));
                arrayList2 = new ArrayList();
                this.f1064g++;
                if (this.f1064g >= this.f1063f) {
                    c(i4 + 1, childCount);
                } else if (this.f1061d) {
                    c(i4 + 1, childCount);
                } else {
                    i3 = 0;
                }
                i3 = 0;
                break;
            }
            i3 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            i2 = Math.max(i2, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            arrayList2.add(childAt);
        }
        this.f1062e.add(Integer.valueOf(i2));
        this.f1059b.add(arrayList2);
        this.f1060c.add(Integer.valueOf(i3));
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        int size = this.f1059b.size();
        if (this.f1059b.get(list.size() - 1).size() == 0) {
            size = this.f1059b.size() - 1;
        }
        int i5 = paddingTop2;
        int i6 = paddingLeft2;
        int i7 = 0;
        while (i7 < size) {
            List<View> list2 = this.f1059b.get(i7);
            int intValue = this.f1062e.get(i7).intValue();
            if (this.w && this.f1060c.get(i7).intValue() < getWidth()) {
                i6 += (getWidth() - this.f1060c.get(i7).intValue()) / 2;
            }
            for (int i8 = 0; i8 < list2.size(); i8++) {
                View view = list2.get(i8);
                this.f1066i++;
                if (view.getVisibility() != 8) {
                    a(view, (Integer) (-1));
                    MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view.getLayoutParams();
                    int i9 = marginLayoutParams2.leftMargin + i6;
                    int i10 = marginLayoutParams2.topMargin + i5;
                    view.layout(i9, i10, view.getMeasuredWidth() + i9, view.getMeasuredHeight() + i10);
                    i6 += view.getMeasuredWidth() + marginLayoutParams2.rightMargin + marginLayoutParams2.leftMargin;
                }
            }
            MarginLayoutParams marginLayoutParams3 = (MarginLayoutParams) getChildAt(0).getLayoutParams();
            int paddingLeft3 = getPaddingLeft();
            i5 += intValue + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
            i7++;
            i6 = paddingLeft3;
        }
    }

    public final void a(View view, Integer num) {
        if (view.getTag() == null) {
            view.setTag(Integer.valueOf(this.f1066i));
        }
        view.setOnLongClickListener(new a(num));
        view.setOnClickListener(new b(num));
    }

    public boolean a() {
        if (getChildCount() <= 0) {
            return false;
        }
        removeAllViews();
        return true;
    }
}

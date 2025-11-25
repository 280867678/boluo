package com.comod.baselib.view.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v4.text.TextUtilsCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.R$styleable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: b  reason: collision with root package name */
    public List<List<View>> f1087b;

    /* renamed from: c  reason: collision with root package name */
    public List<Integer> f1088c;

    /* renamed from: d  reason: collision with root package name */
    public List<Integer> f1089d;

    /* renamed from: e  reason: collision with root package name */
    public int f1090e;

    /* renamed from: f  reason: collision with root package name */
    public List<View> f1091f;

    public FlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1087b = new ArrayList();
        this.f1088c = new ArrayList();
        this.f1089d = new ArrayList();
        this.f1091f = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.f1090e = obtainStyledAttributes.getInt(R$styleable.TagFlowLayout_tag_gravity, -1);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (this.f1090e == -1) {
                this.f1090e = 1;
            } else {
                this.f1090e = -1;
            }
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.f1087b.clear();
        this.f1088c.clear();
        this.f1089d.clear();
        this.f1091f.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + i7 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                    this.f1088c.add(Integer.valueOf(i6));
                    this.f1087b.add(this.f1091f);
                    this.f1089d.add(Integer.valueOf(i7));
                    i6 = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    this.f1091f = new ArrayList();
                    i7 = 0;
                }
                i7 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                i6 = Math.max(i6, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                this.f1091f.add(childAt);
            }
        }
        this.f1088c.add(Integer.valueOf(i6));
        this.f1089d.add(Integer.valueOf(i7));
        this.f1087b.add(this.f1091f);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.f1087b.size();
        int i9 = paddingTop;
        int i10 = paddingLeft;
        int i11 = 0;
        while (i11 < size) {
            this.f1091f = this.f1087b.get(i11);
            int intValue = this.f1088c.get(i11).intValue();
            int intValue2 = this.f1089d.get(i11).intValue();
            int i12 = this.f1090e;
            if (i12 == -1) {
                i10 = getPaddingLeft();
            } else if (i12 == 0) {
                i10 = ((width - intValue2) / 2) + getPaddingLeft();
            } else if (i12 == 1) {
                i10 = (width - (intValue2 + getPaddingLeft())) - getPaddingRight();
                Collections.reverse(this.f1091f);
            }
            for (int i13 = 0; i13 < this.f1091f.size(); i13++) {
                View view = this.f1091f.get(i13);
                if (view.getVisibility() != 8) {
                    MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view.getLayoutParams();
                    int i14 = marginLayoutParams2.leftMargin + i10;
                    int i15 = marginLayoutParams2.topMargin + i9;
                    view.layout(i14, i15, view.getMeasuredWidth() + i14, view.getMeasuredHeight() + i15);
                    i10 += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            i9 += intValue;
            i11++;
            i10 = i10;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int size = MeasureSpec.getSize(i2);
        int mode = MeasureSpec.getMode(i2);
        int size2 = MeasureSpec.getSize(i3);
        int mode2 = MeasureSpec.getMode(i3);
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                if (i8 == childCount - 1) {
                    i4 = Math.max(i5, i4);
                    i7 += i6;
                }
                size2 = size2;
            } else {
                measureChild(childAt, i2, i3);
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                size2 = size2;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i9 = i5 + measuredWidth;
                if (i9 > (size - getPaddingLeft()) - getPaddingRight()) {
                    i4 = Math.max(i4, i5);
                    i7 += i6;
                } else {
                    measuredHeight = Math.max(i6, measuredHeight);
                    measuredWidth = i9;
                }
                if (i8 == childCount - 1) {
                    i4 = Math.max(measuredWidth, i4);
                    i7 += measuredHeight;
                }
                i6 = measuredHeight;
                i5 = measuredWidth;
            }
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + i4 + getPaddingLeft();
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? size2 : i7 + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(LayoutParams layoutParams) {
        return new MarginLayoutParams(layoutParams);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }
}

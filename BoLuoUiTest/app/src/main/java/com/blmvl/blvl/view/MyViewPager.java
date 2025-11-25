package com.blmvl.blvl.view;



import android.content.Context;
import android.content.res.TypedArray;

import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.viewpager.widget.ViewPager;


public class MyViewPager extends ViewPager {

    /* renamed from: b */
    public boolean f1573b;

    public MyViewPager(Context context) {
        this(context, null);
    }

    @Override // android.support.p001v4.view.ViewPager
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f1573b) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // android.support.p001v4.view.ViewPager
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f1573b) {
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void setCanScroll(boolean z) {
        this.f1573b = z;
    }

    public MyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.R.styleable.ActionBar);
        this.f1573b = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
    }
}

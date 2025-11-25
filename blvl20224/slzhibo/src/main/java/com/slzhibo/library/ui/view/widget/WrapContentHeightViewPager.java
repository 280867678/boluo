package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public class WrapContentHeightViewPager extends ViewPager {

    /* renamed from: b  reason: collision with root package name */
    public int f5027b;

    /* renamed from: c  reason: collision with root package name */
    public int f5028c = 0;

    /* renamed from: d  reason: collision with root package name */
    public HashMap<Integer, View> f5029d = new LinkedHashMap();

    public WrapContentHeightViewPager(Context context) {
        super(context);
    }

    public void a(int i2) {
        this.f5027b = i2;
        if (this.f5029d.size() > i2) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, this.f5028c);
            } else {
                layoutParams.height = this.f5028c;
            }
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public void onMeasure(int i2, int i3) {
        int size = this.f5029d.size();
        int i4 = this.f5027b;
        if (size > i4) {
            View view = this.f5029d.get(Integer.valueOf(i4));
            view.measure(i2, View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f5028c = view.getMeasuredHeight();
        }
        if (this.f5029d.size() != 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(this.f5028c, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        }
        super.onMeasure(i2, i3);
    }

    public void setViewForPosition(View view, int i2) {
        this.f5029d.put(Integer.valueOf(i2), view);
    }

    public WrapContentHeightViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

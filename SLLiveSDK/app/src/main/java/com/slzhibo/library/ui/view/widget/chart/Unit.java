package com.slzhibo.library.ui.view.widget.chart;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.util.Log;

public class Unit implements Comparable<Unit>, Cloneable {
    private final ValueAnimator VALUEANIMATOR = ValueAnimator.ofFloat(0.0f, 1.0f);
    private String extX;
    private float percent = 1.0f;
    private final float value;
    private PointF xy;

    public Unit(float f) {
        this.value = f;
    }

    public float getValue() {
        return this.value;
    }

    public int getFormatValue() {
        Log.i("meme", "原始值：" + this.value);
        return Math.round(this.value);
    }

    /* access modifiers changed from: package-private */
    public void setXY(PointF pointF) {
        this.xy = pointF;
    }

    /* access modifiers changed from: package-private */
    public PointF getXY() {
        return this.xy;
    }

    /* access modifiers changed from: package-private */
    public float getPercent() {
        return this.percent;
    }

    /* access modifiers changed from: package-private */
    public void cancelToEndAnim() {
        if (this.VALUEANIMATOR.isRunning()) {
            this.VALUEANIMATOR.cancel();
        }
        this.percent = 1.0f;
    }

    public int compareTo(Unit unit) {
        float f = this.value;
        float f2 = unit.value;
        if (f == f2) {
            return 0;
        }
        return f > f2 ? 1 : -1;
    }

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof Unit)) {
            return false;
        }
        Unit unit = (Unit) obj;
        return (this.value == unit.value && this.extX == unit.extX) || ((str = this.extX) != null && str.equals(unit.extX));
    }

    public String toString() {
        return "Unit{xy=" + this.xy + ",value =" + this.value + '}';
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public Unit clone() {
        try {
            return (Unit) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}

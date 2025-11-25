package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes.dex */
public class LineGradientPagerIndicator extends LinePagerIndicator {
    public int[] n;
    public float[] o;

    public LineGradientPagerIndicator(Context context) {
        super(context);
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        float[] fArr;
        int[] iArr = this.n;
        if (!(iArr == null || (fArr = this.o) == null)) {
            RectF rectF = this.m;
            this.j.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, iArr, fArr, Shader.TileMode.MIRROR));
        }
        super.onDraw(canvas);
    }

    public void setGradientColorList(int[] iArr) {
        this.n = iArr;
    }

    public void setGradientPositionList(float[] fArr) {
        this.o = fArr;
    }
}

package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
//import android.support.v4.internal.view.SupportMenu;
import android.view.View;

import androidx.core.internal.view.SupportMenu;

import com.slzhibo.library.ui.view.widget.magicindicator.FragmentContainerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class TestPagerIndicator extends View implements IPagerIndicator {
    private final RectF mInnerRect = new RectF();
    private int mInnerRectColor;
    private final RectF mOutRect = new RectF();
    private int mOutRectColor;
    private Paint mPaint;
    private List<PositionData> mPositionDataList;

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public TestPagerIndicator(Context context) {
        super(context);
        init(context);
    }

    @SuppressLint("RestrictedApi")
    private void init(Context context) {
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mOutRectColor = SupportMenu.CATEGORY_MASK;
        this.mInnerRectColor = -16711936;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        this.mPaint.setColor(this.mOutRectColor);
        canvas.drawRect(this.mOutRect, this.mPaint);
        this.mPaint.setColor(this.mInnerRectColor);
        canvas.drawRect(this.mInnerRect, this.mPaint);
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.mPositionDataList;
        if (list != null && !list.isEmpty()) {
            PositionData imitativePositionData = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i);
            PositionData imitativePositionData2 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, i + 1);
            RectF rectF = this.mOutRect;
            int i3 = imitativePositionData.mLeft;
            rectF.left = ((float) i3) + (((float) (imitativePositionData2.mLeft - i3)) * f);
            int i4 = imitativePositionData.mTop;
            rectF.top = ((float) i4) + (((float) (imitativePositionData2.mTop - i4)) * f);
            int i5 = imitativePositionData.mRight;
            rectF.right = ((float) i5) + (((float) (imitativePositionData2.mRight - i5)) * f);
            int i6 = imitativePositionData.mBottom;
            rectF.bottom = ((float) i6) + (((float) (imitativePositionData2.mBottom - i6)) * f);
            RectF rectF2 = this.mInnerRect;
            int i7 = imitativePositionData.mContentLeft;
            rectF2.left = ((float) i7) + (((float) (imitativePositionData2.mContentLeft - i7)) * f);
            int i8 = imitativePositionData.mContentTop;
            rectF2.top = ((float) i8) + (((float) (imitativePositionData2.mContentTop - i8)) * f);
            int i9 = imitativePositionData.mContentRight;
            rectF2.right = ((float) i9) + (((float) (imitativePositionData2.mContentRight - i9)) * f);
            int i10 = imitativePositionData.mContentBottom;
            rectF2.bottom = ((float) i10) + (((float) (imitativePositionData2.mContentBottom - i10)) * f);
            invalidate();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    public void onPositionDataProvide(List<PositionData> list) {
        this.mPositionDataList = list;
    }

    public int getOutRectColor() {
        return this.mOutRectColor;
    }

    public void setOutRectColor(int i) {
        this.mOutRectColor = i;
    }

    public int getInnerRectColor() {
        return this.mInnerRectColor;
    }

    public void setInnerRectColor(int i) {
        this.mInnerRectColor = i;
    }
}

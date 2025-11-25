package com.slzhibo.library.ui.view.widget.chart;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
//import android.support.v4.internal.view.SupportMenu;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;

import androidx.core.internal.view.SupportMenu;

import com.slzhibo.library.R;
import com.slzhibo.library.model.LYModelDataEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SuitLines extends View {
    private final List<ValueAnimator> animators;
    private int basePadding;
    private final Paint basePaint;
    private ValueAnimator clickHintAnimator;
    private int countOfY;
    Paint coverLinePaint;
    private final Map<Integer, List<Unit>> datas;
    private int defaultXyColor;
    private float defaultXySize;
    private final List<Unit> dynamicList;
    private int edgeEffectColor;
    private final EdgeEffect edgeEffectLeft;
    private final EdgeEffect edgeEffectRight;
    private boolean forceToDraw;
    private final Handler handler;
    private boolean hasAbsorbLeft;
    private boolean hasAbsorbRight;
    private int hintColor;
    private final Paint hintPaint;
    private boolean isAniming;
    private boolean isDynamicMode;
    boolean isStop;
    private float lastOffset;
    private float lastX;
    private int lineStyle;
    private int lineType;
    private RectF linesArea;
    private int maxOfVisible;
    private float maxOffset;
    private final int maxVelocity;
    private final float[] minAndMaxOfY;
    private boolean needCoverLine;
    private boolean needEdgeEffect;
    private boolean needShowHint;
    private float offset;
    private float orientationX;
    private final List<Paint> paints;
    private final Path pathDynamic;
    private final List<Path> paths;
    private float realBetween;
    private final Scroller scroller;
    private int[] suitEdge;
    private final Path tmpPath;
    private VelocityTracker velocityTracker;
    private final Paint xyPaint;
    private Bitmap yAreaBuffer;
    private Bitmap yGridBuffer;
    private float zeroAxisValue;

    public SuitLines(Context context) {
        this(context, null);
    }

    public SuitLines(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint("RestrictedApi")
    public SuitLines(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.handler = new Handler(Looper.getMainLooper());
        new LinearInterpolator();
        new OvershootInterpolator(3.0f);
        this.basePaint = new Paint(1);
        this.xyPaint = new Paint(1);
        this.hintPaint = new Paint(1);
        this.hintColor = SupportMenu.CATEGORY_MASK;
        this.defaultXyColor = -7829368;
        this.defaultXySize = 8.0f;
        this.paints = new ArrayList();
        this.paths = new ArrayList();
        this.pathDynamic = new Path();
        this.tmpPath = new Path();
        this.coverLinePaint = new Paint(1);
        this.datas = new HashMap();
        this.animators = new ArrayList();
        this.maxOfVisible = 20;
        this.basePadding = 4;
        this.countOfY = 5;
        this.minAndMaxOfY = new float[2];
        this.needEdgeEffect = true;
        this.edgeEffectColor = -7829368;
        this.needShowHint = true;
        this.lineType = 0;
        this.lineStyle = 0;
        this.dynamicList = new ArrayList();
        initOptionalState(context, attributeSet);
        this.basePadding = Util.dip2px((float) this.basePadding);
        this.maxVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ViewConfiguration.get(context).getScaledEdgeSlop();
        this.scroller = new Scroller(context);
        this.edgeEffectLeft = new EdgeEffect(context);
        this.edgeEffectRight = new EdgeEffect(context);
        setEdgeEffectColor(this.edgeEffectColor);
        this.basePaint.setColor(this.defaultXyColor);
        this.basePaint.setStyle(Paint.Style.STROKE);
        this.basePaint.setStrokeWidth((float) Util.dip2px(2.0f));
        this.coverLinePaint.setStyle(Paint.Style.STROKE);
        this.coverLinePaint.setStrokeWidth((float) Util.dip2px(5.0f));
        setLineStyle(0);
        this.xyPaint.setTextSize(Util.size2sp(this.defaultXySize, getContext()));
        this.xyPaint.setColor(this.defaultXyColor);
        this.hintPaint.setTextSize(Util.size2sp(12.0f, getContext()));
        this.hintPaint.setColor(this.hintColor);
        this.hintPaint.setStyle(Paint.Style.STROKE);
        this.hintPaint.setStrokeWidth(2.0f);
        this.hintPaint.setTextAlign(Paint.Align.CENTER);
        new Paint();
    }

    private void initOptionalState(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.suitlines);
        this.defaultXySize = obtainStyledAttributes.getFloat(R.styleable.suitlines_fq_xySize, this.defaultXySize);
        this.defaultXyColor = obtainStyledAttributes.getColor(R.styleable.suitlines_fq_xyColor, this.defaultXyColor);
        this.lineType = obtainStyledAttributes.getInt(R.styleable.suitlines_fq_lineType, 0);
        this.lineStyle = obtainStyledAttributes.getInt(R.styleable.suitlines_fq_lineStyle, 0);
        this.needEdgeEffect = obtainStyledAttributes.getBoolean(R.styleable.suitlines_fq_needEdgeEffect, this.needEdgeEffect);
        this.edgeEffectColor = obtainStyledAttributes.getColor(R.styleable.suitlines_fq_colorEdgeEffect, this.edgeEffectColor);
        this.needShowHint = obtainStyledAttributes.getBoolean(R.styleable.suitlines_fq_needClickHint, this.needShowHint);
        this.hintColor = obtainStyledAttributes.getColor(R.styleable.suitlines_fq_colorHint, this.hintColor);
        this.maxOfVisible = obtainStyledAttributes.getInt(R.styleable.suitlines_fq_maxOfVisible, this.maxOfVisible);
        this.countOfY = obtainStyledAttributes.getInt(R.styleable.suitlines_fq_countOfY, this.countOfY);
        obtainStyledAttributes.recycle();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        calcAreas();
        if (!this.datas.isEmpty()) {
            calcUnitXY();
        }
        if (!this.dynamicList.isEmpty()) {
            calcUnitXYDynamic();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.isDynamicMode) {
            if (this.dynamicList.isEmpty() || this.isAniming) {
                recycleVelocityTracker();
                return false;
            }
        } else if (this.datas.isEmpty() || this.isAniming) {
            recycleVelocityTracker();
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.orientationX = motionEvent.getX() - this.lastX;
                    onScroll(this.orientationX);
                    this.lastX = motionEvent.getX();
                    this.velocityTracker.addMovement(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.lastX = motionEvent.getX(0);
                    } else if (actionMasked == 6) {
                        int pointerId = motionEvent.getPointerId(0);
                        for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                            if (motionEvent.getPointerId(i) <= pointerId) {
                                pointerId = motionEvent.getPointerId(i);
                            }
                        }
                        if (motionEvent.getPointerId(motionEvent.getActionIndex()) == pointerId) {
                            pointerId = motionEvent.getPointerId(motionEvent.getActionIndex() + 1);
                        }
                        this.lastX = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            this.velocityTracker.addMovement(motionEvent);
            this.velocityTracker.computeCurrentVelocity(1000, (float) this.maxVelocity);
            int xVelocity = (int) this.velocityTracker.getXVelocity();
            this.velocityTracker.clear();
            if (isArriveAtLeftEdge() || isArriveAtRightEdge()) {
                this.edgeEffectLeft.onRelease();
                this.edgeEffectRight.onRelease();
            } else {
                this.scroller.fling((int) motionEvent.getX(), (int) motionEvent.getY(), xVelocity / 2, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
                invalidate();
            }
            this.lastX = motionEvent.getX();
            return super.onTouchEvent(motionEvent);
        }
        this.lastX = motionEvent.getX();
        motionEvent.getY();
        this.scroller.abortAnimation();
        initOrResetVelocityTracker();
        this.velocityTracker.addMovement(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            onScroll(((float) this.scroller.getCurrX()) - this.lastX);
            this.lastX = (float) this.scroller.getCurrX();
            if (this.needEdgeEffect) {
                if (!this.hasAbsorbLeft && isArriveAtLeftEdge()) {
                    this.hasAbsorbLeft = true;
                    this.edgeEffectLeft.onAbsorb((int) this.scroller.getCurrVelocity());
                } else if (!this.hasAbsorbRight && isArriveAtRightEdge()) {
                    this.hasAbsorbRight = true;
                    this.edgeEffectRight.onAbsorb((int) this.scroller.getCurrVelocity());
                }
            }
            postInvalidate();
            return;
        }
        this.hasAbsorbLeft = false;
        this.hasAbsorbRight = false;
    }

    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (!this.datas.isEmpty() && this.needEdgeEffect) {
            if (!this.edgeEffectLeft.isFinished()) {
                canvas.save();
                canvas.rotate(-90.0f);
                RectF rectF = this.linesArea;
                canvas.translate(-rectF.bottom, rectF.left);
                this.edgeEffectLeft.setSize((int) this.linesArea.height(), (int) this.linesArea.height());
                if (this.edgeEffectLeft.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
            if (!this.edgeEffectRight.isFinished()) {
                canvas.save();
                canvas.rotate(90.0f);
                RectF rectF2 = this.linesArea;
                canvas.translate(rectF2.top, -rectF2.right);
                this.edgeEffectRight.setSize((int) this.linesArea.height(), (int) this.linesArea.height());
                if (this.edgeEffectRight.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
        }
    }

    public void setDynamicMode(boolean z) {
        this.isDynamicMode = z;
        if (z) {
            cancelAllAnims();
            reset();
            this.realBetween = (((this.linesArea.width() * 3.0f) + this.linesArea.left) / 30.0f) / 30.0f;
            List<Unit> list = this.dynamicList;
            if (list != null && list.size() > 0) {
                List<Unit> list2 = this.dynamicList;
                this.maxOffset = (Math.abs(list2.get(list2.size() - 1).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                return;
            }
            return;
        }
        Map<Integer, List<Unit>> map = this.datas;
        if (map != null && map.get(0) != null) {
            this.maxOffset = (Math.abs(this.datas.get(0).get(this.datas.get(0).size() - 1).getXY().x) - this.linesArea.width()) - this.linesArea.left;
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isDynamicMode) {
            if (!this.dynamicList.isEmpty()) {
                canvas.save();
                RectF rectF = this.linesArea;
                canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
                canvas.translate(this.offset, 0.0f);
                this.suitEdge = findSuitEdgeInVisual2Dynamic();
                int[] iArr = this.suitEdge;
                drawLinesDynamic(canvas, iArr[0], iArr[1]);
                this.lastOffset = this.offset;
                this.forceToDraw = false;
                canvas.restore();
            }
        } else if (!this.datas.isEmpty()) {
            canvas.save();
            RectF rectF2 = this.linesArea;
            canvas.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
            canvas.translate(this.offset, 0.0f);
            if (!this.paths.isEmpty() && !this.forceToDraw && !this.isAniming) {
                float f = this.lastOffset;
                float f2 = this.offset;
                if (f == f2 || noNeedCalcEdge(f2)) {
                    drawExsitDirectly(canvas);
                    int i = (this.lastOffset > this.offset ? 1 : (this.lastOffset == this.offset ? 0 : -1));
                    this.lastOffset = this.offset;
                    this.forceToDraw = false;
                    canvas.restore();
                }
            }
            this.suitEdge = findSuitEdgeInVisual2();
            int[] iArr2 = this.suitEdge;
            drawLines(canvas, iArr2[0], iArr2[1]);
            int i2 = (this.lastOffset > this.offset ? 1 : (this.lastOffset == this.offset ? 0 : -1));
            this.lastOffset = this.offset;
            this.forceToDraw = false;
            canvas.restore();
        }
    }

    private boolean noNeedCalcEdge(float f) {
        return this.suitEdge != null && !(this.datas.get(0).get(this.suitEdge[0]).getXY().x > this.linesArea.left - f) && !(this.datas.get(0).get(this.suitEdge[1]).getXY().x < this.linesArea.right - f);
    }

    private void onScroll(float f) {
        float f2 = 0.0f;
        if (this.maxOffset > 0.0f) {
            this.offset += f;
            float f3 = this.offset;
            if (f3 <= 0.0f) {
                float abs = Math.abs(f3);
                float f4 = this.maxOffset;
                f2 = abs > f4 ? -f4 : this.offset;
            }
            this.offset = f2;
            invalidate();
        }
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 == null) {
            this.velocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker2.clear();
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            this.velocityTracker = null;
        }
    }

    private boolean isArriveAtLeftEdge() {
        return this.offset == 0.0f && this.orientationX > 0.0f;
    }

    private boolean isArriveAtRightEdge() {
        return Math.abs(this.offset) == Math.abs(this.maxOffset) && this.orientationX < 0.0f;
    }

    private int[] findSuitEdgeInVisual2() {
        int i;
        int i2;
        float f = this.offset;
        if (f == 0.0f) {
            i = Math.min(this.datas.get(0).size() - 1, this.maxOfVisible - 1);
            i2 = 0;
        } else if (Math.abs(f) == this.maxOffset) {
            int size = this.datas.get(0).size() - 1;
            i = size;
            i2 = (size - this.maxOfVisible) + 1;
        } else {
            i2 = (int) (Math.abs(this.offset) / this.realBetween);
            i = this.maxOfVisible + i2;
        }
        return new int[]{i2, i};
    }

    private int[] findSuitEdgeInVisual2Dynamic() {
        int i;
        int i2;
        float f = this.offset;
        if (f == 0.0f) {
            i = this.dynamicList.size() - 1;
            i2 = 0;
        } else if (Math.abs(f) == this.maxOffset) {
            int size = this.dynamicList.size() - 1;
            i = size;
            i2 = (int) (((float) size) - (this.linesArea.width() / this.realBetween));
        } else {
            i2 = (int) (Math.abs(this.offset) / this.realBetween);
            i = (int) (((float) i2) + (this.linesArea.width() / this.realBetween));
        }
        return new int[]{i2, i};
    }

    private void drawLines(Canvas canvas, int i, int i2) {
        for (int i3 = 0; i3 < this.paths.size(); i3++) {
            this.paths.get(i3).reset();
        }
        for (int i4 = i; i4 <= i2; i4++) {
            for (int i5 = 0; i5 < this.datas.size(); i5++) {
                Unit unit = this.datas.get(Integer.valueOf(i5)).get(i4);
                float f = this.zeroAxisValue;
                float percent = f - ((f - unit.getXY().y) * unit.getPercent());
                if (i4 == i) {
                    this.paths.get(i5).moveTo(unit.getXY().x, percent);
                } else {
                    int i6 = this.lineType;
                    if (i6 == 1) {
                        this.paths.get(i5).lineTo(unit.getXY().x, percent);
                    } else if (i6 == 0) {
                        Unit unit2 = this.datas.get(Integer.valueOf(i5)).get(i4 - 1);
                        float f2 = this.zeroAxisValue;
                        this.paths.get(i5).cubicTo((unit2.getXY().x + unit.getXY().x) / 2.0f, f2 - ((f2 - unit2.getXY().y) * unit2.getPercent()), (unit2.getXY().x + unit.getXY().x) / 2.0f, percent, unit.getXY().x, percent);
                    }
                    if (!this.needCoverLine && isLineFill() && i4 == i2) {
                        this.paths.get(i5).lineTo(unit.getXY().x, this.linesArea.bottom);
                        this.paths.get(i5).lineTo(this.datas.get(Integer.valueOf(i5)).get(i).getXY().x, this.linesArea.bottom);
                        this.paths.get(i5).close();
                    }
                }
            }
        }
        drawExsitDirectly(canvas);
    }

    private void drawLinesDynamic(Canvas canvas, int i, int i2) {
        this.pathDynamic.reset();
        for (int i3 = i; i3 <= i2; i3++) {
            Unit unit = this.dynamicList.get(i3);
            float f = this.zeroAxisValue;
            float percent = f - ((f - unit.getXY().y) * unit.getPercent());
            if (i3 == i) {
                this.pathDynamic.moveTo(unit.getXY().x, percent);
            } else {
                int i4 = this.lineType;
                if (i4 == 1) {
                    this.pathDynamic.lineTo(unit.getXY().x, percent);
                } else if (i4 == 0) {
                    Unit unit2 = this.dynamicList.get(i3 - 1);
                    this.pathDynamic.quadTo((unit2.getXY().x + unit.getXY().x) / 2.0f, (unit2.getXY().y + percent) / 2.0f, unit.getXY().x, percent);
                }
                if (!this.needCoverLine && isLineFill() && i3 == i2) {
                    this.pathDynamic.lineTo(unit.getXY().x, this.linesArea.bottom);
                    this.pathDynamic.lineTo(this.dynamicList.get(i).getXY().x, this.linesArea.bottom);
                    this.pathDynamic.close();
                }
            }
        }
        drawExsitDirectlyDynamic(canvas);
    }

    private void drawExsitDirectly(Canvas canvas) {
        boolean z;
        for (int i = 0; i < this.datas.size(); i++) {
            if (!isLineFill() || !(z = this.needCoverLine)) {
                canvas.drawPath(this.paths.get(i), this.paints.get(i));
            } else if (z) {
                this.coverLinePaint.setColor(Util.tryGetStartColorOfLinearGradient((LinearGradient) this.paints.get(i).getShader()));
                canvas.save();
                RectF rectF = this.linesArea;
                float f = rectF.left;
                float f2 = this.offset;
                canvas.clipRect(f - f2, rectF.top, rectF.right - f2, rectF.bottom);
                canvas.drawPath(this.paths.get(i), this.coverLinePaint);
                canvas.restore();
                this.tmpPath.set(this.paths.get(i));
                this.tmpPath.lineTo(this.datas.get(Integer.valueOf(i)).get(this.suitEdge[1]).getXY().x, this.linesArea.bottom);
                this.tmpPath.lineTo(this.datas.get(Integer.valueOf(i)).get(this.suitEdge[0]).getXY().x, this.linesArea.bottom);
                this.tmpPath.close();
                canvas.drawPath(this.tmpPath, this.paints.get(i));
                this.tmpPath.reset();
            }
        }
    }

    private void drawExsitDirectlyDynamic(Canvas canvas) {
        canvas.drawPath(this.pathDynamic, this.basePaint);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Paint buildNewPaint() {
        Paint paint = new Paint();
        paint.set(this.basePaint);
        return paint;
    }

    public void clearDynamicPath() {
        this.isStop = false;
        this.pathDynamic.reset();
        this.dynamicList.clear();
        this.offset = 0.0f;
        this.maxOffset = 0.0f;
        invalidate();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void feedInternal(Map<Integer, List<Unit>> map, List<Paint> list, boolean z) {
        cancelAllAnims();
        reset();
        if (map.isEmpty()) {
            invalidate();
        } else if (map.size() == list.size()) {
            this.paints.clear();
            this.paints.addAll(list);
            if (map.size() != this.paths.size()) {
                this.paths.clear();
                for (int i = 0; i < map.size(); i++) {
                    this.paths.add(new Path());
                }
            }
            this.datas.putAll(map);
            calcAreas();
            calcUnitXY();
            this.forceToDraw = true;
            invalidate();
        } else {
            throw new IllegalArgumentException("线的数量应该和画笔数量对应");
        }
    }

    public void addValue(final Unit unit) {
        if (this.isDynamicMode && !this.isStop) {
            this.handler.post(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.chart.SuitLines.AnonymousClass1 */

                public void run() {
                    SuitLines.this.dynamicList.add(unit);
                    SuitLines.this.calcAreas();
                    SuitLines.this.calcUnitXYDynamic();
                    SuitLines.this.forceToDraw = true;
                    SuitLines.this.invalidate();
                }
            });
        }
    }

    public LYModelDataEntity.Data getCustomLYModelDataEntity() {
        int i;
        LYModelDataEntity.Data data = new LYModelDataEntity.Data();
        StringBuffer stringBuffer = new StringBuffer();
        List<Unit> list = this.dynamicList;
        if (list == null || list.size() <= 0) {
            i = 0;
        } else {
            List<Unit> list2 = this.dynamicList;
            i = new BigDecimal((double) Math.abs(list2.get(list2.size() - 1).getXY().x)).divide(new BigDecimal((double) (this.linesArea.width() * 3.0f)), 2, 4).multiply(new BigDecimal(30)).intValue();
            if (i == 0) {
                i = 1;
            }
            int i2 = i * 2;
            int size = this.dynamicList.size() % i2 == 0 ? this.dynamicList.size() / i2 : (this.dynamicList.size() / i2) + 1;
            for (int i3 = 0; i3 < this.dynamicList.size(); i3 += size) {
                stringBuffer.append(this.dynamicList.get(i3).getFormatValue());
                stringBuffer.append(",");
            }
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return data;
        }
        data.waveBand = stringBuffer.substring(0, stringBuffer.length() - 1);
        data.duration = String.valueOf(i);
        return data;
    }

    public int getCustomTime() {
        List<Unit> list = this.dynamicList;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        List<Unit> list2 = this.dynamicList;
        int intValue = new BigDecimal((double) Math.abs(list2.get(list2.size() - 1).getXY().x)).divide(new BigDecimal((double) (this.linesArea.width() * 3.0f)), 2, 4).multiply(new BigDecimal(30)).intValue();
        if (intValue == 0) {
            return 1;
        }
        return intValue;
    }

    public void setMinAndMaxOfY(float f, float f2) {
        float[] fArr = this.minAndMaxOfY;
        fArr[0] = f;
        fArr[1] = f2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void calcAreas() {
        float max = Math.max(this.xyPaint.measureText("00"), Math.max(this.xyPaint.measureText(String.valueOf(this.minAndMaxOfY[0])), this.xyPaint.measureText(String.valueOf(this.minAndMaxOfY[1]))));
        RectF rectF = new RectF((float) (getPaddingLeft() + this.basePadding), (float) (getPaddingTop() + this.basePadding), (float) ((getMeasuredWidth() - getPaddingRight()) - this.basePadding), (float) (getMeasuredHeight() - getPaddingBottom()));
        float f = rectF.left;
        float f2 = rectF.top;
        int i = this.basePadding;
        RectF rectF2 = new RectF(f, f2, max + f + ((float) i), rectF.bottom - ((float) (i * 2)));
        this.linesArea = new RectF(rectF2.right + 1.0f, rectF2.top, rectF.right, rectF2.bottom);
        Log.i("meme", "linesArea = " + this.linesArea);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void calcUnitXYDynamic() {
        float[] fArr = this.minAndMaxOfY;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.realBetween = (((this.linesArea.width() * 3.0f) + this.linesArea.left) / 30.0f) / 30.0f;
        Log.i("meme", "calcUnitXYDynamic...realBetween = " + this.realBetween);
        float strokeWidth = this.basePaint.getStrokeWidth() / 2.0f;
        for (int i = 0; i < this.dynamicList.size(); i++) {
            float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.dynamicList.get(i).getValue())).subtract(new BigDecimal(Float.toString(this.minAndMaxOfY[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
            Unit unit = this.dynamicList.get(i);
            RectF rectF = this.linesArea;
            unit.setXY(new PointF(rectF.left + (this.realBetween * ((float) i)), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
            if (i == this.dynamicList.size() - 1) {
                this.maxOffset = (Math.abs(this.dynamicList.get(i).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                if (Math.abs(this.dynamicList.get(i).getXY().x) >= (this.linesArea.width() * 3.0f) + this.linesArea.left) {
                    this.isStop = true;
                }
                if (this.maxOffset > 0.0f) {
                    onScroll(-this.realBetween);
                }
            }
        }
        RectF rectF2 = this.linesArea;
        float f = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.minAndMaxOfY;
        this.zeroAxisValue = f + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    private void calcUnitXY() {
        float[] fArr = this.minAndMaxOfY;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.realBetween = this.linesArea.width() / ((float) (this.maxOfVisible - 1));
        float strokeWidth = this.paints.get(0).getStrokeWidth() / 2.0f;
        for (int i = 0; i < this.datas.get(0).size(); i++) {
            for (int i2 = 0; i2 < this.datas.size(); i2++) {
                float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.datas.get(Integer.valueOf(i2)).get(i).getValue())).subtract(new BigDecimal(Float.toString(this.minAndMaxOfY[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
                Unit unit = this.datas.get(Integer.valueOf(i2)).get(i);
                RectF rectF = this.linesArea;
                unit.setXY(new PointF(rectF.left + (this.realBetween * ((float) i)), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
                if (i == this.datas.get(0).size() - 1) {
                    this.maxOffset = (Math.abs(this.datas.get(Integer.valueOf(i2)).get(i).getXY().x) - this.linesArea.width()) - this.linesArea.left;
                }
            }
        }
        RectF rectF2 = this.linesArea;
        float f = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.minAndMaxOfY;
        this.zeroAxisValue = f + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    private void cancelAllAnims() {
        this.handler.removeCallbacksAndMessages(null);
        this.scroller.abortAnimation();
        ValueAnimator valueAnimator = this.clickHintAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.clickHintAnimator.removeAllUpdateListeners();
            this.clickHintAnimator.cancel();
            this.hintPaint.setAlpha(100);
            this.clickHintAnimator = null;
        }
        if (!this.animators.isEmpty()) {
            for (int i = 0; i < this.animators.size(); i++) {
                this.animators.get(i).removeAllUpdateListeners();
                if (this.animators.get(i).isRunning()) {
                    this.animators.get(i).cancel();
                }
            }
            this.animators.clear();
        }
        if (!this.datas.isEmpty()) {
            for (List<Unit> list : this.datas.values()) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    list.get(i2).cancelToEndAnim();
                }
            }
        }
        for (int i3 = 0; i3 < this.paths.size(); i3++) {
            this.paths.get(i3).reset();
        }
        invalidate();
    }

    private void reset() {
        invalidateYBuffer();
        this.offset = 0.0f;
        this.realBetween = 0.0f;
        this.suitEdge = null;
        this.datas.clear();
    }

    private void invalidateYBuffer() {
        Bitmap bitmap = this.yAreaBuffer;
        if (bitmap != null) {
            bitmap.recycle();
            this.yAreaBuffer = null;
        }
        Bitmap bitmap2 = this.yGridBuffer;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.yGridBuffer = null;
        }
    }

    public boolean isLineFill() {
        return this.basePaint.getStyle() == Paint.Style.FILL;
    }

    public void setLineStyle(int i) {
        this.lineStyle = i;
        this.basePaint.setPathEffect(this.lineStyle == 1 ? new DashPathEffect(new float[]{(float) Util.dip2px(3.0f), (float) Util.dip2px(6.0f)}, 0.0f) : null);
        if (!this.datas.isEmpty()) {
            for (int i2 = 0; i2 < this.paints.size(); i2++) {
                this.forceToDraw = true;
                this.paints.get(i2).setPathEffect(this.basePaint.getPathEffect());
            }
            postInvalidate();
        }
    }

    public void setEdgeEffectColor(int i) {
        this.needEdgeEffect = true;
        this.edgeEffectColor = i;
        Util.trySetColorForEdgeEffect(this.edgeEffectLeft, this.edgeEffectColor);
        Util.trySetColorForEdgeEffect(this.edgeEffectRight, this.edgeEffectColor);
        postInvalidate();
    }

    public void feed(List<Unit> list) {
        if (list != null && !list.isEmpty()) {
            final HashMap hashMap = new HashMap();
            hashMap.put(0, list);
            this.handler.post(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.chart.SuitLines.AnonymousClass2 */

                public void run() {
                    SuitLines suitLines = SuitLines.this;
                    suitLines.feedInternal(hashMap, Arrays.asList(suitLines.buildNewPaint()), false);
                }
            });
        }
    }

    public boolean hasCustomData() {
        List<Unit> list = this.dynamicList;
        return list != null && list.size() > 0;
    }
}

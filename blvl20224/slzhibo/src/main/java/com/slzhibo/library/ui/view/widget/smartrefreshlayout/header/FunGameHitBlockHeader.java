package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.support.annotation.NonNull;
import android.support.v4.graphics.ColorUtils;
import android.util.AttributeSet;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class FunGameHitBlockHeader extends FunGameView {
    public static final int BLOCK_HORIZONTAL_NUM = 3;
    public static final float BLOCK_POSITION_RATIO = 0.08f;
    public static final int BLOCK_VERTICAL_NUM = 5;
    public static final float BLOCK_WIDTH_RATIO = 0.01806f;
    public static final int DEFAULT_ANGLE = 30;
    public static final float DIVIDING_LINE_SIZE = 1.0f;
    public static final float RACKET_POSITION_RATIO = 0.8f;
    public static final int SPEED = 3;
    public float BALL_RADIUS;
    public int angle;
    public float blockHeight;
    public int blockHorizontalNum;
    public float blockLeft;
    public Paint blockPaint;
    public float blockWidth;
    public float cx;
    public float cy;
    public boolean isLeft;
    public List<Point> pointList;
    public float racketLeft;
    public int speed;

    public FunGameHitBlockHeader(Context context) {
        this(context, null);
    }

    public boolean checkTouchBlock(float f2, float f3) {
        int i2 = (int) ((((f2 - this.blockLeft) - this.BALL_RADIUS) - this.speed) / this.blockWidth);
        if (i2 == this.blockHorizontalNum) {
            i2--;
        }
        int i3 = (int) (f3 / this.blockHeight);
        if (i3 == 5) {
            i3--;
        }
        Point point = new Point();
        point.set(i2, i3);
        boolean z = false;
        Iterator<Point> it = this.pointList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().equals(point.x, point.y)) {
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (!z) {
            this.pointList.add(point);
        }
        return !z;
    }

    public boolean checkTouchRacket(float f2) {
        float f3 = f2 - this.controllerPosition;
        return f3 >= 0.0f && f3 <= ((float) this.controllerSize);
    }

    public void drawBallPath(Canvas canvas, int i2) {
        int i3;
        this.mPaint.setColor(this.mModelColor);
        float f2 = this.cx;
        if (f2 <= this.blockLeft + (this.blockHorizontalNum * this.blockWidth) + ((i3 - 1) * 1.0f) + this.BALL_RADIUS && checkTouchBlock(f2, this.cy)) {
            this.isLeft = false;
        }
        if (this.cx <= this.blockLeft + this.BALL_RADIUS) {
            this.isLeft = false;
        }
        float f3 = this.cx;
        float f4 = this.BALL_RADIUS;
        float f5 = this.racketLeft;
        if (f3 + f4 < f5 || f3 - f4 >= f5 + this.blockWidth) {
            if (this.cx > i2) {
                this.status = 2;
            }
        } else if (checkTouchRacket(this.cy)) {
            if (this.pointList.size() == this.blockHorizontalNum * 5) {
                this.status = 2;
                return;
            }
            this.isLeft = true;
        }
        float f6 = this.cy;
        float f7 = this.BALL_RADIUS;
        if (f6 <= f7 + 1.0f) {
            this.angle = 150;
        } else if (f6 >= (this.mHeaderHeight - f7) - 1.0f) {
            this.angle = TbsListener.ErrorCode.ROM_NOT_ENOUGH;
        }
        if (this.isLeft) {
            this.cx -= this.speed;
        } else {
            this.cx += this.speed;
        }
        this.cy -= ((float) Math.tan(Math.toRadians(this.angle))) * this.speed;
        canvas.drawCircle(this.cx, this.cy, this.BALL_RADIUS, this.mPaint);
        invalidate();
    }

    public void drawColorBlock(Canvas canvas) {
        boolean z;
        int i2 = 0;
        while (true) {
            int i3 = this.blockHorizontalNum;
            if (i2 < i3 * 5) {
                int i4 = i2 / i3;
                int i5 = i2 % i3;
                Iterator<Point> it = this.pointList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().equals(i5, i4)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    this.blockPaint.setColor(ColorUtils.setAlphaComponent(this.lModelColor, 255 / (i5 + 1)));
                    float f2 = this.blockLeft;
                    float f3 = this.blockWidth;
                    float f4 = f2 + (i5 * (f3 + 1.0f));
                    float f5 = i4;
                    float f6 = this.blockHeight;
                    float f7 = (f5 * (f6 + 1.0f)) + 1.0f;
                    canvas.drawRect(f4, f7, f4 + f3, f7 + f6, this.blockPaint);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void drawGame(Canvas canvas, int i2, int i3) {
        drawColorBlock(canvas);
        drawRacket(canvas);
        int i4 = this.status;
        if (i4 == 1 || i4 == 3 || i4 == 4 || isInEditMode()) {
            drawBallPath(canvas, i2);
        }
    }

    public void drawRacket(Canvas canvas) {
        this.mPaint.setColor(this.rModelColor);
        float f2 = this.racketLeft;
        float f3 = this.controllerPosition;
        canvas.drawRect(f2, f3, f2 + this.blockWidth, f3 + this.controllerSize, this.mPaint);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        int measuredWidth = getMeasuredWidth();
        this.blockHeight = ((i2 * 1.0f) / 5.0f) - 1.0f;
        float f2 = measuredWidth;
        this.blockWidth = 0.01806f * f2;
        this.blockLeft = 0.08f * f2;
        this.racketLeft = f2 * 0.8f;
        this.controllerSize = (int) (this.blockHeight * 1.6f);
        super.onInitialized(refreshKernel, i2, i3);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void resetConfigParams() {
        this.cx = this.racketLeft - (this.BALL_RADIUS * 3.0f);
        this.cy = (int) (this.mHeaderHeight * 0.5f);
        this.controllerPosition = 1.0f;
        this.angle = 30;
        this.isLeft = true;
        List<Point> list = this.pointList;
        if (list == null) {
            this.pointList = new ArrayList();
        } else {
            list.clear();
        }
    }

    public FunGameHitBlockHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_FunGameHitBlockHeader);
        this.speed = obtainStyledAttributes.getInt(R$styleable.Common_FunGameHitBlockHeader_common_fghBallSpeed, SmartUtil.dp2px(3.0f));
        this.blockHorizontalNum = obtainStyledAttributes.getInt(R$styleable.Common_FunGameHitBlockHeader_common_fghBlockHorizontalNum, 3);
        obtainStyledAttributes.recycle();
        this.blockPaint = new Paint(1);
        this.blockPaint.setStyle(Paint.Style.FILL);
        this.BALL_RADIUS = SmartUtil.dp2px(4.0f);
    }
}

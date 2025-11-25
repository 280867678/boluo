package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.support.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import android.util.AttributeSet;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class FunGameHitBlockHeader extends FunGameView {
    protected static final int BLOCK_HORIZONTAL_NUM = 3;
    protected static final float BLOCK_POSITION_RATIO = 0.08f;
    protected static final int BLOCK_VERTICAL_NUM = 5;
    protected static final float BLOCK_WIDTH_RATIO = 0.01806f;
    protected static final int DEFAULT_ANGLE = 30;
    static final float DIVIDING_LINE_SIZE = 1.0f;
    protected static final float RACKET_POSITION_RATIO = 0.8f;
    protected static final int SPEED = 3;
    protected float BALL_RADIUS;
    protected int angle;
    protected float blockHeight;
    protected int blockHorizontalNum;
    protected float blockLeft;
    protected Paint blockPaint;
    protected float blockWidth;
    protected float cx;
    protected float cy;
    protected boolean isLeft;
    protected List<Point> pointList;
    protected float racketLeft;
    protected int speed;

    public FunGameHitBlockHeader(Context context) {
        this(context, null);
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

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        int measuredWidth = getMeasuredWidth();
        this.blockHeight = ((i * DIVIDING_LINE_SIZE) / 5.0f) - DIVIDING_LINE_SIZE;
        float f = measuredWidth;
        this.blockWidth = BLOCK_WIDTH_RATIO * f;
        this.blockLeft = BLOCK_POSITION_RATIO * f;
        this.racketLeft = f * RACKET_POSITION_RATIO;
        this.controllerSize = (int) (this.blockHeight * 1.6f);
        super.onInitialized(refreshKernel, i, i2);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    protected void resetConfigParams() {
        this.cx = this.racketLeft - (this.BALL_RADIUS * 3.0f);
        this.cy = (int) (this.mHeaderHeight * 0.5f);
        this.controllerPosition = DIVIDING_LINE_SIZE;
        this.angle = 30;
        this.isLeft = true;
        List<Point> list = this.pointList;
        if (list == null) {
            this.pointList = new ArrayList();
        } else {
            list.clear();
        }
    }

    protected boolean checkTouchRacket(float f) {
        float f2 = f - this.controllerPosition;
        return f2 >= 0.0f && f2 <= ((float) this.controllerSize);
    }

    protected boolean checkTouchBlock(float f, float f2) {
        int i = (int) ((((f - this.blockLeft) - this.BALL_RADIUS) - this.speed) / this.blockWidth);
        if (i == this.blockHorizontalNum) {
            i--;
        }
        int i2 = (int) (f2 / this.blockHeight);
        if (i2 == 5) {
            i2--;
        }
        Point point = new Point();
        point.set(i, i2);
        boolean z = false;
        Iterator<Point> it2 = this.pointList.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().equals(point.x, point.y)) {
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

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    protected void drawGame(Canvas canvas, int i, int i2) {
        drawColorBlock(canvas);
        drawRacket(canvas);
        int i3 = this.status;
        if (i3 == 1 || i3 == 3 || i3 == 4 || isInEditMode()) {
            drawBallPath(canvas, i);
        }
    }

    protected void drawRacket(Canvas canvas) {
        this.mPaint.setColor(this.rModelColor);
        float f = this.racketLeft;
        float f2 = this.controllerPosition;
        canvas.drawRect(f, f2, f + this.blockWidth, f2 + this.controllerSize, this.mPaint);
    }

    protected void drawBallPath(Canvas canvas, int i) {
        int i2;
        this.mPaint.setColor(this.mModelColor);
        float f = this.cx;
        if (f <= this.blockLeft + (this.blockHorizontalNum * this.blockWidth) + ((i2 - 1) * DIVIDING_LINE_SIZE) + this.BALL_RADIUS && checkTouchBlock(f, this.cy)) {
            this.isLeft = false;
        }
        if (this.cx <= this.blockLeft + this.BALL_RADIUS) {
            this.isLeft = false;
        }
        float f2 = this.cx;
        float f3 = this.BALL_RADIUS;
        float f4 = this.racketLeft;
        if (f2 + f3 < f4 || f2 - f3 >= f4 + this.blockWidth) {
            if (this.cx > i) {
                this.status = 2;
            }
        } else if (checkTouchRacket(this.cy)) {
            if (this.pointList.size() == this.blockHorizontalNum * 5) {
                this.status = 2;
                return;
            }
            this.isLeft = true;
        }
        float f5 = this.cy;
        float f6 = this.BALL_RADIUS;
        if (f5 <= f6 + DIVIDING_LINE_SIZE) {
            this.angle = 150;
        } else if (f5 >= (this.mHeaderHeight - f6) - DIVIDING_LINE_SIZE) {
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

    protected void drawColorBlock(Canvas canvas) {
        boolean z;
        int i = 0;
        while (true) {
            int i2 = this.blockHorizontalNum;
            if (i < i2 * 5) {
                int i3 = i / i2;
                int i4 = i % i2;
                Iterator<Point> it2 = this.pointList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().equals(i4, i3)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    this.blockPaint.setColor(ColorUtils.setAlphaComponent(this.lModelColor, 255 / (i4 + 1)));
                    float f = this.blockLeft;
                    float f2 = this.blockWidth;
                    float f3 = f + (i4 * (f2 + DIVIDING_LINE_SIZE));
                    float f4 = i3;
                    float f5 = this.blockHeight;
                    float f6 = (f4 * (f5 + DIVIDING_LINE_SIZE)) + DIVIDING_LINE_SIZE;
                    canvas.drawRect(f3, f6, f3 + f2, f6 + f5, this.blockPaint);
                }
                i++;
            } else {
                return;
            }
        }
    }
}

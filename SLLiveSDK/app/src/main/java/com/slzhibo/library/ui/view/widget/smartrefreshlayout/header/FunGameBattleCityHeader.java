package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
//import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.util.SparseArray;

import androidx.annotation.NonNull;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class FunGameBattleCityHeader extends FunGameView {
    protected static final int DEFAULT_BULLET_NUM_SPACING = 360;
    protected static final int DEFAULT_ENEMY_TANK_NUM_SPACING = 60;
    protected static final int DEFAULT_TANK_MAGIC_TOTAL_NUM = 8;
    protected static final float TANK_BARREL_RATIO = 0.33333334f;
    protected static int TANK_ROW_NUM = 3;
    protected int barrelSize;
    protected float bulletRadius;
    protected int bulletSpace;
    protected int bulletSpeed;
    protected SparseArray<Queue<RectF>> eTankSparseArray;
    protected int enemySpeed;
    protected int enemyTankSpace;
    protected int levelNum;
    protected Queue<Point> mBulletList;
    protected int offsetETankX;
    protected int offsetMBulletX;
    protected boolean once;
    protected int overstepNum;
    protected Random random;
    protected Point usedBullet;
    protected int wipeOutNum;

    public FunGameBattleCityHeader(Context context) {
        this(context, null);
    }

    public FunGameBattleCityHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.enemySpeed = 1;
        this.bulletSpeed = 4;
        this.once = true;
        this.random = new Random();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.controllerSize = i / TANK_ROW_NUM;
        this.barrelSize = (int) Math.floor((double) ((((float) this.controllerSize) * TANK_BARREL_RATIO) + 0.5f));
        this.bulletRadius = (((float) this.barrelSize) - (this.DIVIDING_LINE_SIZE * 2.0f)) * 0.5f;
        super.onInitialized(refreshKernel, i, i2);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void resetConfigParams() {
        this.status = 0;
        this.controllerPosition = this.DIVIDING_LINE_SIZE;
        this.enemySpeed = SmartUtil.dp2px(1.0f);
        this.bulletSpeed = SmartUtil.dp2px(4.0f);
        this.levelNum = 8;
        this.wipeOutNum = 0;
        this.once = true;
        this.enemyTankSpace = this.controllerSize + this.barrelSize + 60;
        this.bulletSpace = 360;
        this.eTankSparseArray = new SparseArray<>();
        for (int i = 0; i < TANK_ROW_NUM; i++) {
            this.eTankSparseArray.put(i, new LinkedList());
        }
        this.mBulletList = new LinkedList();
    }

    /* access modifiers changed from: protected */
    public RectF generateEnemyTank(int i) {
        int i2 = this.controllerSize;
        int i3 = this.barrelSize;
        float f = (float) (-(i2 + i3));
        float f2 = ((float) (i * i2)) + this.DIVIDING_LINE_SIZE;
        return new RectF(f, f2, (((float) i3) * 2.5f) + f, ((float) i2) + f2);
    }

    /* access modifiers changed from: protected */
    public int getTrackIndex(int i) {
        int i2 = this.mHeaderHeight;
        int i3 = TANK_ROW_NUM;
        int i4 = i / (i2 / i3);
        if (i4 >= i3) {
            i4 = i3 - 1;
        }
        if (i4 < 0) {
            return 0;
        }
        return i4;
    }

    /* access modifiers changed from: protected */
    public boolean checkWipeOutETank(Point point) {
        int trackIndex = getTrackIndex(point.y);
        RectF peek = this.eTankSparseArray.get(trackIndex).peek();
        if (peek == null || !peek.contains((float) point.x, (float) point.y)) {
            return false;
        }
        int i = this.wipeOutNum + 1;
        this.wipeOutNum = i;
        if (i == this.levelNum) {
            upLevel();
        }
        this.eTankSparseArray.get(trackIndex).poll();
        return true;
    }

    /* access modifiers changed from: protected */
    public void upLevel() {
        this.levelNum += 8;
        this.enemySpeed += SmartUtil.dp2px(1.0f);
        this.bulletSpeed += SmartUtil.dp2px(1.0f);
        this.wipeOutNum = 0;
        int i = this.enemyTankSpace;
        if (i > 12) {
            this.enemyTankSpace = i - 12;
        }
        int i2 = this.bulletSpace;
        if (i2 > 30) {
            this.bulletSpace = i2 - 30;
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkTankCrash(int i, float f, float f2) {
        RectF peek = this.eTankSparseArray.get(i).peek();
        return peek != null && peek.contains(f, f2);
    }

    /* access modifiers changed from: protected */
    public int appearanceOption() {
        return this.random.nextInt(TANK_ROW_NUM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void drawGame(Canvas canvas, int i, int i2) {
        drawSelfTank(canvas, i);
        int i3 = this.status;
        if (i3 == 1 || i3 == 3 || i3 == 4) {
            drawEnemyTank(canvas, i);
            drawBulletPath(canvas, i);
        }
        if (isInEditMode()) {
            int i4 = this.controllerSize;
            drawTank(canvas, new RectF((float) i4, 0.0f, (float) (i4 * 2), (float) i4));
            int i5 = this.controllerSize;
            drawTank(canvas, new RectF(0.0f, (float) i5, (float) i5, (float) (i5 * 2)));
            int i6 = this.controllerSize;
            drawTank(canvas, new RectF((float) (i6 * 3), (float) (i6 * 2), (float) (i6 * 4), (float) (i6 * 3)));
        }
    }

    /* access modifiers changed from: protected */
    public void drawBulletPath(Canvas canvas, int i) {
        this.mPaint.setColor(this.mModelColor);
        this.offsetMBulletX += this.bulletSpeed;
        boolean z = false;
        if (this.offsetMBulletX / this.bulletSpace == 1) {
            this.offsetMBulletX = 0;
        }
        if (this.offsetMBulletX == 0) {
            Point point = new Point();
            int i2 = this.controllerSize;
            point.x = (i - i2) - this.barrelSize;
            point.y = (int) (this.controllerPosition + (((float) i2) * 0.5f));
            this.mBulletList.offer(point);
        }
        for (Point point2 : this.mBulletList) {
            if (checkWipeOutETank(point2)) {
                this.usedBullet = point2;
            } else {
                if (((float) point2.x) + this.bulletRadius <= 0.0f) {
                    z = true;
                }
                drawBullet(canvas, point2);
            }
        }
        if (z) {
            this.mBulletList.poll();
        }
        this.mBulletList.remove(this.usedBullet);
        this.usedBullet = null;
    }

    /* access modifiers changed from: protected */
    public void drawBullet(Canvas canvas, Point point) {
        point.x -= this.bulletSpeed;
        canvas.drawCircle((float) point.x, (float) point.y, this.bulletRadius, this.mPaint);
    }

    /* access modifiers changed from: protected */
    public void drawSelfTank(Canvas canvas, int i) {
        this.mPaint.setColor(this.rModelColor);
        boolean checkTankCrash = checkTankCrash(getTrackIndex((int) this.controllerPosition), (float) (i - this.controllerSize), this.controllerPosition);
        int trackIndex = getTrackIndex((int) (this.controllerPosition + ((float) this.controllerSize)));
        int i2 = this.controllerSize;
        boolean checkTankCrash2 = checkTankCrash(trackIndex, (float) (i - i2), this.controllerPosition + ((float) i2));
        if (checkTankCrash || checkTankCrash2) {
            this.status = 2;
        }
        int i3 = this.controllerSize;
        float f = this.controllerPosition;
        float f2 = this.DIVIDING_LINE_SIZE;
        canvas.drawRect((float) (i - i3), f + f2, (float) i, f + ((float) i3) + f2, this.mPaint);
        int i4 = this.controllerSize;
        int i5 = this.barrelSize;
        float f3 = this.controllerPosition;
        canvas.drawRect((float) ((i - i4) - i5), f3 + (((float) (i4 - i5)) * 0.5f), (float) (i - i4), f3 + (((float) (i4 - i5)) * 0.5f) + ((float) i5), this.mPaint);
    }

    /* access modifiers changed from: protected */
    public void drawEnemyTank(Canvas canvas, int i) {
        this.mPaint.setColor(this.lModelColor);
        this.offsetETankX += this.enemySpeed;
        if (this.offsetETankX / this.enemyTankSpace == 1 || this.once) {
            this.offsetETankX = 0;
            this.once = false;
        }
        int appearanceOption = appearanceOption();
        boolean z = false;
        for (int i2 = 0; i2 < TANK_ROW_NUM; i2++) {
            Queue<RectF> queue = this.eTankSparseArray.get(i2);
            if (this.offsetETankX == 0 && i2 == appearanceOption) {
                queue.offer(generateEnemyTank(i2));
            }
            Iterator<RectF> it2 = queue.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                RectF next = it2.next();
                if (next.left >= ((float) i)) {
                    int i3 = this.overstepNum + 1;
                    this.overstepNum = i3;
                    if (i3 >= 8) {
                        this.status = 2;
                        z = true;
                        break;
                    }
                    z = true;
                } else {
                    drawTank(canvas, next);
                }
            }
            if (this.status == 2) {
                break;
            }
            if (z) {
                queue.poll();
                z = false;
            }
        }
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void drawTank(Canvas canvas, RectF rectF) {
        float f = rectF.left;
        int i = this.enemySpeed;
        rectF.set(f + ((float) i), rectF.top, rectF.right + ((float) i), rectF.bottom);
        canvas.drawRect(rectF, this.mPaint);
        float f2 = rectF.top;
        int i2 = this.controllerSize;
        int i3 = this.barrelSize;
        float f3 = f2 + (((float) (i2 - i3)) * 0.5f);
        float f4 = rectF.right;
        canvas.drawRect(f4, f3, f4 + ((float) i3), f3 + ((float) i3), this.mPaint);
    }
}

package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.util.SparseArray;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

/* loaded from: classes2.dex */
public class FunGameBattleCityHeader extends FunGameView {
    public static final int DEFAULT_BULLET_NUM_SPACING = 360;
    public static final int DEFAULT_ENEMY_TANK_NUM_SPACING = 60;
    public static final int DEFAULT_TANK_MAGIC_TOTAL_NUM = 8;
    public static final float TANK_BARREL_RATIO = 0.33333334f;
    public static int TANK_ROW_NUM = 3;
    public int barrelSize;
    public float bulletRadius;
    public int bulletSpace;
    public int bulletSpeed;
    public SparseArray<Queue<RectF>> eTankSparseArray;
    public int enemySpeed;
    public int enemyTankSpace;
    public int levelNum;
    public Queue<Point> mBulletList;
    public int offsetETankX;
    public int offsetMBulletX;
    public boolean once;
    public int overstepNum;
    public Random random;
    public Point usedBullet;
    public int wipeOutNum;

    public FunGameBattleCityHeader(Context context) {
        this(context, null);
    }

    public int appearanceOption() {
        return this.random.nextInt(TANK_ROW_NUM);
    }

    public boolean checkTankCrash(int i2, float f2, float f3) {
        RectF peek = this.eTankSparseArray.get(i2).peek();
        return peek != null && peek.contains(f2, f3);
    }

    public boolean checkWipeOutETank(Point point) {
        int trackIndex = getTrackIndex(point.y);
        RectF peek = this.eTankSparseArray.get(trackIndex).peek();
        if (peek == null || !peek.contains(point.x, point.y)) {
            return false;
        }
        int i2 = this.wipeOutNum + 1;
        this.wipeOutNum = i2;
        if (i2 == this.levelNum) {
            upLevel();
        }
        this.eTankSparseArray.get(trackIndex).poll();
        return true;
    }

    public void drawBullet(Canvas canvas, Point point) {
        point.x -= this.bulletSpeed;
        canvas.drawCircle(point.x, point.y, this.bulletRadius, this.mPaint);
    }

    public void drawBulletPath(Canvas canvas, int i2) {
        this.mPaint.setColor(this.mModelColor);
        this.offsetMBulletX += this.bulletSpeed;
        boolean z = false;
        if (this.offsetMBulletX / this.bulletSpace == 1) {
            this.offsetMBulletX = 0;
        }
        if (this.offsetMBulletX == 0) {
            Point point = new Point();
            int i3 = this.controllerSize;
            point.x = (i2 - i3) - this.barrelSize;
            point.y = (int) (this.controllerPosition + (i3 * 0.5f));
            this.mBulletList.offer(point);
        }
        for (Point point2 : this.mBulletList) {
            if (checkWipeOutETank(point2)) {
                this.usedBullet = point2;
            } else {
                if (point2.x + this.bulletRadius <= 0.0f) {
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

    public void drawEnemyTank(Canvas canvas, int i2) {
        this.mPaint.setColor(this.lModelColor);
        this.offsetETankX += this.enemySpeed;
        if (this.offsetETankX / this.enemyTankSpace == 1 || this.once) {
            this.offsetETankX = 0;
            this.once = false;
        }
        int appearanceOption = appearanceOption();
        boolean z = false;
        for (int i3 = 0; i3 < TANK_ROW_NUM; i3++) {
            Queue<RectF> queue = this.eTankSparseArray.get(i3);
            if (this.offsetETankX == 0 && i3 == appearanceOption) {
                queue.offer(generateEnemyTank(i3));
            }
            Iterator<RectF> it = queue.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RectF next = it.next();
                if (next.left >= i2) {
                    int i4 = this.overstepNum + 1;
                    this.overstepNum = i4;
                    if (i4 >= 8) {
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

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView
    public void drawGame(Canvas canvas, int i2, int i3) {
        drawSelfTank(canvas, i2);
        int i4 = this.status;
        if (i4 == 1 || i4 == 3 || i4 == 4) {
            drawEnemyTank(canvas, i2);
            drawBulletPath(canvas, i2);
        }
        if (isInEditMode()) {
            int i5 = this.controllerSize;
            drawTank(canvas, new RectF(i5, 0.0f, i5 * 2, i5));
            int i6 = this.controllerSize;
            drawTank(canvas, new RectF(0.0f, i6, i6, i6 * 2));
            int i7 = this.controllerSize;
            drawTank(canvas, new RectF(i7 * 3, i7 * 2, i7 * 4, i7 * 3));
        }
    }

    public void drawSelfTank(Canvas canvas, int i2) {
        this.mPaint.setColor(this.rModelColor);
        boolean checkTankCrash = checkTankCrash(getTrackIndex((int) this.controllerPosition), i2 - this.controllerSize, this.controllerPosition);
        int trackIndex = getTrackIndex((int) (this.controllerPosition + this.controllerSize));
        int i3 = this.controllerSize;
        boolean checkTankCrash2 = checkTankCrash(trackIndex, i2 - i3, this.controllerPosition + i3);
        if (checkTankCrash || checkTankCrash2) {
            this.status = 2;
        }
        int i4 = this.controllerSize;
        float f2 = this.controllerPosition;
        float f3 = this.DIVIDING_LINE_SIZE;
        canvas.drawRect(i2 - i4, f2 + f3, i2, f2 + i4 + f3, this.mPaint);
        int i5 = this.controllerSize;
        int i6 = this.barrelSize;
        float f4 = this.controllerPosition;
        canvas.drawRect((i2 - i5) - i6, f4 + ((i5 - i6) * 0.5f), i2 - i5, f4 + ((i5 - i6) * 0.5f) + i6, this.mPaint);
    }

    public void drawTank(Canvas canvas, RectF rectF) {
        float f2 = rectF.left;
        int i2 = this.enemySpeed;
        rectF.set(f2 + i2, rectF.top, rectF.right + i2, rectF.bottom);
        canvas.drawRect(rectF, this.mPaint);
        float f3 = rectF.top;
        int i3 = this.controllerSize;
        int i4 = this.barrelSize;
        float f4 = f3 + ((i3 - i4) * 0.5f);
        float f5 = rectF.right;
        canvas.drawRect(f5, f4, f5 + i4, f4 + i4, this.mPaint);
    }

    public RectF generateEnemyTank(int i2) {
        int i3 = this.controllerSize;
        int i4 = this.barrelSize;
        float f2 = -(i3 + i4);
        float f3 = (i2 * i3) + this.DIVIDING_LINE_SIZE;
        return new RectF(f2, f3, (i4 * 2.5f) + f2, i3 + f3);
    }

    public int getTrackIndex(int i2) {
        int i3 = this.mHeaderHeight;
        int i4 = TANK_ROW_NUM;
        int i5 = i2 / (i3 / i4);
        if (i5 >= i4) {
            i5 = i4 - 1;
        }
        if (i5 < 0) {
            return 0;
        }
        return i5;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        this.controllerSize = i2 / TANK_ROW_NUM;
        this.barrelSize = (int) Math.floor((this.controllerSize * 0.33333334f) + 0.5f);
        this.bulletRadius = (this.barrelSize - (this.DIVIDING_LINE_SIZE * 2.0f)) * 0.5f;
        super.onInitialized(refreshKernel, i2, i3);
    }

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
        for (int i2 = 0; i2 < TANK_ROW_NUM; i2++) {
            this.eTankSparseArray.put(i2, new LinkedList());
        }
        this.mBulletList = new LinkedList();
    }

    public void upLevel() {
        this.levelNum += 8;
        this.enemySpeed += SmartUtil.dp2px(1.0f);
        this.bulletSpeed += SmartUtil.dp2px(1.0f);
        this.wipeOutNum = 0;
        int i2 = this.enemyTankSpace;
        if (i2 > 12) {
            this.enemyTankSpace = i2 - 12;
        }
        int i3 = this.bulletSpace;
        if (i3 > 30) {
            this.bulletSpace = i3 - 30;
        }
    }

    public FunGameBattleCityHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.enemySpeed = 1;
        this.bulletSpeed = 4;
        this.once = true;
        this.random = new Random();
    }
}

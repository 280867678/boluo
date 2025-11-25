package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* loaded from: classes11.dex */
public class R2LDanmaku extends BaseDanmaku {
    protected static final long CORDON_RENDERING_TIME = 40;
    protected static final long MAX_RENDERING_TIME = 100;
    protected int mDistance;
    protected long mLastTime;
    protected float mStepX;
    protected float x = 0.0f;
    protected float y = -1.0f;
    protected float[] RECT = null;

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public int getType() {
        return 1;
    }

    public R2LDanmaku(Duration duration) {
        this.duration = duration;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void layout(IDisplayer iDisplayer, float f, float f2) {
        DanmakuTimer danmakuTimer = this.mTimer;
        if (danmakuTimer != null) {
            long j = danmakuTimer.currMillisecond;
            long actualTime = j - getActualTime();
            if (actualTime <= 0 || actualTime >= this.duration.value) {
                this.mLastTime = j;
            } else {
                this.x = getAccurateLeft(iDisplayer, j);
                if (!isShown()) {
                    this.y = f2;
                    setVisibility(true);
                }
                this.mLastTime = j;
                return;
            }
        }
        setVisibility(false);
    }

    protected float getAccurateLeft(IDisplayer iDisplayer, long j) {
        long actualTime = j - getActualTime();
        if (actualTime >= this.duration.value) {
            return -this.paintWidth;
        }
        return iDisplayer.getWidth() - (((float) actualTime) * this.mStepX);
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float[] getRectAtTime(IDisplayer iDisplayer, long j) {
        if (!isMeasured()) {
            return null;
        }
        float accurateLeft = getAccurateLeft(iDisplayer, j);
        if (this.RECT == null) {
            this.RECT = new float[4];
        }
        float[] fArr = this.RECT;
        fArr[0] = accurateLeft;
        float f = this.y;
        fArr[1] = f;
        fArr[2] = accurateLeft + this.paintWidth;
        fArr[3] = f + this.paintHeight;
        return fArr;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getLeft() {
        return this.x;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getTop() {
        return this.y;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getRight() {
        return this.x + this.paintWidth;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public float getBottom() {
        return this.y + this.paintHeight;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku
    public void measure(IDisplayer iDisplayer, boolean z) {
        super.measure(iDisplayer, z);
        this.mDistance = (int) (iDisplayer.getWidth() + this.paintWidth);
        this.mStepX = this.mDistance / ((float) this.duration.value);
    }
}

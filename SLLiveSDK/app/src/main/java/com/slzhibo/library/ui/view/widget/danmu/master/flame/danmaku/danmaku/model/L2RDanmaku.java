package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

public class L2RDanmaku extends R2LDanmaku {
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public int getType() {
        return 6;
    }

    public L2RDanmaku(Duration duration) {
        super(duration);
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public void layout(IDisplayer iDisplayer, float f, float f2) {
        DanmakuTimer danmakuTimer = this.mTimer;
        if (danmakuTimer != null) {
            long j = danmakuTimer.currMillisecond;
            long actualTime = j - getActualTime();
            if (actualTime > 0 && actualTime < this.duration.value) {
                this.x = getAccurateLeft(iDisplayer, j);
                if (!isShown()) {
                    this.y = f2;
                    setVisibility(true);
                    return;
                }
                return;
            }
        }
        setVisibility(false);
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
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

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public float getAccurateLeft(IDisplayer iDisplayer, long j) {
        long actualTime = j - getActualTime();
        if (actualTime >= this.duration.value) {
            return (float) iDisplayer.getWidth();
        }
        return (this.mStepX * ((float) actualTime)) - this.paintWidth;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public float getLeft() {
        return this.x;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public float getTop() {
        return this.y;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public float getRight() {
        return this.x + this.paintWidth;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku
    public float getBottom() {
        return this.y + this.paintHeight;
    }
}

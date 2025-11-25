package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHelper;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AlphaValue;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.Duration;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.SpecialDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

public class FakeDanmakuView extends DanmakuView implements DrawHandler.Callback {
    private long mBeginTimeMills;
    private Bitmap mBufferBitmap;
    private Canvas mBufferCanvas;
    private long mEndTimeMills;
    private long mExpectBeginMills = 0;
    private final long mFrameIntervalMills = 16;
    private final int mHeight = 0;
    private boolean mIsRelease;
    private OnFrameAvailableListener mOnFrameAvailableListener;
    private DanmakuTimer mOuterTimer;
    private final float mScale = 1.0f;
    private DanmakuTimer mTimer;
    private final int mWidth = 0;

    public interface OnFrameAvailableListener {
        void onConfig(DanmakuContext danmakuContext);

        void onFailed(int i, String str);

        void onFrameAvailable(long j, Bitmap bitmap);

        void onFramesFinished(long j);
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback
    public void danmakuShown(BaseDanmaku baseDanmaku) {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback
    public void drawingFinished() {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public boolean isShown() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public boolean isViewReady() {
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public void onDraw(Canvas canvas) {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback
    public void prepared() {
    }

    /* access modifiers changed from: private */
    public class CustomParser extends BaseDanmakuParser {
        private final long edTime;
        private final BaseDanmakuParser mBaseParser;
        private float mDispScaleX;
        private float mDispScaleY;
        private int mViewWidth;
        private final long stTime;

        public CustomParser(FakeDanmakuView fakeDanmakuView, BaseDanmakuParser baseDanmakuParser, long j, long j2) {
            this.mBaseParser = baseDanmakuParser;
            this.stTime = j;
            this.edTime = j2;
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser
        public IDanmakus parse() {
            IDanmakus iDanmakus;
            final Danmakus danmakus = new Danmakus();
            try {
                iDanmakus = this.mBaseParser.getDanmakus().subnew(this.stTime, this.edTime);
            } catch (Exception unused) {
                iDanmakus = this.mBaseParser.getDanmakus();
            }
            if (iDanmakus == null) {
                return danmakus;
            }
            iDanmakus.forEach(new IDanmakus.Consumer<BaseDanmaku, Object>() {
                /* class com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView.CustomParser.AnonymousClass1 */

                public int accept(BaseDanmaku baseDanmaku) {
                    long time = baseDanmaku.getTime();
                    if (time < CustomParser.this.stTime) {
                        return 0;
                    }
                    if (time > CustomParser.this.edTime) {
                        return 1;
                    }
                    BaseDanmaku createDanmaku = ( CustomParser.this).mContext.mDanmakuFactory.createDanmaku(baseDanmaku.getType(), ( CustomParser.this).mContext);
                    if (createDanmaku != null) {
                        createDanmaku.setTime(baseDanmaku.getTime());
                        DanmakuUtils.fillText(createDanmaku, baseDanmaku.text);
                        createDanmaku.textSize = baseDanmaku.textSize;
                        createDanmaku.textColor = baseDanmaku.textColor;
                        createDanmaku.textShadowColor = baseDanmaku.textShadowColor;
                        if (baseDanmaku instanceof SpecialDanmaku) {
                            SpecialDanmaku specialDanmaku = (SpecialDanmaku) baseDanmaku;
                            createDanmaku.index = baseDanmaku.index;
                            createDanmaku.duration = new Duration(specialDanmaku.getDuration());
                            createDanmaku.rotationZ = specialDanmaku.rotateZ;
                            createDanmaku.rotationY = specialDanmaku.rotationY;
                            ((SpecialDanmaku) createDanmaku).isQuadraticEaseOut = specialDanmaku.isQuadraticEaseOut;
                            ( CustomParser.this).mContext.mDanmakuFactory.fillTranslationData(createDanmaku, specialDanmaku.beginX, specialDanmaku.beginY, specialDanmaku.endX, specialDanmaku.endY, specialDanmaku.translationDuration, specialDanmaku.translationStartDelay, CustomParser.this.mDispScaleX, CustomParser.this.mDispScaleY);
                            ( CustomParser.this).mContext.mDanmakuFactory.fillAlphaData(createDanmaku, specialDanmaku.beginAlpha, specialDanmaku.endAlpha, createDanmaku.getDuration());
                            return 0;
                        }
                        createDanmaku.setTimer(( CustomParser.this).mTimer);
                        createDanmaku.mFilterParam = baseDanmaku.mFilterParam;
                        createDanmaku.filterResetFlag = baseDanmaku.filterResetFlag;
                        createDanmaku.flags = ( CustomParser.this).mContext.mGlobalFlagValues;
                        synchronized (danmakus.obtainSynchronizer()) {
                            danmakus.addItem(createDanmaku);
                        }
                    }
                    return 0;
                }
            });
            return danmakus;
        }

        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser
        public BaseDanmakuParser setDisplayer(IDisplayer iDisplayer) {
            super.setDisplayer(iDisplayer);
            BaseDanmakuParser baseDanmakuParser = this.mBaseParser;
            if (!(baseDanmakuParser == null || baseDanmakuParser.getDisplayer() == null)) {
                this.mDispScaleX = ((float) this.mDispWidth) / ((float) this.mBaseParser.getDisplayer().getWidth());
                this.mDispScaleY = ((float) this.mDispHeight) / ((float) this.mBaseParser.getDisplayer().getHeight());
                if (this.mViewWidth <= 1) {
                    this.mViewWidth = iDisplayer.getWidth();
                }
            }
            return this;
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser
        public float getViewportSizeFactor() {
            return (((float) this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION) * 1.1f) / (((float) (((long) this.mViewWidth) * 3800)) / 682.0f);
        }
    }

    public FakeDanmakuView(Context context) {
        super(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0072, code lost:
        if (r2 != null) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0074, code lost:
        r2.update(r10.mEndTimeMills);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0079, code lost:
        r0.onFramesFinished(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r2 != null) goto L_0x0074;
     */
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public long drawDanmakus() {
        Canvas canvas;
        Bitmap bitmap;
        DanmakuTimer danmakuTimer;
        if (this.mIsRelease || (canvas = this.mBufferCanvas) == null || (bitmap = this.mBufferBitmap) == null || bitmap.isRecycled()) {
            return 0;
        }
        bitmap.eraseColor(0);
        if (this.mClearFlag) {
            DrawHelper.clearCanvas(canvas);
            this.mClearFlag = false;
        } else if (this.handler != null) {
            this.handler.draw(canvas);
        }
        OnFrameAvailableListener onFrameAvailableListener = this.mOnFrameAvailableListener;
        if (onFrameAvailableListener != null) {
            long j = this.mOuterTimer.currMillisecond;
            try {
                if (j >= this.mExpectBeginMills - this.mFrameIntervalMills) {
                    boolean z = true;
                    if (this.mScale == 1.0f) {
                        z = false;
                    } else {
                        bitmap = Bitmap.createScaledBitmap(bitmap, (int) (((float) this.mWidth) * this.mScale), (int) (((float) this.mHeight) * this.mScale), true);
                    }
                    onFrameAvailableListener.onFrameAvailable(j, bitmap);
                    if (z) {
                        bitmap.recycle();
                    }
                }
                if (j >= this.mEndTimeMills) {
                    release();
                    danmakuTimer = this.mTimer;
                }
            } catch (Exception e) {
                release();
                onFrameAvailableListener.onFailed(101, e.getMessage());
                if (j >= this.mEndTimeMills) {
                    release();
                    danmakuTimer = this.mTimer;
                }
            } catch (Throwable th) {
                if (j >= this.mEndTimeMills) {
                    release();
                    DanmakuTimer danmakuTimer2 = this.mTimer;
                    if (danmakuTimer2 != null) {
                        danmakuTimer2.update(this.mEndTimeMills);
                    }
                    onFrameAvailableListener.onFramesFinished(j);
                }
                throw th;
            }
        }
        this.mRequestRender = false;
        return 2;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public void release() {
        this.mIsRelease = true;
        super.release();
        this.mBufferBitmap = null;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public int getViewWidth() {
        return this.mWidth;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public int getViewHeight() {
        return this.mHeight;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public void prepare(BaseDanmakuParser baseDanmakuParser, DanmakuContext danmakuContext) {
        DanmakuContext danmakuContext2;
        CustomParser customParser = new CustomParser(this, baseDanmakuParser, this.mBeginTimeMills, this.mEndTimeMills);
        try {
            danmakuContext2 = (DanmakuContext) danmakuContext.clone();
            danmakuContext2.resetContext();
            danmakuContext2.transparency = AlphaValue.MAX;
            danmakuContext2.setDanmakuTransparency(((float) danmakuContext.transparency) / ((float) AlphaValue.MAX));
            danmakuContext2.mGlobalFlagValues.FILTER_RESET_FLAG = danmakuContext.mGlobalFlagValues.FILTER_RESET_FLAG;
            danmakuContext2.setDanmakuSync(null);
            danmakuContext2.unregisterAllConfigChangedCallbacks();
            danmakuContext2.mGlobalFlagValues.updateAll();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            danmakuContext2 = danmakuContext;
        }
        danmakuContext2.updateMethod = 1;
        OnFrameAvailableListener onFrameAvailableListener = this.mOnFrameAvailableListener;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onConfig(danmakuContext2);
        }
        super.prepare(customParser, danmakuContext2);
        this.handler.setIdleSleep(false);
        this.handler.enableNonBlockMode(true);
    }

    public void setTimeRange(long j, long j2) {
        this.mExpectBeginMills = j;
        this.mBeginTimeMills = Math.max(0L, j - 30000);
        this.mEndTimeMills = j2;
    }

    public void setOnFrameAvailableListener(OnFrameAvailableListener onFrameAvailableListener) {
        this.mOnFrameAvailableListener = onFrameAvailableListener;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback
    public void updateTimer(DanmakuTimer danmakuTimer) {
        this.mTimer = danmakuTimer;
        danmakuTimer.update(this.mOuterTimer.currMillisecond);
        this.mOuterTimer.add(this.mFrameIntervalMills);
        danmakuTimer.add(this.mFrameIntervalMills);
    }
}

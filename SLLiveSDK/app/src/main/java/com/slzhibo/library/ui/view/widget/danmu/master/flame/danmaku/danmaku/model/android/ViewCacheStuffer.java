package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
//import android.support.constraint.solver.widgets.analyzer.BasicMeasure;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.AndroidDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.ViewCacheStuffer.ViewHolder;
import java.util.ArrayList;
import java.util.List;

public abstract class ViewCacheStuffer<VH extends ViewHolder> extends BaseCacheStuffer {
    private final int mMaximumHeightPixels = -1;
    private final int mMaximumWidthPixels = -1;
    private final SparseArray<List<VH>> mViewHolderArray = new SparseArray<>();

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer
    public void clearCaches() {
    }

    public int getItemViewType(int i, BaseDanmaku baseDanmaku) {
        return 0;
    }

    public abstract void onBindViewHolder(int i, VH vh, BaseDanmaku baseDanmaku, AndroidDisplayer.DisplayerConfig displayerConfig, TextPaint textPaint);

    public abstract VH onCreateViewHolder(int i);

    public static abstract class ViewHolder {
        protected final View itemView;

        public ViewHolder(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public void measure(int i, int i2) {
            this.itemView.measure(i, i2);
        }

        public int getMeasureWidth() {
            return this.itemView.getMeasuredWidth();
        }

        public int getMeasureHeight() {
            return this.itemView.getMeasuredHeight();
        }

        public void layout(int i, int i2, int i3, int i4) {
            this.itemView.layout(i, i2, i3, i4);
        }

        public void draw(Canvas canvas, AndroidDisplayer.DisplayerConfig displayerConfig) {
            this.itemView.draw(canvas);
        }
    }

    @SuppressLint("Range")
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer
    public void measure(BaseDanmaku baseDanmaku, TextPaint textPaint, boolean z) {
        int itemViewType = getItemViewType(baseDanmaku.index, baseDanmaku);
        List<VH> list = this.mViewHolderArray.get(itemViewType);
        if (list == null) {
            list = new ArrayList<>();
            list.add(onCreateViewHolder(itemViewType));
            list.add(onCreateViewHolder(itemViewType));
            list.add(onCreateViewHolder(itemViewType));
            this.mViewHolderArray.put(itemViewType, list);
        }
        VH vh = list.get(0);
        onBindViewHolder(itemViewType, vh, baseDanmaku, null, textPaint);
        vh.measure(View.MeasureSpec.makeMeasureSpec(this.mMaximumWidthPixels, View.MeasureSpec.AT_MOST), View.MeasureSpec.makeMeasureSpec(this.mMaximumHeightPixels, Integer.MIN_VALUE));
        vh.layout(0, 0, vh.getMeasureWidth(), vh.getMeasureHeight());
        baseDanmaku.paintWidth = (float) vh.getMeasureWidth();
        baseDanmaku.paintHeight = (float) vh.getMeasureHeight();
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer
    public void releaseResource(BaseDanmaku baseDanmaku) {
        super.releaseResource(baseDanmaku);
        baseDanmaku.tag = null;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer
    public void drawDanmaku(BaseDanmaku baseDanmaku, Canvas canvas, float f, float f2, boolean z, AndroidDisplayer.DisplayerConfig displayerConfig) {
        VH vh;
        int itemViewType = getItemViewType(baseDanmaku.index, baseDanmaku);
        List<VH> list = this.mViewHolderArray.get(itemViewType);
        boolean z2 = true;
        if (list != null) {
            vh = list.get(z ? 1 : 2);
        } else {
            vh = null;
        }
        if (vh != null) {
            displayerConfig.definePaintParams(z);
            TextPaint paint = displayerConfig.getPaint(baseDanmaku, z);
            displayerConfig.applyPaintConfig(baseDanmaku, paint, false);
            onBindViewHolder(itemViewType, vh, baseDanmaku, displayerConfig, paint);
            vh.measure(View.MeasureSpec.makeMeasureSpec(Math.round(baseDanmaku.paintWidth), View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(Math.round(baseDanmaku.paintHeight), BasicMeasure.EXACTLY));
            if (!z) {
                canvas.save();
                canvas.translate(f, f2);
            } else {
                z2 = false;
            }
            if (baseDanmaku.underlineColor != 0) {
                Paint underlinePaint = displayerConfig.getUnderlinePaint(baseDanmaku);
                float f3 = (baseDanmaku.paintHeight + f2) - ((float) displayerConfig.UNDERLINE_HEIGHT);
                canvas.drawLine(f, f3, f + baseDanmaku.paintWidth, f3, underlinePaint);
            }
            if (baseDanmaku.borderColor != 0) {
                canvas.drawRect(f, f2, f + baseDanmaku.paintWidth, f2 + baseDanmaku.paintHeight, displayerConfig.getBorderPaint(baseDanmaku));
            }
            vh.layout(0, 0, (int) baseDanmaku.paintWidth, (int) baseDanmaku.paintHeight);
            vh.draw(canvas, displayerConfig);
            if (z2) {
                canvas.restore();
            }
        }
    }
}

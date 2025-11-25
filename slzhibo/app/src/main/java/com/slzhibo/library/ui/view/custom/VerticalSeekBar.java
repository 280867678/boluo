package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class VerticalSeekBar extends AppCompatSeekBar {
    private List<onSeekSizeChangeListener> listeners = new ArrayList();

    /* loaded from: classes11.dex */
    public interface onSeekSizeChangeListener {
        void onSeekProgress(int i);

        void onSeekSizeChangeEnd(int i);

        void onSeekSizeChangeStar(int i);
    }

    public void addOnSeekSizeChangeListener(onSeekSizeChangeListener onseeksizechangelistener) {
        List<onSeekSizeChangeListener> list = this.listeners;
        if (list != null) {
            list.add(onseeksizechangelistener);
        }
    }

    public VerticalSeekBar(Context context) {
        super(context);
    }

    public VerticalSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i2, i, i4, i3);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i2, i);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.rotate(-90.0f);
        canvas.translate(-getHeight(), 0.0f);
        super.onDraw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        setProgress(getMax() - ((int) ((getMax() * motionEvent.getY()) / getHeight())));
        int action = motionEvent.getAction();
        if (action == 0) {
            List<onSeekSizeChangeListener> list = this.listeners;
            if (list != null && list.size() > 0) {
                for (onSeekSizeChangeListener onseeksizechangelistener : this.listeners) {
                    onseeksizechangelistener.onSeekSizeChangeStar(getProgress());
                }
            }
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        } else if (action == 1) {
            List<onSeekSizeChangeListener> list2 = this.listeners;
            if (list2 != null && list2.size() > 0) {
                for (onSeekSizeChangeListener onseeksizechangelistener2 : this.listeners) {
                    onseeksizechangelistener2.onSeekSizeChangeEnd(getProgress());
                }
            }
        } else if (action == 2) {
            List<onSeekSizeChangeListener> list3 = this.listeners;
            if (list3 != null && list3.size() > 0) {
                for (onSeekSizeChangeListener onseeksizechangelistener3 : this.listeners) {
                    onseeksizechangelistener3.onSeekProgress(getProgress());
                }
            }
            Log.i("Progress", getProgress() + "");
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        }
        return true;
    }
}

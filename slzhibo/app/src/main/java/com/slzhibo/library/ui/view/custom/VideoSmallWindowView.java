package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ScreenUtils;

/* loaded from: classes11.dex */
public class VideoSmallWindowView extends RelativeLayout {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    private FrameLayout fl;
    private int lastX;
    private int lastY;
    private final int offest;

    public VideoSmallWindowView(Context context) {
        this(context, null);
    }

    public VideoSmallWindowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoSmallWindowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.offest = 5;
        initView(context);
    }

    private void initView(Context context) {
        this.fl = new FrameLayout(context);
        addView(this.fl, new LayoutParams(-1, -1));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.borderYBottom = (ScreenUtils.getScreenHeight() - i2) - ConvertUtils.dp2px(40.0f);
        this.borderYTop = ConvertUtils.dp2px(120.0f);
        this.borderXLeft = 0.0f;
        this.borderXRight = ScreenUtils.getAppScreenWidth() - i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r5 != 3) goto L_0x0087;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(MotionEvent r5) {
        /*
            r4 = this;
            float r0 = r5.getX()
            int r0 = (int) r0
            float r1 = r5.getY()
            int r1 = (int) r1
            int r5 = r5.getAction()
            r2 = 1
            if (r5 == 0) goto L_0x007c
            if (r5 == r2) goto L_0x0073
            r3 = 2
            if (r5 == r3) goto L_0x001b
            r0 = 3
            if (r5 == r0) goto L_0x0073
            goto L_0x0087
        L_0x001b:
            int r5 = r4.lastX
            int r0 = r0 - r5
            int r5 = r4.lastY
            int r1 = r1 - r5
            float r5 = r4.getY()
            float r3 = r4.borderYBottom
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0031
            if (r1 <= 0) goto L_0x0031
            r4.setY(r3)
            goto L_0x004a
        L_0x0031:
            float r5 = r4.getY()
            float r3 = r4.borderYTop
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0041
            if (r1 >= 0) goto L_0x0041
            r4.setY(r3)
            goto L_0x004a
        L_0x0041:
            float r5 = r4.getY()
            float r1 = (float) r1
            float r5 = r5 + r1
            r4.setY(r5)
        L_0x004a:
            float r5 = r4.getX()
            float r1 = r4.borderXRight
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L_0x005a
            if (r0 <= 0) goto L_0x005a
            r4.setX(r1)
            goto L_0x0073
        L_0x005a:
            float r5 = r4.getX()
            float r1 = r4.borderXLeft
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L_0x006a
            if (r0 >= 0) goto L_0x006a
            r4.setX(r1)
            goto L_0x0073
        L_0x006a:
            float r5 = r4.getX()
            float r0 = (float) r0
            float r5 = r5 + r0
            r4.setX(r5)
        L_0x0073:
            android.view.ViewParent r5 = r4.getParent()
            r0 = 0
            r5.requestDisallowInterceptTouchEvent(r0)
            goto L_0x0087
        L_0x007c:
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            r4.lastX = r0
            r4.lastY = r1
        L_0x0087:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.VideoSmallWindowView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = false;
        if (!(action == 0 || action == 1 || action != 2)) {
            int i = y - this.lastY;
            if (Math.abs(x - this.lastX) > 5 || Math.abs(i) > 5) {
                z = true;
            }
        }
        this.lastX = x;
        this.lastY = y;
        return z;
    }

    public FrameLayout getContainer() {
        return this.fl;
    }
}

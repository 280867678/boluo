package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.NonNull;

/* loaded from: classes2.dex */
public class ArrowDrawable extends PaintDrawable {
    public int mWidth = 0;
    public int mHeight = 0;
    public Path mPath = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (!(this.mWidth == width && this.mHeight == height)) {
            this.mPath.reset();
            float f2 = (width * 30) / 225;
            float f3 = f2 * 0.70710677f;
            float f4 = f2 / 0.70710677f;
            float f5 = width;
            float f6 = f5 / 2.0f;
            float f7 = height;
            this.mPath.moveTo(f6, f7);
            float f8 = f7 / 2.0f;
            this.mPath.lineTo(0.0f, f8);
            float f9 = f8 - f3;
            this.mPath.lineTo(f3, f9);
            float f10 = f2 / 2.0f;
            float f11 = f6 - f10;
            float f12 = (f7 - f4) - f10;
            this.mPath.lineTo(f11, f12);
            this.mPath.lineTo(f11, 0.0f);
            float f13 = f6 + f10;
            this.mPath.lineTo(f13, 0.0f);
            this.mPath.lineTo(f13, f12);
            this.mPath.lineTo(f5 - f3, f9);
            this.mPath.lineTo(f5, f8);
            this.mPath.close();
            this.mWidth = width;
            this.mHeight = height;
        }
        canvas.drawPath(this.mPath, this.mPaint);
    }
}

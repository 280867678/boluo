package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.support.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.PaintDrawable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PathsDrawable extends PaintDrawable {
    public boolean mCacheDirty;
    public Bitmap mCachedBitmap;
    public List<Integer> mColors;
    public int mOriginHeight;
    public int mOriginWidth;
    public List<Path> mPaths;
    public List<Path> mltOriginPath;
    public List<String> mltOriginSvg;
    public static final Region REGION = new Region();
    public static final Region MAX_CLIP = new Region(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    public int mWidth = 1;
    public int mHeight = 1;
    public int mStartX = 0;
    public int mStartY = 0;

    private void createCachedBitmapIfNeeded(int i2, int i3) {
        Bitmap bitmap = this.mCachedBitmap;
        if (bitmap == null || i2 != bitmap.getWidth() || i3 != this.mCachedBitmap.getHeight()) {
            this.mCachedBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            this.mCacheDirty = true;
        }
    }

    private void drawCachedBitmap(Canvas canvas) {
        canvas.translate(-this.mStartX, -this.mStartY);
        if (this.mPaths != null) {
            for (int i2 = 0; i2 < this.mPaths.size(); i2++) {
                List<Integer> list = this.mColors;
                if (list != null && i2 < list.size()) {
                    this.mPaint.setColor(this.mColors.get(i2).intValue());
                }
                canvas.drawPath(this.mPaths.get(i2), this.mPaint);
            }
        }
    }

    public void declareOriginal(int i2, int i3, int i4, int i5) {
        this.mStartX = i2;
        this.mStartY = i3;
        this.mWidth = i4;
        this.mOriginWidth = i4;
        this.mHeight = i5;
        this.mOriginHeight = i5;
        Rect bounds = getBounds();
        int i6 = bounds.left;
        int i7 = bounds.top;
        super.setBounds(i6, i7, i4 + i6, i5 + i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        if (this.mPaint.getAlpha() == 255) {
            canvas.save();
            canvas.translate(bounds.left - this.mStartX, bounds.top - this.mStartY);
            if (this.mPaths != null) {
                for (int i2 = 0; i2 < this.mPaths.size(); i2++) {
                    List<Integer> list = this.mColors;
                    if (list != null && i2 < list.size()) {
                        this.mPaint.setColor(this.mColors.get(i2).intValue());
                    }
                    canvas.drawPath(this.mPaths.get(i2), this.mPaint);
                }
                this.mPaint.setAlpha(255);
            }
            canvas.restore();
            return;
        }
        createCachedBitmapIfNeeded(width, height);
        if (this.mCacheDirty) {
            this.mCachedBitmap.eraseColor(0);
            drawCachedBitmap(new Canvas(this.mCachedBitmap));
            this.mCacheDirty = false;
        }
        canvas.drawBitmap(this.mCachedBitmap, bounds.left, bounds.top, this.mPaint);
    }

    public boolean onMeasure() {
        Integer num;
        Integer num2;
        Integer num3;
        int i2;
        List<Path> list = this.mPaths;
        Integer num4 = null;
        if (list != null) {
            Integer num5 = null;
            num2 = null;
            num = null;
            for (Path path : list) {
                REGION.setPath(path, MAX_CLIP);
                Rect bounds = REGION.getBounds();
                num4 = Integer.valueOf(Math.min(num4 == null ? bounds.top : num4.intValue(), bounds.top));
                num5 = Integer.valueOf(Math.min(num5 == null ? bounds.left : num5.intValue(), bounds.left));
                num2 = Integer.valueOf(Math.max(num2 == null ? bounds.right : num2.intValue(), bounds.right));
                num = Integer.valueOf(Math.max(num == null ? bounds.bottom : num.intValue(), bounds.bottom));
            }
            num3 = num4;
            num4 = num5;
        } else {
            num3 = null;
            num2 = null;
            num = null;
        }
        this.mStartX = num4 == null ? 0 : num4.intValue();
        this.mStartY = num3 == null ? 0 : num3.intValue();
        this.mWidth = num2 == null ? 0 : num2.intValue() - this.mStartX;
        this.mHeight = num == null ? 0 : num.intValue() - this.mStartY;
        if (this.mOriginWidth == 0) {
            this.mOriginWidth = this.mWidth;
        }
        if (this.mOriginHeight == 0) {
            this.mOriginHeight = this.mHeight;
        }
        Rect bounds2 = getBounds();
        int i3 = this.mWidth;
        if (i3 == 0 || (i2 = this.mHeight) == 0) {
            if (this.mOriginWidth == 0) {
                this.mOriginWidth = 1;
            }
            if (this.mOriginHeight == 0) {
                this.mOriginHeight = 1;
            }
            this.mHeight = 1;
            this.mWidth = 1;
            return false;
        }
        int i4 = bounds2.left;
        int i5 = bounds2.top;
        super.setBounds(i4, i5, i3 + i4, i2 + i5);
        return true;
    }

    public void parserColors(int... iArr) {
        this.mColors = new ArrayList();
        for (int i2 : iArr) {
            this.mColors.add(Integer.valueOf(i2));
        }
    }

    public boolean parserPaths(String... strArr) {
        this.mOriginHeight = 0;
        this.mOriginWidth = 0;
        this.mltOriginSvg = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.mltOriginPath = arrayList;
        this.mPaths = arrayList;
        for (String str : strArr) {
            this.mltOriginSvg.add(str);
            this.mltOriginPath.add(PathParser.createPathFromPathData(str));
        }
        return onMeasure();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i2, int i3, int i4, int i5) {
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        List<Path> list = this.mltOriginPath;
        if (list == null || list.size() <= 0 || (i6 == this.mWidth && i7 == this.mHeight)) {
            super.setBounds(i2, i3, i4, i5);
            return;
        }
        int i8 = this.mStartX;
        int i9 = this.mStartY;
        float f2 = i6;
        float f3 = i7;
        this.mPaths = PathParser.transformScale((f2 * 1.0f) / this.mOriginWidth, (f3 * 1.0f) / this.mOriginHeight, this.mltOriginPath, this.mltOriginSvg);
        if (!onMeasure()) {
            this.mWidth = i6;
            this.mHeight = i7;
            this.mStartX = (int) (((i8 * 1.0f) * f2) / this.mOriginWidth);
            this.mStartY = (int) (((i9 * 1.0f) * f3) / this.mOriginHeight);
            super.setBounds(i2, i3, i4, i5);
        }
    }

    public void setGeometricHeight(int i2) {
        Rect bounds = getBounds();
        float height = (i2 * 1.0f) / bounds.height();
        setBounds((int) (bounds.left * height), (int) (bounds.top * height), (int) (bounds.right * height), (int) (bounds.bottom * height));
    }

    public void setGeometricWidth(int i2) {
        Rect bounds = getBounds();
        float width = (i2 * 1.0f) / bounds.width();
        setBounds((int) (bounds.left * width), (int) (bounds.top * width), (int) (bounds.right * width), (int) (bounds.bottom * width));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(@NonNull Rect rect) {
        setBounds(rect.left, rect.top, rect.right, rect.bottom);
    }
}

package com.slzhibo.library.ui.view.widget.heard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;

/* loaded from: classes2.dex */
public class RxHeartView extends AppCompatImageView {

    /* renamed from: d  reason: collision with root package name */
    public static final Paint f5210d = new Paint(3);

    /* renamed from: e  reason: collision with root package name */
    public static final Canvas f5211e = new Canvas();

    /* renamed from: f  reason: collision with root package name */
    public static Bitmap f5212f;

    /* renamed from: g  reason: collision with root package name */
    public static Bitmap f5213g;

    /* renamed from: b  reason: collision with root package name */
    public int f5214b = R$drawable.anim_heart;

    /* renamed from: c  reason: collision with root package name */
    public int f5215c = R$drawable.anim_heart_border;

    public RxHeartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static Bitmap a(int i2, int i3) {
        try {
            return Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void setColor(int i2) {
        setImageDrawable(new BitmapDrawable(getResources(), a(i2)));
    }

    public void setColorAndDrawables(int i2, int i3, int i4) {
        if (i3 != this.f5214b) {
            f5212f = null;
        }
        if (i4 != this.f5215c) {
            f5213g = null;
        }
        this.f5214b = i3;
        this.f5215c = i4;
        setColor(i2);
    }

    public final Bitmap a(int i2) {
        if (f5212f == null) {
            f5212f = BitmapFactory.decodeResource(getResources(), this.f5214b);
        }
        if (f5213g == null) {
            f5213g = BitmapFactory.decodeResource(getResources(), this.f5215c);
        }
        Bitmap bitmap = f5212f;
        Bitmap bitmap2 = f5213g;
        Bitmap a2 = a(bitmap2.getWidth(), bitmap2.getHeight());
        if (a2 == null) {
            return null;
        }
        Canvas canvas = f5211e;
        canvas.setBitmap(a2);
        Paint paint = f5210d;
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, (bitmap2.getWidth() - bitmap.getWidth()) / 2.0f, (bitmap2.getHeight() - bitmap.getHeight()) / 2.0f, paint);
        paint.setColorFilter(null);
        canvas.setBitmap(null);
        return a2;
    }

    public RxHeartView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public RxHeartView(Context context) {
        super(context);
    }
}

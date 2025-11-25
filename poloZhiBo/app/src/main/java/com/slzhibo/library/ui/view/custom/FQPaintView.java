package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class FQPaintView extends RelativeLayout implements View.OnTouchListener {
    private float borderXLeft;
    private float borderXRight;
    private float borderYBottom;
    private float borderYTop;
    String bottomStr;
    private Rect bounds;
    private float initX;
    private float initY;
    private boolean isFrozen;
    private ImageView iv;
    private int lastX;
    private int lastY;
    private int lineCount;
    private Paint linePaint;
    public MoveListener listener;
    private int mHeight;
    private int mWidth;
    private float maxYValue;
    private float minYValue;
    private float offsetTextAndLine;
    private float offsetY;
    private int resId;
    private float spacing;
    private float startLineX;
    private float startLineY;
    private Paint textPaint;
    String topStr;

    /* loaded from: classes2.dex */
    public interface MoveListener {
        void onUp();

        void onYValue(float f);
    }

    public void setMoveListener(MoveListener moveListener) {
        this.listener = moveListener;
    }

    public FQPaintView(Context context) {
        this(context, null);
    }

    public FQPaintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FQPaintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    private void init(AttributeSet attributeSet) {
        setBackgroundColor(0);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.FQPaintView);
        this.offsetTextAndLine = obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_line_offset, ConvertUtils.dp2px(15.0f));
        this.resId = obtainStyledAttributes.getResourceId(R$styleable.FQPaintView_fq_paint_button_drawable, -1);
        this.topStr = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_top_text);
        this.bottomStr = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_bottom_text);
        this.lineCount = obtainStyledAttributes.getInt(R$styleable.FQPaintView_fq_paint_line_count, 5);
        if (TextUtils.isEmpty(this.topStr)) {
            this.topStr = "";
        }
        if (TextUtils.isEmpty(this.bottomStr)) {
            this.bottomStr = "";
        }
        int color = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_line_color, -7829368);
        this.linePaint = new Paint();
        this.linePaint.setColor(color);
        this.linePaint.setStyle(Paint.Style.STROKE);
        int color2 = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_text_color, -7829368);
        this.textPaint = new Paint(1);
        this.textPaint.setColor(color2);
        this.textPaint.setTextSize(obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_size, ConvertUtils.sp2px(12.0f)));
        this.textPaint.setStyle(Paint.Style.FILL);
        this.iv = new ImageView(getContext());
        this.iv.setImageResource(this.resId);
        this.iv.setOnTouchListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(this.iv, layoutParams);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.slzhibo.library.ui.view.custom.FQPaintView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FQPaintView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                FQPaintView fQPaintView = FQPaintView.this;
                fQPaintView.mHeight = fQPaintView.getHeight();
                FQPaintView fQPaintView2 = FQPaintView.this;
                fQPaintView2.mWidth = fQPaintView2.getWidth();
                FQPaintView.this.bounds = new Rect();
                FQPaintView fQPaintView3 = FQPaintView.this;
                fQPaintView3.offsetY = fQPaintView3.iv.getHeight();
                Paint paint = FQPaintView.this.textPaint;
                String str = FQPaintView.this.topStr;
                paint.getTextBounds(str, 0, str.length(), FQPaintView.this.bounds);
                FQPaintView fQPaintView4 = FQPaintView.this;
                fQPaintView4.startLineX = fQPaintView4.getPaddingStart() + (FQPaintView.this.bounds.right - FQPaintView.this.bounds.left) + FQPaintView.this.offsetTextAndLine;
                FQPaintView fQPaintView5 = FQPaintView.this;
                fQPaintView5.startLineY = fQPaintView5.getPaddingTop() + FQPaintView.this.offsetY;
                FQPaintView fQPaintView6 = FQPaintView.this;
                fQPaintView6.minYValue = fQPaintView6.startLineY;
                FQPaintView fQPaintView7 = FQPaintView.this;
                fQPaintView7.spacing = (((fQPaintView7.mHeight - FQPaintView.this.getPaddingBottom()) - FQPaintView.this.getPaddingTop()) - (FQPaintView.this.offsetY * 2.0f)) / (FQPaintView.this.lineCount - 1);
                FQPaintView fQPaintView8 = FQPaintView.this;
                fQPaintView8.maxYValue = fQPaintView8.startLineY + (FQPaintView.this.spacing * (FQPaintView.this.lineCount - 1));
                FQPaintView fQPaintView9 = FQPaintView.this;
                fQPaintView9.borderYBottom = (fQPaintView9.startLineY + (FQPaintView.this.spacing * (FQPaintView.this.lineCount - 1))) - (FQPaintView.this.iv.getHeight() / 2);
                FQPaintView fQPaintView10 = FQPaintView.this;
                fQPaintView10.borderYTop = fQPaintView10.startLineY - (FQPaintView.this.iv.getHeight() / 2);
                FQPaintView fQPaintView11 = FQPaintView.this;
                fQPaintView11.borderXLeft = fQPaintView11.startLineX - (FQPaintView.this.iv.getWidth() / 2);
                FQPaintView fQPaintView12 = FQPaintView.this;
                fQPaintView12.borderXRight = (fQPaintView12.mWidth - FQPaintView.this.getPaddingEnd()) - FQPaintView.this.iv.getWidth();
                FQPaintView.this.iv.setY(FQPaintView.this.borderYBottom);
                FQPaintView fQPaintView13 = FQPaintView.this;
                fQPaintView13.initX = fQPaintView13.iv.getX();
                FQPaintView fQPaintView14 = FQPaintView.this;
                fQPaintView14.initY = fQPaintView14.iv.getY();
            }
        });
    }

    public void reset() {
        this.iv.setX(this.initX);
        this.iv.setY(this.initY);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        drawBg(canvas);
        super.draw(canvas);
    }

    private void drawBg(Canvas canvas) {
        for (int i = 0; i < this.lineCount; i++) {
            float f = i;
            canvas.drawLine(this.startLineX, this.startLineY + (this.spacing * f), this.mWidth - getPaddingEnd(), this.startLineY + (this.spacing * f), this.linePaint);
            if (i == 0) {
                float f2 = this.startLineY;
                Rect rect = this.bounds;
                canvas.drawText(this.topStr, getPaddingStart(), f2 + ((rect.bottom - rect.top) / 2) + (this.spacing * f), this.textPaint);
            }
            if (i == this.lineCount - 1) {
                float f3 = this.startLineY;
                Rect rect2 = this.bounds;
                canvas.drawText(this.bottomStr, getPaddingStart(), f3 + ((rect2.bottom - rect2.top) / 2) + (this.spacing * f), this.textPaint);
            }
        }
    }

    public void setFrozen(boolean z) {
        this.isFrozen = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r7 != 3) goto L_0x00af;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.isFrozen) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int i = x - this.lastX;
                    int i2 = y - this.lastY;
                    float y2 = view.getY();
                    float f = this.borderYBottom;
                    if (y2 < f || i2 <= 0) {
                        float y3 = view.getY();
                        float f2 = this.borderYTop;
                        if (y3 > f2 || i2 >= 0) {
                            view.setY(view.getY() + i2);
                        } else {
                            view.setY(f2);
                        }
                    } else {
                        view.setY(f);
                    }
                    float x2 = view.getX();
                    float f3 = this.borderXRight;
                    if (x2 < f3 || i <= 0) {
                        float x3 = view.getX();
                        float f4 = this.borderXLeft;
                        if (x3 > f4 || i >= 0) {
                            view.setX(view.getX() + i);
                        } else {
                            view.setX(f4);
                        }
                    } else {
                        view.setX(f3);
                    }
                    if (this.listener != null) {
                        float y4 = view.getY() + (view.getHeight() / 2);
                        float f5 = this.minYValue;
                        float f6 = 1.0f;
                        float f7 = 1.0f - ((y4 - f5) / (this.maxYValue - f5));
                        if (f7 < 0.0f) {
                            f7 = 0.0f;
                        }
                        if (f7 <= 1.0f) {
                            f6 = f7;
                        }
                        this.listener.onYValue(f6);
                    }
                }
            }
            this.listener.onUp();
        } else {
            this.lastX = x;
            this.lastY = y;
        }
        return true;
    }
}

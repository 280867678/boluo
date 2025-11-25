package com.slzhibo.library.ui.view.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.ConvertUtils;
import com.tencent.smtt.sdk.TbsListener;

public class FqHjProgress extends View {
    private int centerResId;
    private final int default_finished_color;
    private final int default_inner_bottom_text_color;
    private final float default_inner_bottom_text_size;
    private final float default_stroke_width;
    private final int default_text_color;
    private final float default_text_size;
    private final int default_unfinished_color;
    private int failResourceId;
    private int failTranscodeResourceId;
    private int finishResourceId;
    private final RectF finishedOuterRect;
    private Paint finishedPaint;
    private int finishedStrokeColor;
    private int finishedStrokeFailColor;
    private int finishedStrokeNormalColor;
    private float finishedStrokeWidth;
    private int innerBackgroundColor;
    private String innerBottomText;
    private int innerBottomTextColor;
    private float innerBottomTextHeight;
    protected Paint innerBottomTextPaint;
    private float innerBottomTextSize;
    private Paint innerCirclePaint;
    private int max;
    private final int min_size;
    private int normalResourceId;
    private int pauseResourceId;
    private String prefixText;
    private float progress;
    private boolean showText;
    private int startingDegree;
    private String suffixText;
    private String text;
    private int textColor;
    protected Paint textPaint;
    private float textSize;
    private final RectF unfinishedOuterRect;
    private Paint unfinishedPaint;
    private int unfinishedStrokeColor;
    private float unfinishedStrokeWidth;

    public FqHjProgress(Context context) {
        this(context, null);
    }

    public FqHjProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FqHjProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.finishedOuterRect = new RectF();
        this.unfinishedOuterRect = new RectF();
        this.normalResourceId = 0;
        this.finishResourceId = 0;
        this.pauseResourceId = 0;
        this.failResourceId = 0;
        this.failTranscodeResourceId = 0;
        this.progress = 0.0f;
        this.prefixText = "";
        this.suffixText = "%";
        this.text = null;
        this.default_finished_color = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.default_unfinished_color = Color.rgb((int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID);
        this.default_text_color = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.default_inner_bottom_text_color = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.default_text_size = (float) ConvertUtils.sp2px(18.0f);
        this.min_size = ConvertUtils.dp2px(100.0f);
        this.default_stroke_width = (float) ConvertUtils.dp2px(10.0f);
        this.default_inner_bottom_text_size = (float) ConvertUtils.sp2px(18.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R￥styleable.FqHjProgress, i, 0);
        initByAttributes(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        initPainters();
    }

    /* access modifiers changed from: protected */
    public void initPainters() {
        if (this.showText) {
            this.textPaint = new TextPaint();
            this.textPaint.setColor(this.textColor);
            this.textPaint.setTextSize(this.textSize);
            this.textPaint.setAntiAlias(true);
            this.innerBottomTextPaint = new TextPaint();
            this.innerBottomTextPaint.setColor(this.innerBottomTextColor);
            this.innerBottomTextPaint.setTextSize(this.innerBottomTextSize);
            this.innerBottomTextPaint.setAntiAlias(true);
        }
        this.finishedPaint = new Paint();
        this.finishedPaint.setColor(this.finishedStrokeColor);
        this.finishedPaint.setStyle(Paint.Style.STROKE);
        this.finishedPaint.setAntiAlias(true);
        this.finishedPaint.setStrokeWidth(this.finishedStrokeWidth);
        this.unfinishedPaint = new Paint();
        this.unfinishedPaint.setColor(this.unfinishedStrokeColor);
        this.unfinishedPaint.setStyle(Paint.Style.STROKE);
        this.unfinishedPaint.setAntiAlias(true);
        this.unfinishedPaint.setStrokeWidth(this.unfinishedStrokeWidth);
        this.innerCirclePaint = new Paint();
        this.innerCirclePaint.setColor(this.innerBackgroundColor);
        this.innerCirclePaint.setAntiAlias(true);
    }

    /* access modifiers changed from: protected */
    public void initByAttributes(TypedArray typedArray) {
        this.finishedStrokeNormalColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_finished_normal_color, this.default_finished_color);
        this.finishedStrokeFailColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_finished_fail_color, this.default_finished_color);
        this.finishedStrokeColor = this.finishedStrokeNormalColor;
        this.unfinishedStrokeColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_unfinished_color, this.default_unfinished_color);
        this.showText = typedArray.getBoolean(R￥styleable.FqHjProgress_fq_hj_show_text, true);
        this.normalResourceId = typedArray.getResourceId(R￥styleable.FqHjProgress_fq_hj_normal_drawable, 0);
        this.finishResourceId = typedArray.getResourceId(R￥styleable.FqHjProgress_fq_hj_finish_drawable, 0);
        this.pauseResourceId = typedArray.getResourceId(R￥styleable.FqHjProgress_fq_hj_pause_drawable, 0);
        this.failResourceId = typedArray.getResourceId(R￥styleable.FqHjProgress_fq_hj_fail_drawable, 0);
        this.failTranscodeResourceId = typedArray.getResourceId(R￥styleable.FqHjProgress_fq_hj_transcode_fail_drawable, 0);
        this.centerResId = this.normalResourceId;
        setMax(typedArray.getInt(R￥styleable.FqHjProgress_fq_hj_max, 100));
        setProgress(typedArray.getFloat(R￥styleable.FqHjProgress_fq_hj_progress, 0.0f));
        this.finishedStrokeWidth = typedArray.getDimension(R￥styleable.FqHjProgress_fq_hj_finished_stroke_width, this.default_stroke_width);
        this.unfinishedStrokeWidth = typedArray.getDimension(R￥styleable.FqHjProgress_fq_hj_unfinished_stroke_width, this.default_stroke_width);
        if (this.showText) {
            if (typedArray.getString(R￥styleable.FqHjProgress_fq_hj_prefix_text) != null) {
                this.prefixText = typedArray.getString(R￥styleable.FqHjProgress_fq_hj_prefix_text);
            }
            if (typedArray.getString(R￥styleable.FqHjProgress_fq_hj_suffix_text) != null) {
                this.suffixText = typedArray.getString(R￥styleable.FqHjProgress_fq_hj_suffix_text);
            }
            if (typedArray.getString(R￥styleable.FqHjProgress_fq_hj_text) != null) {
                this.text = typedArray.getString(R￥styleable.FqHjProgress_fq_hj_text);
            }
            this.textColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_text_color, this.default_text_color);
            this.textSize = typedArray.getDimension(R￥styleable.FqHjProgress_fq_hj_text_size, this.default_text_size);
            this.innerBottomTextSize = typedArray.getDimension(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.default_inner_bottom_text_size);
            this.innerBottomTextColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.default_inner_bottom_text_color);
            this.innerBottomText = typedArray.getString(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text);
        }
        this.innerBottomTextSize = typedArray.getDimension(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.default_inner_bottom_text_size);
        this.innerBottomTextColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.default_inner_bottom_text_color);
        this.innerBottomText = typedArray.getString(R￥styleable.FqHjProgress_fq_hj_inner_bottom_text);
        this.startingDegree = typedArray.getInt(R￥styleable.FqHjProgress_fq_hj_circle_starting_degree, 90);
        this.innerBackgroundColor = typedArray.getColor(R￥styleable.FqHjProgress_fq_hj_background_color, 0);
    }

    public void invalidate() {
        initPainters();
        super.invalidate();
    }

    public void setShowText(boolean z) {
        this.showText = z;
    }

    public float getFinishedStrokeWidth() {
        return this.finishedStrokeWidth;
    }

    public void setFinishedStrokeWidth(float f) {
        this.finishedStrokeWidth = f;
        invalidate();
    }

    public float getUnfinishedStrokeWidth() {
        return this.unfinishedStrokeWidth;
    }

    public void setUnfinishedStrokeWidth(float f) {
        this.unfinishedStrokeWidth = f;
        invalidate();
    }

    private float getProgressAngle() {
        return (getProgress() / ((float) this.max)) * 360.0f;
    }

    public float getProgress() {
        return this.progress;
    }

    public void setProgress(float f) {
        this.progress = f;
        if (this.progress > ((float) getMax())) {
            this.progress %= (float) getMax();
        }
        setResume();
        invalidate();
    }

    public int getMax() {
        return this.max;
    }

    public void setMax(int i) {
        if (i > 0) {
            this.max = i;
            invalidate();
        }
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setTextSize(float f) {
        this.textSize = f;
        invalidate();
    }

    public int getTextColor() {
        return this.textColor;
    }

    public void setTextColor(int i) {
        this.textColor = i;
        invalidate();
    }

    public int getFinishedStrokeColor() {
        return this.finishedStrokeColor;
    }

    public int getUnfinishedStrokeColor() {
        return this.unfinishedStrokeColor;
    }

    public void setUnfinishedStrokeColor(int i) {
        this.unfinishedStrokeColor = i;
        invalidate();
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
        invalidate();
    }

    public String getSuffixText() {
        return this.suffixText;
    }

    public void setSuffixText(String str) {
        this.suffixText = str;
        invalidate();
    }

    public String getPrefixText() {
        return this.prefixText;
    }

    public void setPrefixText(String str) {
        this.prefixText = str;
        invalidate();
    }

    public int getInnerBackgroundColor() {
        return this.innerBackgroundColor;
    }

    public void setInnerBackgroundColor(int i) {
        this.innerBackgroundColor = i;
        invalidate();
    }

    public String getInnerBottomText() {
        return this.innerBottomText;
    }

    public void setInnerBottomText(String str) {
        this.innerBottomText = str;
        invalidate();
    }

    public float getInnerBottomTextSize() {
        return this.innerBottomTextSize;
    }

    public void setInnerBottomTextSize(float f) {
        this.innerBottomTextSize = f;
        invalidate();
    }

    public int getInnerBottomTextColor() {
        return this.innerBottomTextColor;
    }

    public void setInnerBottomTextColor(int i) {
        this.innerBottomTextColor = i;
        invalidate();
    }

    public int getStartingDegree() {
        return this.startingDegree;
    }

    public void setStartingDegree(int i) {
        this.startingDegree = i;
        invalidate();
    }

    public int getNormalResourceId() {
        return this.normalResourceId;
    }

    public void setNormalResourceId(int i) {
        this.normalResourceId = i;
    }

    public void setFinishResourceId(int i) {
        this.finishResourceId = i;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(measure(i), measure(i2));
        this.innerBottomTextHeight = (float) (getHeight() - ((getHeight() * 3) / 4));
    }

    private int measure(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int i2 = this.min_size;
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float max2 = Math.max(this.finishedStrokeWidth, this.unfinishedStrokeWidth);
        this.finishedOuterRect.set(max2, max2, ((float) getWidth()) - max2, ((float) getHeight()) - max2);
        this.unfinishedOuterRect.set(max2, max2, ((float) getWidth()) - max2, ((float) getHeight()) - max2);
        if (this.centerResId != 0) {
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), this.centerResId);
            canvas.drawBitmap(decodeResource, ((float) (getWidth() - decodeResource.getWidth())) / 2.0f, ((float) (getHeight() - decodeResource.getHeight())) / 2.0f, (Paint) null);
        }
        canvas.drawCircle(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f, ((((float) getWidth()) - Math.min(this.finishedStrokeWidth, this.unfinishedStrokeWidth)) + Math.abs(this.finishedStrokeWidth - this.unfinishedStrokeWidth)) / 2.0f, this.innerCirclePaint);
        canvas.drawArc(this.finishedOuterRect, (float) getStartingDegree(), getProgressAngle(), false, this.finishedPaint);
        canvas.drawArc(this.unfinishedOuterRect, getProgressAngle() + ((float) getStartingDegree()), 360.0f - getProgressAngle(), false, this.unfinishedPaint);
        if (this.showText) {
            String str = this.text;
            if (str == null) {
                str = this.prefixText + this.progress + this.suffixText;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (((float) getWidth()) - this.textPaint.measureText(str)) / 2.0f, (((float) getWidth()) - (this.textPaint.descent() + this.textPaint.ascent())) / 2.0f, this.textPaint);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.innerBottomTextPaint.setTextSize(this.innerBottomTextSize);
                canvas.drawText(getInnerBottomText(), (((float) getWidth()) - this.innerBottomTextPaint.measureText(getInnerBottomText())) / 2.0f, (((float) getHeight()) - this.innerBottomTextHeight) - ((this.textPaint.descent() + this.textPaint.ascent()) / 2.0f), this.innerBottomTextPaint);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", (float) getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getNormalResourceId());
        return bundle;
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.textColor = bundle.getInt("text_color");
            this.textSize = bundle.getFloat("text_size");
            this.innerBottomTextSize = bundle.getFloat("inner_bottom_text_size");
            this.innerBottomText = bundle.getString("inner_bottom_text");
            this.innerBottomTextColor = bundle.getInt("inner_bottom_text_color");
            this.finishedStrokeColor = bundle.getInt("finished_stroke_color");
            this.unfinishedStrokeColor = bundle.getInt("unfinished_stroke_color");
            this.finishedStrokeWidth = bundle.getFloat("finished_stroke_width");
            this.unfinishedStrokeWidth = bundle.getFloat("unfinished_stroke_width");
            this.innerBackgroundColor = bundle.getInt("inner_background_color");
            this.normalResourceId = bundle.getInt("inner_drawable");
            initPainters();
            setMax(bundle.getInt("max"));
            setStartingDegree(bundle.getInt("starting_degree"));
            setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
            this.prefixText = bundle.getString("prefix");
            this.suffixText = bundle.getString("suffix");
            this.text = bundle.getString("text");
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setDonut_progress(String str) {
        if (!TextUtils.isEmpty(str)) {
            setProgress((float) Integer.parseInt(str));
        }
    }

    public void setFail() {
        this.centerResId = this.failResourceId;
        this.finishedStrokeColor = this.finishedStrokeFailColor;
        invalidate();
    }

    public void setTranscodeFail() {
        this.centerResId = this.failTranscodeResourceId;
        this.finishedStrokeColor = this.finishedStrokeFailColor;
        invalidate();
    }

    public void setPause() {
        this.centerResId = this.pauseResourceId;
        this.finishedStrokeColor = this.finishedStrokeNormalColor;
        invalidate();
    }

    public void setResume() {
        this.centerResId = this.normalResourceId;
        this.finishedStrokeColor = this.finishedStrokeNormalColor;
    }

    public void setSuc() {
        this.progress = 100.0f;
        this.centerResId = this.finishResourceId;
        this.finishedStrokeColor = this.finishedStrokeNormalColor;
        invalidate();
    }
}

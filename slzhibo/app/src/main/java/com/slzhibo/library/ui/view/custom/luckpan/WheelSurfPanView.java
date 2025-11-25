package com.slzhibo.library.ui.view.custom.luckpan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.SystemUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class WheelSurfPanView extends View {
    private RectF arcRect;
    private RectF badgeIconRect;
    private Paint badgePaint;
    private int boomMultiple;
    private Path circlePath;
    private Paint.FontMetrics fontMetrics;
    private Bitmap fullWhite;
    private Bitmap fullyellow;
    private RectF iconRect;
    private boolean isBoom;
    private boolean isLight;
    private Disposable lightDisposable;
    private float mAngle;
    private int mCenter;
    private Integer[] mColors;
    private Context mContext;
    private Rect mDestRect;
    private Integer mHuanImgRes;
    private List<Bitmap> mListBitmap;
    private String[] mName;
    private String[] mNum;
    private Paint mPaint;
    private int mRadius;
    private int mTextColor;
    private Paint mTextPaint;
    private float mTextSize;
    private int mWidth;
    private Bitmap mYuanHuan;
    private Bitmap nomarlWhite;
    private Bitmap nomarlyellow;
    private PaintFlagsDrawFilter paintFlagsDrawFilter;
    private RotateListener rotateListener;
    private StringBuilder stringBuilder;
    private RectF textRect;
    private int mTypeNum = 6;
    private int boomstatus = -1;
    private final String OPERATOR_STR = "x";

    public RotateListener getRotateListener() {
        return this.rotateListener;
    }

    public void setRotateListener(RotateListener rotateListener) {
        this.rotateListener = rotateListener;
    }

    public WheelSurfPanView(Context context) {
        super(context);
        init(context);
    }

    public WheelSurfPanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public void setmTypeNum(int i) {
        this.mTypeNum = i;
    }

    public void setNum(String[] strArr) {
        this.mNum = strArr;
    }

    public void setName(String[] strArr) {
        this.mName = strArr;
    }

    public void setmIcons(List<Bitmap> list) {
        this.mListBitmap = list;
    }

    public void setmColors(Integer[] numArr) {
        this.mColors = numArr;
    }

    public void setmHuanImgRes(Integer num) {
        this.mHuanImgRes = num;
    }

    private void init(Context context) {
        this.mContext = context;
        setBackgroundColor(0);
        this.fontMetrics = new Paint.FontMetrics();
        this.badgePaint = new Paint(1);
        this.badgePaint.setColor(-1);
        this.badgePaint.setTextSize(SystemUtils.sp2px(6.0f));
        this.badgePaint.setStyle(Paint.Style.FILL);
        this.badgePaint.setTextAlign(Paint.Align.CENTER);
        this.fullWhite = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_full_white);
        this.fullyellow = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_full_yellow);
        this.nomarlWhite = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_white);
        this.nomarlyellow = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_bg_yellow);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.paintFlagsDrawFilter = new PaintFlagsDrawFilter(0, 3);
        this.mDestRect = new Rect();
        this.arcRect = new RectF();
        this.iconRect = new RectF();
        this.badgeIconRect = new RectF();
        this.textRect = new RectF();
        this.circlePath = new Path();
        this.stringBuilder = new StringBuilder();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        int min = Math.min(MeasureSpec.getSize(i), MeasureSpec.getSize(i2));
        this.mWidth = min;
        int i3 = this.mWidth;
        this.mCenter = i3 / 2;
        this.mRadius = (((i3 - getPaddingLeft()) - getPaddingRight()) / 2) - (this.mWidth / 10);
        setMeasuredDimension(min, min);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.graphics.Rect, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(Canvas r19) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView.onDraw(android.graphics.Canvas):void");
    }

    public void startBoom(boolean z) {
        this.isBoom = z;
        if (z) {
            this.mYuanHuan = this.isLight ? this.fullWhite : this.fullyellow;
        } else {
            this.mYuanHuan = this.isLight ? this.nomarlWhite : this.nomarlyellow;
        }
        if (this.mYuanHuan != null) {
            invalidate();
        }
    }

    public void stopLight() {
        Disposable disposable = this.lightDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.lightDisposable.dispose();
        }
    }

    public void startLight() {
        Observable.interval(0L, 200L, TimeUnit.MILLISECONDS).map(new Function() { // from class: com.slzhibo.library.ui.view.custom.luckpan.-$$Lambda$WheelSurfPanView$u3OFldIkDrWPDEw4Hiycba7WvIE
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return WheelSurfPanView.this.lambda$startLight$0$WheelSurfPanView((Long) obj);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView.1
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                WheelSurfPanView.this.lightDisposable = disposable;
            }

            public void onNext(Boolean bool) {
                WheelSurfPanView wheelSurfPanView = WheelSurfPanView.this;
                wheelSurfPanView.isLight = !wheelSurfPanView.isLight;
                if (WheelSurfPanView.this.mYuanHuan != null) {
                    WheelSurfPanView.this.invalidate();
                }
            }
        });
    }

    public /* synthetic */ Boolean lambda$startLight$0$WheelSurfPanView(Long l) throws Exception {
        if (this.isBoom) {
            this.mYuanHuan = this.isLight ? this.fullWhite : this.fullyellow;
        } else {
            this.mYuanHuan = this.isLight ? this.nomarlWhite : this.nomarlyellow;
        }
        return true;
    }

    private void drawText(float f, String str, int i, Paint paint, Canvas canvas) {
        RectF rectF = this.textRect;
        int i2 = this.mCenter;
        rectF.set(i2 - i, i2 - i, i2 + i, i2 + i);
        this.circlePath.reset();
        this.circlePath.addArc(this.textRect, f, this.mAngle);
        float measureText = paint.measureText(str);
        double d = i;
        Double.isNaN(d);
        double d2 = this.mAngle;
        Double.isNaN(d2);
        canvas.drawTextOnPath(str, this.circlePath, (((float) (((d * 3.141592653589793d) * d2) / 180.0d)) / 2.0f) - (measureText / 2.0f), i / 6, paint);
    }

    public void show() {
        Integer num = this.mHuanImgRes;
        if (num == null || num.intValue() == 0) {
            this.mYuanHuan = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.fq_ic_lottery_turntable_bg_yellow);
        } else {
            this.mYuanHuan = BitmapFactory.decodeResource(this.mContext.getResources(), this.mHuanImgRes.intValue());
        }
        if (this.mTextSize == 0.0f) {
            this.mTextSize = SystemUtils.sp2px(8.0f);
        }
        if (this.mTextColor == 0) {
            this.mTextColor = Color.parseColor("#521F77");
        }
        if (this.mTextPaint == null) {
            this.mTextPaint = new Paint();
            this.mTextPaint.setStyle(Paint.Style.FILL);
            this.mTextPaint.setAntiAlias(true);
            this.mTextPaint.setDither(true);
            this.mTextPaint.setColor(this.mTextColor);
            this.mTextPaint.setTextSize(this.mTextSize);
            this.mTextPaint.setFakeBoldText(true);
            if (Build.VERSION.SDK_INT >= 21) {
                this.mTextPaint.setLetterSpacing(0.1f);
            }
        }
        int i = this.mTypeNum;
        if (i != 0) {
            double d = i;
            Double.isNaN(d);
            this.mAngle = (float) (360.0d / d);
        }
        invalidate();
    }

    public void release() {
        recycleBitmap(this.fullWhite);
        recycleBitmap(this.fullyellow);
        recycleBitmap(this.nomarlWhite);
        recycleBitmap(this.nomarlyellow);
    }

    public void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public void setBoomStatus(int i) {
        this.boomstatus = i;
    }

    public void setBoomMultiple(int i) {
        this.boomMultiple = i;
    }
}

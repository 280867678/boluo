package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class CustomRatingBar extends ViewGroup {
    public static final int STAR_EMPTY = R.drawable.fq_ic_ml_star_bg;
    public static final int STAR_FULL;
    public static final int STAR_HALF;
    protected LayoutParams childParams;
    private boolean isCanChange;
    private float lastStars;
    protected List<ImageView> list;
    private final Context mContext;
    protected int mEmptyStar;
    protected int mFullStar;
    protected int mHalfStar;
    protected int mMaxStar;
    protected float mMinStar;
    private int mPadding;
    protected int mStarHeight;
    protected int mStarWidth;
    private OnStarChangeListener onStarChangeListener;
    protected float stars;

    /* loaded from: classes10.dex */
    public interface OnStarChangeListener {
        void onStarChange(CustomRatingBar customRatingBar, float f);
    }

    static {
        int i = R.drawable.fq_ic_ml_star_full;
        STAR_HALF = i;
        STAR_FULL = i;
    }

    public CustomRatingBar(Context context) {
        this(context, null);
    }

    public CustomRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.list = new ArrayList();
        this.mContext = context;
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, R.styleable.RB);
        initView(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    private void initView(TypedArray typedArray) {
        this.mMaxStar = typedArray.getInteger(R.styleable.RB_maxStar, 5);
        this.mPadding = (int) typedArray.getDimension(R.styleable.RB_padding, ConvertUtils.dp2px(14.0f));
        this.mStarWidth = (int) typedArray.getDimension(R.styleable.RB_starWidth, ConvertUtils.dp2px(32.0f));
        this.mStarHeight = (int) typedArray.getDimension(R.styleable.RB_starHeight, ConvertUtils.dp2px(32.0f));
        this.mMinStar = typedArray.getFloat(R.styleable.RB_minStar, 0.0f);
        this.stars = typedArray.getFloat(R.styleable.RB_currentStar, 0.0f) * 2.0f;
        this.mEmptyStar = typedArray.getResourceId(R.styleable.RB_emptyStar, STAR_EMPTY);
        this.mHalfStar = typedArray.getResourceId(R.styleable.RB_halfStar, STAR_HALF);
        this.mFullStar = typedArray.getResourceId(R.styleable.RB_fullStar, STAR_FULL);
        this.isCanChange = typedArray.getBoolean(R.styleable.RB_canChange, true);
        for (int i = 0; i < this.mMaxStar; i++) {
            ImageView createChild = createChild();
            addView(createChild);
            this.list.add(createChild);
        }
    }

    private ImageView createChild() {
        ImageView imageView = new ImageView(this.mContext);
        imageView.setImageResource(R.drawable.fq_ic_ml_star_bg);
        this.childParams = generateDefaultLayoutParams();
        LayoutParams layoutParams = this.childParams;
        layoutParams.width = this.mStarWidth;
        layoutParams.height = this.mStarHeight;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && action != 2) {
            return true;
        }
        if (!this.isCanChange) {
            return false;
        }
        this.stars = fixStars(checkX(motionEvent.getX()));
        checkState();
        return true;
    }

    public OnStarChangeListener getOnStarChangeListener() {
        return this.onStarChangeListener;
    }

    public void setOnStarChangeListener(OnStarChangeListener onStarChangeListener) {
        this.onStarChangeListener = onStarChangeListener;
    }

    public void removeOnStarChangeLisetener() {
        this.onStarChangeListener = null;
    }

    private void checkState() {
        float f = this.lastStars;
        float f2 = this.stars;
        if (f != f2) {
            this.lastStars = f2;
            OnStarChangeListener onStarChangeListener = this.onStarChangeListener;
            if (onStarChangeListener != null) {
                onStarChangeListener.onStarChange(this, f2 / 2.0f);
            }
            setView();
        }
    }

    private void setView() {
        float f = this.stars;
        float f2 = this.mMinStar;
        if (f < f2 * 2.0f) {
            this.stars = f2 * 2.0f;
        }
        int i = (int) this.stars;
        int i2 = 0;
        if (i % 2 == 0) {
            while (i2 < this.mMaxStar) {
                if (i2 < i / 2) {
                    setFullView(this.list.get(i2));
                } else {
                    setEmptyView(this.list.get(i2));
                }
                i2++;
            }
            return;
        }
        while (i2 < this.mMaxStar) {
            int i3 = i / 2;
            if (i2 < i3) {
                setFullView(this.list.get(i2));
            } else if (i2 == i3) {
                setHalfView(this.list.get(i2));
            } else {
                setEmptyView(this.list.get(i2));
            }
            i2++;
        }
    }

    protected void setEmptyView(ImageView imageView) {
        imageView.setImageResource(this.mEmptyStar);
    }

    protected void setHalfView(ImageView imageView) {
        imageView.setImageResource(this.mHalfStar);
    }

    protected void setFullView(ImageView imageView) {
        imageView.setImageResource(this.mFullStar);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setView();
    }

    public int getMax() {
        return this.mMaxStar;
    }

    public void setMax(int i) {
        this.mMaxStar = i;
    }

    public int getPadding() {
        return this.mPadding;
    }

    public void setPadding(int i) {
        this.mPadding = i;
    }

    public int getStarWidth() {
        return this.mStarWidth;
    }

    public void setStarWidth(int i) {
        this.mStarWidth = i;
    }

    public int getStarHeight() {
        return this.mStarHeight;
    }

    public void setStarHeight(int i) {
        this.mStarHeight = i;
    }

    public float getMinStar() {
        return this.mMinStar;
    }

    public void setMinStar(float f) {
        this.mMinStar = f;
    }

    public void setStars(float f) {
        this.stars = f;
    }

    public float getStars() {
        return this.stars;
    }

    public void setCanChange(boolean z) {
        this.isCanChange = z;
    }

    public boolean isCanChange() {
        return this.isCanChange;
    }

    private float fixStars(int i) {
        int i2;
        if (i > this.mMaxStar * 2) {
            return i2 * 2;
        }
        float f = i;
        float f2 = this.mMinStar;
        return f < f2 * 2.0f ? f2 * 2.0f : f;
    }

    private int checkX(float f) {
        return ((int) (f / ((getWidth() / this.mMaxStar) / 2))) + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth = childAt.getMeasuredWidth();
            i4 = childAt.getMeasuredHeight();
            i3 += measuredWidth;
            if (i5 != childCount - 1) {
                i3 += this.mPadding;
            }
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.ViewGroup
    public MarginLayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int measuredWidth = childAt.getMeasuredWidth() + i5;
            childAt.layout(i5, 0, measuredWidth, childAt.getMeasuredHeight() + 0);
            i5 = this.mPadding + measuredWidth;
        }
    }
}

package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer;



import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

//import com.example.boluouitest2zhibo.R;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ArrowDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalClassics;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;


/* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.ClassicsFooter */
/* loaded from: classes6.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {
    public static String REFRESH_FOOTER_FAILED;
    public static String REFRESH_FOOTER_FINISH;
    public static String REFRESH_FOOTER_LOADING;
    public static String REFRESH_FOOTER_NOTHING;
    public static String REFRESH_FOOTER_PULLING;
    public static String REFRESH_FOOTER_REFRESHING;
    public static String REFRESH_FOOTER_RELEASE;
    protected boolean mNoMoreData;
    protected String mTextFailed;
    protected String mTextFinish;
    protected String mTextLoading;
    protected String mTextNothing;
    protected String mTextPulling;
    protected String mTextRefreshing;
    protected String mTextRelease;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mNoMoreData = false;
        View.inflate(context, R.layout.fq_srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.mArrowView = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.mProgressView = imageView2;
        this.mTitleText = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Common_ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Common_ClassicsFooter_fq_srlDrawableMarginRight1, SmartUtil.dp2px(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrowSize1, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrowSize1, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgressSize1, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgressSize1, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize1, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize1, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize1, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R.styleable.Common_ClassicsFooter_fq_srlDrawableSize1, layoutParams2.height);
        this.mFinishDuration = obtainStyledAttributes.getInt(R.styleable.Common_ClassicsFooter_fq_srlFinishDuration1, this.mFinishDuration);
        this.mSpinnerStyle = SpinnerStyle.values[obtainStyledAttributes.getInt(R.styleable.Common_ClassicsFooter_fq_srlClassicsSpinnerStyle1, this.mSpinnerStyle.ordinal)];
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrow1)) {
            this.mArrowView.setImageDrawable(obtainStyledAttributes.getDrawable(R.styleable.Common_ClassicsFooter_fq_srlDrawableArrow1));
        } else if (this.mArrowView.getDrawable() == null) {
            this.mArrowDrawable = new ArrowDrawable();
            this.mArrowDrawable.setColor(-10066330);
            this.mArrowView.setImageDrawable(this.mArrowDrawable);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgress1)) {
            this.mProgressView.setImageDrawable(obtainStyledAttributes.getDrawable(R.styleable.Common_ClassicsFooter_fq_srlDrawableProgress1));
        } else if (this.mProgressView.getDrawable() == null) {
            this.mProgressDrawable = new ProgressDrawable();
            this.mProgressDrawable.setColor(-10066330);
            this.mProgressView.setImageDrawable(this.mProgressDrawable);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextSizeTitle1)) {
            this.mTitleText.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R.styleable.Common_ClassicsFooter_fq_srlTextSizeTitle1, SmartUtil.dp2px(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlPrimaryColor1)) {
            super.setPrimaryColor(obtainStyledAttributes.getColor(R.styleable.Common_ClassicsFooter_fq_srlPrimaryColor1, 0));
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlAccentColor1)) {
            super.setAccentColor(obtainStyledAttributes.getColor(R.styleable.Common_ClassicsFooter_fq_srlAccentColor1, 0));
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextPulling1)) {
            this.mTextPulling = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextPulling1);
        } else {
            String str = REFRESH_FOOTER_PULLING;
            if (str != null) {
                this.mTextPulling = str;
            } else {
                this.mTextPulling = context.getString(R.string.fq_srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextRelease1)) {
            this.mTextRelease = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextRelease1);
        } else {
            String str2 = REFRESH_FOOTER_RELEASE;
            if (str2 != null) {
                this.mTextRelease = str2;
            } else {
                this.mTextRelease = context.getString(R.string.fq_srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextLoading1)) {
            this.mTextLoading = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextLoading1);
        } else {
            String str3 = REFRESH_FOOTER_LOADING;
            if (str3 != null) {
                this.mTextLoading = str3;
            } else {
                this.mTextLoading = context.getString(R.string.fq_srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextRefreshing1)) {
            this.mTextRefreshing = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextRefreshing1);
        } else {
            String str4 = REFRESH_FOOTER_REFRESHING;
            if (str4 != null) {
                this.mTextRefreshing = str4;
            } else {
                this.mTextRefreshing = context.getString(R.string.fq_srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextFinish1)) {
            this.mTextFinish = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextFinish1);
        } else {
            String str5 = REFRESH_FOOTER_FINISH;
            if (str5 != null) {
                this.mTextFinish = str5;
            } else {
                this.mTextFinish = context.getString(R.string.fq_srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextFailed1)) {
            this.mTextFailed = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextFailed1);
        } else {
            String str6 = REFRESH_FOOTER_FAILED;
            if (str6 != null) {
                this.mTextFailed = str6;
            } else {
                this.mTextFailed = context.getString(R.string.fq_srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_ClassicsFooter_fq_srlTextNothing1)) {
            this.mTextNothing = obtainStyledAttributes.getString(R.styleable.Common_ClassicsFooter_fq_srlTextNothing1);
        } else {
            String str7 = REFRESH_FOOTER_NOTHING;
            if (str7 != null) {
                this.mTextNothing = str7;
            } else {
                this.mTextNothing = context.getString(R.string.fq_srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.mTitleText.setText(isInEditMode() ? this.mTextLoading : this.mTextPulling);
        if (isInEditMode()) {
            imageView.setVisibility(View.GONE);
        } else {
            imageView2.setVisibility(View.GONE);
        }
    }

    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalClassics, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        super.onFinish(refreshLayout, z);
        if (this.mNoMoreData) {
            return 0;
        }
        this.mTitleText.setText(z ? this.mTextFinish : this.mTextFailed);
        return this.mFinishDuration;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalClassics, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.mSpinnerStyle == SpinnerStyle.FixedBehind) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshFooter
    public boolean setNoMoreData(boolean z) {
        if (this.mNoMoreData == z) {
            return true;
        }
        this.mNoMoreData = z;
        ImageView imageView = this.mArrowView;
        if (z) {
            this.mTitleText.setText(this.mTextNothing);
            imageView.setVisibility(View.GONE);
            return true;
        }
        this.mTitleText.setText(this.mTextPulling);
        imageView.setVisibility(View.VISIBLE);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.mArrowView;
        if (!this.mNoMoreData) {
            switch (C79941.f3165x6ee6acf4[refreshState2.ordinal()]) {
                case 1:
                    imageView.setVisibility(View.VISIBLE);
                    break;
                case 2:
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(View.GONE);
                    this.mTitleText.setText(this.mTextLoading);
                    return;
                case 5:
                    this.mTitleText.setText(this.mTextRelease);
                    imageView.animate().rotation(0.0f);
                    return;
                case 6:
                    this.mTitleText.setText(this.mTextRefreshing);
                    imageView.setVisibility(View.GONE);
                    return;
                default:
                    return;
            }
            this.mTitleText.setText(this.mTextPulling);
            imageView.animate().rotation(180.0f);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.footer.ClassicsFooter$1 */
    /* loaded from: classes6.dex */
    static /* synthetic */ class C79941 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState */
        static final /* synthetic */ int[] f3165x6ee6acf4 = new int[RefreshState.values().length];

        static {
            try {
                f3165x6ee6acf4[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3165x6ee6acf4[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3165x6ee6acf4[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3165x6ee6acf4[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3165x6ee6acf4[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3165x6ee6acf4[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }
}


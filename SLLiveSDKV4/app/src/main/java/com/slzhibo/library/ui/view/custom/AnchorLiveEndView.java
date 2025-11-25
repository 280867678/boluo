package com.slzhibo.library.ui.view.custom;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.SoftKeyBoardListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.functions.Function;

/* loaded from: classes3.dex */
public class AnchorLiveEndView extends LinearLayout {
    private EditText etProblemDesc;
    private final Context mContext;
    private OnLiveEndClosedListener onLiveEndClosedListener;
    private RelativeLayout rl_top_title_bg;
    private long startLiveTimeMillis = 0;
    private TextView tvSubmit;

    /* loaded from: classes3.dex */
    public interface OnLiveEndClosedListener {
        void onClosedListener();

        void onFeedbackSubmitListener(String str);
    }

    public AnchorLiveEndView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        setOrientation(1);
        setBackground(new ColorDrawable(Color.parseColor("#CC000000")));
        LinearLayout.inflate(this.mContext, R$layout.fq_layout_anchor_live_end_view, this);
        ImageView imageView = (ImageView) findViewById(R$id.iv_anchor_head);
        TextView textView = (TextView) findViewById(R$id.tv_live_end_text);
        TextView textView2 = (TextView) findViewById(R$id.tv_live_end_tips);
        TextView textView3 = (TextView) findViewById(R$id.tv_gold);
        TextView textView4 = (TextView) findViewById(R$id.tv_personal);
        TextView textView5 = (TextView) findViewById(R$id.tv_time);
        TextView textView6 = (TextView) findViewById(R$id.tv_nick_name);
        this.tvSubmit = (TextView) findViewById(R$id.tv_submit);
        this.etProblemDesc = (EditText) findViewById(R$id.et_problem_desc);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_gender);
        ImageView imageView3 = (ImageView) findViewById(R$id.iv_badge);
        AnchorGradeView anchorGradeView = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.rl_top_title_bg = (RelativeLayout) findViewById(R$id.rl_top_title_bg);
        findViewById(R$id.iv_end_back).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$AnchorLiveEndView$pVF-U5lM-wXp2_GEMUvj4bCH37w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.lambda$initView$0$AnchorLiveEndView(view);
            }
        });
        findViewById(R$id.tv_home).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$AnchorLiveEndView$Cios9Ke5dHXin2ZzoqyD_bnlGok
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.lambda$initView$1$AnchorLiveEndView(view);
            }
        });
        this.tvSubmit.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$AnchorLiveEndView$6GTubdaGx4itg9Wu0xxL8ZR0vSY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.lambda$initView$2$AnchorLiveEndView(view);
            }
        });
        RxTextView.textChanges(this.etProblemDesc).map(new Function<CharSequence, Boolean>(this) { // from class: com.slzhibo.library.ui.view.custom.AnchorLiveEndView.2
            public Boolean apply(CharSequence charSequence) throws Exception {
                return Boolean.valueOf(!TextUtils.isEmpty(charSequence));
            }
        }).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.slzhibo.library.ui.view.custom.AnchorLiveEndView.1
            public void accept(Boolean bool) {
                AnchorLiveEndView.this.tvSubmit.setEnabled(bool.booleanValue());
            }
        });
        Context context = this.mContext;
        if (context instanceof Activity) {
            SoftKeyBoardListener.setListener((Activity) context, new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.slzhibo.library.ui.view.custom.AnchorLiveEndView.3
                @Override // com.slzhibo.library.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
                public void keyBoardShow(int i) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AnchorLiveEndView.this.rl_top_title_bg.getLayoutParams();
                    marginLayoutParams.topMargin = -((i * 2) / 3);
                    AnchorLiveEndView.this.rl_top_title_bg.setLayoutParams(marginLayoutParams);
                }

                @Override // com.slzhibo.library.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
                public void keyBoardHide(int i) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) AnchorLiveEndView.this.rl_top_title_bg.getLayoutParams();
                    marginLayoutParams.topMargin = 0;
                    AnchorLiveEndView.this.rl_top_title_bg.setLayoutParams(marginLayoutParams);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initView$0$AnchorLiveEndView(View view) {
        OnLiveEndClosedListener onLiveEndClosedListener = this.onLiveEndClosedListener;
        if (onLiveEndClosedListener != null) {
            onLiveEndClosedListener.onClosedListener();
        }
    }

    public /* synthetic */ void lambda$initView$1$AnchorLiveEndView(View view) {
        OnLiveEndClosedListener onLiveEndClosedListener = this.onLiveEndClosedListener;
        if (onLiveEndClosedListener != null) {
            onLiveEndClosedListener.onClosedListener();
        }
    }

    public /* synthetic */ void lambda$initView$2$AnchorLiveEndView(View view) {
        OnLiveEndClosedListener onLiveEndClosedListener = this.onLiveEndClosedListener;
        if (onLiveEndClosedListener != null) {
            onLiveEndClosedListener.onFeedbackSubmitListener(this.etProblemDesc.getText().toString().trim());
        }
    }

    public void setOnLiveEndClosedListener(OnLiveEndClosedListener onLiveEndClosedListener) {
        this.onLiveEndClosedListener = onLiveEndClosedListener;
    }

    public long getStartLiveTimeMillis() {
        return this.startLiveTimeMillis;
    }

    public void setStartLiveTimeMillis(long j) {
        this.startLiveTimeMillis = j;
    }
}

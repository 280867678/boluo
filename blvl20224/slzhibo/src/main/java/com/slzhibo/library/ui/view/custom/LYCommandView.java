package com.slzhibo.library.ui.view.custom;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class LYCommandView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3737b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3738c;

    /* renamed from: d  reason: collision with root package name */
    public ValueAnimator f3739d;

    /* renamed from: e  reason: collision with root package name */
    public ProgressBar f3740e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3741f;

    /* loaded from: classes2.dex */
    public class a implements OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYCommandView.this.setVisibility(8);
            LYCommandView.this.f3741f = false;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f3743b;

        public b(int i2) {
            this.f3743b = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            LYCommandView.this.f3740e.setProgress(intValue);
            if (intValue == this.f3743b) {
                LYCommandView.this.setVisibility(8);
            }
        }
    }

    public LYCommandView(Context context) {
        this(context, null);
    }

    public void b() {
        a();
        ProgressBar progressBar = this.f3740e;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        setVisibility(8);
    }

    public LYCommandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LYCommandView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3741f = true;
        a(context);
    }

    public final void a(Context context) {
        this.f3737b = context;
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_ly_command_view, this);
        setBackgroundResource(R$drawable.fq_ly_command_execution_bg);
        setPadding(d.a(10.0f), d.a(8.0f), d.a(10.0f), d.a(8.0f));
        this.f3738c = (TextView) findViewById(R$id.tv_command_name);
        this.f3740e = (ProgressBar) findViewById(R$id.progressBar);
        findViewById(R$id.iv_close).setOnClickListener(new a());
    }

    public void a(String str, String str2) {
        setVisibility(this.f3741f ? 0 : 8);
        a();
        this.f3740e.setProgress(0);
        if (TextUtils.equals("0", str)) {
            this.f3738c.setText(R$string.fq_ly_command_tips_1);
            a(NumberUtils.string2int(str2) * 1000);
            return;
        }
        this.f3738c.setText(this.f3737b.getString(R$string.fq_ly_command_tips_2, String.valueOf(NumberUtils.string2int(str, 0))));
    }

    public final void a(int i2) {
        this.f3740e.setMax(i2);
        this.f3739d = ObjectAnimator.ofInt(0, i2).setDuration(i2);
        this.f3739d.addUpdateListener(new b(i2));
        this.f3739d.start();
    }

    public void a() {
        ValueAnimator valueAnimator = this.f3739d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f3739d.cancel();
        }
    }
}

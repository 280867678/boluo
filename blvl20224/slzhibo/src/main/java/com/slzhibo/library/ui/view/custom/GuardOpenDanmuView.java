package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import f.a.m;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class GuardOpenDanmuView extends LeftAnimView {

    /* renamed from: i  reason: collision with root package name */
    public View f3721i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public View m;
    public long n;

    /* loaded from: classes2.dex */
    public class a implements r<Long> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            GuardOpenDanmuView guardOpenDanmuView = GuardOpenDanmuView.this;
            guardOpenDanmuView.f3774d = false;
            guardOpenDanmuView.a(guardOpenDanmuView.f3721i);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GuardOpenDanmuView.this.a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            GuardOpenDanmuView.this.c();
        }
    }

    public GuardOpenDanmuView(Context context) {
        this(context, null);
    }

    @Override // com.slzhibo.library.ui.view.custom.LeftAnimView
    public void b(Context context) {
        this.f3773c = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.f3721i = RelativeLayout.inflate(context, R$layout.fq_layout_open_guard_anim_view, this);
        this.m = findViewById(R$id.fq_rl_name_bg);
        this.j = (ImageView) findViewById(R$id.iv_avatar);
        this.k = (TextView) findViewById(R$id.fq_name);
        this.l = (TextView) findViewById(R$id.fq_tv_open_guard_tip);
        setRootViewVisibility(4);
        this.k.setSelected(true);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuardOpenDanmuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.n = 6000L;
    }

    @Override // com.slzhibo.library.ui.view.custom.LeftAnimView
    public void a(LeftAnimEntity leftAnimEntity) {
        String str;
        if (leftAnimEntity != null) {
            this.f3775e = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.f3773c;
            this.k.setText(leftAnimEntity.userName);
            int i2 = R$color.fq_guard_mouth_text_bg;
            int i3 = R$drawable.fq_ic_guard_mouth_open_tip;
            String str2 = leftAnimEntity.guardType;
            char c2 = 65535;
            switch (str2.hashCode()) {
                case 49:
                    if (str2.equals("1")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str2.equals("2")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str2.equals("3")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                str = this.f3772b.getString(R$string.fq_guard_week);
            } else if (c2 == 1) {
                str = this.f3772b.getString(R$string.fq_guard_month);
            } else if (c2 == 2) {
                str = this.f3772b.getString(R$string.fq_guard_year);
                this.n = 10000L;
                i2 = R$color.fq_guard_year_text_bg;
                i3 = R$drawable.fq_ic_guard_year_open_tip;
            } else {
                return;
            }
            String string = this.f3772b.getString(R$string.fq_open_guard_tip);
            SpannableString spannableString = new SpannableString(string + str);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.f3772b, i2)), string.length(), spannableString.length(), 33);
            this.l.setText(spannableString);
            this.m.setBackgroundResource(i3);
            GlideUtils.loadAvatar(this.f3772b, this.j, leftAnimEntity.avatar, R$drawable.fq_ic_placeholder_avatar);
            m.c(500L, TimeUnit.MILLISECONDS, f.a.x.c.a.a()).a(new a());
        }
    }

    public final void a(View view) {
        float f2 = -view.getWidth();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.f3777g, f2, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.f3777g, 0.0f, f2);
        ofFloat2.setStartDelay(this.n - 2000);
        this.f3776f.play(ofFloat).before(ofFloat2);
        this.f3776f.setDuration(2000L);
        this.f3776f.addListener(new b());
        this.f3776f.start();
    }
}

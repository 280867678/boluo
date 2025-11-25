package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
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
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.b.a.b.d;
import f.a.m;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class NobilityOpenDanmuView extends LeftAnimView {

    /* renamed from: i  reason: collision with root package name */
    public View f3926i;
    public RelativeLayout j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public ImageView n;

    /* loaded from: classes2.dex */
    public class a implements r<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ LeftAnimEntity f3927b;

        public a(LeftAnimEntity leftAnimEntity) {
            this.f3927b = leftAnimEntity;
        }

        /* renamed from: a */
        public void onNext(Long l) {
            NobilityOpenDanmuView nobilityOpenDanmuView = NobilityOpenDanmuView.this;
            nobilityOpenDanmuView.f3774d = true;
            nobilityOpenDanmuView.b(nobilityOpenDanmuView.f3926i, this.f3927b.nobilityType);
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
            NobilityOpenDanmuView.this.a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            NobilityOpenDanmuView.this.c();
        }
    }

    public NobilityOpenDanmuView(Context context) {
        super(context);
    }

    public final long a(int i2) {
        switch (i2) {
            case 1:
                return 6000L;
            case 2:
                return 10000L;
            case 3:
                return 12000L;
            case 4:
                return 14000L;
            case 5:
                return 16000L;
            case 6:
                return 18000L;
            case 7:
                return 20000L;
            default:
                return 6000L;
        }
    }

    @Override // com.slzhibo.library.ui.view.custom.LeftAnimView
    public void b(Context context) {
        this.f3773c = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.f3926i = RelativeLayout.inflate(context, R$layout.fq_layout_open_nobility_anim_view, this);
        this.j = (RelativeLayout) findViewById(R$id.rl_nobility_avatar_bg);
        this.k = (TextView) findViewById(R$id.tv_name);
        this.l = (TextView) findViewById(R$id.tv_tips);
        this.m = (ImageView) findViewById(R$id.iv_avatar);
        this.n = (ImageView) findViewById(R$id.iv_badge);
        setRootViewVisibility(4);
        this.k.setSelected(true);
    }

    public final int c(int i2) {
        if (i2 != 6) {
            return i2 != 7 ? 17 : 23;
        }
        return 20;
    }

    public NobilityOpenDanmuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.slzhibo.library.ui.view.custom.LeftAnimView
    public void a(LeftAnimEntity leftAnimEntity) {
        if (leftAnimEntity != null) {
            this.f3775e = leftAnimEntity;
            leftAnimEntity.leftAnimType = this.f3773c;
            this.k.setText(leftAnimEntity.userName);
            this.j.setBackgroundResource(b(leftAnimEntity.nobilityType));
            this.n.setImageResource(AppUtils.getNobilityBadgeDrawableRes(leftAnimEntity.nobilityType));
            a(this.j, leftAnimEntity.nobilityType);
            this.k.setTextColor(ContextCompat.getColor(this.f3772b, leftAnimEntity.nobilityType == 7 ? R$color.fq_nobility_red : R$color.fq_text_white_color));
            this.l.setTextColor(ContextCompat.getColor(this.f3772b, leftAnimEntity.nobilityType == 7 ? R$color.fq_nobility_red : R$color.fq_text_white_color));
            GlideUtils.loadAvatar(this.f3772b, this.m, leftAnimEntity.avatar);
            TextView textView = this.l;
            Context context = this.f3772b;
            textView.setText(context.getString(R$string.fq_nobility_open_left_anim_tips, AppUtils.getNobilityBadgeName(context, leftAnimEntity.nobilityType)));
            m.c(500L, TimeUnit.MILLISECONDS, f.a.x.c.a.a()).a(new a(leftAnimEntity));
        }
    }

    public final void b(View view, int i2) {
        float f2 = -view.getWidth();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.f3777g, f2, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, this.f3777g, 0.0f, f2);
        ofFloat2.setStartDelay(a(i2) - 2000);
        this.f3776f.play(ofFloat).before(ofFloat2);
        this.f3776f.setDuration(2000L);
        this.f3776f.addListener(new b());
        this.f3776f.start();
    }

    public final void a(View view, int i2) {
        view.setPadding(0, d.a(c(i2)), 0, 0);
    }

    @DrawableRes
    public final int b(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_open_avatar_bg_1;
            case 2:
                return R$drawable.fq_ic_nobility_open_avatar_bg_2;
            case 3:
                return R$drawable.fq_ic_nobility_open_avatar_bg_3;
            case 4:
                return R$drawable.fq_ic_nobility_open_avatar_bg_4;
            case 5:
                return R$drawable.fq_ic_nobility_open_avatar_bg_5;
            case 6:
                return R$drawable.fq_ic_nobility_open_avatar_bg_6;
            case 7:
                return R$drawable.fq_ic_nobility_open_avatar_bg_7;
            default:
                return R$drawable.fq_ic_nobility_open_avatar_bg_1;
        }
    }
}

package com.slzhibo.library.ui.view.headview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.annotation.Nullable;
import android.text.Html;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import e.b.a.b.n;

/* loaded from: classes2.dex */
public class CarMallHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4728b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4729c;

    /* renamed from: d  reason: collision with root package name */
    public AnimatorSet f4730d;

    public CarMallHeadView(Context context) {
        super(context);
        a(context);
    }

    public final long a(long j) {
        return j;
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_car_mall, this);
        this.f4728b = context;
        this.f4729c = (TextView) findViewById(R$id.tv_notice_tips);
        setVisibility(4);
    }

    public void setCarNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = n.c();
            this.f4730d = new AnimatorSet();
            this.f4730d.play(ObjectAnimator.ofFloat(this.f4729c, "translationX", c2, -c2));
            this.f4730d.addListener(animatorListener);
        }
    }

    public void setCarNoticeNoticeAnim(String str, String str2, String str3, long j) {
        this.f4729c.setText(Html.fromHtml(this.f4728b.getString(R$string.fq_text_car_top_notice_tips, AppUtils.formatUserNickName(str), str2, str3)));
        AnimatorSet animatorSet = this.f4730d;
        if (animatorSet != null) {
            a(j);
            animatorSet.setDuration(j);
            this.f4730d.start();
        }
    }

    public CarMallHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a() {
        AnimatorSet animatorSet = this.f4730d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f4730d.removeAllListeners();
            this.f4730d = null;
        }
    }
}

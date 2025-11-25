package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$anim;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.d.i;
import f.a.a0.e;
import f.a.f;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class LotteryBoomView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3908b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3909c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3910d;

    /* renamed from: e  reason: collision with root package name */
    public f.a.y.b f3911e;

    /* renamed from: f  reason: collision with root package name */
    public long f3912f = 10;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3913g = true;

    /* renamed from: h  reason: collision with root package name */
    public i f3914h;

    /* loaded from: classes2.dex */
    public class a implements f.a.a0.a {

        /* renamed from: com.slzhibo.library.ui.view.custom.LotteryBoomView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0029a extends e.t.a.h.d.q.a {
            public C0029a() {
            }

            @Override // e.t.a.h.d.q.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                LotteryBoomView.this.setVisibility(4);
            }
        }

        public a() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            LotteryBoomView.this.f3913g = true;
            if (LotteryBoomView.this.getVisibility() == 0) {
                Animation loadAnimation = AnimationUtils.loadAnimation(LotteryBoomView.this.getContext(), R$anim.anim_jump_boom_out);
                LotteryBoomView.this.startAnimation(loadAnimation);
                loadAnimation.setAnimationListener(new C0029a());
            }
            if (LotteryBoomView.this.f3914h != null) {
                LotteryBoomView.this.f3914h.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements e<Long> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            LotteryBoomView lotteryBoomView = LotteryBoomView.this;
            lotteryBoomView.setCountDownText(lotteryBoomView.f3912f - l.longValue());
        }
    }

    public LotteryBoomView(Context context) {
        super(context);
        a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownText(long j) {
        this.f3909c.setText(e.t.a.i.i.e(j));
    }

    public i getOnLotteryBoomCallback() {
        return this.f3914h;
    }

    public void setOnLotteryBoomCallback(i iVar) {
        this.f3914h = iVar;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 == 0 && this.f3913g) {
            this.f3913g = false;
            startAnimation(AnimationUtils.loadAnimation(getContext(), R$anim.anim_jump_boom_in));
        }
        super.setVisibility(i2);
    }

    public void b() {
        a();
        setCountDownText(this.f3912f);
        this.f3911e = f.a(0L, this.f3912f + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).a(new b()).a(new a()).d();
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_lottery_boom_view, this);
        this.f3908b = (ImageView) findViewById(R$id.iv_boom_icon);
        TextView textView = (TextView) findViewById(R$id.tv_boom_name);
        this.f3909c = (TextView) findViewById(R$id.tv_countdown);
        this.f3910d = (TextView) findViewById(R$id.tv_boom_num);
    }

    public LotteryBoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(LotteryBoomDetailEntity lotteryBoomDetailEntity) {
        if (lotteryBoomDetailEntity != null) {
            this.f3912f = NumberUtils.string2long(String.valueOf(lotteryBoomDetailEntity.boomRemainTime), 180L) + 1;
            GlideUtils.loadImage(getContext(), this.f3908b, lotteryBoomDetailEntity.boomPropUrl);
            this.f3910d.setText(lotteryBoomDetailEntity.getBoomMultipleStr());
        }
    }

    public void a() {
        f.a.y.b bVar = this.f3911e;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3911e.dispose();
        }
    }
}

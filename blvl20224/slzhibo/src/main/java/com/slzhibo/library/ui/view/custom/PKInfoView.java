package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.custom.PKInfoView;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.d.k;
import e.t.a.h.d.q.j;
import e.t.a.i.b0;
import e.t.a.i.c0;
import e.t.a.i.i;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PKInfoView extends RelativeLayout {
    public ImageView A;
    public TextView B;
    public TextView C;
    public ImageView D;
    public ImageView E;
    public ImageView F;
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public TextView K;
    public View L;
    public View M;
    public View N;
    public SVGAImageView O;
    public SVGAImageView P;
    public SVGAImageView Q;
    public SVGAParser R;
    public AnimatorSet T;
    public AnimatorSet U;
    public AnimatorSet V;
    public RotateAnimation W;
    public AnimatorSet a0;

    /* renamed from: b  reason: collision with root package name */
    public Context f3942b;
    public f.a.y.b b0;

    /* renamed from: c  reason: collision with root package name */
    public View f3943c;
    public f.a.y.b c0;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3944d;
    public k d0;

    /* renamed from: e  reason: collision with root package name */
    public View f3945e;
    public long e0;

    /* renamed from: f  reason: collision with root package name */
    public View f3946f;

    /* renamed from: g  reason: collision with root package name */
    public View f3947g;
    public String g0;

    /* renamed from: h  reason: collision with root package name */
    public View f3948h;
    public String h0;

    /* renamed from: i  reason: collision with root package name */
    public View f3949i;
    public String i0;
    public View j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public ImageView n;
    public ImageView o;
    public long o0;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public ImageView t;
    public PKBarView u;
    public View v;
    public View w;
    public ImageView x;
    public ImageView y;
    public TextView z;
    public int[] S = {R$drawable.fq_ic_pk_number_1, R$drawable.fq_ic_pk_number_2, R$drawable.fq_ic_pk_number_3, R$drawable.fq_ic_pk_number_4, R$drawable.fq_ic_pk_number_5, R$drawable.fq_ic_pk_number_6, R$drawable.fq_ic_pk_number_7, R$drawable.fq_ic_pk_number_8, R$drawable.fq_ic_pk_number_9, R$drawable.fq_ic_pk_number_10};
    public long f0 = 20;
    public long j0 = 500;
    public long k0 = 300;
    public long l0 = 900;
    public long m0 = 200;
    public long n0 = 1000;

    /* loaded from: classes2.dex */
    public class a extends j {
        public a() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            PKInfoView.this.O.f();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements f.a.a0.e<Long> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            long longValue = PKInfoView.this.e0 - l.longValue();
            if (longValue <= 10) {
                PKInfoView.this.l.setVisibility(4);
                PKInfoView.this.x.setVisibility(0);
                PKInfoView.this.k();
                int i2 = (int) longValue;
                if (i2 != 0) {
                    PKInfoView.this.x.setImageResource(PKInfoView.this.S[i2 - 1]);
                    if (PKInfoView.this.a0 != null) {
                        PKInfoView.this.a0.start();
                        return;
                    }
                    return;
                }
                return;
            }
            PKInfoView pKInfoView = PKInfoView.this;
            pKInfoView.setPkCountDownText(pKInfoView.e0 - l.longValue());
        }
    }

    /* loaded from: classes2.dex */
    public class c implements f.a.a0.a {
        public c() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            PKInfoView.this.n();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements f.a.a0.e<Long> {
        public d() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            PKInfoView pKInfoView = PKInfoView.this;
            pKInfoView.setPunishmentCountDownText(pKInfoView.f0 - l.longValue());
        }
    }

    /* loaded from: classes2.dex */
    public class e extends e.t.a.h.d.q.b {
        public e(PKInfoView pKInfoView) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* loaded from: classes2.dex */
    public class f extends e.t.a.h.d.q.b {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3954b;

        public f(String str) {
            this.f3954b = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PKInfoView.this.b(this.f3954b);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends e.t.a.h.d.q.b {
        public g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            PKInfoView.this.o();
        }
    }

    /* loaded from: classes2.dex */
    public class h extends e.t.a.h.d.q.a {
        public h() {
        }

        @Override // e.t.a.h.d.q.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            super.onAnimationEnd(animation);
            PKInfoView.this.j();
        }
    }

    public PKInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3942b = context;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkCountDownText(long j) {
        if (j <= 60) {
            this.k.setVisibility(4);
            this.l.setVisibility(0);
            this.l.setText(String.valueOf(j));
            return;
        }
        this.k.setText(this.f3942b.getString(R$string.fq_clock_down, i.e(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPunishmentCountDownText(long j) {
        this.l.setText(this.f3942b.getString(R$string.fq_punishment_clock_down, i.e(j)));
    }

    public final void l() {
        this.k.setVisibility(4);
        this.l.setVisibility(4);
        long j = this.e0;
        if (j > 60) {
            this.k.setVisibility(0);
        } else if (j <= 60 && j > 10) {
            this.l.setVisibility(0);
        }
        this.u.setVisibility(0);
        setPkCountDownText(this.e0);
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        layoutParams.width = e.b.a.b.d.a(22.0f);
        layoutParams.height = e.b.a.b.d.a(22.0f);
        this.l.setPadding(0, 0, 0, 0);
        this.l.setLayoutParams(layoutParams);
        this.b0 = f.a.f.a(0L, 1 + this.e0, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).a(new b()).a(new f.a.a0.a() { // from class: e.t.a.h.f.a.x0
            @Override // f.a.a0.a
            public final void run() {
                PKInfoView.this.e();
            }
        }).d();
    }

    public void m() {
        if (this.f0 <= 0) {
            n();
            return;
        }
        f.a.y.b bVar = this.c0;
        if (bVar == null || bVar.isDisposed()) {
            this.c0 = f.a.f.a(0L, this.f0 + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).a(new d()).a(new c()).d();
        }
    }

    public final void n() {
        v();
        this.l.setVisibility(4);
        this.u.setVisibility(4);
        this.f3945e.setVisibility(4);
        this.f3946f.setVisibility(4);
        this.q.setVisibility(4);
        this.t.setVisibility(4);
        this.p.setVisibility(4);
        this.s.setVisibility(4);
        this.f3944d.setVisibility(4);
        this.o.setAlpha(0.0f);
        this.r.setAlpha(0.0f);
        this.v.setAlpha(0.0f);
        this.w.setAlpha(0.0f);
    }

    public final void o() {
        this.l.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        this.l.setPadding(e.b.a.b.d.a(10.0f), e.b.a.b.d.a(5.0f), e.b.a.b.d.a(10.0f), e.b.a.b.d.a(5.0f));
        this.l.setLayoutParams(layoutParams);
        m();
    }

    public void p() {
        l();
        g();
    }

    public final void q() {
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.U.cancel();
            this.U = null;
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.V.cancel();
            this.V = null;
        }
    }

    public final void r() {
        AnimatorSet animatorSet = this.a0;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a0.cancel();
            this.a0 = null;
        }
    }

    public final void s() {
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.T.cancel();
            this.T = null;
        }
    }

    public void setOnPkViewListener(k kVar) {
        this.d0 = kVar;
    }

    public final void t() {
        SVGAImageView sVGAImageView = this.Q;
        if (sVGAImageView != null && sVGAImageView.c()) {
            this.Q.f();
        }
    }

    public final void u() {
        SVGAImageView sVGAImageView = this.O;
        if (sVGAImageView != null && sVGAImageView.c()) {
            this.O.f();
        }
        SVGAImageView sVGAImageView2 = this.P;
        if (sVGAImageView2 != null && sVGAImageView2.c()) {
            this.P.f();
        }
    }

    public final void v() {
        RotateAnimation rotateAnimation = this.W;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.W.setAnimationListener(null);
        }
        this.q.clearAnimation();
        this.t.clearAnimation();
        this.q.setVisibility(4);
        this.t.setVisibility(4);
    }

    public final void w() {
        b(this.D, (String) null);
        b(this.E, (String) null);
        b(this.F, (String) null);
        a(this.H, (String) null);
        a(this.I, (String) null);
        a(this.J, (String) null);
        this.C.setText("0");
        this.G.setText("0");
        b(0L, 0L);
    }

    public final void c() {
        this.M.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.a(view);
            }
        });
        this.L.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.b(view);
            }
        });
        this.K.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.c(view);
            }
        });
        this.f3945e.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKInfoView.this.d(view);
            }
        });
    }

    public final void d() {
        RelativeLayout.inflate(this.f3942b, R$layout.fq_layout_pk_info_view, this);
        this.N = findViewById(R$id.tv_home_court);
        this.L = findViewById(R$id.tv_attention_anchor);
        this.M = findViewById(R$id.tv_enter_live);
        this.f3944d = (ImageView) findViewById(R$id.iv_vs_status);
        this.f3945e = findViewById(R$id.rl_versus_red_bg);
        this.f3946f = findViewById(R$id.rl_versus_blue_bg);
        this.K = (TextView) findViewById(R$id.tv_prepare);
        this.k = (TextView) findViewById(R$id.tv_clock);
        this.l = (TextView) findViewById(R$id.tv_clock_60);
        this.f3947g = findViewById(R$id.rl_red_start_bg);
        this.f3948h = findViewById(R$id.rl_blue_start_bg);
        this.f3949i = findViewById(R$id.ll_red_assist_bg);
        this.j = findViewById(R$id.ll_blue_assist_bg);
        this.m = (ImageView) findViewById(R$id.iv_red_group_fail);
        this.n = (ImageView) findViewById(R$id.iv_blue_group_fail);
        this.o = (ImageView) findViewById(R$id.iv_red_pk_emblem);
        this.r = (ImageView) findViewById(R$id.iv_blue_pk_emblem);
        this.q = (ImageView) findViewById(R$id.iv_red_pk_emblem_light);
        this.t = (ImageView) findViewById(R$id.iv_blue_pk_emblem_light);
        this.p = (ImageView) findViewById(R$id.iv_red_pk_emblem_small);
        this.s = (ImageView) findViewById(R$id.iv_blue_pk_emblem_small);
        this.w = findViewById(R$id.iv_blue_shadow_bg);
        this.v = findViewById(R$id.iv_red_shadow_bg);
        this.x = (ImageView) findViewById(R$id.iv_countdown_num);
        this.f3943c = findViewById(R$id.rl_player_bg);
        this.u = (PKBarView) findViewById(R$id.pk_bar);
        this.y = (ImageView) findViewById(R$id.iv_red_anchor_avatar);
        this.z = (TextView) findViewById(R$id.tv_red_anchor_name);
        this.A = (ImageView) findViewById(R$id.iv_blue_anchor_avatar);
        this.B = (TextView) findViewById(R$id.tv_blue_anchor_name);
        this.C = (TextView) findViewById(R$id.tv_red_popularity);
        this.D = (ImageView) findViewById(R$id.iv_red_assist_avatar_1);
        this.E = (ImageView) findViewById(R$id.iv_red_assist_avatar_2);
        this.F = (ImageView) findViewById(R$id.iv_red_assist_avatar_3);
        this.G = (TextView) findViewById(R$id.tv_blue_popularity);
        this.H = (ImageView) findViewById(R$id.iv_blue_assist_avatar_1);
        this.I = (ImageView) findViewById(R$id.iv_blue_assist_avatar_2);
        this.J = (ImageView) findViewById(R$id.iv_blue_assist_avatar_3);
        this.v.setPivotX(0.0f);
        this.v.setPivotY(0.0f);
        this.w.setPivotX(0.0f);
        this.w.setPivotY(0.0f);
        this.O = (SVGAImageView) findViewById(R$id.svga_first_kill_star_light);
        this.P = (SVGAImageView) findViewById(R$id.svga_first_kill_medal);
        this.Q = (SVGAImageView) findViewById(R$id.svga_fire);
        this.q.setImageResource(R$drawable.fq_ic_pk_emblem_victory_light);
        this.t.setImageResource(R$drawable.fq_ic_pk_emblem_victory_light);
        c();
    }

    public /* synthetic */ void e() throws Exception {
        this.o0 = System.currentTimeMillis();
        this.x.setVisibility(8);
        t();
        k kVar = this.d0;
        if (kVar != null) {
            kVar.a();
        }
    }

    public void f() {
        w();
        this.v.setAlpha(0.0f);
        this.w.setAlpha(0.0f);
        this.q.setVisibility(4);
        this.t.setVisibility(4);
        this.N.setVisibility(4);
        this.M.setVisibility(4);
        this.L.setVisibility(4);
        this.K.setVisibility(4);
        h();
        i();
        t();
        r();
        s();
        q();
        u();
        v();
        setVisibility(4);
    }

    public void g() {
        this.K.setVisibility(4);
        this.f3947g.setAlpha(1.0f);
        this.f3949i.setAlpha(0.0f);
        this.f3948h.setAlpha(1.0f);
        this.j.setAlpha(0.0f);
        this.f3945e.setVisibility(0);
        this.f3946f.setVisibility(0);
        this.f3944d.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f3945e, "translationX", -507.0f, 0.0f).setDuration(this.j0);
        duration.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f3946f, "translationX", 507.0f, 0.0f).setDuration(this.j0);
        duration2.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.f3944d, "scaleX", 0.0f, 1.0f).setDuration(this.j0);
        duration3.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.f3944d, "scaleY", 0.0f, 1.0f).setDuration(this.j0);
        duration4.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.f3944d, "scaleX", 1.0f, 1.9f, 1.0f).setDuration(this.l0);
        duration5.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.f3944d, "scaleY", 1.0f, 1.9f, 1.0f).setDuration(this.l0);
        duration6.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration7 = ObjectAnimator.ofFloat(this.f3947g, "alpha", 1.0f, 0.0f).setDuration(this.m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration8 = ObjectAnimator.ofFloat(this.f3948h, "alpha", 1.0f, 0.0f).setDuration(this.m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration9 = ObjectAnimator.ofFloat(this.f3949i, "alpha", 0.0f, 1.0f).setDuration(this.m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator duration10 = ObjectAnimator.ofFloat(this.j, "alpha", 0.0f, 1.0f).setDuration(this.m0);
        duration7.setInterpolator(new AccelerateInterpolator());
        this.T = new AnimatorSet();
        this.T.play(duration).with(duration2).with(duration3).with(duration4).before(duration5).before(duration6);
        this.T.play(duration5).before(duration7).before(duration8);
        this.T.play(duration8).before(duration9).before(duration10);
        this.T.addListener(new e(this));
        this.T.start();
    }

    public final void h() {
        f.a.y.b bVar = this.b0;
        if (bVar != null && !bVar.isDisposed()) {
            this.b0.dispose();
            this.b0 = null;
        }
    }

    public final void i() {
        f.a.y.b bVar = this.c0;
        if (bVar != null && !bVar.isDisposed()) {
            this.c0.dispose();
            this.c0 = null;
        }
    }

    public final void j() {
        this.o.setAlpha(0.0f);
        this.r.setAlpha(0.0f);
        this.p.setVisibility(0);
        this.s.setVisibility(0);
        this.q.setVisibility(4);
        this.t.setVisibility(4);
    }

    public final void k() {
        if (this.R == null) {
            this.R = new SVGAParser(getContext());
        }
        if (!this.Q.c()) {
            c0.a(ConstantUtils.FIREPOWER_VALUE_SVGA_PATH, this.Q, this.R);
        }
    }

    public final void b(String str, String str2) {
        if (this.R == null) {
            this.R = new SVGAParser(getContext());
        }
        boolean equals = TextUtils.equals(this.g0, str);
        c0.a(ConstantUtils.FIRST_KILL_STAR_LIGHT_PATH, this.O, this.R);
        c0.a(ConstantUtils.FIRST_KILL_MEDAL_PATH, this.P, GlideUtils.getFirstKillSVGADynamicEntity(this.f3942b, str2, equals), this.R);
        this.P.setCallback(new a());
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, boolean z) {
        this.g0 = str;
        this.h0 = str4;
        this.i0 = str5;
        this.e0 = j;
        this.f0 = j2;
        b(this.y, str3);
        this.z.setText(b0.a(str2, 7));
        a(this.A, str6);
        this.B.setText(b0.a(str7, 7));
        a(true);
        b();
        if (z && j > 0) {
            a(j, j2);
        }
        setVisibility(0);
    }

    public /* synthetic */ void c(View view) {
        k kVar = this.d0;
        if (kVar != null) {
            kVar.a(view);
        }
    }

    public final void e(View view) {
        this.W = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.W.setDuration(4000L);
        this.W.setAnimationListener(new h());
        view.startAnimation(this.W);
    }

    public /* synthetic */ void b(View view) {
        k kVar = this.d0;
        if (kVar != null) {
            kVar.a(this.h0, view);
        }
    }

    public void b(long j, long j2) {
        this.u.a(j, j2);
    }

    public final void b() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.x, "scaleX", 1.0f, 1.6f, 1.2f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.x, "scaleY", 1.0f, 1.6f, 1.2f);
        this.a0 = new AnimatorSet();
        this.a0.playTogether(ofFloat, ofFloat2);
        this.a0.setDuration(800L);
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        this.g0 = str;
        this.h0 = str4;
        this.i0 = str5;
        b(this.y, str3);
        this.z.setText(b0.a(str2, 7));
        a(this.A, str6);
        this.B.setText(b0.a(str7, 7));
        a(z);
        b();
        setVisibility(0);
    }

    public final void b(String str) {
        char c2;
        ImageView imageView;
        int hashCode = str.hashCode();
        if (hashCode != -1335637709) {
            if (hashCode == 117724 && str.equals("win")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals("defeat")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            this.q.setVisibility(0);
            this.t.setVisibility(4);
            this.n.setVisibility(0);
            e(this.q);
            imageView = this.n;
        } else if (c2 != 1) {
            imageView = null;
        } else {
            this.q.setVisibility(4);
            this.t.setVisibility(0);
            this.m.setVisibility(0);
            e(this.t);
            imageView = this.m;
        }
        if (imageView != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(imageView, "scaleX", 1.7f, 1.0f).setDuration(this.k0);
            duration.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.7f, 1.0f).setDuration(this.k0);
            duration2.setInterpolator(new AccelerateInterpolator());
            this.V = new AnimatorSet();
            this.V.playTogether(duration, duration2);
            this.V.start();
            this.V.addListener(new g());
            return;
        }
        j();
        o();
    }

    public void a(long j, long j2) {
        this.e0 = j;
        this.f0 = j2;
        if (j > 0) {
            f.a.y.b bVar = this.b0;
            if (bVar == null || bVar.isDisposed()) {
                p();
            }
        }
    }

    public void a(String str, String str2) {
        b(str, str2);
    }

    public final void a(boolean z) {
        int i2 = 0;
        if (!TextUtils.isEmpty(this.h0)) {
            this.L.setVisibility(AppUtils.isAttentionAnchor(this.h0) ? 4 : 0);
        }
        this.M.setVisibility(z ? 0 : 8);
        this.N.setVisibility(0);
        this.x.setVisibility(4);
        this.k.setVisibility(4);
        this.l.setVisibility(4);
        this.f3945e.setVisibility(4);
        this.f3947g.setAlpha(0.0f);
        this.f3949i.setAlpha(0.0f);
        this.o.setAlpha(0.0f);
        this.m.setVisibility(4);
        this.p.setVisibility(4);
        this.q.setVisibility(4);
        this.v.setAlpha(0.0f);
        this.f3946f.setVisibility(4);
        this.f3948h.setAlpha(0.0f);
        this.j.setAlpha(0.0f);
        this.r.setAlpha(0.0f);
        this.n.setVisibility(4);
        this.s.setVisibility(4);
        this.t.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.u.setVisibility(4);
        TextView textView = this.K;
        if (z) {
            i2 = 4;
        }
        textView.setVisibility(i2);
        this.K.setText(R$string.fq_ready_ok);
        this.K.setEnabled(true);
        this.f3944d.setVisibility(4);
        this.f3944d.setImageResource(R$drawable.fq_ic_pk_versus);
    }

    public void b(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        a();
        a(str, str2, str3, list, str4, str5, str6, list2);
        long string2long = NumberUtils.string2long(str2);
        long string2long2 = NumberUtils.string2long(str5);
        if (TextUtils.equals(this.g0, str)) {
            string2long = NumberUtils.string2long(str2);
            string2long2 = NumberUtils.string2long(str5);
        } else if (TextUtils.equals(this.g0, str4)) {
            string2long = NumberUtils.string2long(str5);
            string2long2 = NumberUtils.string2long(str2);
        }
        a(string2long > string2long2 ? "win" : string2long < string2long2 ? "defeat" : "tie");
    }

    public final void b(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R$drawable.fq_ic_pk_versus_red_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.f3942b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
        }
    }

    public /* synthetic */ void d(View view) {
        k kVar = this.d0;
        if (kVar != null) {
            kVar.b();
        }
    }

    public /* synthetic */ void a(View view) {
        k kVar = this.d0;
        if (kVar != null) {
            kVar.a(this.i0);
        }
    }

    public void a(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = this.f3943c.getLayoutParams();
        layoutParams.height = i2;
        this.f3943c.setLayoutParams(layoutParams);
        findViewById(R$id.margin_placeholder).setTranslationY(i3);
    }

    public void a(String str) {
        char c2;
        View view;
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("rotation", 0.0f, 720.0f);
        PropertyValuesHolder ofFloat2 = PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.5f, 1.0f);
        PropertyValuesHolder ofFloat3 = PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.5f, 1.0f);
        PropertyValuesHolder ofFloat4 = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.o, ofFloat, ofFloat2, ofFloat3, ofFloat4).setDuration(this.n0);
        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(this.r, ofFloat, ofFloat2, ofFloat3, ofFloat4).setDuration(this.n0);
        int hashCode = str.hashCode();
        if (hashCode == -1335637709) {
            if (str.equals("defeat")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode != 114832) {
            if (hashCode == 117724 && str.equals("win")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals("tie")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 != 0) {
            if (c2 == 1) {
                this.o.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.p.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.r.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.s.setImageResource(R$drawable.fq_ic_pk_emblem_draw);
                this.f3944d.setImageResource(R$drawable.fq_ic_pk_versus_tie);
            } else if (c2 == 2) {
                this.o.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
                this.p.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
                this.r.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
                this.s.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
                this.f3944d.setImageResource(R$drawable.fq_ic_pk_versus_ko);
                view = this.v;
            }
            view = null;
        } else {
            this.o.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
            this.p.setImageResource(R$drawable.fq_ic_pk_emblem_victory);
            this.r.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
            this.s.setImageResource(R$drawable.fq_ic_pk_emblem_defeat);
            this.f3944d.setImageResource(R$drawable.fq_ic_pk_versus_ko);
            view = this.w;
        }
        this.U = new AnimatorSet();
        if (view != null) {
            this.U.play(duration).with(duration2).before(ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f).setDuration(this.n0)).before(ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(100L));
        } else {
            this.U.playTogether(duration, duration2);
        }
        this.U.addListener(new f(str));
        this.U.start();
    }

    public void a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z) {
        if (z) {
            this.f0 -= (System.currentTimeMillis() - this.o0) / 1000;
        }
        b(str, str2, str3, list, str4, str5, str6, list2);
    }

    public void a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        if (!TextUtils.equals(this.g0, str) && TextUtils.equals(this.g0, str4)) {
            str5 = str2;
            str2 = str5;
            str6 = str3;
            str3 = str6;
            list2 = list;
            list = list2;
        }
        this.C.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str3)));
        if (list == null || list.isEmpty()) {
            b(this.D, (String) null);
            b(this.E, (String) null);
            b(this.F, (String) null);
        } else if (list.size() >= 3) {
            b(this.D, list.get(0));
            b(this.E, list.get(1));
            b(this.F, list.get(2));
        } else if (list.size() >= 2) {
            b(this.D, list.get(0));
            b(this.E, list.get(1));
            b(this.F, (String) null);
        } else {
            b(this.D, list.get(0));
            b(this.E, (String) null);
            b(this.F, (String) null);
        }
        this.G.setText(AppUtils.formatLivePopularityCount(NumberUtils.string2long(str6)));
        if (list2 == null || list2.isEmpty()) {
            a(this.H, (String) null);
            a(this.I, (String) null);
            a(this.J, (String) null);
        } else if (list2.size() >= 3) {
            a(this.H, list2.get(0));
            a(this.I, list2.get(1));
            a(this.J, list2.get(2));
        } else if (list2.size() >= 2) {
            a(this.H, list2.get(0));
            a(this.I, list2.get(1));
            a(this.J, (String) null);
        } else {
            a(this.H, list2.get(0));
            a(this.I, (String) null);
            a(this.J, (String) null);
        }
        b(NumberUtils.string2long(str2), NumberUtils.string2long(str5));
    }

    public final void a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(R$drawable.fq_ic_pk_versus_blue_sofa);
        } else if (TextUtils.equals("rankHide", str)) {
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
        } else {
            GlideUtils.loadAvatar(this.f3942b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
        }
    }

    public void a() {
        h();
        r();
        t();
        this.k.setVisibility(4);
        this.l.setVisibility(4);
        this.x.setVisibility(4);
        this.u.setVisibility(0);
        this.f3945e.setVisibility(0);
        this.f3946f.setVisibility(0);
        this.f3944d.setVisibility(0);
        this.f3949i.setAlpha(1.0f);
        this.j.setAlpha(1.0f);
    }
}

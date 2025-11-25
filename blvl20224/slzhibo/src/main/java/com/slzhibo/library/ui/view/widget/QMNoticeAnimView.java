package com.slzhibo.library.ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.b.a.b.n;
import e.t.a.h.d.l;
import e.t.a.i.b0;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class QMNoticeAnimView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4931b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4932c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4933d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4934e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4935f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4936g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4937h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4938i;
    public String j;
    public String k;
    public AnimatorSet l;
    public f.a.y.b m;
    public l n;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (QMNoticeAnimView.this.f4938i) {
                QMNoticeAnimView.this.f4937h.setEnabled(false);
                QMNoticeAnimView.this.a(4L);
                return;
            }
            QMNoticeAnimView.this.setVisibility(8);
            if (QMNoticeAnimView.this.n != null) {
                QMNoticeAnimView.this.n.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements r<Long> {
        public b() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            if (l.longValue() == 0) {
                QMNoticeAnimView.this.f4937h.setEnabled(true);
                QMNoticeAnimView.this.f4937h.setText(R$string.fq_qm_countdown_suc);
                return;
            }
            QMNoticeAnimView.this.f4937h.setText(String.format(QMNoticeAnimView.this.f4931b.getString(R$string.fq_qm_countdown), String.valueOf(l)));
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            QMNoticeAnimView.this.m = bVar;
            QMNoticeAnimView.this.f4937h.setText(String.format(QMNoticeAnimView.this.f4931b.getString(R$string.fq_qm_countdown), "5"));
            QMNoticeAnimView.this.f4937h.setVisibility(0);
        }
    }

    public QMNoticeAnimView(Context context) {
        this(context, null);
    }

    public void e() {
        d();
        setVisibility(8);
    }

    public l getOnQMInteractCallback() {
        return this.n;
    }

    public void setOnQMInteractCallback(l lVar) {
        this.n = lVar;
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b() {
        this.f4932c.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.k.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.a(view);
            }
        });
        this.f4937h.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.k.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.b(view);
            }
        });
        this.f4933d.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.k.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QMNoticeAnimView.this.c(view);
            }
        });
    }

    public final void c() {
        RelativeLayout.inflate(this.f4931b, R$layout.fq_view_qm_notice_anim, this);
        this.f4933d = (ImageView) findViewById(R$id.iv_avatar);
        this.f4932c = (ImageView) findViewById(R$id.iv_close);
        this.f4934e = (TextView) findViewById(R$id.tv_nick_name);
        this.f4935f = (TextView) findViewById(R$id.tv_content);
        this.f4936g = (TextView) findViewById(R$id.tv_show_tip);
        this.f4937h = (TextView) findViewById(R$id.tv_done);
    }

    public void d() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.l.cancel();
        }
        f.a.y.b bVar = this.m;
        if (bVar != null && !bVar.isDisposed()) {
            this.m.dispose();
            this.m = null;
        }
    }

    public QMNoticeAnimView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4931b = context;
        c();
        b();
        a();
    }

    public final void a() {
        this.l = new AnimatorSet();
        this.l.addListener(new a());
    }

    public /* synthetic */ void b(View view) {
        setVisibility(8);
        l lVar = this.n;
        if (lVar != null) {
            lVar.a(this.j, ConstantUtils.QM_TASK_STATUS_205);
        }
    }

    public /* synthetic */ void a(View view) {
        d();
        setVisibility(8);
        l lVar = this.n;
        if (lVar != null) {
            lVar.b();
        }
    }

    public /* synthetic */ void c(View view) {
        l lVar = this.n;
        if (lVar != null) {
            lVar.a(this.k);
        }
    }

    public void a(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.j = str7;
        this.f4938i = z;
        this.k = str6;
        this.f4937h.setVisibility(4);
        Context context = this.f4931b;
        GlideUtils.loadAvatar(context, this.f4933d, str, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f4934e.setText(b0.a(str2, 5));
        this.f4935f.setText(Html.fromHtml(this.f4931b.getString(R$string.fq_qm_send_gift, str4, str3)));
        this.f4936g.setText(str5);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationX", n.c(), 0.0f);
        ofFloat.setDuration(2000L);
        if (z) {
            this.l.play(ofFloat);
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            ofFloat2.setStartDelay(5000L);
            ofFloat2.setDuration(800L);
            this.l.play(ofFloat).before(ofFloat2);
        }
        this.l.start();
        setVisibility(0);
        setAlpha(1.0f);
    }

    public final void a(final long j) {
        m.d(1L, TimeUnit.SECONDS).c(new h() { // from class: e.t.a.h.f.k.f
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).d(j + 1).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b());
    }
}

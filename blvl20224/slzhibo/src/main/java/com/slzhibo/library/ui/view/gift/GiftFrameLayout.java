package com.slzhibo.library.ui.view.gift;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.GlideUtils;

/* loaded from: classes2.dex */
public class GiftFrameLayout extends RelativeLayout implements Handler.Callback {
    public h A;
    public boolean B;

    /* renamed from: b  reason: collision with root package name */
    public Context f4705b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f4706c;

    /* renamed from: d  reason: collision with root package name */
    public Handler f4707d;

    /* renamed from: e  reason: collision with root package name */
    public Runnable f4708e;

    /* renamed from: f  reason: collision with root package name */
    public Runnable f4709f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.d.d f4710g;

    /* renamed from: h  reason: collision with root package name */
    public int f4711h;

    /* renamed from: i  reason: collision with root package name */
    public volatile int f4712i;
    public volatile int j;
    public volatile int k;
    public boolean l;
    public e.t.a.h.f.d.f m;
    public boolean n;
    public final int[] o;
    public View p;
    public RelativeLayout q;
    public TextView r;
    public TextView s;
    public ImageView t;
    public SVGAImageView u;
    public SVGAParser v;
    public LinearLayout w;
    public LinearLayout x;
    public LinearLayout y;
    public f z;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GiftFrameLayout.this.f4712i > GiftFrameLayout.this.j) {
                GiftFrameLayout.this.f4706c.sendEmptyMessage(1002);
            }
            GiftFrameLayout.this.f4707d.postDelayed(GiftFrameLayout.this.f4708e, 200L);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            GiftFrameLayout.this.f();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GiftFrameLayout.this.b(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            GiftFrameLayout.this.u.setVisibility(0);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            GiftFrameLayout.this.c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends AnimatorListenerAdapter {
        public e(GiftFrameLayout giftFrameLayout) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(e.t.a.h.f.d.d dVar);

        void b(e.t.a.h.f.d.d dVar);
    }

    /* loaded from: classes2.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GiftFrameLayout.this.d();
        }

        public /* synthetic */ g(GiftFrameLayout giftFrameLayout, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface h {
        void a(GiftFrameLayout giftFrameLayout);

        void a(e.t.a.h.f.d.d dVar);
    }

    /* loaded from: classes2.dex */
    public class i implements e.t.a.h.f.k.b0.b {
        public i() {
        }

        @Override // e.t.a.h.f.k.b0.b
        public void a() {
            if (GiftFrameLayout.this.f4710g != null) {
                GiftFrameLayout.this.i();
            }
        }

        @Override // e.t.a.h.f.k.b0.b
        public void a(int i2, double d2) {
        }

        @Override // e.t.a.h.f.k.b0.b
        public void b() {
        }

        public /* synthetic */ i(GiftFrameLayout giftFrameLayout, a aVar) {
            this();
        }
    }

    public GiftFrameLayout(Context context) {
        this(context, null);
    }

    public void a(boolean z) {
    }

    public int getCombo() {
        return this.j;
    }

    public String getCurrentGiftId() {
        e.t.a.h.f.d.d dVar = this.f4710g;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    public String getCurrentSendUserId() {
        e.t.a.h.f.d.d dVar = this.f4710g;
        if (dVar != null) {
            return dVar.n();
        }
        return null;
    }

    public e.t.a.h.f.d.d getGift() {
        return this.f4710g;
    }

    public int getGiftCount() {
        int i2;
        synchronized (this) {
            i2 = this.f4712i;
        }
        return i2;
    }

    public int getIndex() {
        return this.f4711h;
    }

    public int getJumpCombo() {
        return this.k;
    }

    public long getSendGiftTime() {
        long longValue;
        synchronized (this) {
            longValue = this.f4710g.i().longValue();
        }
        return longValue;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1002) {
            this.j++;
            a(String.valueOf(this.j));
            b(false);
            k();
        }
        return true;
    }

    public final void i() {
        if (this.f4710g != null) {
            GlideUtils.loadImage(getContext(), this.u, this.f4710g.f(), e.b.a.b.d.a(35.0f), e.b.a.b.d.a(35.0f));
        }
    }

    public void j() {
        Handler handler = this.f4706c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f4706c = null;
        }
        Handler handler2 = this.f4707d;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f4707d = null;
        }
        if (this.A != null) {
            this.A = null;
        }
        if (this.z != null) {
            this.z = null;
        }
        SVGAImageView sVGAImageView = this.u;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback(null);
        }
        if (this.v != null) {
            this.v = null;
        }
    }

    public final void k() {
        m();
        Runnable runnable = this.f4709f;
        if (runnable != null) {
            this.f4706c.removeCallbacks(runnable);
            this.f4709f = null;
        }
    }

    public final void l() {
        this.f4708e = null;
        this.f4709f = null;
        this.f4710g = null;
        this.f4711h = -1;
        this.f4712i = 0;
        this.j = 0;
        this.k = 0;
        this.l = false;
        this.n = false;
    }

    public final void m() {
        this.f4707d.removeCallbacksAndMessages(null);
    }

    public void setCurrentShowStatus(boolean z) {
        this.j = 0;
        this.l = z;
    }

    public void setCurrentStart(boolean z) {
        this.f4710g.a(z);
    }

    public void setDelete(boolean z) {
        this.B = z;
    }

    public synchronized void setGiftAddCount(int i2) {
        this.f4712i = i2;
        if (this.f4710g != null) {
            this.f4710g.a(this.f4712i);
        }
    }

    public void setGiftAnimationListener(h hVar) {
        this.A = hVar;
    }

    public synchronized void setGiftCount(int i2) {
        this.f4712i += i2;
        if (this.f4710g != null) {
            this.f4710g.a(this.f4712i);
        }
    }

    public void setGiftViewEndVisibility(boolean z) {
        if (!this.n || !z) {
            setVisibility(4);
        } else {
            setVisibility(8);
        }
    }

    public void setHideMode(boolean z) {
        this.n = z;
    }

    public void setIndex(int i2) {
        this.f4711h = i2;
    }

    public void setJumpCombo(int i2) {
        this.k = i2;
    }

    public synchronized void setSendGiftTime(long j) {
        this.f4710g.a(Long.valueOf(j));
    }

    public GiftFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4706c = new Handler(this);
        this.f4707d = new Handler(this);
        this.f4711h = 1;
        this.j = 0;
        this.k = 1;
        this.l = false;
        this.n = false;
        this.o = new int[]{R$drawable.fq_ic_gift_num_0, R$drawable.fq_ic_gift_num_1, R$drawable.fq_ic_gift_num_2, R$drawable.fq_ic_gift_num_3, R$drawable.fq_ic_gift_num_4, R$drawable.fq_ic_gift_num_5, R$drawable.fq_ic_gift_num_6, R$drawable.fq_ic_gift_num_7, R$drawable.fq_ic_gift_num_8, R$drawable.fq_ic_gift_num_9};
        this.f4705b = context;
        g();
    }

    public /* synthetic */ void a(View view) {
        h hVar = this.A;
        if (hVar != null) {
            hVar.a(this.f4710g);
        }
    }

    public void b() {
        Handler handler = this.f4706c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f4706c = null;
        }
        Handler handler2 = this.f4707d;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f4707d = null;
        }
        if (this.A != null) {
            this.A = null;
        }
        if (this.z != null) {
            this.z = null;
        }
        SVGAImageView sVGAImageView = this.u;
        if (sVGAImageView != null) {
            sVGAImageView.setCallback(null);
        }
        if (this.v != null) {
            this.v = null;
        }
        l();
    }

    public void c() {
        if (this.f4706c == null) {
            return;
        }
        if (this.f4712i > this.j) {
            this.f4706c.sendEmptyMessage(1002);
            return;
        }
        this.f4709f = new g(this, null);
        Handler handler = this.f4706c;
        Runnable runnable = this.f4709f;
        e.t.a.h.f.d.d dVar = this.f4710g;
        handler.postDelayed(runnable, dVar == null ? 3000L : dVar.g());
        a();
    }

    public final void d() {
        k();
        h hVar = this.A;
        if (hVar != null) {
            hVar.a(this);
        }
    }

    public void e() {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f));
        ofPropertyValuesHolder.setStartDelay(0L);
        ofPropertyValuesHolder.setDuration(0L);
        ofPropertyValuesHolder.start();
    }

    public void f() {
        if (this.f4710g != null) {
            setVisibility(0);
            i();
        }
    }

    public final void g() {
        this.p = LayoutInflater.from(this.f4705b).inflate(R$layout.fq_layout_gift_anim_view, (ViewGroup) null);
        this.q = (RelativeLayout) this.p.findViewById(R$id.fq_rl_name_bg);
        this.r = (TextView) this.p.findViewById(R$id.fq_stv_name);
        this.s = (TextView) this.p.findViewById(R$id.fq_tv_gift_name);
        this.t = (ImageView) this.p.findViewById(R$id.iv_avatar);
        this.u = (SVGAImageView) this.p.findViewById(R$id.fq_iv_gift_svga_view);
        this.w = (LinearLayout) this.p.findViewById(R$id.ll_gift_num_bg);
        this.x = (LinearLayout) this.p.findViewById(R$id.ll_gift_num);
        this.y = (LinearLayout) this.p.findViewById(R$id.ll_batch_num);
        this.v = new SVGAParser(this.f4705b);
        this.u.setCallback(new i(this, null));
        this.r.setSelected(true);
        for (int i2 = 0; i2 < 5; i2++) {
            ImageView imageView = new ImageView(this.f4705b);
            imageView.setVisibility(8);
            this.x.addView(imageView);
        }
        for (int i3 = 0; i3 < 5; i3++) {
            ImageView imageView2 = new ImageView(this.f4705b);
            imageView2.setVisibility(8);
            this.y.addView(imageView2);
        }
        addView(this.p);
        findViewById(R$id.fq_rl_name_bg).setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftFrameLayout.this.a(view);
            }
        });
    }

    public boolean h() {
        return this.l;
    }

    public boolean a(e.t.a.h.f.d.d dVar) {
        if (dVar == null) {
            return false;
        }
        this.f4710g = dVar;
        if (this.f4710g.h() == 0) {
            this.f4712i = this.f4710g.c();
            this.j = 1;
        } else {
            this.f4712i = this.f4710g.h();
            this.j = this.f4710g.h();
        }
        this.k = this.f4710g.h();
        if (!TextUtils.isEmpty(dVar.o())) {
            this.r.setText(dVar.o());
        }
        if (!TextUtils.isEmpty(dVar.d())) {
            this.s.setText(this.f4705b.getString(R$string.fq_send) + this.f4705b.getString(R$string.fq_black_space) + dVar.e());
        }
        this.z = dVar.a();
        if (!this.f4710g.s()) {
            b(this.f4710g.n);
        }
        GlideUtils.loadAvatar(this.f4705b, this.t, dVar.k(), R$drawable.fq_ic_placeholder_avatar);
        this.l = true;
        return true;
    }

    public void b(e.t.a.h.f.d.f fVar) {
        e.t.a.h.f.d.d gift = getGift();
        gift.c(this.j);
        f fVar2 = this.z;
        if (fVar2 != null) {
            fVar2.b(gift);
        }
        this.m = fVar;
        if (fVar == null) {
            ObjectAnimator a2 = e.t.a.h.f.d.e.a(this.q, -getWidth(), 0.0f, 400, new OvershootInterpolator());
            a2.addListener(new b());
            ObjectAnimator a3 = e.t.a.h.f.d.e.a(this.u, -getWidth(), 0.0f, 400, new DecelerateInterpolator());
            a3.addListener(new c());
            e.t.a.h.f.d.e.a(a2, a3);
            return;
        }
        fVar.b(this, this.p);
    }

    public final void a() {
        this.f4708e = new a();
        this.f4707d.postDelayed(this.f4708e, 200L);
    }

    public AnimatorSet a(e.t.a.h.f.d.f fVar) {
        e.t.a.h.f.d.d gift = getGift();
        gift.c(this.j);
        f fVar2 = this.z;
        if (fVar2 != null && !this.B) {
            fVar2.a(gift);
        }
        if (fVar != null) {
            return fVar.a(this, this.p);
        }
        ObjectAnimator a2 = e.t.a.h.f.d.e.a(this, 0.0f, -80.0f, 300, 0);
        a2.addListener(new e(this));
        return e.t.a.h.f.d.e.a(a2, e.t.a.h.f.d.e.a(this, 100.0f, 0.0f, 0, 0));
    }

    public void b(boolean z) {
        e.t.a.h.f.d.f fVar = this.m;
        if (fVar != null) {
            fVar.a(this, this.p, z);
        } else if (z) {
            c();
        } else {
            ObjectAnimator a2 = e.t.a.h.f.d.e.a(this.w);
            a2.addListener(new d());
            a2.start();
        }
    }

    public void a(String str) {
        this.x.setVisibility(8);
        int childCount = this.x.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            this.x.getChildAt(i2).setVisibility(8);
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            int parseInt = Integer.parseInt(String.valueOf(str.charAt(i3)));
            ImageView imageView = (ImageView) this.x.getChildAt(i3);
            imageView.setVisibility(0);
            if (imageView.getTag() == null || ((Integer) imageView.getTag()).intValue() != parseInt) {
                switch (parseInt) {
                    case 0:
                        imageView.setImageResource(this.o[0]);
                        continue;
                    case 1:
                        imageView.setImageResource(this.o[1]);
                        continue;
                    case 2:
                        imageView.setImageResource(this.o[2]);
                        continue;
                    case 3:
                        imageView.setImageResource(this.o[3]);
                        continue;
                    case 4:
                        imageView.setImageResource(this.o[4]);
                        continue;
                    case 5:
                        imageView.setImageResource(this.o[5]);
                        continue;
                    case 6:
                        imageView.setImageResource(this.o[6]);
                        continue;
                    case 7:
                        imageView.setImageResource(this.o[7]);
                        continue;
                    case 8:
                        imageView.setImageResource(this.o[8]);
                        continue;
                    case 9:
                        imageView.setImageResource(this.o[9]);
                        continue;
                    default:
                        imageView.setTag(Integer.valueOf(parseInt));
                        continue;
                }
            }
        }
        this.x.setVisibility(0);
    }

    public void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.y.setVisibility(8);
            int childCount = this.y.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.y.getChildAt(i2).setVisibility(8);
            }
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                int parseInt = Integer.parseInt(String.valueOf(str.charAt(i3)));
                ImageView imageView = (ImageView) this.y.getChildAt(i3);
                imageView.setVisibility(0);
                if (imageView.getTag() == null || ((Integer) imageView.getTag()).intValue() != parseInt) {
                    switch (parseInt) {
                        case 0:
                            imageView.setImageResource(this.o[0]);
                            continue;
                        case 1:
                            imageView.setImageResource(this.o[1]);
                            continue;
                        case 2:
                            imageView.setImageResource(this.o[2]);
                            continue;
                        case 3:
                            imageView.setImageResource(this.o[3]);
                            continue;
                        case 4:
                            imageView.setImageResource(this.o[4]);
                            continue;
                        case 5:
                            imageView.setImageResource(this.o[5]);
                            continue;
                        case 6:
                            imageView.setImageResource(this.o[6]);
                            continue;
                        case 7:
                            imageView.setImageResource(this.o[7]);
                            continue;
                        case 8:
                            imageView.setImageResource(this.o[8]);
                            continue;
                        case 9:
                            imageView.setImageResource(this.o[9]);
                            continue;
                        default:
                            imageView.setTag(Integer.valueOf(parseInt));
                            continue;
                    }
                }
            }
            this.y.setVisibility(0);
        }
    }
}

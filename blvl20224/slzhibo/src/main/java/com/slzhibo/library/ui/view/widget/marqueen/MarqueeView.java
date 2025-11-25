package com.slzhibo.library.ui.view.widget.marqueen;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AnimRes;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import com.slzhibo.library.R$anim;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.v.c.c;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

/* loaded from: classes2.dex */
public class MarqueeView<T extends View, E> extends ViewFlipper implements Observer {

    /* renamed from: b  reason: collision with root package name */
    public e.t.a.h.f.k.v.a<T, E> f5313b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5314c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5315d;

    /* renamed from: e  reason: collision with root package name */
    public e.t.a.h.f.k.v.c.b<T, E> f5316e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5317f;

    /* renamed from: g  reason: collision with root package name */
    public final OnClickListener f5318g;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.v.c.a {

        /* renamed from: com.slzhibo.library.ui.view.widget.marqueen.MarqueeView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0034a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ Animation f5320b;

            public RunnableC0034a(Animation animation) {
                this.f5320b = animation;
            }

            @Override // java.lang.Runnable
            public void run() {
                MarqueeView.this.a();
                Animation animation = this.f5320b;
                if (animation != null) {
                    animation.setAnimationListener(null);
                }
            }
        }

        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MarqueeView.this.post(new RunnableC0034a(animation));
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MarqueeView.this.f5316e != null) {
                e.t.a.h.f.k.v.a<T, E> aVar = MarqueeView.this.f5313b;
                if (aVar == null || c.a(aVar.a()) || MarqueeView.this.getChildCount() == 0) {
                    MarqueeView.this.f5316e.a(null, null, -1);
                    return;
                }
                int displayedChild = MarqueeView.this.getDisplayedChild();
                MarqueeView.this.f5316e.a(MarqueeView.this.getCurrentView(), MarqueeView.this.f5313b.a().get(displayedChild), displayedChild);
            }
        }
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public void setAnimDuration(long j) {
        if (getInAnimation() != null) {
            getInAnimation().setDuration(j);
        }
        if (getOutAnimation() != null) {
            getOutAnimation().setDuration(j);
        }
    }

    public void setInAndOutAnim(Animation animation, Animation animation2) {
        setInAnimation(animation);
        setOutAnimation(animation2);
    }

    public void setMarqueeFactory(e.t.a.h.f.k.v.a<T, E> aVar) {
        this.f5313b = aVar;
        aVar.a((MarqueeView) this);
        a();
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        if (this.f5317f) {
            super.setOnClickListener(onClickListener);
            this.f5317f = false;
            return;
        }
        throw new UnsupportedOperationException("The setOnClickListener method is not supported,please use setOnItemClickListener method.");
    }

    public void setOnItemClickListener(e.t.a.h.f.k.v.c.b<T, E> bVar) {
        this.f5316e = bVar;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj != null && "UPDATE_DATA".equals(obj.toString())) {
            Animation inAnimation = getInAnimation();
            if (inAnimation == null || !inAnimation.hasStarted()) {
                a();
            } else {
                inAnimation.setAnimationListener(new a());
            }
        }
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5314c = R$anim.fq_anim_marqueen_in_bottom;
        this.f5315d = R$anim.fq_anim_marqueen_out_top;
        this.f5317f = true;
        this.f5318g = new b();
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        if (getInAnimation() == null || getOutAnimation() == null) {
            setInAnimation(getContext(), this.f5314c);
            setOutAnimation(getContext(), this.f5315d);
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MarqueeView);
        if (obtainStyledAttributes.hasValue(R$styleable.MarqueeView_marqueeAnimDuration)) {
            long j = obtainStyledAttributes.getInt(R$styleable.MarqueeView_marqueeAnimDuration, -1);
            getInAnimation().setDuration(j);
            getOutAnimation().setDuration(j);
        }
        obtainStyledAttributes.recycle();
        setOnClickListener(this.f5318g);
    }

    public void setInAndOutAnim(@AnimRes int i2, @AnimRes int i3) {
        setInAnimation(getContext(), i2);
        setOutAnimation(getContext(), i3);
    }

    public void a() {
        try {
            if (getChildCount() > 0) {
                removeAllViews();
            }
            List<T> b2 = this.f5313b.b();
            for (int i2 = 0; i2 < b2.size(); i2++) {
                addView(b2.get(i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

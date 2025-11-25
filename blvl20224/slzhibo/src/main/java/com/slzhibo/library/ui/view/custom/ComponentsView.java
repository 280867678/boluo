package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.DrawableRes;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.custom.luckpan.ArcProgress;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.h.d.i;
import f.a.a0.e;
import f.a.f;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ComponentsView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3682b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3683c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3684d;

    /* renamed from: e  reason: collision with root package name */
    public ArcProgress f3685e;

    /* renamed from: f  reason: collision with root package name */
    public RelativeLayout f3686f;

    /* renamed from: g  reason: collision with root package name */
    public f.a.y.b f3687g;

    /* renamed from: h  reason: collision with root package name */
    public i f3688h;

    /* renamed from: i  reason: collision with root package name */
    public int f3689i;
    public boolean j;

    /* loaded from: classes2.dex */
    public class a implements f.a.a0.a {
        public a() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            ComponentsView.this.j = false;
            ComponentsView.this.f3689i = -1;
            ComponentsView.this.f3686f.setVisibility(4);
            ComponentsView.this.f3682b.setVisibility(0);
            if (ComponentsView.this.f3688h != null) {
                ComponentsView.this.f3688h.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f3691b;

        public b(int i2) {
            this.f3691b = i2;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            ComponentsView.this.f3685e.setProgress((float) (this.f3691b - l.longValue()));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements e<h.b.c> {
        public c() {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
            ComponentsView.this.j = true;
        }
    }

    public ComponentsView(Context context) {
        this(context, null);
    }

    public i getOnLotteryBoomCallback() {
        return this.f3688h;
    }

    public void setOnLotteryBoomEndCallback(i iVar) {
        this.f3688h = iVar;
    }

    public ComponentsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean b() {
        return this.f3689i == 20;
    }

    public void c() {
        this.f3686f.setVisibility(4);
        this.f3682b.setVisibility(0);
        d();
    }

    public void d() {
        f.a.y.b bVar = this.f3687g;
        if (bVar != null && !bVar.isDisposed()) {
            this.j = false;
            this.f3689i = -1;
            this.f3687g.dispose();
        }
    }

    public ComponentsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3689i = -1;
        a(context);
    }

    public final void b(int i2) {
        this.f3687g = f.a(0L, i2 + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new c()).a(new b(i2)).a(new a()).d();
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_components_view, this);
        this.f3683c = (ImageView) findViewById(R$id.fq_gift_icon);
        this.f3682b = (ImageView) findViewById(R$id.iv_cover);
        this.f3685e = (ArcProgress) findViewById(R$id.fq_arc_downcount);
        this.f3684d = (TextView) findViewById(R$id.tv_gift_boomMultiple);
        this.f3686f = (RelativeLayout) findViewById(R$id.rl_boom_bg);
    }

    public void a(@DrawableRes int i2) {
        this.f3682b.setImageResource(i2);
    }

    public void a(String str) {
        GlideUtils.loadAvatar(getContext(), this.f3682b, GlideUtils.formatDownUrl(str), R$drawable.fq_ic_live_game_placeholder);
    }

    public void a(String str, int i2, int i3, int i4, int i5) {
        this.f3686f.setVisibility(0);
        this.f3682b.setVisibility(4);
        d();
        GlideUtils.loadImage(getContext(), this.f3683c, str);
        TextView textView = this.f3684d;
        textView.setText("x" + i2);
        this.f3689i = i5;
        this.f3685e.setMax(i4);
        this.f3685e.setProgress((float) i3);
        b(i3);
    }

    public boolean a() {
        return this.j;
    }
}

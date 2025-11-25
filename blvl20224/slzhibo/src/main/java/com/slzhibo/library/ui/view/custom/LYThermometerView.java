package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.d.q.j;
import e.t.a.h.f.k.b0.d;

/* loaded from: classes2.dex */
public class LYThermometerView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3764b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3765c;

    /* renamed from: d  reason: collision with root package name */
    public ProgressBar f3766d;

    /* renamed from: e  reason: collision with root package name */
    public View f3767e;

    /* renamed from: f  reason: collision with root package name */
    public SVGAImageView f3768f;

    /* renamed from: g  reason: collision with root package name */
    public SVGAParser f3769g;

    /* loaded from: classes2.dex */
    public class a extends j {
        public a() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            super.a();
            LYThermometerView.this.c();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements SVGAParser.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            if (LYThermometerView.this.f3768f != null) {
                LYThermometerView.this.f3768f.setClearsAfterDetached(false);
                LYThermometerView.this.f3768f.setVisibility(0);
                LYThermometerView.this.f3768f.setImageDrawable(new d(sVGAVideoEntity));
                LYThermometerView.this.f3768f.e();
            }
        }
    }

    public LYThermometerView(Context context) {
        this(context, null);
    }

    public final void c() {
        this.f3767e.setVisibility(4);
        if (this.f3769g != null && this.f3768f.c()) {
            this.f3768f.f();
        }
    }

    public LYThermometerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_ly_thermometer_view, this);
        this.f3764b = (ImageView) findViewById(R$id.iv_thermometer_top);
        this.f3765c = (ImageView) findViewById(R$id.iv_thermometer_bottom);
        this.f3768f = (SVGAImageView) findViewById(R$id.iv_explosion);
        this.f3767e = findViewById(R$id.rl_explosion_bg);
        this.f3766d = (ProgressBar) findViewById(R$id.pb_progress);
        this.f3768f.setCallback(new a());
    }

    public final void b() {
        this.f3767e.setVisibility(0);
        a();
        if (!this.f3768f.c()) {
            this.f3768f.e();
        }
    }

    public LYThermometerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public void a(int i2, int i3, boolean z) {
        this.f3766d.setMax(i3);
        if (i2 > 0) {
            this.f3766d.setVisibility(0);
            this.f3765c.setVisibility(0);
            this.f3766d.setProgress(i2);
            if (i2 >= i3) {
                this.f3764b.setVisibility(0);
                if (z) {
                    b();
                    return;
                }
                return;
            }
            this.f3764b.setVisibility(4);
            return;
        }
        this.f3766d.setVisibility(4);
        this.f3765c.setVisibility(4);
        this.f3764b.setVisibility(4);
    }

    public final void a() {
        if (this.f3769g == null) {
            this.f3768f.setLoops(1);
            this.f3769g = new SVGAParser(getContext());
            this.f3769g.b(ConstantUtils.LY_THERMOMETER_PATH, new b());
        }
    }
}

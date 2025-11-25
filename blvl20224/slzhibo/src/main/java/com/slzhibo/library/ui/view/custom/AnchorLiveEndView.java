package com.slzhibo.library.ui.view.custom;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.custom.AnchorLiveEndView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.z;
import f.a.a0.h;

/* loaded from: classes2.dex */
public class AnchorLiveEndView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public final Context f3674b;

    /* renamed from: c  reason: collision with root package name */
    public RelativeLayout f3675c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3676d;

    /* renamed from: e  reason: collision with root package name */
    public EditText f3677e;

    /* renamed from: f  reason: collision with root package name */
    public long f3678f = 0;

    /* renamed from: g  reason: collision with root package name */
    public d f3679g;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Boolean> {
        public a() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            AnchorLiveEndView.this.f3676d.setEnabled(bool.booleanValue());
        }
    }

    /* loaded from: classes2.dex */
    public class b implements h<CharSequence, Boolean> {
        public b(AnchorLiveEndView anchorLiveEndView) {
        }

        /* renamed from: a */
        public Boolean apply(CharSequence charSequence) throws Exception {
            return Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements z.b {
        public c() {
        }

        @Override // e.t.a.i.z.b
        public void a(int i2) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) AnchorLiveEndView.this.f3675c.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            AnchorLiveEndView.this.f3675c.setLayoutParams(marginLayoutParams);
        }

        @Override // e.t.a.i.z.b
        public void b(int i2) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) AnchorLiveEndView.this.f3675c.getLayoutParams();
            marginLayoutParams.topMargin = -((i2 * 2) / 3);
            AnchorLiveEndView.this.f3675c.setLayoutParams(marginLayoutParams);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void a(String str);
    }

    public AnchorLiveEndView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3674b = context;
        a();
    }

    public /* synthetic */ void c(View view) {
        d dVar = this.f3679g;
        if (dVar != null) {
            dVar.a(this.f3677e.getText().toString().trim());
        }
    }

    public long getStartLiveTimeMillis() {
        return this.f3678f;
    }

    public void setOnLiveEndClosedListener(d dVar) {
        this.f3679g = dVar;
    }

    public void setStartLiveTimeMillis(long j) {
        this.f3678f = j;
    }

    public final void a() {
        setOrientation(1);
        setBackground(new ColorDrawable(Color.parseColor("#CC000000")));
        LinearLayout.inflate(this.f3674b, R$layout.fq_layout_anchor_live_end_view, this);
        ImageView imageView = (ImageView) findViewById(R$id.iv_anchor_head);
        TextView textView = (TextView) findViewById(R$id.tv_live_end_text);
        TextView textView2 = (TextView) findViewById(R$id.tv_live_end_tips);
        TextView textView3 = (TextView) findViewById(R$id.tv_gold);
        TextView textView4 = (TextView) findViewById(R$id.tv_personal);
        TextView textView5 = (TextView) findViewById(R$id.tv_time);
        TextView textView6 = (TextView) findViewById(R$id.tv_nick_name);
        this.f3676d = (TextView) findViewById(R$id.tv_submit);
        this.f3677e = (EditText) findViewById(R$id.et_problem_desc);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_gender);
        ImageView imageView3 = (ImageView) findViewById(R$id.iv_badge);
        AnchorGradeView anchorGradeView = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f3675c = (RelativeLayout) findViewById(R$id.rl_top_title_bg);
        findViewById(R$id.iv_end_back).setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.a(view);
            }
        });
        findViewById(R$id.tv_home).setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.b(view);
            }
        });
        this.f3676d.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorLiveEndView.this.c(view);
            }
        });
        e.t.a.h.f.k.a0.d.a.a(this.f3677e).c(new b(this)).a(new a());
        Context context = this.f3674b;
        if (context instanceof Activity) {
            z.a((Activity) context, new c());
        }
    }

    public /* synthetic */ void b(View view) {
        d dVar = this.f3679g;
        if (dVar != null) {
            dVar.a();
        }
    }

    public /* synthetic */ void a(View view) {
        d dVar = this.f3679g;
        if (dVar != null) {
            dVar.a();
        }
    }
}

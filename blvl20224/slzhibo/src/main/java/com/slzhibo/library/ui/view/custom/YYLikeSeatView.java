package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.ui.view.widget.progress.YYLikeSeatProgressView;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class YYLikeSeatView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public YYLikeSeatProgressView f3986b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3987c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3988d;

    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z, String str);

        void onFinish();
    }

    public YYLikeSeatView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f3986b.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YYLikeSeatView.this.a(view);
            }
        });
    }

    public final void b() {
        RelativeLayout.inflate(getContext(), R$layout.fq_yy_like_seat_view, this);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_achieve_bg_shape_white_round_corner));
        setPadding(d.a(10.0f), d.a(10.0f), d.a(10.0f), d.a(10.0f));
        this.f3987c = (TextView) findViewById(R$id.tv_name);
        this.f3986b = (YYLikeSeatProgressView) findViewById(R$id.progress);
    }

    public void c() {
        this.f3986b.b();
    }

    public void d() {
        this.f3986b.a(true);
    }

    public void setLikeCount(String str) {
        this.f3986b.setCurrentText(getResources().getString(R$string.fq_yy_click_like, str));
    }

    public void setListener(a aVar) {
        this.f3986b.setListener(aVar);
    }

    public void setTargetName(String str) {
        this.f3987c.setText(getResources().getString(R$string.fq_yy_send_like, str));
    }

    public void setUserId(String str) {
        this.f3986b.setUserId(str);
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        this.f3986b.setVisibility(i2);
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public /* synthetic */ void a(View view) {
        if (!this.f3988d) {
            this.f3986b.a(false);
        }
    }

    public YYLikeSeatView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        b();
        a();
    }

    public void a(boolean z) {
        this.f3988d = z;
    }
}

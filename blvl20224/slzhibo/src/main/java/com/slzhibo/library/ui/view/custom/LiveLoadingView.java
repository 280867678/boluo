package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.widget.LiveLoadingAnimationView;
import e.t.a.i.v;

/* loaded from: classes2.dex */
public class LiveLoadingView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public LiveLoadingAnimationView f3857b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3858c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f3859d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f3860e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f3861f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f3862g;

    /* renamed from: h  reason: collision with root package name */
    public a f3863h;

    /* renamed from: i  reason: collision with root package name */
    public int f3864i = 1;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i2);

        void b(int i2);
    }

    public LiveLoadingView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_loading_view, this);
        this.f3857b = (LiveLoadingAnimationView) findViewById(R$id.iv_play_loading);
        this.f3858c = (TextView) findViewById(R$id.tv_fail_tips);
        this.f3861f = (LinearLayout) findViewById(R$id.ll_content_bg);
        this.f3859d = (LinearLayout) findViewById(R$id.ll_reload_part_bg);
        this.f3860e = (LinearLayout) findViewById(R$id.ll_line_reload_bg);
        this.f3862g = (LinearLayout) findViewById(R$id.ll_play_loading_bg);
        v.a().a(findViewById(R$id.tv_reload_btn), 500, new v.c() { // from class: e.t.a.h.f.a.a0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LiveLoadingView.this.a(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_line_1), 500, new v.c() { // from class: e.t.a.h.f.a.c0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LiveLoadingView.this.b(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_line_2), 500, new v.c() { // from class: e.t.a.h.f.a.z
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LiveLoadingView.this.c(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_line_3), 500, new v.c() { // from class: e.t.a.h.f.a.b0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LiveLoadingView.this.d(obj);
            }
        });
    }

    public /* synthetic */ void b(Object obj) {
        a aVar = this.f3863h;
        if (aVar != null) {
            aVar.a(1);
        }
    }

    public /* synthetic */ void c(Object obj) {
        a aVar = this.f3863h;
        if (aVar != null) {
            aVar.a(2);
        }
    }

    public /* synthetic */ void d(Object obj) {
        a aVar = this.f3863h;
        if (aVar != null) {
            aVar.a(3);
        }
    }

    public void setOnLiveLoadingListener(a aVar) {
        this.f3863h = aVar;
    }

    public void b() {
        this.f3862g.setVisibility(0);
        this.f3861f.setVisibility(4);
        this.f3857b.c();
    }

    public void c() {
        this.f3862g.setVisibility(4);
        this.f3857b.d();
    }

    public LiveLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public /* synthetic */ void a(Object obj) {
        a aVar = this.f3863h;
        if (aVar != null) {
            aVar.b(this.f3864i);
        }
    }

    public void a(int i2) {
        this.f3864i = i2;
        c();
        int i3 = 0;
        this.f3861f.setVisibility(0);
        this.f3859d.setVisibility(0);
        LinearLayout linearLayout = this.f3860e;
        if (i2 != 2) {
            i3 = 8;
        }
        linearLayout.setVisibility(i3);
        this.f3858c.setText(i2 == 1 ? R$string.fq_room_info_fail : R$string.fq_video_load_fail);
    }

    public void a() {
        this.f3857b.b();
    }
}

package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.headview.UserAchieveHeadView;
import com.slzhibo.library.utils.GlideUtils;

/* loaded from: classes2.dex */
public class UserAchieveHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4831b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4832c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4833d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4834e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4835f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f4836g;

    /* renamed from: h  reason: collision with root package name */
    public a f4837h;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();
    }

    public UserAchieveHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_achieve_user, this);
        this.f4831b = (ImageView) findViewById(R$id.iv_avatar);
        this.f4832c = (TextView) findViewById(R$id.tv_anchor_nickname);
        this.f4833d = (TextView) findViewById(R$id.tv_achieve_count);
        this.f4834e = (TextView) findViewById(R$id.tv_anchor_achieve);
        this.f4835f = (TextView) findViewById(R$id.tv_user_achieve);
        this.f4836g = (LinearLayout) findViewById(R$id.ll_tag_bg);
        this.f4834e.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserAchieveHeadView.this.a(view);
            }
        });
        this.f4835f.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserAchieveHeadView.this.b(view);
            }
        });
    }

    public /* synthetic */ void b(View view) {
        if (this.f4837h != null) {
            this.f4835f.setSelected(true);
            this.f4834e.setSelected(false);
            a();
            this.f4837h.b();
        }
    }

    public void setOnAchieveTagClickListener(a aVar) {
        this.f4837h = aVar;
    }

    public UserAchieveHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public /* synthetic */ void a(View view) {
        if (this.f4837h != null) {
            this.f4834e.setSelected(true);
            this.f4835f.setSelected(false);
            a();
            this.f4837h.a();
        }
    }

    public void a(boolean z, String str, String str2, String str3) {
        this.f4836g.setVisibility(z ? 0 : 8);
        this.f4832c.setText(str);
        this.f4833d.setText(Html.fromHtml(getContext().getString(R$string.fq_achieve_already_get_achieve_count, str3)));
        this.f4834e.setSelected(z);
        this.f4835f.setSelected(!z);
        GlideUtils.loadAvatar(getContext(), this.f4831b, str2, 6, ContextCompat.getColor(getContext(), R$color.fq_colorWhite));
        a();
    }

    public final void a() {
        this.f4834e.setTextColor(ContextCompat.getColor(getContext(), this.f4834e.isSelected() ? R$color.fq_colorWhite : R$color.fq_colorWhiteTransparent_99));
        this.f4835f.setTextColor(ContextCompat.getColor(getContext(), this.f4835f.isSelected() ? R$color.fq_colorWhite : R$color.fq_colorWhiteTransparent_99));
    }
}

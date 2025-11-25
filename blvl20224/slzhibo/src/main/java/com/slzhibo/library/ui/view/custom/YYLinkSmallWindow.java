package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class YYLinkSmallWindow extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4024b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4025c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4026d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4027e;

    /* renamed from: f  reason: collision with root package name */
    public MicVoiceView f4028f;

    public YYLinkSmallWindow(Context context) {
        this(context, null);
    }

    public final void a() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_yy_link_small_window, this);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_yy_shape_small_window_bg));
        this.f4028f = (MicVoiceView) findViewById(R$id.mic_view);
        this.f4024b = (ImageView) findViewById(R$id.iv_avatar);
        this.f4025c = (ImageView) findViewById(R$id.iv_mic_icon);
        this.f4026d = (TextView) findViewById(R$id.tv_nick_name);
        this.f4027e = (TextView) findViewById(R$id.tv_link_status);
    }

    public void b() {
        this.f4028f.b();
    }

    public void c() {
        this.f4028f.c();
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(String str, String str2, String str3) {
        GlideUtils.loadAvatar(getContext(), this.f4024b, str, R$drawable.fq_ic_placeholder_avatar_white);
        this.f4026d.setText(b0.a(str2, 5));
        if (!TextUtils.isEmpty(str3)) {
            this.f4027e.setText(str3);
        }
    }

    public void a(boolean z) {
        GlideUtils.loadImage(getContext(), this.f4025c, z ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
    }
}

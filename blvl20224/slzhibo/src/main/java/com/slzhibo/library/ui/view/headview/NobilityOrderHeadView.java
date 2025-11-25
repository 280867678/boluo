package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class NobilityOrderHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4791b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4792c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4793d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4794e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4795f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4796g;

    public NobilityOrderHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_nobility_open_order, this);
        this.f4791b = (ImageView) findViewById(R$id.iv_avatar);
        this.f4792c = (ImageView) findViewById(R$id.iv_badge);
        this.f4793d = (TextView) findViewById(R$id.tv_anchor);
        this.f4794e = (TextView) findViewById(R$id.tv_nick_name);
        this.f4795f = (TextView) findViewById(R$id.tv_over_pay);
        this.f4796g = (TextView) findViewById(R$id.tv_valid_date);
        this.f4796g.setText(getContext().getString(R$string.fq_nobility_open_valid_date, "1"));
        this.f4795f.setText(R$string.fq_userover_loading);
        GlideUtils.loadAvatar(getContext(), this.f4791b, UserInfoManager.getInstance().getAvatar());
        this.f4794e.setText(UserInfoManager.getInstance().getUserNickname());
    }

    public NobilityOrderHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(String str, String str2, boolean z) {
        a(z);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f4793d.setText("");
            return;
        }
        this.f4793d.setText(getContext().getString(R$string.fq_nobility_benefit_anchor, b0.a(str, 5), str2));
    }

    public void a(int i2) {
        this.f4792c.setImageResource(AppUtils.getNobilityBadgeDrawableRes(i2));
    }

    public void a(String str) {
        this.f4795f.setText(getContext().getString(R$string.fq_nobility_over_available, AppUtils.formatDisplayPrice(str, true)));
    }

    public void a() {
        this.f4795f.setText(R$string.fq_userover_loading_fail);
    }

    public void a(boolean z) {
        this.f4793d.setVisibility(z ? 0 : 4);
    }
}

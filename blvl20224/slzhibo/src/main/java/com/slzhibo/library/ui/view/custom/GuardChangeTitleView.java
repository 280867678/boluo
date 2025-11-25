package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.utils.AppUtils;

/* loaded from: classes2.dex */
public class GuardChangeTitleView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3715b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3716c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3717d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3718e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3719f;

    /* renamed from: g  reason: collision with root package name */
    public GuardItemEntity f3720g;

    public GuardChangeTitleView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_guard_change_title_view, this);
        this.f3715b = context;
        this.f3716c = (ImageView) findViewById(R$id.iv_label);
        this.f3717d = (ImageView) findViewById(R$id.iv_arrow);
        this.f3718e = (TextView) findViewById(R$id.tv_guard_title);
        this.f3719f = (TextView) findViewById(R$id.tv_guard_money);
    }

    public GuardItemEntity getGuardItemEntity() {
        return this.f3720g;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f3717d.getVisibility() == 0;
    }

    public GuardChangeTitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(GuardItemEntity guardItemEntity, String str) {
        this.f3720g = guardItemEntity;
        if (guardItemEntity != null) {
            this.f3720g.anchorId = str;
            this.f3716c.setVisibility(TextUtils.equals(guardItemEntity.type, "1") ? 0 : 4);
            this.f3718e.setText(guardItemEntity.name);
            AppUtils.formatTvNumTypeface(this.f3715b, this.f3719f, AppUtils.formatDisplayPrice(guardItemEntity.price, false));
            Drawable drawable = ContextCompat.getDrawable(this.f3715b, R$drawable.fq_ic_guard_year_label);
            TextView textView = this.f3718e;
            if (!TextUtils.equals(guardItemEntity.type, "3")) {
                drawable = null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void a(boolean z) {
        this.f3717d.setVisibility(z ? 0 : 4);
    }
}

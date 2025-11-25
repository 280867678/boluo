package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.GlideUtils;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class HJProductWindowView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3724b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3725c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3726d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3727e;

    public HJProductWindowView(Context context) {
        this(context, null);
    }

    public final void a() {
        RelativeLayout.inflate(this.f3724b, R$layout.fq_layout_hj_product_window_view, this);
        setBackgroundResource(R$drawable.fq_yy_shape_small_window_bg);
        setPadding(d.a(6.0f), d.a(3.0f), d.a(6.0f), d.a(3.0f));
        this.f3725c = (ImageView) findViewById(R$id.iv_hj_close);
        this.f3726d = (ImageView) findViewById(R$id.iv_hj_hot_cover);
        this.f3727e = (TextView) findViewById(R$id.tv_hj_product_name);
    }

    public void setProductWindowCloseListener(OnClickListener onClickListener) {
        this.f3725c.setOnClickListener(onClickListener);
    }

    public HJProductWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HJProductWindowView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3724b = context;
        a();
    }

    public void a(HJProductEntity hJProductEntity) {
        this.f3727e.setText(hJProductEntity.productName);
        GlideUtils.loadRoundCornersImage(this.f3724b, this.f3726d, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
    }
}

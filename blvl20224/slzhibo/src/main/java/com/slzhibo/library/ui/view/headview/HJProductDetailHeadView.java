package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;

/* loaded from: classes2.dex */
public class HJProductDetailHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4737b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4738c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4739d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4740e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4741f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4742g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4743h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4744i;
    public TextView j;
    public TextView k;
    public TextView l;
    public View m;
    public View n;

    public HJProductDetailHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f4737b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_hj_product_detail, this);
        this.f4738c = (ImageView) findViewById(R$id.iv_cover);
        this.f4739d = (TextView) findViewById(R$id.tv_product_name);
        this.f4740e = (TextView) findViewById(R$id.tv_rebate);
        this.f4741f = (TextView) findViewById(R$id.tv_price);
        this.f4742g = (TextView) findViewById(R$id.tv_rebate_price);
        this.f4743h = (TextView) findViewById(R$id.tv_lately_update);
        this.f4744i = (TextView) findViewById(R$id.tv_desc);
        this.j = (TextView) findViewById(R$id.tv_video_num);
        this.k = (TextView) findViewById(R$id.tv_sort);
        this.l = (TextView) findViewById(R$id.tv_tag);
        this.m = findViewById(R$id.ll_subscribe_bg);
        this.n = findViewById(R$id.ll_bought_bg);
    }

    public void setSortTypeClickListener(OnClickListener onClickListener) {
        this.k.setOnClickListener(onClickListener);
    }

    public void setSortTypeText(boolean z) {
        this.k.setText(z ? R$string.fq_hj_current_new : R$string.fq_hj_current_hot);
    }

    public void setSubscribeClickListener(OnClickListener onClickListener) {
        this.m.setOnClickListener(onClickListener);
    }

    public HJProductDetailHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(HJProductEntity hJProductEntity, boolean z) {
        this.f4739d.setText(hJProductEntity.formatProductNameStr());
        int i2 = 0;
        this.f4741f.setText(AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false));
        this.f4744i.setText(this.f4737b.getString(R$string.fq_hj_product_detail_desc, hJProductEntity.description));
        this.f4743h.setText(this.f4737b.getString(R$string.fq_hj_lately_update, hJProductEntity.getLatelyUpdateDateStr()));
        this.f4742g.getPaint().setAntiAlias(true);
        this.f4742g.getPaint().setFlags(17);
        this.f4742g.setText(AppUtils.formatMoneyUnitStr(this.f4737b, hJProductEntity.getOriginalPrice(), false));
        this.f4742g.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        this.f4740e.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 8);
        GlideUtils.loadRoundCornersImage(this.f4737b, this.f4738c, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
        TextView textView = this.l;
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i2 = 4;
        }
        textView.setVisibility(i2);
        this.l.setText(hJProductEntity.tag);
        a(z);
    }

    public void a(int i2) {
        int i3 = 0;
        this.j.setText(this.f4737b.getString(R$string.fq_hj_video_num, String.valueOf(i2)));
        TextView textView = this.k;
        if (i2 <= 0) {
            i3 = 4;
        }
        textView.setVisibility(i3);
    }

    public void a(boolean z) {
        int i2 = 4;
        this.m.setVisibility(z ? 4 : 0);
        View view = this.n;
        if (z) {
            i2 = 0;
        }
        view.setVisibility(i2);
    }
}

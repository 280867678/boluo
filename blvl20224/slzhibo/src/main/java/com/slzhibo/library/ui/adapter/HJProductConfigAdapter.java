package com.slzhibo.library.ui.adapter;

import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductConfigAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3471a;

    /* renamed from: b  reason: collision with root package name */
    public List<HJProductEntity> f3472b = new ArrayList();

    public HJProductConfigAdapter(int i2, boolean z) {
        super(i2);
        this.f3471a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        int i2 = 0;
        baseViewHolder.setText(R$id.tv_product_name, hJProductEntity.formatProductNameStr()).setText(R$id.tv_price, AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false)).setGone(R$id.tv_rebate, hJProductEntity.isPromotionFlag()).setVisible(R$id.tv_promotion, hJProductEntity.isPromotionFlag()).setVisible(R$id.iv_more, !this.f3471a).setGone(R$id.iv_sort_choose, this.f3471a).addOnClickListener(R$id.iv_sort_choose).addOnClickListener(R$id.iv_more);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_rebate_price);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_product_status);
        TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_tag);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_sort_choose);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_cover);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(17);
        textView.setText(AppUtils.formatMoneyUnitStr(this.mContext, hJProductEntity.getOriginalPrice(), false));
        textView.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        imageView.setSelected(d(hJProductEntity));
        textView2.setText(b(hJProductEntity));
        textView2.setTextColor(ContextCompat.getColor(this.mContext, c(hJProductEntity)));
        GlideUtils.loadRoundCornersImage(this.mContext, imageView2, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i2 = 4;
        }
        textView3.setVisibility(i2);
        textView3.setText(hJProductEntity.tag);
    }

    public void b(boolean z) {
        if (z) {
            this.f3472b = new ArrayList(getData());
            notifyDataSetChanged();
            return;
        }
        a();
        notifyDataSetChanged();
    }

    public int c() {
        return this.f3472b.size();
    }

    public boolean d(HJProductEntity hJProductEntity) {
        return this.f3472b.contains(hJProductEntity);
    }

    public boolean e() {
        return this.f3471a;
    }

    @ColorRes
    public final int c(HJProductEntity hJProductEntity) {
        return hJProductEntity.isPutAwayFlag() ? R$color.fq_hj_status_green : R$color.fq_hj_status_yellow;
    }

    public List<HJProductEntity> d() {
        return this.f3472b;
    }

    public List<String> b() {
        ArrayList arrayList = new ArrayList();
        for (HJProductEntity hJProductEntity : this.f3472b) {
            arrayList.add(hJProductEntity.id);
        }
        return arrayList;
    }

    public final String b(HJProductEntity hJProductEntity) {
        if (hJProductEntity.isForbiddenFlag()) {
            return this.mContext.getString(R$string.fq_hj_shelf_status_freeze);
        }
        return this.mContext.getString(hJProductEntity.isPutAwayFlag() ? R$string.fq_hj_shelf_status_up : R$string.fq_hj_shelf_status_down);
    }

    public void a(HJProductEntity hJProductEntity) {
        if (this.f3472b == null) {
            this.f3472b = new ArrayList();
        }
        if (this.f3472b.contains(hJProductEntity)) {
            this.f3472b.remove(hJProductEntity);
        } else {
            this.f3472b.add(hJProductEntity);
        }
        notifyDataSetChanged();
    }

    public void a() {
        this.f3472b.clear();
    }

    public void a(boolean z) {
        this.f3471a = z;
        notifyDataSetChanged();
    }
}

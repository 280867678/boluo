package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AnchorImpressionAdapter extends BaseQuickAdapter<ImpressionEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public List<String> f3462a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public List<String> f3463b = new ArrayList();
    @ColorRes

    /* renamed from: c  reason: collision with root package name */
    public int[] f3464c = {R$color.fq_achieve_impression_0, R$color.fq_achieve_impression_1, R$color.fq_achieve_impression_2, R$color.fq_achieve_impression_3, R$color.fq_achieve_impression_4, R$color.fq_achieve_impression_5, R$color.fq_achieve_impression_6, R$color.fq_achieve_impression_7, R$color.fq_achieve_impression_8};

    public AnchorImpressionAdapter(int i2, @Nullable List<ImpressionEntity> list) {
        super(i2, list);
    }

    public void a(String str, ImpressionEntity impressionEntity) {
        if (this.f3462a.contains(str)) {
            this.f3462a.remove(str);
            this.f3463b.remove(impressionEntity.impressionId);
        } else {
            if (this.f3462a.size() == 3) {
                this.f3462a.remove(0);
                this.f3463b.remove(0);
            }
            this.f3462a.add(str);
            this.f3463b.add(impressionEntity.impressionId);
        }
        notifyDataSetChanged();
    }

    public void a(String str, String str2) {
        if (!this.f3463b.contains(str2)) {
            this.f3462a.add(str);
            this.f3463b.add(str2);
        }
    }

    public List<String> a() {
        return this.f3463b;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ImpressionEntity impressionEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean contains = this.f3462a.contains(String.valueOf(adapterPosition));
        int i2 = this.f3464c[adapterPosition % 9];
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_menu_title);
        textView.setText(impressionEntity.impressionName);
        textView.setBackground(a(contains, i2));
        Context context = this.mContext;
        if (contains) {
            i2 = R$color.fq_colorWhite;
        }
        textView.setTextColor(ContextCompat.getColor(context, i2));
    }

    public final GradientDrawable a(boolean z, @ColorRes int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.mContext.getResources().getDimensionPixelOffset(R$dimen.fq_achieve_radius_30));
        if (z) {
            gradientDrawable.setColor(ContextCompat.getColor(this.mContext, i2));
        } else {
            gradientDrawable.setStroke(1, ContextCompat.getColor(this.mContext, i2));
            gradientDrawable.setColor(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
        }
        return gradientDrawable;
    }
}

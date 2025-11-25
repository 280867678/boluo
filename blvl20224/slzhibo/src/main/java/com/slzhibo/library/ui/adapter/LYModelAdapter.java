package com.slzhibo.library.ui.adapter;

import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class LYModelAdapter extends BaseQuickAdapter<LYModelDataEntity.Data, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3485a = -1;

    public LYModelAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LYModelDataEntity.Data data) {
        boolean z = this.f3485a == baseViewHolder.getAdapterPosition();
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_mode_name);
        textView.setText(b0.a(data.name, 4));
        Drawable drawable = ContextCompat.getDrawable(this.mContext, z ? R$drawable.fq_shape_top_tag_red_divider : R$drawable.fq_shape_top_tag_white_divider);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(null, null, null, drawable);
        textView.setTextSize(2, z ? 16.0f : 14.0f);
    }

    public void a(int i2) {
        this.f3485a = i2;
        notifyDataSetChanged();
    }
}

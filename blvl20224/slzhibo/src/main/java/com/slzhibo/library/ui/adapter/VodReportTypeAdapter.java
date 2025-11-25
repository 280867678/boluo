package com.slzhibo.library.ui.adapter;

import android.support.annotation.LayoutRes;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class VodReportTypeAdapter extends BaseQuickAdapter<ReportTypeEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3508a = -1;

    public VodReportTypeAdapter(@LayoutRes int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReportTypeEntity reportTypeEntity) {
        baseViewHolder.setText(R$id.tv_type, reportTypeEntity.desc).getView(R$id.iv_selected).setSelected(this.f3508a == baseViewHolder.getAdapterPosition());
    }

    public void a(int i2) {
        this.f3508a = i2;
        notifyDataSetChanged();
    }
}

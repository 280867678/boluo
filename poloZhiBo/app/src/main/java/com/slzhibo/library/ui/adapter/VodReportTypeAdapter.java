package com.slzhibo.library.ui.adapter;

//import android.support.annotation.LayoutRes;
import androidx.annotation.LayoutRes;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class VodReportTypeAdapter extends BaseQuickAdapter<ReportTypeEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public VodReportTypeAdapter(@LayoutRes int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ReportTypeEntity reportTypeEntity) {
        baseViewHolder.setText(R$id.tv_type, reportTypeEntity.desc).getView(R$id.iv_selected).setSelected(this.selectedPosition == baseViewHolder.getAdapterPosition());
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}

package com.slzhibo.library.ui.adapter;

import androidx.core.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes3.dex */
public class QMTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public QMTagAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_tag_name);
        textView.setText(qMInteractTaskEntity.taskName);
        textView.setTextColor(ContextCompat.getColor(this.mContext, z ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        textView.setSelected(z);
    }

    public void setCheckItem(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}

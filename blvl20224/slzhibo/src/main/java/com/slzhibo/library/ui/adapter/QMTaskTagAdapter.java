package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class QMTaskTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3497a = false;

    public QMTaskTagAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        baseViewHolder.setText(R$id.tv_task_name, qMInteractTaskEntity.taskName).setGone(R$id.iv_task_delete, this.f3497a).addOnClickListener(R$id.iv_task_delete);
    }

    public boolean a() {
        return this.f3497a;
    }

    public void a(boolean z) {
        this.f3497a = z;
        notifyDataSetChanged();
    }
}

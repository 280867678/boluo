package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class QMInteractRecordAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractRecordAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            BaseViewHolder text = baseViewHolder.setText(R$id.tv_task_name, qMInteractTaskEntity.taskName);
            int i2 = R$id.tv_gift_num;
            text.setText(i2, "x" + qMInteractTaskEntity.giftNum).setText(R$id.tv_anchor_name, b0.a(qMInteractTaskEntity.anchorName, 5)).setText(R$id.tv_time, i.a(qMInteractTaskEntity.createTime, "yyyy-MM-dd HH:mm:ss"));
            a((TextView) baseViewHolder.getView(R$id.tv_status), qMInteractTaskEntity);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_gift), qMInteractTaskEntity.giftUrl, R$drawable.fq_ic_gift_default);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(TextView textView, QMInteractTaskEntity qMInteractTaskEntity) {
        char c2;
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_qm_record_status);
        String str = qMInteractTaskEntity.status;
        switch (str.hashCode()) {
            case 49588:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_202)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 49589:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_203)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 49590:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_204)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 49591:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_205)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 49592:
                if (str.equals("206")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 49593:
                if (str.equals("207")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 49594:
                if (str.equals("208")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 49595:
                if (str.equals("209")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                textView.setText(stringArray[0]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_task_status_1));
                return;
            case 2:
                textView.setText(stringArray[1]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_task_status_2));
                return;
            case 3:
            case 4:
                textView.setText(stringArray[2]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_task_status_3));
                return;
            case 5:
            case 6:
            case 7:
                textView.setText(stringArray[3]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_task_status_4));
                return;
            default:
                return;
        }
    }
}

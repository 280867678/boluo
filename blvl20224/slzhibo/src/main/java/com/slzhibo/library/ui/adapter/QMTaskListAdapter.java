package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class QMTaskListAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            int i2 = R$id.tv_git_count;
            int i3 = 0;
            BaseViewHolder text = baseViewHolder.setText(i2, "x" + qMInteractTaskEntity.giftNum).setText(R$id.tv_task_name, qMInteractTaskEntity.taskName).setText(R$id.tv_user_name, Html.fromHtml(this.mContext.getString(R$string.fq_qm_user_naming_tips, b0.a(qMInteractTaskEntity.putName, 5))));
            int i4 = R$id.tv_progress_count;
            text.setText(i4, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setVisible(R$id.rl_git_count_bg, !a(qMInteractTaskEntity)).setVisible(R$id.ll_progress_bg, a(qMInteractTaskEntity)).setGone(R$id.tv_refuse, c(qMInteractTaskEntity)).setGone(R$id.tv_accept, c(qMInteractTaskEntity)).setVisible(R$id.tv_gift_loading, qMInteractTaskEntity.isStartTask).addOnClickListener(R$id.tv_refuse).addOnClickListener(R$id.tv_accept).addOnClickListener(R$id.tv_status);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_gift), qMInteractTaskEntity.giftUrl, R$drawable.fq_ic_gift_default);
            int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
            int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
            if (string2int2 > string2int) {
                string2int2 = string2int;
            }
            ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.progressBar);
            progressBar.setMax(string2int);
            progressBar.setProgress(string2int2);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_status);
            a(qMInteractTaskEntity, textView);
            if (!b(qMInteractTaskEntity)) {
                i3 = 8;
            }
            textView.setVisibility(i3);
        }
    }

    public final boolean b(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return false;
        }
        return !c(qMInteractTaskEntity);
    }

    public final boolean c(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return false;
        }
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(QMInteractTaskEntity qMInteractTaskEntity, TextView textView) {
        char c2;
        String str = qMInteractTaskEntity.status;
        switch (str.hashCode()) {
            case 48626:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_101)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 48628:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_103)) {
                    c2 = 1;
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
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            textView.setText(R$string.fq_qm_task_status_start);
            textView.setBackgroundResource(R$drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_primary));
        } else if (c2 == 1 || c2 == 2) {
            textView.setText(R$string.fq_qm_task_status_done);
            textView.setBackgroundResource(R$drawable.fq_qm_primary_btn_selector);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_white_color));
        } else if (c2 != 3) {
            textView.setText("");
            textView.setBackgroundResource(R$drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_primary));
        } else {
            textView.setText(R$string.fq_qm_task_status_revoke);
            textView.setBackgroundResource(R$drawable.fq_qm_shape_yellow);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_white_color));
        }
    }

    public final boolean a(QMInteractTaskEntity qMInteractTaskEntity) {
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }
}

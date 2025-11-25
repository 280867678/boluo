package com.slzhibo.library.ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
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
public class QMTaskListUserAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListUserAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i2 = R$id.tv_git_count;
        BaseViewHolder text = baseViewHolder.setText(i2, "x" + qMInteractTaskEntity.giftNum).setText(R$id.tv_task_name, qMInteractTaskEntity.taskName).setText(R$id.tv_user_name, Html.fromHtml(this.mContext.getString(R$string.fq_qm_user_naming_tips, b0.a(qMInteractTaskEntity.putName, 5))));
        int i3 = R$id.tv_progress_count;
        text.setText(i3, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setText(R$id.tv_gift_loading, TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) ? R$string.fq_qm_waiting_accept : R$string.fq_qm_waiting_for_performance).setText(R$id.tv_status, R$string.fq_qm_reward_one).setVisible(R$id.rl_git_count_bg, !a(qMInteractTaskEntity)).setVisible(R$id.ll_progress_bg, a(qMInteractTaskEntity)).setVisible(R$id.tv_status, b(qMInteractTaskEntity)).setVisible(R$id.tv_gift_loading, c(qMInteractTaskEntity)).addOnClickListener(R$id.tv_status);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_gift), qMInteractTaskEntity.giftUrl, R$drawable.fq_ic_gift_default);
        int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
        int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
        if (string2int2 > string2int) {
            string2int2 = string2int;
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.progressBar);
        progressBar.setMax(string2int);
        progressBar.setProgress(string2int2);
    }

    public final boolean b(QMInteractTaskEntity qMInteractTaskEntity) {
        return qMInteractTaskEntity.isChargeTask() && TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101);
    }

    public final boolean c(QMInteractTaskEntity qMInteractTaskEntity) {
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }

    public final boolean a(QMInteractTaskEntity qMInteractTaskEntity) {
        return qMInteractTaskEntity.isChargeTask() || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }
}

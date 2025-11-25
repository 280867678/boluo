package com.slzhibo.library.ui.view.task;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;
import java.util.List;

/* loaded from: classes2.dex */
public class TaskBoxAdapter extends BaseQuickAdapter<TaskBoxEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public List<TaskBoxEntity> f4901a;

    /* renamed from: b  reason: collision with root package name */
    public int f4902b = -1;

    public TaskBoxAdapter(@Nullable List<TaskBoxEntity> list) {
        super(R$layout.fq_item_grid_task, list);
        this.f4901a = list;
    }

    public final float a(int i2) {
        return i2 == 3 ? 0.5f : 1.0f;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TaskBoxEntity taskBoxEntity) {
        boolean z = true;
        boolean z2 = this.f4902b == baseViewHolder.getAdapterPosition();
        BaseViewHolder gone = baseViewHolder.setGone(R$id.tv_item_num, taskBoxEntity.getStatus() == 2);
        int i2 = R$id.tv_item_name;
        if (taskBoxEntity.getStatus() == 2) {
            z = false;
        }
        gone.setGone(i2, z).setText(R$id.tv_item_name, a(taskBoxEntity)).setBackgroundRes(R$id.tv_item_name, b(taskBoxEntity)).setText(R$id.tv_item_num, a(taskBoxEntity)).setAlpha(R$id.iv_item_icon, a(taskBoxEntity.getStatus())).getView(R$id.ll_item_layout).setSelected(z2);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_item_icon);
        String propImg = taskBoxEntity.getPropImg();
        if (TextUtils.isEmpty(propImg) || taskBoxEntity.getStatus() != 2) {
            GlideUtils.loadImage(this.mContext, imageView, R$drawable.fq_task);
        } else {
            GlideUtils.loadImage(this.mContext, imageView, propImg, R$drawable.fq_ic_gift_default);
        }
    }

    public final int b(TaskBoxEntity taskBoxEntity) {
        int i2 = R$drawable.fq_btn_round_blue_selector;
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return R$drawable.fq_btn_round_blue_selector;
        }
        if (status != 1) {
            return (status == 2 || status != 3) ? i2 : R$drawable.fq_btn_round_blue_selector;
        }
        return R$drawable.fq_btn_round_red_selector;
    }

    public void c(TaskBoxEntity taskBoxEntity) {
        int indexOf = this.f4901a.indexOf(taskBoxEntity);
        if (indexOf >= 0) {
            this.f4901a.set(indexOf, taskBoxEntity);
            notifyItemChanged(indexOf);
        }
    }

    public final String a(TaskBoxEntity taskBoxEntity) {
        int status = taskBoxEntity.getStatus();
        if (status == 0) {
            return i.f(NumberUtils.string2long(taskBoxEntity.getOpenTime(), 1L) * 1000);
        }
        if (status == 1) {
            return this.mContext.getString(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_task : R$string.fq_receive_task_box);
        } else if (status != 2) {
            return status != 3 ? "" : this.mContext.getString(R$string.fq_please_wait);
        } else {
            return "x" + taskBoxEntity.getPropNumber();
        }
    }
}

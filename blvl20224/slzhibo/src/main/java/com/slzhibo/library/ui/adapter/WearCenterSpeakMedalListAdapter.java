package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class WearCenterSpeakMedalListAdapter extends BaseQuickAdapter<MedalEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3509a = -1;

    public WearCenterSpeakMedalListAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MedalEntity medalEntity) {
        baseViewHolder.getView(R$id.rl_root).setSelected(this.f3509a == baseViewHolder.getAdapterPosition());
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_achieve_wear_speak_medal), medalEntity.markUrl, R$drawable.fq_ic_placeholder_avatar);
        baseViewHolder.setText(R$id.tv_medal_desc, medalEntity.desc).setText(R$id.tv_medal_endTime, a(medalEntity));
    }

    public final String a(MedalEntity medalEntity) {
        return TextUtils.isEmpty(medalEntity.getEndTimeStr()) ? this.mContext.getString(R$string.fq_achieve_get_achieve_forever_valid) : this.mContext.getString(R$string.fq_achieve_wear_center_end_time_2, medalEntity.getEndTimeStr());
    }
}

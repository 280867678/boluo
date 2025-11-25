package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class UserAchieveAdapter extends BaseQuickAdapter<UserAchieveEntity, BaseViewHolder> {
    public UserAchieveAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, UserAchieveEntity userAchieveEntity) {
        baseViewHolder.setText(R$id.tv_name, userAchieveEntity.name).setText(R$id.iv_desc, a(userAchieveEntity.getTimes()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_img), userAchieveEntity.url);
    }

    public final String a(String str) {
        return TextUtils.isEmpty(str) ? "" : this.mContext.getString(R$string.fq_achieve_get_achieve_count, str);
    }
}

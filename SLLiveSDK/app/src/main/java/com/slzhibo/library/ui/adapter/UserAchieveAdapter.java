package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class UserAchieveAdapter extends BaseQuickAdapter<UserAchieveEntity, BaseViewHolder> {
    public UserAchieveAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserAchieveEntity userAchieveEntity) {
        baseViewHolder.setText(R.id.tv_name, userAchieveEntity.name).setText(R.id.iv_desc, getCountStr(userAchieveEntity.getTimes()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_img), userAchieveEntity.url);
    }

    private String getCountStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return this.mContext.getString(R.string.fq_achieve_get_achieve_count, str);
    }
}

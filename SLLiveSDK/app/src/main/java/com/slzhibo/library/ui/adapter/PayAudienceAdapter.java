package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;

import com.slzhibo.library.R;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class PayAudienceAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {
    public PayAudienceAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        baseViewHolder.setText(R.id.tv_nick_name, userEntity.name).setText(R.id.tv_watch_time, this.mContext.getString(R.string.fq_pay_watched_time, formatTime(userEntity.getLiveStaySeconds())));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), userEntity.avatar);
    }

    public String formatTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        long string2long = ((NumberUtils.string2long(str) * 1000) % 3600000) / 60000;
        if (string2long > 1) {
            return String.valueOf(string2long);
        }
        return this.mContext.getString(R.string.fq_live_time_minute, "≤1");
    }
}

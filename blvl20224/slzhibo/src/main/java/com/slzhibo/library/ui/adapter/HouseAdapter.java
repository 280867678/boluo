package com.slzhibo.library.ui.adapter;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class HouseAdapter extends BaseQuickAdapter<BannedEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3482a;

    public HouseAdapter(int i2, boolean z) {
        super(i2);
        this.f3482a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, BannedEntity bannedEntity) {
        baseViewHolder.setText(R$id.tv_nick_name, bannedEntity.name).setText(R$id.tv_banned, this.mContext.getString(bannedEntity.isHouseManager() ? R$string.fq_my_live_house_manager_cancel : R$string.fq_my_live_house_manager)).setText(R$id.tv_time, this.mContext.getString(R$string.fq_appointment_time, bannedEntity.createTime)).setText(R$id.tv_last_time, a(bannedEntity)).setVisible(R$id.tv_time, !this.f3482a).setVisible(R$id.tv_last_time, !this.f3482a).addOnClickListener(R$id.tv_banned).getView(R$id.tv_banned).setSelected(bannedEntity.isHouseManager());
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), bannedEntity.avatar);
        ((UserGradeView) baseViewHolder.getView(R$id.user_grade)).a(bannedEntity.expGrade);
    }

    public final Spanned a(BannedEntity bannedEntity) {
        return TextUtils.equals(bannedEntity.lastEnterTime, "不活跃") ? Html.fromHtml(this.mContext.getString(R$string.fq_last_join_live_time_2, bannedEntity.lastEnterTime)) : Html.fromHtml(this.mContext.getString(R$string.fq_last_join_live_time, bannedEntity.lastEnterTime));
    }
}

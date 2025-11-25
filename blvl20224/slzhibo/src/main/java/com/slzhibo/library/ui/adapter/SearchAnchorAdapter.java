package com.slzhibo.library.ui.adapter;

import android.support.v4.app.Fragment;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class SearchAnchorAdapter extends BaseQuickAdapter<AnchorEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public Fragment f3502a;

    /* renamed from: b  reason: collision with root package name */
    public String f3503b = "";

    public SearchAnchorAdapter(Fragment fragment, int i2) {
        super(i2);
        this.f3502a = fragment;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AnchorEntity anchorEntity) {
        baseViewHolder.setText(R$id.tv_attention_num, this.mContext.getString(R$string.fq_text_attention_num, AppUtils.formatTenThousandUnit(anchorEntity.followerCount))).setVisible(R$id.iv_live, AppUtils.isLiving(anchorEntity.isLiving)).addOnClickListener(R$id.tv_attention).getView(R$id.tv_attention).setSelected(anchorEntity.isAttention());
        ((UserNickNameGradeView) baseViewHolder.getView(R$id.user_name_grade_view)).a(b0.a(this.mContext, anchorEntity.nickname, this.f3503b, R$color.fq_colorPrimary), anchorEntity.sex, anchorEntity.expGrade, anchorEntity.nobilityType);
        GlideUtils.loadAvatar(this.f3502a, (ImageView) baseViewHolder.getView(R$id.iv_avatar), anchorEntity.avatar);
        GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_live));
    }

    public void a(String str) {
        this.f3503b = str;
    }
}

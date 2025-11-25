package com.slzhibo.library.ui.adapter;

import android.support.annotation.DrawableRes;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class UserAvatarListAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public b f3505a;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ UserEntity f3506b;

        public a(UserEntity userEntity) {
            this.f3506b = userEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (UserAvatarListAdapter.this.f3505a != null) {
                UserAvatarListAdapter.this.f3505a.a(this.f3506b);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(UserEntity userEntity);
    }

    public UserAvatarListAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        e.t.a.h.f.k.a0.c.a.a(baseViewHolder.itemView).c(500L, TimeUnit.MILLISECONDS).a((r<? super Object>) new a(userEntity));
        if (userEntity != null) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_user_avatar), userEntity.getAvatar());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.fq_year_guard_icon);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_badge);
            int i2 = 0;
            imageView.setVisibility(userEntity.getGuardType() > NumberUtils.string2int("0") ? 0 : 4);
            imageView.setImageResource(userEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
            if (!AppUtils.isNobilityUser(userEntity.getNobilityType())) {
                i2 = 4;
            }
            imageView2.setVisibility(i2);
            imageView2.setImageResource(a(userEntity.getNobilityType()));
        }
    }

    @DrawableRes
    public final int a(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_avatar_label_1;
            case 2:
                return R$drawable.fq_ic_nobility_avatar_label_2;
            case 3:
                return R$drawable.fq_ic_nobility_avatar_label_3;
            case 4:
                return R$drawable.fq_ic_nobility_avatar_label_4;
            case 5:
                return R$drawable.fq_ic_nobility_avatar_label_5;
            case 6:
                return R$drawable.fq_ic_nobility_avatar_label_6;
            case 7:
                return R$drawable.fq_ic_nobility_avatar_label_7;
            default:
                return R$drawable.fq_ic_nobility_avatar_label_1;
        }
    }

    public void a(b bVar) {
        this.f3505a = bVar;
    }
}

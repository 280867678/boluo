package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R$array;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class NobilityOpenOrderAdapter extends BaseQuickAdapter<NobilityEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3493a = -1;

    public NobilityOpenOrderAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, NobilityEntity nobilityEntity) {
        baseViewHolder.setText(R$id.tv_title, a(nobilityEntity)).setText(R$id.tv_desc, a(nobilityEntity.isRenew() ? nobilityEntity.getRenewPrice() : nobilityEntity.getOpenPrice())).setImageResource(R$id.iv_logo, AppUtils.getNobilityBadgeDrawableRes(NumberUtils.string2int(nobilityEntity.type))).getView(R$id.ll_item_layout).setSelected(this.f3493a == baseViewHolder.getAdapterPosition() - getHeaderLayoutCount());
    }

    public void a(int i2) {
        this.f3493a = i2;
        notifyDataSetChanged();
    }

    public final String a(String str) {
        return AppUtils.formatMoneyUnitStr(this.mContext, str, true);
    }

    public final String a(NobilityEntity nobilityEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_privilege_open_pay_tips);
        String[] stringArray2 = this.mContext.getResources().getStringArray(R$array.fq_nobility_privilege_renew_pay_tips);
        switch (NumberUtils.string2int(nobilityEntity.type)) {
            case 1:
                return nobilityEntity.isRenew() ? stringArray2[6] : stringArray[6];
            case 2:
                return nobilityEntity.isRenew() ? stringArray2[5] : stringArray[5];
            case 3:
                return nobilityEntity.isRenew() ? stringArray2[4] : stringArray[4];
            case 4:
                return nobilityEntity.isRenew() ? stringArray2[3] : stringArray[3];
            case 5:
                return nobilityEntity.isRenew() ? stringArray2[2] : stringArray[2];
            case 6:
                return nobilityEntity.isRenew() ? stringArray2[1] : stringArray[1];
            case 7:
                return nobilityEntity.isRenew() ? stringArray2[0] : stringArray[0];
            default:
                return "";
        }
    }
}

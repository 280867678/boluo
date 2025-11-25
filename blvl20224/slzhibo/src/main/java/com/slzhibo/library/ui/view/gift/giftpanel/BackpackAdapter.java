package com.slzhibo.library.ui.view.gift.giftpanel;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.ui.view.widget.marqueen.SimpleMarqueeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.picker.ImageSet;
import e.t.a.h.f.k.v.b;
import e.t.a.i.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BackpackAdapter extends BaseQuickAdapter<BackpackItemEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f4723a = -1;

    /* renamed from: b  reason: collision with root package name */
    public b<String> f4724b;

    public BackpackAdapter(@Nullable List<BackpackItemEntity> list) {
        super(R$layout.fq_item_grid_bag, list);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, BackpackItemEntity backpackItemEntity) {
        int i2 = 0;
        boolean z = this.f4723a == baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R$id.tv_item_title, backpackItemEntity.name).setText(R$id.tv_item_desc, c(backpackItemEntity)).setText(R$id.tv_count, a(backpackItemEntity.count)).setVisible(R$id.tv_item_title, !backpackItemEntity.isStayTuned).setVisible(R$id.tv_count, !backpackItemEntity.isStayTuned).setVisible(R$id.iv_item_logo, true ^ backpackItemEntity.isStayTuned).setVisible(R$id.iv_lock_icon, false).getView(R$id.ll_item_layout).setSelected(z);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_item_logo);
        if (!backpackItemEntity.isStayTuned) {
            GlideUtils.loadImage(this.mContext, imageView, backpackItemEntity.coverUrl, R$drawable.fq_ic_gift_default);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_item_desc);
        SimpleMarqueeView simpleMarqueeView = (SimpleMarqueeView) baseViewHolder.getView(R$id.marqueeView);
        if (backpackItemEntity.isNobilityTrumpetBoolean()) {
            baseViewHolder.setText(R$id.tv_item_title, this.mContext.getString(R$string.fq_trumpet_tip));
            imageView.setImageResource(R$drawable.fq_img_trumpet);
            baseViewHolder.setVisible(R$id.iv_lock_icon, backpackItemEntity.isFreeze());
            textView.setVisibility(4);
            simpleMarqueeView.setVisibility(4);
        } else if (!z) {
            simpleMarqueeView.setVisibility(4);
            if (simpleMarqueeView.isFlipping()) {
                simpleMarqueeView.stopFlipping();
            }
            if (backpackItemEntity.isStayTuned) {
                i2 = 4;
            }
            textView.setVisibility(i2);
        } else if (TextUtils.equals(backpackItemEntity.remainTime, ImageSet.ID_ALL_MEDIA)) {
            textView.setVisibility(0);
            simpleMarqueeView.setVisibility(4);
            if (simpleMarqueeView.isFlipping()) {
                simpleMarqueeView.stopFlipping();
            }
        } else {
            textView.setVisibility(4);
            if (backpackItemEntity.isStayTuned) {
                i2 = 4;
            }
            simpleMarqueeView.setVisibility(i2);
            this.f4724b = new b<>(this.mContext);
            this.f4724b.a((List) (backpackItemEntity.isPropFragmentBoolean() ? b(backpackItemEntity) : a(backpackItemEntity)));
            simpleMarqueeView.setMarqueeFactory(this.f4724b);
            simpleMarqueeView.startFlipping();
        }
    }

    public void b(int i2) {
        this.f4723a = i2;
        notifyDataSetChanged();
    }

    public final String c(BackpackItemEntity backpackItemEntity) {
        if (!TextUtils.equals(backpackItemEntity.remainTime, ImageSet.ID_ALL_MEDIA)) {
            return i.a(NumberUtils.string2long(backpackItemEntity.remainTime));
        }
        String str = backpackItemEntity.exp;
        return str != null ? this.mContext.getString(R$string.fq_props_add_exp, str) : "";
    }

    public final List<String> b(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i.a(NumberUtils.string2long(backpackItemEntity.remainTime)));
        arrayList.add(backpackItemEntity.count + "/50");
        return arrayList;
    }

    public void a() {
        View viewByPosition;
        if (a(this.f4723a) && (viewByPosition = getViewByPosition(this.f4723a, R$id.ll_item_layout)) != null) {
            viewByPosition.setSelected(false);
        }
    }

    public final List<String> a(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c(backpackItemEntity));
        String str = backpackItemEntity.exp;
        if (str != null) {
            arrayList.add(this.mContext.getString(R$string.fq_props_add_exp, str));
        }
        return arrayList;
    }

    public final String a(String str) {
        return NumberUtils.string2int(str) > 99 ? "99+" : str;
    }

    public final boolean a(int i2) {
        return i2 >= 0 && i2 < getData().size();
    }
}

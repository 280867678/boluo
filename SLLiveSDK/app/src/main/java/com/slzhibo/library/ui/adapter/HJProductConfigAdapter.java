package com.slzhibo.library.ui.adapter;

import android.annotation.SuppressLint;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R.color;
import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R;
import com.slzhibo.library.R.string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

public class HJProductConfigAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    private boolean isEdit;
    private List<HJProductEntity> selectedProductList = new ArrayList();

    public HJProductConfigAdapter(int i, boolean z) {
        super(i);
        this.isEdit = z;
    }

    /* access modifiers changed from: protected */
    @SuppressLint("WrongConstant")
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        int i = 0;
        baseViewHolder.setText(R.id.tv_product_name, hJProductEntity.formatProductNameStr()).setText(R.id.tv_price, AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false)).setGone(R.id.tv_rebate, hJProductEntity.isPromotionFlag()).setVisible(R.id.tv_promotion, hJProductEntity.isPromotionFlag()).setVisible(R.id.iv_more, !this.isEdit).setGone(R.id.iv_sort_choose, this.isEdit).addOnClickListener(R.id.iv_sort_choose).addOnClickListener(R.id.iv_more);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_rebate_price);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_product_status);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tag);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sort_choose);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(17);
        textView.setText(AppUtils.formatMoneyUnitStr(this.mContext, hJProductEntity.getOriginalPrice(), false));
        textView.setVisibility(hJProductEntity.isPromotionFlag() ? View.VISIBLE : View.INVISIBLE);
        imageView.setSelected(isSelectProduct(hJProductEntity));
        textView2.setText(getActionText(hJProductEntity));
        textView2.setTextColor(ContextCompat.getColor(this.mContext, getActionTextColor(hJProductEntity)));
        GlideUtils.loadRoundCornersImage(this.mContext, imageView2, hJProductEntity.image, 6, R.drawable.fq_ic_hj_cover_default);
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i = 4;
        }
        textView3.setVisibility(i);
        textView3.setText(hJProductEntity.tag);
    }

    public void addSelectProduct(HJProductEntity hJProductEntity) {
        if (this.selectedProductList == null) {
            this.selectedProductList = new ArrayList();
        }
        if (this.selectedProductList.contains(hJProductEntity)) {
            this.selectedProductList.remove(hJProductEntity);
        } else {
            this.selectedProductList.add(hJProductEntity);
        }
        notifyDataSetChanged();
    }

    public boolean isSelectProduct(HJProductEntity hJProductEntity) {
        return this.selectedProductList.contains(hJProductEntity);
    }

    public int getSelectProductNum() {
        return this.selectedProductList.size();
    }

    public void clearSelectProductList() {
        this.selectedProductList.clear();
    }

    public List<HJProductEntity> getSelectedProductList() {
        return this.selectedProductList;
    }

    public void switchAllSelectProductList(boolean z) {
        if (z) {
            this.selectedProductList = new ArrayList(getData());
            notifyDataSetChanged();
            return;
        }
        clearSelectProductList();
        notifyDataSetChanged();
    }

    public List<String> getSelectProductIDList() {
        ArrayList arrayList = new ArrayList();
        for (HJProductEntity hJProductEntity : this.selectedProductList) {
            arrayList.add(hJProductEntity.id);
        }
        return arrayList;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
        notifyDataSetChanged();
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    private String getActionText(HJProductEntity hJProductEntity) {
        if (hJProductEntity.isForbiddenFlag()) {
            return this.mContext.getString(R.string.fq_hj_shelf_status_freeze);
        }
        return this.mContext.getString(hJProductEntity.isPutAwayFlag() ? R.string.fq_hj_shelf_status_up : R.string.fq_hj_shelf_status_down);
    }

    @ColorRes
    private int getActionTextColor(HJProductEntity hJProductEntity) {
        return hJProductEntity.isPutAwayFlag() ? R.color.fq_hj_status_green : R.color.fq_hj_status_yellow;
    }
}

package com.slzhibo.library.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.view.widget.progress.FqHjProgress;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.List;

public class HJProductContentAdapter extends BaseQuickAdapter<HJProductContentEntity, BaseViewHolder> {
    private int isAllSelect = 0;
    private boolean isEdit;
    private List<HJProductContentEntity> selectEntityList;

    public HJProductContentAdapter(int i) {
        super(i);
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductContentEntity hJProductContentEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_product_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_upload_img);
        if (!this.isEdit) {
            if (!hJProductContentEntity.isUploadBtn) {
                imageView2.setVisibility(View.INVISIBLE);
                imageView.setVisibility(View.VISIBLE);
                baseViewHolder.setBackgroundRes(R.id.root, R.drawable.fq_hj_selector_product_content_bg).setVisible(R.id.iv_del, true).setVisible(R.id.view_overlay, false).setVisible(R.id.tv_index, false);
                baseViewHolder.addOnClickListener(R.id.iv_del);
                FqHjProgress fqHjProgress = (FqHjProgress) baseViewHolder.getView(R.id.upload_progress);
                TextView textView = (TextView) baseViewHolder.getView(R.id.tv_upload_tip);
                textView.setBackground(null);
                fqHjProgress.setProgress((float) ((int) hJProductContentEntity.progress));
                String valueOf = String.valueOf((int) hJProductContentEntity.progress);
                switch (hJProductContentEntity.getUploadStatus()) {
                    case 2:
                    case 3:
                    case 6:
                        baseViewHolder.setVisible(R.id.view_overlay, true);
                        fqHjProgress.setVisibility(View.VISIBLE);
                        textView.setVisibility(View.VISIBLE);
                        textView.setText(this.mContext.getString(R.string.fq_hj_uploading, valueOf));
                        break;
                    case 4:
                    case 7:
                        baseViewHolder.setVisible(R.id.view_overlay, true);
                        fqHjProgress.setVisibility(View.VISIBLE);
                        textView.setVisibility(View.VISIBLE);
                        fqHjProgress.setPause();
                        textView.setText(this.mContext.getString(R.string.fq_hj_upload_pause, valueOf));
                        break;
                    case 5:
                    case 8:
                        fqHjProgress.setVisibility(View.VISIBLE);
                        textView.setVisibility(View.VISIBLE);
                        baseViewHolder.setVisible(R.id.view_overlay, true);
                        fqHjProgress.setFail();
                        textView.setText(this.mContext.getString(R.string.fq_hj_upload_fail, valueOf));
                        break;
                    case 9:
                    case 12:
                        fqHjProgress.setSuc();
                        fqHjProgress.setVisibility(View.VISIBLE);
                        textView.setVisibility(View.VISIBLE);
                        textView.setText(this.mContext.getString(R.string.fq_hj_upload_suc));
                        textView.setBackgroundResource(R.drawable.fq_hj_shape_overlay_product_content_bg);
                        break;
                    case 10:
                    case 13:
                        fqHjProgress.setVisibility(View.VISIBLE);
                        textView.setVisibility(View.VISIBLE);
                        fqHjProgress.setProgress(100.0f);
                        fqHjProgress.setTranscodeFail();
                        textView.setText(this.mContext.getString(R.string.fq_hj_upload_trans_fail));
                        textView.setBackgroundResource(R.drawable.fq_hj_shape_overlay_product_content_bg);
                        break;
                    case 11:
                        fqHjProgress.setVisibility(View.GONE);
                        textView.setVisibility(View.GONE);
                        baseViewHolder.setVisible(R.id.view_overlay, false);
                        break;
                }
            } else {
                baseViewHolder.setBackgroundRes(R.id.root, R.drawable.fq_hj_upload_bg).setVisible(R.id.view_overlay, false).setVisible(R.id.tv_index, false).setVisible(R.id.iv_del, false).setVisible(R.id.tv_upload_tip, false).setVisible(R.id.upload_progress, false);
                imageView2.setVisibility(View.VISIBLE);
                imageView.setVisibility(View.INVISIBLE);
                return;
            }
        } else {
            baseViewHolder.setBackgroundRes(R.id.root, R.drawable.fq_hj_selector_product_content_bg).setVisible(R.id.upload_progress, false).setVisible(R.id.tv_upload_tip, false);
            int i = this.isAllSelect;
            if (i == 1) {
                hJProductContentEntity.selectStatus = 1;
                hJProductContentEntity.index = baseViewHolder.getAdapterPosition() + 1;
            } else if (i == 0) {
                List<HJProductContentEntity> list = this.selectEntityList;
                if (list != null && list.contains(hJProductContentEntity)) {
                    hJProductContentEntity.index = this.selectEntityList.indexOf(hJProductContentEntity) + 1;
                }
            } else if (i == 2) {
                hJProductContentEntity.selectStatus = 0;
                hJProductContentEntity.index = 0;
            }
            baseViewHolder.setVisible(R.id.iv_del, false).setVisible(R.id.view_overlay, hJProductContentEntity.isSelect()).setVisible(R.id.tv_index, true).setText(R.id.tv_index, hJProductContentEntity.isSelect() ? String.valueOf(hJProductContentEntity.index) : "");
            baseViewHolder.getView(R.id.tv_index).setSelected(hJProductContentEntity.isSelect());
            imageView2.setVisibility(View.INVISIBLE);
            imageView.setVisibility(View.VISIBLE);
        }
        if (imageView.getVisibility() != View.VISIBLE) {
            return;
        }
        if (TextUtils.isEmpty(hJProductContentEntity.imgUrl)) {
            GlideUtils.loadLocalImage(this.mContext, imageView, hJProductContentEntity.getUri() != null ? hJProductContentEntity.getUri() : hJProductContentEntity.path, 6, R.drawable.fq_ic_hj_cover_default_big);
        } else {
            GlideUtils.loadRoundCornersImage(this.mContext, imageView, hJProductContentEntity.imgUrl, 6, R.drawable.fq_ic_hj_cover_default, RoundedCornersTransformation.CornerType.ALL, true);
        }
    }

    public void setSelectStatus(int i) {
        this.isAllSelect = i;
    }

    public void setSelectList(List<HJProductContentEntity> list) {
        this.selectEntityList = list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000e  */
    public boolean hasUploadStatus() {
        for (HJProductContentEntity hJProductContentEntity : getData()) {
            if (hJProductContentEntity.isPreUpLoadingBoolean() || hJProductContentEntity.isPreUpLoadPauseBoolean() || hJProductContentEntity.isS3UpLoadingBoolean() || hJProductContentEntity.isS3UpLoadPauseBoolean()) {
                return true;
            }
//            while (r0.hasNext()) {
//            }
        }
        return false;
    }
}

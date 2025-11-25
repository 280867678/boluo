package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseItemDraggableAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* loaded from: classes10.dex */
public class HJProductVideoSelectDragAdapter extends BaseItemDraggableAdapter<HJProductContentEntity, BaseViewHolder> {
    private boolean isImgUploadMode;

    public HJProductVideoSelectDragAdapter(int i, List<HJProductContentEntity> list, boolean z) {
        super(i, list);
        this.isImgUploadMode = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductContentEntity hJProductContentEntity) {
        GlideUtils.loadLocalImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_product_img), hJProductContentEntity.getUri() != null ? hJProductContentEntity.getUri() : hJProductContentEntity.path, 6, R.drawable.fq_ic_hj_cover_default_big);
        baseViewHolder.setText(R.id.tv_time, hJProductContentEntity.getDurationStr()).setVisible(R.id.tv_time, !this.isImgUploadMode);
        baseViewHolder.addOnClickListener(R.id.iv_del);
    }
}

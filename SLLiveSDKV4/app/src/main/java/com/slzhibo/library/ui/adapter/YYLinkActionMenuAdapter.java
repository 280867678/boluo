package com.slzhibo.library.ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes3.dex */
public class YYLinkActionMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public YYLinkActionMenuAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle);
    }
}

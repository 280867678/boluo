package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class HJProductActionMenuDialog extends BaseBottomDialogFragment {
    private YYLinkActionMenuAdapter actionMenuAdapter;
    private OnHJProductCallback callback;
    private HJProductEntity productEntity;
    private RecyclerView recyclerView;

    public static HJProductActionMenuDialog newInstance(HJProductEntity hJProductEntity, OnHJProductCallback onHJProductCallback) {
        Bundle bundle = new Bundle();
        HJProductActionMenuDialog hJProductActionMenuDialog = new HJProductActionMenuDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductActionMenuDialog.setArguments(bundle);
        hJProductActionMenuDialog.setCallback(onHJProductCallback);
        return hJProductActionMenuDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.productEntity = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    protected int getLayoutRes() {
        return R$layout.fq_hj_dialog_action_menu;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    protected void initView(View view) {
        this.recyclerView = (RecyclerView) view.findViewById(R$id.rv_operate);
        initActionMenuAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HJProductActionMenuDialog.this.dismiss();
            }
        });
        this.actionMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null && HJProductActionMenuDialog.this.callback != null) {
                    HJProductActionMenuDialog.this.callback.onProductOperationListener(menuEntity.getMenuType());
                    HJProductActionMenuDialog.this.dismiss();
                }
            }
        });
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.actionMenuAdapter.setNewData(getMenuEntityList());
    }

    public void setCallback(OnHJProductCallback onHJProductCallback) {
        this.callback = onHJProductCallback;
    }

    private void initActionMenuAdapter() {
        this.actionMenuAdapter = new YYLinkActionMenuAdapter(R$layout.fq_item_actionsheet_text);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.actionMenuAdapter.bindToRecyclerView(this.recyclerView);
        this.recyclerView.setAdapter(this.actionMenuAdapter);
    }

    private List<MenuEntity> getMenuEntityList() {
        int i;
        String[] stringArray = getResources().getStringArray(R$array.fq_hj_product_action_menu);
        ArrayList arrayList = new ArrayList();
        String str = stringArray[0];
        HJProductEntity hJProductEntity = this.productEntity;
        if (hJProductEntity == null || !hJProductEntity.isPutAwayFlag()) {
            i = 1;
        } else {
            str = this.mContext.getString(R$string.fq_hj_product_shelf_down);
            i = 2;
        }
        arrayList.add(getMenuEntity(str, i));
        arrayList.add(getMenuEntity(stringArray[1], 8));
        arrayList.add(getMenuEntity(stringArray[2], 3));
        return arrayList;
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }
}

package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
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

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_hj_dialog_action_menu;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.recyclerView = (RecyclerView) view.findViewById(R.id.rv_operate);
        initActionMenuAdapter();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.AnonymousClass1 */

            public void onClick(View view) {
                HJProductActionMenuDialog.this.dismiss();
            }
        });
        this.actionMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null && HJProductActionMenuDialog.this.callback != null) {
                    HJProductActionMenuDialog.this.callback.onProductOperationListener(menuEntity.getMenuType());
                    HJProductActionMenuDialog.this.dismiss();
                }
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        this.actionMenuAdapter.setNewData(getMenuEntityList());
    }

    public void setCallback(OnHJProductCallback onHJProductCallback) {
        this.callback = onHJProductCallback;
    }

    private void initActionMenuAdapter() {
        this.actionMenuAdapter = new YYLinkActionMenuAdapter(R.layout.fq_item_actionsheet_text);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.actionMenuAdapter.bindToRecyclerView(this.recyclerView);
        this.recyclerView.setAdapter(this.actionMenuAdapter);
    }

    private List<MenuEntity> getMenuEntityList() {
        int i;
        String[] stringArray = getResources().getStringArray(R.array.fq_hj_product_action_menu);
        ArrayList arrayList = new ArrayList();
        String str = stringArray[0];
        HJProductEntity hJProductEntity = this.productEntity;
        if (hJProductEntity == null || !hJProductEntity.isPutAwayFlag()) {
            i = 1;
        } else {
            str = this.mContext.getString(R.string.fq_hj_product_shelf_down);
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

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
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductActionMenuDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView f4184f;

    /* renamed from: g  reason: collision with root package name */
    public YYLinkActionMenuAdapter f4185g;

    /* renamed from: h  reason: collision with root package name */
    public d f4186h;

    /* renamed from: i  reason: collision with root package name */
    public HJProductEntity f4187i;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductActionMenuDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
            if (menuEntity != null && HJProductActionMenuDialog.this.f4186h != null) {
                HJProductActionMenuDialog.this.f4186h.a(menuEntity.getMenuType());
                HJProductActionMenuDialog.this.dismiss();
            }
        }
    }

    public final MenuEntity b(String str, int i2) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i2;
        return menuEntity;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4187i = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_hj_dialog_action_menu;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new a());
        this.f4185g.setOnItemClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4184f = (RecyclerView) view.findViewById(R$id.rv_operate);
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f4185g.setNewData(r());
    }

    public final List<MenuEntity> r() {
        int i2;
        String[] stringArray = getResources().getStringArray(R$array.fq_hj_product_action_menu);
        ArrayList arrayList = new ArrayList();
        String str = stringArray[0];
        HJProductEntity hJProductEntity = this.f4187i;
        if (hJProductEntity == null || !hJProductEntity.isPutAwayFlag()) {
            i2 = 1;
        } else {
            str = this.mContext.getString(R$string.fq_hj_product_shelf_down);
            i2 = 2;
        }
        arrayList.add(b(str, i2));
        arrayList.add(b(stringArray[1], 8));
        arrayList.add(b(stringArray[2], 3));
        return arrayList;
    }

    public final void t() {
        this.f4185g = new YYLinkActionMenuAdapter(R$layout.fq_item_actionsheet_text);
        this.f4184f.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4184f.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f4185g.bindToRecyclerView(this.f4184f);
        this.f4184f.setAdapter(this.f4185g);
    }

    public static HJProductActionMenuDialog a(HJProductEntity hJProductEntity, d dVar) {
        Bundle bundle = new Bundle();
        HJProductActionMenuDialog hJProductActionMenuDialog = new HJProductActionMenuDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductActionMenuDialog.setArguments(bundle);
        hJProductActionMenuDialog.a(dVar);
        return hJProductActionMenuDialog;
    }

    public void a(d dVar) {
        this.f4186h = dVar;
    }
}

package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenOrderActivity;
import com.slzhibo.library.ui.adapter.NobilityOpenAdapter;
import com.slzhibo.library.ui.fragment.NobilityOpenFragment;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenGrid;
import com.slzhibo.library.ui.view.headview.NobilityOpenHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.e.a;
import e.t.a.f.n;
import e.t.a.h.c.l1;
import e.t.a.i.k;
import e.t.a.i.v;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NobilityOpenFragment extends BaseFragment {

    /* renamed from: b  reason: collision with root package name */
    public TextView f3586b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3587c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3588d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3589e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f3590f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f3591g;

    /* renamed from: h  reason: collision with root package name */
    public NobilityOpenAdapter f3592h;

    /* renamed from: i  reason: collision with root package name */
    public NobilityOpenHeadView f3593i;
    public NobilityEntity j;
    public int k = -1;
    public LoadingDialog l;

    @Override // com.slzhibo.library.base.BaseFragment
    public a createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.j = (NobilityEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        NobilityEntity nobilityEntity = this.j;
        this.k = nobilityEntity != null ? NumberUtils.string2int(nobilityEntity.type) : 0;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_nobility_open;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        v.a().a(this.f3589e, 500, new v.c() { // from class: e.t.a.h.c.h0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                NobilityOpenFragment.this.a(obj);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3586b = (TextView) view.findViewById(R$id.tv_first_open);
        this.f3587c = (TextView) view.findViewById(R$id.tv_renewal_fee);
        this.f3589e = (TextView) view.findViewById(R$id.tv_open);
        this.f3588d = (TextView) view.findViewById(R$id.tv_tips);
        this.f3590f = (LinearLayout) view.findViewById(R$id.ll_open_bg);
        this.f3591g = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.l = new LoadingDialog(this.mContext, getString(R$string.fq_nobility_open_loading_tips));
        this.f3589e.setEnabled(AppUtils.isEnableNobility());
        v();
        NobilityEntity nobilityEntity = this.j;
        if (nobilityEntity != null) {
            this.f3586b.setText(Html.fromHtml(getString(R$string.fq_nobility_open_first_tips, a(nobilityEntity.getOpenPrice()), AppUtils.formatDisplayPrice(this.j.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            this.f3587c.setText(Html.fromHtml(getString(R$string.fq_nobility_open_fee_tips, a(this.j.getRenewPrice()), AppUtils.formatDisplayPrice(this.j.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            int i2 = 4;
            this.f3588d.setVisibility(this.j.isBanBuy() ? 0 : 4);
            LinearLayout linearLayout = this.f3590f;
            if (!this.j.isBanBuy()) {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            if (!this.j.isBanBuy()) {
                this.f3589e.setText(this.j.isRenew() ? R$string.fq_nobility_renewal_fee : R$string.fq_btn_open);
            }
        }
    }

    public final void q() {
        LoadingDialog loadingDialog = this.l;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.l.dismiss();
        }
    }

    public final String[] r() {
        switch (this.k) {
            case 1:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_1);
            case 2:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_2);
            case 3:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_3);
            case 4:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_4);
            case 5:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_5);
            case 6:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_6);
            case 7:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_7);
            default:
                return getResources().getStringArray(R$array.fq_nobility_privilege_open_tips_desc_1);
        }
    }

    public final List<MenuEntity> t() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {R$drawable.fq_ic_nobility_privilege_label_2, R$drawable.fq_ic_nobility_privilege_label_5, R$drawable.fq_ic_nobility_privilege_label_4, R$drawable.fq_ic_nobility_privilege_label_3, R$drawable.fq_ic_nobility_privilege_label_1, R$drawable.fq_ic_nobility_privilege_label_6, R$drawable.fq_ic_nobility_privilege_label_7, R$drawable.fq_ic_nobility_privilege_label_8, R$drawable.fq_ic_nobility_privilege_label_12, R$drawable.fq_ic_nobility_stealth_in_list, R$drawable.fq_ic_nobility_privilege_label_11, R$drawable.fq_ic_nobility_privilege_label_10, R$drawable.fq_ic_nobility_privilege_label_9, R$drawable.fq_ic_nobility_privilege_label_14};
        String[] r = r();
        String[] stringArray = getResources().getStringArray(R$array.fq_nobility_privilege_open_tips);
        for (int i2 = 0; i2 < r.length; i2++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i2];
            menuEntity.menuDesc = r[i2];
            menuEntity.menuIcon = iArr[i2];
            if (this.k == 1 && i2 >= 5) {
                menuEntity.isSelected = true;
            }
            if (this.k == 2 && i2 >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.k == 3 && i2 >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.k == 4 && i2 >= 8) {
                menuEntity.isSelected = true;
            }
            if (this.k == 5 && i2 >= 9) {
                menuEntity.isSelected = true;
            }
            if (this.k == 6 && i2 >= 10) {
                menuEntity.isSelected = true;
            }
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    public final void v() {
        this.f3593i = new NobilityOpenHeadView(this.mContext);
        this.f3592h = new NobilityOpenAdapter(R$layout.fq_item_grid_nobility_open);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        this.f3591g.addItemDecoration(new RVDividerNobilityOpenGrid(getContext(), R$color.fq_colorWhite));
        this.f3591g.setLayoutManager(gridLayoutManager);
        this.f3591g.setAdapter(this.f3592h);
        this.f3592h.bindToRecyclerView(this.f3591g);
        this.f3592h.addHeaderView(this.f3593i);
        this.f3592h.setNewData(t());
        this.f3593i.c(this.k);
    }

    public final void w() {
        Intent intent = new Intent(this.mContext, NobilityOpenOrderActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, this.j);
        startActivity(intent);
    }

    public static NobilityOpenFragment a(NobilityEntity nobilityEntity) {
        Bundle bundle = new Bundle();
        NobilityOpenFragment nobilityOpenFragment = new NobilityOpenFragment();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, nobilityEntity);
        nobilityOpenFragment.setArguments(bundle);
        return nobilityOpenFragment;
    }

    public /* synthetic */ void a(Object obj) {
        if (!AppUtils.isCanShowOpenNobilityAnim(this.k)) {
            w();
        } else if (!k.j(n.b().b(this.k))) {
            n.b().a(this.k, this.l, new l1(this));
        } else {
            w();
        }
    }

    public final String a(String str) {
        return AppUtils.formatMoneyUnitStr(this.mContext, str, false);
    }
}

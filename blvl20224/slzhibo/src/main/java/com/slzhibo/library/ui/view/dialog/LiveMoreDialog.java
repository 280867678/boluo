package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import e.t.a.h.f.a.v1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveMoreDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f4265f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4266g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4267h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f4268i;
    public v1 j;
    public a k;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i2, MenuEntity menuEntity);
    }

    public static LiveMoreDialog a(boolean z, boolean z2, boolean z3, a aVar) {
        Bundle bundle = new Bundle();
        LiveMoreDialog liveMoreDialog = new LiveMoreDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ITEM, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        liveMoreDialog.setOnItemClickListener(aVar);
        liveMoreDialog.setArguments(bundle);
        return liveMoreDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.l = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.m = bundle.getBoolean(ConstantUtils.RESULT_ITEM, false);
        this.n = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_game_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4265f = (ViewPager) view.findViewById(R$id.view_pager);
        this.f4266g = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f4267h = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f4268i = (LinearLayout) view.findViewById(R$id.ll_dot_bg);
        a(2);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        v1 v1Var = this.j;
        if (v1Var == null) {
            this.j = new v1(this.mContext, this.f4265f, this.f4268i, r());
            a aVar = this.k;
            if (aVar != null) {
                this.j.setOnItemClickListener(aVar);
                return;
            }
            return;
        }
        v1Var.a(r());
    }

    public final List<MenuEntity> r() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_live_more_menu);
        int[] iArr = {R$drawable.fq_ic_live_more_translate_def, R$drawable.fq_ic_live_more_msg, R$drawable.fq_ic_qm_menu, R$drawable.fq_ic_yy_link_more_connect, R$drawable.fq_ic_hj_shelf, R$drawable.fq_ic_ly_bluetooth};
        int[] iArr2 = {273, 274, 275, 276, 277, 278};
        if (SysConfigInfoManager.getInstance().isEnableTranslation()) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[0];
            menuEntity.menuIcon = iArr[0];
            menuEntity.menuType = iArr2[0];
            menuEntity.isSelected = this.l;
            arrayList.add(menuEntity);
        }
        if (AppUtils.isEnablePrivateMsg()) {
            MenuEntity menuEntity2 = new MenuEntity();
            menuEntity2.menuTitle = stringArray[1];
            menuEntity2.menuIcon = iArr[1];
            menuEntity2.menuType = iArr2[1];
            menuEntity2.isSelected = false;
            arrayList.add(menuEntity2);
        }
        if (AppUtils.isEnableQMInteract()) {
            MenuEntity menuEntity3 = new MenuEntity();
            menuEntity3.menuTitle = stringArray[2];
            menuEntity3.menuIcon = iArr[2];
            menuEntity3.menuType = iArr2[2];
            menuEntity3.isSelected = false;
            arrayList.add(menuEntity3);
        }
        if (AppUtils.isEnableYYLink() && this.m) {
            MenuEntity menuEntity4 = new MenuEntity();
            menuEntity4.menuTitle = stringArray[3];
            menuEntity4.menuIcon = iArr[3];
            menuEntity4.menuType = iArr2[3];
            menuEntity4.isSelected = false;
            arrayList.add(menuEntity4);
        }
        if (this.n) {
            MenuEntity menuEntity5 = new MenuEntity();
            menuEntity5.menuTitle = stringArray[4];
            menuEntity5.menuIcon = iArr[4];
            menuEntity5.menuType = iArr2[4];
            menuEntity5.isSelected = false;
            arrayList.add(menuEntity5);
        }
        if (SysConfigInfoManager.getInstance().isEnableBluetooth()) {
            MenuEntity menuEntity6 = new MenuEntity();
            menuEntity6.menuTitle = stringArray[5];
            menuEntity6.menuIcon = iArr[5];
            menuEntity6.menuType = iArr2[5];
            menuEntity6.isSelected = false;
            arrayList.add(menuEntity6);
        }
        return arrayList;
    }

    public void setOnItemClickListener(a aVar) {
        this.k = aVar;
    }

    public void t() {
        v1 v1Var = this.j;
        if (v1Var != null) {
            v1Var.b();
        }
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f4266g.setVisibility(i2 == 1 ? 0 : 4);
        this.f4267h.setVisibility(i2 == 3 ? 0 : 4);
        ViewPager viewPager = this.f4265f;
        if (i2 != 2) {
            i3 = 4;
        }
        viewPager.setVisibility(i3);
    }
}

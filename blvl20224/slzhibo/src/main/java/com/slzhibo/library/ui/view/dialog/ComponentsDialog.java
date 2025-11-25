package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.f.a.s1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ComponentsDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f4111f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4112g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4113h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f4114i;
    public s1 j;
    public b k;
    public boolean l = false;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ComponentsDialog.this.t();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i2, ComponentsEntity componentsEntity);
    }

    public final List<ComponentsEntity> b(List<ComponentsEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (ComponentsEntity componentsEntity : list) {
                if (componentsEntity.isCacheLotteryComponents()) {
                    componentsEntity.name = this.mContext.getString(R$string.fq_lottery_menu);
                }
                arrayList.add(componentsEntity);
            }
        }
        return arrayList;
    }

    public final void f(List<ComponentsEntity> list) {
        if (list == null || list.isEmpty()) {
            list = b(null);
        }
        s1 s1Var = this.j;
        if (s1Var == null) {
            this.j = new s1(this.mContext, this.f4111f, this.f4114i, list);
            b bVar = this.k;
            if (bVar != null) {
                this.j.setOnItemClickListener(bVar);
                return;
            }
            return;
        }
        s1Var.a(list);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.l = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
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
        this.f4113h.setOnClickListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4111f = (ViewPager) view.findViewById(R$id.view_pager);
        this.f4112g = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f4113h = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f4114i = (LinearLayout) view.findViewById(R$id.ll_dot_bg);
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        s1 s1Var = this.j;
        if (s1Var != null) {
            s1Var.a(this.l);
        }
    }

    public final void r() {
        List<ComponentsEntity> localCacheComponentsList = CacheUtils.getLocalCacheComponentsList();
        a(2);
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            f(b(null));
        } else {
            f(b(localCacheComponentsList));
        }
    }

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }

    public final void t() {
        r();
    }

    public static ComponentsDialog a(boolean z, b bVar) {
        Bundle bundle = new Bundle();
        ComponentsDialog componentsDialog = new ComponentsDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        componentsDialog.setOnItemClickListener(bVar);
        componentsDialog.setArguments(bundle);
        return componentsDialog;
    }

    public final void a(int i2) {
        int i3 = 0;
        this.f4112g.setVisibility(i2 == 1 ? 0 : 4);
        this.f4113h.setVisibility(i2 == 3 ? 0 : 4);
        ViewPager viewPager = this.f4111f;
        if (i2 != 2) {
            i3 = 4;
        }
        viewPager.setVisibility(i3);
    }
}

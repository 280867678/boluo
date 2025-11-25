package com.slzhibo.library.ui.activity.noble;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.ui.adapter.NobilityPrivilegeAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.b.a.b.d;
import e.t.a.h.e.s0;
import e.t.a.h.f.g.m0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NobilityPrivilegeActivity extends BaseActivity<s0> implements m0 {
    public LinearLayout n;
    public BGATitleBar o;
    public RecyclerView p;
    public NobilityPrivilegeHeadView q;
    public NobilityPrivilegeAdapter r;
    public int s = -1;
    public int t;

    /* loaded from: classes2.dex */
    public class a implements BGATitleBar.e {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void a() {
            NobilityPrivilegeActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void c() {
            Intent intent = new Intent(NobilityPrivilegeActivity.this.f3100c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_NOBLE_DESC);
            intent.putExtra("title", NobilityPrivilegeActivity.this.getString(R$string.fq_nobility_desc_faq));
            NobilityPrivilegeActivity.this.startActivity(intent);
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void d() {
        }
    }

    /* loaded from: classes2.dex */
    public class b extends RecyclerView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        public int f3388a = 0;

        public b() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            this.f3388a += i3;
            if (this.f3388a < 0) {
                this.f3388a = 0;
            }
            if (this.f3388a < NobilityPrivilegeActivity.this.t) {
                NobilityPrivilegeActivity.this.n.setBackgroundColor(Color.argb((int) ((this.f3388a / NobilityPrivilegeActivity.this.t) * 255.0f), 255, 255, 255));
                NobilityPrivilegeActivity.this.o.c(R$drawable.fq_ic_title_back_white);
                NobilityPrivilegeActivity.this.o.e(R$drawable.fq_ic_my_live_car_help_white);
                NobilityPrivilegeActivity.this.o.d("");
                NobilityPrivilegeActivity.this.f3102e.statusBarDarkFont(false).init();
                return;
            }
            NobilityPrivilegeActivity.this.n.setBackgroundColor(Color.argb(255, 255, 255, 255));
            NobilityPrivilegeActivity.this.o.c(R$drawable.fq_ic_title_back);
            NobilityPrivilegeActivity.this.o.e(R$drawable.fq_ic_my_live_car_help);
            NobilityPrivilegeActivity.this.o.d(NobilityPrivilegeActivity.this.getString(R$string.fq_nobility_my));
            NobilityPrivilegeActivity.this.f3102e.statusBarDarkFont(true).init();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
            if (menuEntity != null) {
                Intent intent = new Intent(NobilityPrivilegeActivity.this.f3100c, WebViewActivity.class);
                intent.putExtra("url", NobilityPrivilegeActivity.this.k(i2));
                intent.putExtra("title", menuEntity.menuTitle);
                NobilityPrivilegeActivity.this.f3100c.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_privilege;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.statusBarDarkFont(false).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.d.g
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                NobilityPrivilegeActivity.this.j0();
            }
        });
        this.o.a(new a());
        this.p.addOnScrollListener(new b());
        this.r.setOnItemClickListener(new c());
        this.q.setOnEnterHideListener(new NobilityPrivilegeHeadView.a() { // from class: e.t.a.h.a.d.h
            @Override // com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView.a
            public final void a(boolean z) {
                NobilityPrivilegeActivity.this.f(z);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.m0
    public void f() {
    }

    public final List<MenuEntity> h0() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_nobility_privilege_tips);
        int[] iArr = {R$drawable.fq_ic_nobility_privilege_label_1, R$drawable.fq_ic_nobility_privilege_label_2, R$drawable.fq_ic_nobility_privilege_label_3, R$drawable.fq_ic_nobility_privilege_label_4, R$drawable.fq_ic_nobility_privilege_label_5, R$drawable.fq_ic_nobility_privilege_label_6, R$drawable.fq_ic_nobility_privilege_label_7, R$drawable.fq_ic_nobility_privilege_label_8, R$drawable.fq_ic_nobility_privilege_label_9, R$drawable.fq_ic_nobility_privilege_label_10, R$drawable.fq_ic_nobility_privilege_label_11};
        for (int i2 = 0; i2 < a(iArr); i2++) {
            arrayList.add(new MenuEntity(stringArray[i2], iArr[i2]));
        }
        return arrayList;
    }

    public final void i0() {
        this.q = new NobilityPrivilegeHeadView(this.f3100c);
        this.r = new NobilityPrivilegeAdapter(R$layout.fq_item_list_nobility_privilege);
        this.p.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.p.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.p.setAdapter(this.r);
        this.r.bindToRecyclerView(this.p);
        this.r.addHeaderView(this.q);
        this.r.addFooterView(new NobilityPrivilegeFooterView(this.f3100c));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (LinearLayout) findViewById(R$id.ll_title_bar_bg);
        this.o = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        this.p = (RecyclerView) findViewById(R$id.recycler_view);
        this.t = d.a(50.0f);
        this.o.c(R$drawable.fq_ic_title_back_white);
        this.o.e(R$drawable.fq_ic_my_live_car_help_white);
        i0();
        ((s0) this.f3101d).a(this.f3103f);
    }

    public /* synthetic */ void j0() {
        ((s0) this.f3101d).a(this.f3103f);
    }

    public final String k(int i2) {
        String str = getResources().getStringArray(R$array.fq_nobility_h5_url)[i2];
        return AppUtils.getUploadUrl() + "html/" + str + "?" + System.currentTimeMillis();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                i(nobilityOpenEvent.toastTips);
            }
            ((s0) this.f3101d).a(this.f3103f);
        }
    }

    @Override // e.t.a.h.f.g.m0
    public void b(MyNobilityEntity myNobilityEntity) {
        this.s = NumberUtils.string2int(myNobilityEntity.nobilityType);
        this.q.a(myNobilityEntity);
        this.r.setNewData(h0());
    }

    @Override // e.t.a.h.f.g.m0
    public void c(boolean z) {
        UserInfoManager.getInstance().setEnterHide(z);
    }

    public /* synthetic */ void f(boolean z) {
        if (this.s > 4) {
            ((s0) this.f3101d).a(z);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public s0 z() {
        return new s0(this.f3100c, this);
    }

    public final int a(int[] iArr) {
        switch (this.s) {
            case 1:
                return 5;
            case 2:
            case 3:
                return 6;
            case 4:
            case 5:
            case 6:
                return 8;
            case 7:
                return iArr.length;
            default:
                return 5;
        }
    }

    @Override // e.t.a.h.f.g.m0
    public void f(String str) {
        i(str);
        this.q.d();
        UserInfoManager.getInstance().setEnterHide(this.q.c());
    }
}

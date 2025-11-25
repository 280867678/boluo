package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import e.t.a.h.d.p;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class YYLinkActionMenuDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4561f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f4562g;

    /* renamed from: h  reason: collision with root package name */
    public YYLinkActionMenuAdapter f4563h;

    /* renamed from: i  reason: collision with root package name */
    public p f4564i;
    public String j;
    public String k;
    public String l;
    public YYLinkApplyEntity m;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkActionMenuDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
            if (menuEntity != null) {
                YYLinkActionMenuDialog yYLinkActionMenuDialog = YYLinkActionMenuDialog.this;
                yYLinkActionMenuDialog.a(menuEntity, yYLinkActionMenuDialog.l);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<Object> {
        public c(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<Object> {
        public d(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ MenuEntity f4567b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, MenuEntity menuEntity) {
            super(context);
            this.f4567b = menuEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkActionMenuDialog.this.f4564i != null) {
                YYLinkActionMenuDialog.this.f4564i.a(this.f4567b.getMenuType(), YYLinkActionMenuDialog.this.m);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<YYLinkApplyEntity> {
        public f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.surplusNum)) {
                if (YYLinkActionMenuDialog.this.m != null) {
                    YYLinkActionMenuDialog.this.m.surplusNum = yYLinkApplyEntity.surplusNum;
                }
                String[] stringArray = YYLinkActionMenuDialog.this.getResources().getStringArray(R$array.fq_yy_link_action_menu);
                Iterator<MenuEntity> it = YYLinkActionMenuDialog.this.f4563h.getData().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    MenuEntity next = it.next();
                    if (next.getMenuType() == 1) {
                        next.menuTitle = YYLinkActionMenuDialog.this.b(stringArray[0], NumberUtils.string2int(yYLinkApplyEntity.surplusNum));
                        break;
                    }
                }
                YYLinkActionMenuDialog.this.f4563h.notifyDataSetChanged();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<YYLinkApplyEntity> {
        public g(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.j = bundle.getString(ConstantUtils.RESULT_ID);
        this.k = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.m = (YYLinkApplyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        YYLinkApplyEntity yYLinkApplyEntity = this.m;
        this.l = yYLinkApplyEntity != null ? yYLinkApplyEntity.userId : null;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_action_menu;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new a());
        this.f4563h.setOnItemClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        view.findViewById(R$id.v_divider);
        this.f4561f = (TextView) view.findViewById(R$id.tv_user_name);
        this.f4562g = (RecyclerView) view.findViewById(R$id.rv_operate);
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f4563h.setNewData(r());
        YYLinkApplyEntity yYLinkApplyEntity = this.m;
        if (yYLinkApplyEntity != null) {
            this.f4561f.setText(yYLinkApplyEntity.userName);
        }
        v();
    }

    public final List<MenuEntity> r() {
        String[] stringArray = getResources().getStringArray(R$array.fq_yy_link_action_menu);
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isCurrentLoginUser(this.m.userId)) {
            String[] stringArray2 = getResources().getStringArray(R$array.fq_yy_link_action_menu_2);
            String str = stringArray2[0];
            YYLinkApplyEntity yYLinkApplyEntity = this.m;
            if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                str = this.mContext.getString(R$string.fq_yy_link_cancel_mute);
            }
            arrayList.add(c(str, 3));
            arrayList.add(c(stringArray2[1], 4));
            return arrayList;
        }
        YYLinkApplyEntity yYLinkApplyEntity2 = this.m;
        arrayList.add(c(b(stringArray[0], yYLinkApplyEntity2 != null ? NumberUtils.string2int(yYLinkApplyEntity2.surplusNum) : 0), 1));
        arrayList.add(c(stringArray[1], 4));
        return arrayList;
    }

    public final void t() {
        this.f4563h = new YYLinkActionMenuAdapter(R$layout.fq_item_actionsheet_text);
        this.f4562g.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4562g.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f4563h.bindToRecyclerView(this.f4562g);
        this.f4562g.setAdapter(this.f4563h);
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().voiceRoomGetLikeNumService(new RequestParams().getLiveIdCountParams(this.j, this.k)).c(new g(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindUntilEvent(FragmentEvent.DESTROY)).a((r) new f(this.mContext));
    }

    public final String b(String str, int i2) {
        return str + "(" + i2 + ")";
    }

    public final MenuEntity c(String str, int i2) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i2;
        return menuEntity;
    }

    public static YYLinkActionMenuDialog a(String str, String str2, YYLinkApplyEntity yYLinkApplyEntity, p pVar) {
        Bundle bundle = new Bundle();
        YYLinkActionMenuDialog yYLinkActionMenuDialog = new YYLinkActionMenuDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
        yYLinkActionMenuDialog.a(pVar);
        yYLinkActionMenuDialog.setArguments(bundle);
        return yYLinkActionMenuDialog;
    }

    public void a(p pVar) {
        this.f4564i = pVar;
    }

    public final void a(MenuEntity menuEntity, String str) {
        m mVar;
        int menuType = menuEntity.getMenuType();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkActionMenuParams = new RequestParams().getYYLinkActionMenuParams(this.j, this.k, str);
        int i2 = 1;
        if (menuType == 1) {
            if (NumberUtils.string2int(this.m.surplusNum) > 0) {
                mVar = apiService.voiceRoomLikeActionService(yYLinkActionMenuParams).c(new c(this)).d(new HttpResultFunction());
            }
            mVar = null;
        } else {
            if (menuType == 3) {
                YYLinkApplyEntity yYLinkApplyEntity = this.m;
                if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                    i2 = 0;
                }
                mVar = apiService.voiceRoomMuteActionService(new RequestParams().getYYLinkMuteSeatParams(this.j, this.k, str, i2)).c(new d(this)).d(new HttpResultFunction());
            }
            mVar = null;
        }
        if (mVar != null) {
            mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindUntilEvent(FragmentEvent.DESTROY)).a((r) new e(this.mContext, menuEntity));
            return;
        }
        p pVar = this.f4564i;
        if (pVar != null) {
            pVar.a(menuEntity.getMenuType(), this.m);
        }
    }
}

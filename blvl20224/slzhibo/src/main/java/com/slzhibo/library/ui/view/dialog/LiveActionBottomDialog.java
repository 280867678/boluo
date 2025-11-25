package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.adapter.ActionSheetDialogAdapter;
import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveActionBottomDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public b f4241f;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            if (LiveActionBottomDialog.this.f4241f != null) {
                LiveActionBottomDialog.this.dismiss();
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
                if (menuEntity != null) {
                    LiveActionBottomDialog.this.f4241f.a(menuEntity.menuType, !menuEntity.isSelected);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i2, boolean z);
    }

    public final MenuEntity b(String str, int i2) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i2;
        return menuEntity;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_action;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_operate);
        ActionSheetDialogAdapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R$layout.fq_item_actionsheet_text, r());
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new a());
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LiveActionBottomDialog.this.a(view2);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final List<MenuEntity> r() {
        char c2;
        ArrayList arrayList = new ArrayList();
        String argumentsString = getArgumentsString(ConstantUtils.ROLE_ICON_KEY);
        boolean argumentsBoolean = getArgumentsBoolean("isCtrl");
        boolean argumentsBoolean2 = getArgumentsBoolean("isBanned");
        boolean argumentsBoolean3 = getArgumentsBoolean("isShielded");
        boolean argumentsBoolean4 = getArgumentsBoolean("isCreateChat");
        boolean argumentsBoolean5 = getArgumentsBoolean("isPayLive");
        switch (argumentsString.hashCode()) {
            case 49:
                if (argumentsString.equals("1")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (argumentsString.equals("2")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (argumentsString.equals("3")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 52:
            default:
                c2 = 65535;
                break;
            case 53:
                if (argumentsString.equals("5")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            arrayList.add(b(getString(R$string.fq_btn_banned_forever), 2));
            arrayList.add(b(getString(R$string.fq_btn_kick_out_forever), 4));
            return arrayList;
        } else if (c2 == 1) {
            if (argumentsBoolean4 && AppUtils.isEnablePrivateMsg()) {
                arrayList.add(b(getString(R$string.fq_create_chat), 5));
            }
            arrayList.add(a(getString(argumentsBoolean ? R$string.fq_my_live_house_manager_cancel : R$string.fq_my_live_house_manager), 1, argumentsBoolean));
            arrayList.add(a(getString(argumentsBoolean2 ? R$string.btn_cancel_banned : R$string.btn_banned), 2, argumentsBoolean2));
            arrayList.add(b(getString(R$string.btn_kick_out), 4));
            arrayList.add(a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else if (c2 == 2) {
            arrayList.add(a(getString(argumentsBoolean2 ? R$string.btn_cancel_banned : R$string.btn_banned), 2, argumentsBoolean2));
            if (!argumentsBoolean5) {
                arrayList.add(b(getString(R$string.btn_kick_out), 4));
            }
            arrayList.add(a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else if (c2 != 3) {
            arrayList.add(a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else {
            arrayList.add(a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        }
    }

    public void setOnLiveActionListener(b bVar) {
        this.f4241f = bVar;
    }

    public static LiveActionBottomDialog a(String str, b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog a(String str, boolean z, b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog a(String str, boolean z, boolean z2, boolean z3, b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        bundle.putBoolean("isBanned", z2);
        bundle.putBoolean("isPayLive", z3);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog a(String str, boolean z, boolean z2, boolean z3, boolean z4, b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isCtrl", z);
        bundle.putBoolean("isShielded", z2);
        bundle.putBoolean("isBanned", z3);
        bundle.putBoolean("isCreateChat", z4);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public final MenuEntity a(String str, int i2, boolean z) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i2;
        menuEntity.isSelected = z;
        return menuEntity;
    }
}

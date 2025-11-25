package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.adapter.ActionSheetDialogAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

public class LiveActionBottomDialog extends BaseBottomDialogFragment {
    private OnLiveActionListener onLiveActionListener;

    public interface OnLiveActionListener {
        void onLiveAction(int i, boolean z);
    }

    public static LiveActionBottomDialog create(String str, OnLiveActionListener onLiveActionListener2) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener2);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, OnLiveActionListener onLiveActionListener2) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener2);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, boolean z2, boolean z3, OnLiveActionListener onLiveActionListener2) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        bundle.putBoolean("isBanned", z2);
        bundle.putBoolean("isPayLive", z3);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener2);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, boolean z2, boolean z3, boolean z4, OnLiveActionListener onLiveActionListener2) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isCtrl", z);
        bundle.putBoolean("isShielded", z2);
        bundle.putBoolean("isBanned", z3);
        bundle.putBoolean("isCreateChat", z4);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener2);
        return liveActionBottomDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_live_action;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_operate);
        ActionSheetDialogAdapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R.layout.fq_item_actionsheet_text, getMenuList());
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (LiveActionBottomDialog.this.onLiveActionListener != null) {
                    LiveActionBottomDialog.this.dismiss();
                    MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                    if (menuEntity != null) {
                        LiveActionBottomDialog.this.onLiveActionListener.onLiveAction(menuEntity.menuType, !menuEntity.isSelected);
                    }
                }
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LiveActionBottomDialog$7oygmIeKRJUjjG2s5FyYlqDtvXk */

            public final void onClick(View view) {
                LiveActionBottomDialog.this.lambda$initView$0$LiveActionBottomDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$LiveActionBottomDialog(View view) {
        dismiss();
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private List<MenuEntity> getMenuList() {
        char c;
        int i;
        int i2;
        int i3;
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
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (argumentsString.equals("2")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (argumentsString.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 52:
            default:
                c = 65535;
                break;
            case 53:
                if (argumentsString.equals("5")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
        }
        if (c == 0) {
            arrayList.add(getMenuEntity(getString(R.string.fq_btn_banned_forever), 2));
            arrayList.add(getMenuEntity(getString(R.string.fq_btn_kick_out_forever), 4));
            return arrayList;
        } else if (c == 1) {
            if (argumentsBoolean4 && AppUtils.isEnablePrivateMsg()) {
                arrayList.add(getMenuEntity(getString(R.string.fq_create_chat), 5));
            }
            arrayList.add(getMenuEntity(getString(argumentsBoolean ? R.string.fq_my_live_house_manager_cancel : R.string.fq_my_live_house_manager), 1, argumentsBoolean));
            arrayList.add(getMenuEntity(getString(argumentsBoolean2 ? R.string.btn_cancel_banned : R.string.btn_banned), 2, argumentsBoolean2));
            arrayList.add(getMenuEntity(getString(R.string.btn_kick_out), 4));
            if (argumentsBoolean3) {
                i = R.string.fq_btn_shielded_cancel;
            } else {
                i = R.string.fq_btn_shielded;
            }
            arrayList.add(getMenuEntity(getString(i), 3, argumentsBoolean3));
            return arrayList;
        } else if (c == 2) {
            arrayList.add(getMenuEntity(getString(argumentsBoolean2 ? R.string.btn_cancel_banned : R.string.btn_banned), 2, argumentsBoolean2));
            if (!argumentsBoolean5) {
                arrayList.add(getMenuEntity(getString(R.string.btn_kick_out), 4));
            }
            if (argumentsBoolean3) {
                i2 = R.string.fq_btn_shielded_cancel;
            } else {
                i2 = R.string.fq_btn_shielded;
            }
            arrayList.add(getMenuEntity(getString(i2), 3, argumentsBoolean3));
            return arrayList;
        } else if (c != 3) {
            arrayList.add(getMenuEntity(getString(argumentsBoolean3 ? R.string.fq_btn_shielded_cancel : R.string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else {
            if (argumentsBoolean3) {
                i3 = R.string.fq_btn_shielded_cancel;
            } else {
                i3 = R.string.fq_btn_shielded;
            }
            arrayList.add(getMenuEntity(getString(i3), 3, argumentsBoolean3));
            return arrayList;
        }
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    private MenuEntity getMenuEntity(String str, int i, boolean z) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        menuEntity.isSelected = z;
        return menuEntity;
    }

    public void setOnLiveActionListener(OnLiveActionListener onLiveActionListener2) {
        this.onLiveActionListener = onLiveActionListener2;
    }
}

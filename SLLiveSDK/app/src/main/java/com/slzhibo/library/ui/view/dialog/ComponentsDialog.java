package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
//import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.slzhibo.library.R;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.custom.ComponentsPanelControl;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class ComponentsDialog extends BaseBottomDialogFragment {
    private ComponentsPanelControl componentsPanelControl;
    private boolean isLotteryBoomStatus = false;
    private LinearLayout llDotBg;
    private OnGameItemClickListener onItemClickListener;
    private TextView tvFail;
    private TextView tvLoading;
    private ViewPager viewPagerGame;

    public interface OnGameItemClickListener {
        void onItemClick(int i, ComponentsEntity componentsEntity);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    public static ComponentsDialog newInstance(boolean z, OnGameItemClickListener onGameItemClickListener) {
        Bundle bundle = new Bundle();
        ComponentsDialog componentsDialog = new ComponentsDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        componentsDialog.setOnItemClickListener(onGameItemClickListener);
        componentsDialog.setArguments(bundle);
        return componentsDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_live_game_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isLotteryBoomStatus = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.viewPagerGame = (ViewPager) view.findViewById(R.id.view_pager);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading_view);
        this.tvFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.llDotBg = (LinearLayout) view.findViewById(R.id.ll_dot_bg);
        sendRequest();
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        ComponentsPanelControl componentsPanelControl2 = this.componentsPanelControl;
        if (componentsPanelControl2 != null) {
            componentsPanelControl2.notifyDataAdapter(this.isLotteryBoomStatus);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.tvFail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ComponentsDialog.AnonymousClass1 */

            public void onClick(View view) {
                ComponentsDialog.this.sendRequest();
            }
        });
    }

    public void setOnItemClickListener(OnGameItemClickListener onGameItemClickListener) {
        this.onItemClickListener = onGameItemClickListener;
    }

    @SuppressLint("WrongConstant")
    private void showLoading(int i) {
        int i2 = 0;
        this.tvLoading.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.tvFail.setVisibility(i == 3 ? View.VISIBLE : View.INVISIBLE);
        ViewPager viewPager = this.viewPagerGame;
        if (i != 2) {
            i2 = 4;
        }
        viewPager.setVisibility(i2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest() {
        sendDataRequest();
    }

    private void sendDataRequest() {
        List<ComponentsEntity> localCacheComponentsList = CacheUtils.getLocalCacheComponentsList();
        showLoading(2);
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            initComponentsPanelControlView(formatDataList(null));
        } else {
            initComponentsPanelControlView(formatDataList(localCacheComponentsList));
        }
    }

    private void initComponentsPanelControlView(List<ComponentsEntity> list) {
        if (list == null || list.isEmpty()) {
            list = formatDataList(null);
        }
        ComponentsPanelControl componentsPanelControl2 = this.componentsPanelControl;
        if (componentsPanelControl2 == null) {
            this.componentsPanelControl = new ComponentsPanelControl(this.mContext, this.viewPagerGame, this.llDotBg, list);
            OnGameItemClickListener onGameItemClickListener = this.onItemClickListener;
            if (onGameItemClickListener != null) {
                this.componentsPanelControl.setOnItemClickListener(onGameItemClickListener);
                return;
            }
            return;
        }
        componentsPanelControl2.updateDataList(list);
    }

    private List<ComponentsEntity> formatDataList(List<ComponentsEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (ComponentsEntity componentsEntity : list) {
                if (componentsEntity.isCacheLotteryComponents()) {
                    componentsEntity.name = this.mContext.getString(R.string.fq_lottery_menu);
                }
                arrayList.add(componentsEntity);
            }
        }
        return arrayList;
    }
}

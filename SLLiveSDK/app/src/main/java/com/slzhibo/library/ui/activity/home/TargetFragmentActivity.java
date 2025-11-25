package com.slzhibo.library.ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.ui.fragment.HomeHotFragment;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.ConstantUtils;

public class TargetFragmentActivity extends BaseActivity {
    private BGATitleBar bgaTitleBar;
    private String typeFlag;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_target_fragment;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.typeFlag = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_title_top_bg);
        this.bgaTitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_content_view);
        initTitleBar();
        BaseFragment baseFragment = getBaseFragment(this.typeFlag);
        if (baseFragment != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fl_content_view, baseFragment).commitAllowingStateLoss();
        }
    }

    private void initTitleBar() {
        this.bgaTitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
        this.bgaTitleBar.setTitleText(getTitleStr(this.typeFlag));
        this.bgaTitleBar.setDelegate(new BGATitleBar.Delegate() {
            /* class com.slzhibo.library.ui.activity.home.TargetFragmentActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightCtv() {
            }

            @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickRightSecondaryCtv() {
            }

            @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickTitleCtv() {
            }

            @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate
            public void onClickLeftCtv() {
                TargetFragmentActivity.this.onBackPressed();
            }
        });
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004a  */
    private BaseFragment getBaseFragment(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -353951458) {
            if (hashCode != 96673) {
                if (hashCode == 989204668 && str.equals("recommend")) {
                    c = 1;
                    if (c != 0) {
                        return HomeAttentionFragment.newInstance(true);
                    }
                    if (c == 1) {
                        return HomeHotFragment.newInstance(true);
                    }
                    if (c != 2) {
                        return null;
                    }
                    return LiveHomeFragment.newInstance();
                }
            } else if (str.equals("all")) {
                c = 2;
                if (c != 0) {
                }
            }
        } else if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
            c = 0;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
        return HomeHotFragment.newInstance(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050  */
    private String getTitleStr(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -353951458) {
            if (hashCode != 96673) {
                if (hashCode == 989204668 && str.equals("recommend")) {
                    c = 1;
                    if (c != 0) {
                        return getString(R.string.fq_home_attention);
                    }
                    if (c == 1) {
                        return getString(R.string.fq_home_hot);
                    }
                    if (c != 2) {
                        return "";
                    }
                    return getString(R.string.fq_home_all);
                }
            } else if (str.equals("all")) {
                c = 2;
                if (c != 0) {
                }
            }
        } else if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
            c = 0;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
        return "Fuck888TagetFragmentActiv 143";
    }
}

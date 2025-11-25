package com.example.boluouitest2zhibo.Fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.example.boluouitest2zhibo.R;
import com.example.boluouitest2zhibo.TitleView.UIUtil;
import com.gyf.immersionbar.ImmersionBar;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.fragment.HomeAllFragment;
import com.slzhibo.library.ui.fragment.HomeHotFragment;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.slzhibo.library.ui.presenter.HomeHotPresenter;
import com.slzhibo.library.ui.presenter.HomePresenter;
import com.slzhibo.library.ui.view.dialog.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.iview.IHomeHotView;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.Indicator.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.PagerTitleView.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.ViewPager.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.HomeMenuTagAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;


//fragment_m_live_home
public class MLiveHomeFragment extends BaseFragment<HomePresenter> implements IHomeView {
    public CommonNavigator commonNavigator;
    public CommonNavigatorAdapter commonNavigatorAdapter;
    public ImageView ivSearch;
    public ViewPager mViewPager;
    public MagicIndicator magicIndicator;
    public HomeMenuTagAdapter menuTagAdapter;
    public MLiveHomeFragment.MyKickOutBroadCastReceiver myKickOutBroadCastReceiver;
    public MLiveHomeFragment.MyTokenInvalidBroadCastReceiver myTokenInvalidBroadCastReceiver;
    public List<BaseFragment> fragmentList = new ArrayList();
    public List<LabelEntity> labelList = new ArrayList();
    public boolean isEnableImmersionBar = true;

    /* renamed from: com.slzhibo.library.ui.fragment.LiveHomeFragment.b */
    /* loaded from: classes2.dex */
    public class MyKickOutBroadCastReceiver extends BroadcastReceiver {
        public MyKickOutBroadCastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.e(TAG,"MyKickOutBroadCastReceiver  onReceive");
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION)) {
                MLiveHomeFragment.this.showKickOutDialog(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }

        public /* synthetic */ MyKickOutBroadCastReceiver(LiveHomeFragment liveHomeFragment, LiveHomeFragment.C2267a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showKickOutDialog(String str) {
        Log.e(TAG,"showKickOutDialog");
        LiveKickOutDialog.m14688a(str).show(getChildFragmentManager());
    }

    public class MyTokenInvalidBroadCastReceiver extends BroadcastReceiver {
        public MyTokenInvalidBroadCastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.e(TAG,"MyTokenInvalidBroadCastReceiver  onReceive");
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_TOKEN_INVALID_ACTION)) {
                MLiveHomeFragment.this.showTokenInvalidDialog();
            }
        }

        public /* synthetic */ MyTokenInvalidBroadCastReceiver(LiveHomeFragment liveHomeFragment, LiveHomeFragment.C2267a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTokenInvalidDialog() {
        Log.e(TAG,"showTokenInvalidDialog");
        TokenInvalidDialog.newInstance().show(getChildFragmentManager());
    }

































    @Override
    public HomePresenter createPresenter() {
        return new HomePresenter(this.mContext, this);
    }

    @Override
    public int getLayoutId() {
        return R.layout.fragment_m_live_home;
    }


    @Override
    public void onResultError(int i) {
        Log.e(TAG,"onResultError");
    }



    @Override
    public void initView(View view, @Nullable Bundle bundle) {
        initTitleBarStyle(view);
        this.ivSearch = (ImageView) view.findViewById(R.id.iv_search);
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        initViewPager();
        ((HomePresenter) this.mPresenter).sendInitRequest(this.mStateView, true, bindToLifecycle());
    }

    private void initTitleBarStyle(View view) {
        Log.e(TAG,"initTitleBarStyle");
        if (this.isEnableImmersionBar) {
            try {
                ImmersionBar.with(this).titleBar(view.findViewById(R.id.title_top_view)).statusBarDarkFont(true).init();
            } catch (Exception unused) {
            }
        }
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new MLiveHomeFragment.C2267a();
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    public class C2267a extends CommonNavigatorAdapter {

        public C2267a() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16756a(int i, View view) {
            MLiveHomeFragment.this.mViewPager.setCurrentItem(i, false);
        }


        @Override
        public int getCount() {
            if (MLiveHomeFragment.this.fragmentList == null) {
                return 0;
            }
            return MLiveHomeFragment.this.fragmentList.size();
        }

        @Override
        public IPagerIndicator getIndicator(Context context) {
//            Log.e(TAG,"C2267a  getIndicator");
            return MLiveHomeFragment.this.getIPagerIndicator(context);
        }

        @Override
        public IPagerTitleView getTitleView(Context context, int i) {
            Log.e(TAG,"C2267a  getTitleView");
            String str = ((LabelEntity) MLiveHomeFragment.this.labelList.get(i)).name;
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(str);
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setNormalColor(MLiveHomeFragment.this.getTabTextNormalColorRes());
            scaleTransitionPagerTitleView.setSelectedColor(MLiveHomeFragment.this.getTabTextSelectedColorRes());
            if (TextUtils.equals(str, MLiveHomeFragment.this.getString(R.string.fq_ly_interactive_tag))) {
                scaleTransitionPagerTitleView.setBackground(ContextCompat.getDrawable(MLiveHomeFragment.this.mContext, R.drawable.fq_ic_ly_home_decorate));
            } else {
                scaleTransitionPagerTitleView.setBackground(null);
            }
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MLiveHomeFragment.C2267a.this.m16756a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IPagerIndicator getIPagerIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color)));
        linePagerIndicator.setLineHeight(ConvertUtils.dp2px(2.0f));
        linePagerIndicator.setRoundRadius(UIUtil.dip2px(context, 3.0d));
        linePagerIndicator.setLineWidth(ConvertUtils.dp2px(18.0f));
        linePagerIndicator.setMode(2);
        return linePagerIndicator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextNormalColorRes() {
        Log.e(TAG,"getTabTextNormalColorRes");
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextSelectedColorRes() {
        Log.e(TAG,"getTabTextSelectedColorRes");
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_select_color);
    }





















    @Override
    public void onTagListFail() {
        Log.e(TAG,"onTagListFail");
        try {
            initFragmentLabelList(null);
            SPUtils.getInstance().put(ConstantUtils.LIVE_LABEL_MENU, false);
            notifyDataSetChangedViewPager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        Log.e(TAG,"initFragmentLabelList");
        List<BaseFragment> list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.labelList;
        if (list3 != null) {
            list3.clear();
        }
        Log.e("LiveHomeFragment:::","initFragmentLabelList:::");
        if (SysConfigInfoManager.getInstance().isEnableFeeTag()) {
            //付费
//            addFragment(HomeSortFragment.m16782a(2), getString(R.string.fq_home_fee_tag));
        }
        //关注
//        addFragment(HomeAttentionFragment.newInstance(), getString(R.string.fq_home_attention));
        //推荐
//        addFragment(HomeHotFragment.newInstance(true), getString(R.string.fq_home_hot));
        //全部
//        addFragment(HomeAllFragment.newInstance(), getString(R.string.fq_home_all));
        if (SysConfigInfoManager.getInstance().isEnableBluetooth()) {
            //互动体验
//            addFragment(HomeSortFragment.m16782a(3), getString(R.string.fq_ly_interactive_tag));
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {

//                addFragment(HomeSortFragment.m16776a(labelEntity.name), labelEntity.name);
            }
        }
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        Log.e(TAG,"addFragment");
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }


    private void notifyDataSetChangedViewPager() {
        Log.e(TAG,"notifyDataSetChangedViewPager");
        int i = (!SysConfigInfoManager.getInstance().isEnableFeeTag() || !TextUtils.equals(this.labelList.get(0).name, getString(R.string.fq_home_fee_tag))) ? 1 : 2;
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(i, false);
//        EventBus.m309d().m320a(new ListDataUpdateEvent());
        EventBus.getDefault().post(new ListDataUpdateEvent());
    }
























    @Override
    public void onTagListSuccess(List<LabelEntity> list) {
        Log.e(TAG,"onTagListSuccess");
        try {
            initFragmentLabelList(list);
            SPUtils.getInstance().put(ConstantUtils.LIVE_LABEL_MENU, true);
            notifyDataSetChangedViewPager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    public static LiveHomeFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        LiveHomeFragment liveHomeFragment = new LiveHomeFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        liveHomeFragment.setArguments(bundle);
        return liveHomeFragment;
    }

    public static LiveHomeFragment newInstance() {
        Log.e("LiveHomeFragment","newInstance");
        return newInstance(true);
    }
}
package com.cdme.boluo.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.cdme.boluo.R;
import com.cdme.boluo.adapter.CommonPagerAdapter;
import com.cdme.boluo.adapter.HomeAdapter;
import com.cdme.boluo.api.ApiConfig;
import com.flyco.tablayout.SlidingTabLayout;

import java.util.ArrayList;
import java.util.List;


public class SearchResultFragment extends BaseFragment {

    private ViewPager viewPager;
    private SlidingTabLayout slidingTabLayout;

    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private String[] mTitles={"视频","用户"};
    public List<String> f1347d = null;

    /* renamed from: e */
    public String f1348e;


    public SearchResultFragment() {

    }

    @Override
    protected int initLayout() {
        return R.layout.fragment_search_result;
    }

    public static SearchResultFragment newInstance(String str) {
        SearchResultFragment searchResultFragment = new SearchResultFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultFragment.setArguments(bundle);
        return searchResultFragment;
    }

    @Override
    protected void initView() {
//        getSupportActionBar().hide();//隐藏标题栏
        viewPager = mRootView.findViewById(R.id.fixedViewPager);
        slidingTabLayout = mRootView.findViewById(R.id.slidingTabLayout);

//        if (getArguments() != null) {
//            this.f1348e = getArguments().getString("keyword");
////            initView(view);
//        viewPager = mRootView.findViewById(R.id.fixedViewPager);
//        slidingTabLayout = mRootView.findViewById(R.id.slidingTabLayout);
//            m20314v();
//            m20315t();
//            m20313w();
//        }
        this.f1348e = getArguments().getString("keyword");
        mFragments.add(SearchResultUserFragment.newInstance(f1348e));
        mFragments.add(SearchResultVideoFragment.newInstance(f1348e));

    }

    @Override
    protected void initData() {
        viewPager.setOffscreenPageLimit(mFragments.size());
        viewPager.setAdapter(new CommonPagerAdapter(getFragmentManager(), mFragments));
//        slidingTabLayout.setViewPager(viewPager);
        viewPager.setCurrentItem(0);




//        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
//            @Override
//            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
//
//            }
//
//            @Override
//            public void onPageSelected(int position) {
//                //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%viewPager" + position );
//
//
////                SearchResultVideoFragment fragment = (SearchResultVideoFragment) mFragments.get(position);
////                String title = (String) fragment.textView6.getText();
////                showToast();
//
////                if (!title.equals("关注") && !title.equals("推荐")) {
////
////                    if (fragment.datas.equals("")) {
////                        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"" + ApiConfig.typeList.get(position).getTabId() + "\",\"new_player\":\"fx\",\"page\":\"" + 1 + "\"}";
////
////                        String datt = "{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
////                        fragment.getData(ApiConfig.typeList.get(position).getApi(), data, true);
////                        fragment.textView6.setText(ApiConfig.typeList.get(position).getApi());
////                    }
////                }
////                if(!fragment.datas.equals("")){
////                    if(!ApiConfig.typeList.get(position).getType().equals("关注")){
////                        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\""+ApiConfig.typeList.get(position).getTabId()+"\",\"new_player\":\"fx\",\"page\":\"" + 1 + "\"}";
////                        fragment.getData(ApiConfig.URl,data);
////                    }
////
////                }
//            }
//
//            @Override
//            public void onPageScrollStateChanged(int state) {
//
//            }
//        });




//        this.f1347d = new ArrayList();
//        this.f1347d.add(getResources().getString(R.string.str_video));
//        this.f1347d.add(getResources().getString(R.string.str_user));
    }

    public final void m20314v() {
        this.f1347d = new ArrayList();
        this.f1347d.add(getResources().getString(R.string.str_video));
        this.f1347d.add(getResources().getString(R.string.str_user));
    }



}
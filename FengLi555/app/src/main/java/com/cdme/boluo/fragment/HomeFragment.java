package com.cdme.boluo.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.IntentUtil;
import com.cdme.boluo.View.PlayerActivity;
import com.cdme.boluo.View.SearchActivity;
import com.cdme.boluo.adapter.HomeAdapter;
import com.cdme.boluo.api.ApiConfig;
import com.cdme.boluo.entity.TypeInfoEntity;
import com.flyco.tablayout.SlidingTabLayout;

import java.util.ArrayList;


public class HomeFragment extends BaseFragment {

    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private String[] mTitles;
    private ViewPager viewPager;
    private SlidingTabLayout slidingTabLayout;
//    private EditText et_search;
//    private Button button;

    public LinearLayout layout_search;
    public ImageView img_daily_featured;
    public LinearLayout layout_post;
    public ImageView img_sort_tag;
    public HomeFragment() {

    }


    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();

        return fragment;
    }


    @Override
    protected int initLayout() {
        return R.layout.fragment_home1;
    }

    @Override
    protected void initView() {
        viewPager = mRootView.findViewById(R.id.fixedViewPager);
        slidingTabLayout = mRootView.findViewById(R.id.slidingTabLayout);
//        et_search = mRootView.findViewById(R.id.et_search);
//        button = mRootView.findViewById(R.id.button);
//        linearL = (LinearLayout) mRootView.findViewById(R.id.layout_search);

        this.img_daily_featured = (ImageView) mRootView.findViewById(R.id.img_daily_featured);
        this.layout_search = (LinearLayout) mRootView.findViewById(R.id.layout_search);
        this.layout_post = (LinearLayout) mRootView.findViewById(R.id.layout_post);
        this.img_sort_tag = (ImageView) mRootView.findViewById(R.id.img_sort_tag);
    }

    int i = 0;
    private boolean isInit = true;

    @Override
    protected void initData() {
        i++;
        if (isInit) {
            //mTitles = new String[5];
//            for (int i = 0; i < mTitles.length; i++) {
//                mTitles[i] = "首页" + i;
//                mFragments.add(VideoFragment.newInstance(String.valueOf(i), String.valueOf(i)));
//            }

            for (TypeInfoEntity t : ApiConfig.typeList) {

                mFragments.add(VideoFragment.newInstance(t));

//                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
//                System.out.println("关注:"+t.getName().equals("关注"));
//                System.out.println("!关注:"+ !t.getName().equals("关注"));
//                System.out.println("name:"+t.getName());
//                System.out.println("type:"+t.getType());
//                System.out.println("api:"+t.getApi());
//                System.out.println("tabID:"+t.getTabId());
//                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");

            }
            viewPager.setOffscreenPageLimit(mFragments.size());
            viewPager.setAdapter(new HomeAdapter(getFragmentManager(), ApiConfig.typeList, mFragments));
            slidingTabLayout.setViewPager(viewPager);
            viewPager.setCurrentItem(1);
            isInit = false;
        }

        // System.out.println("############################# " + mTitles.length);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%viewPager" + position );


                VideoFragment fragment = (VideoFragment) mFragments.get(position);
                String title = (String) fragment.textView6.getText();
//                showToast();

                if (!title.equals("关注") && !title.equals("推荐")) {

                    if (fragment.datas.equals("")) {
                        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"" + ApiConfig.typeList.get(position).getTabId() + "\",\"new_player\":\"fx\",\"page\":\"" + 1 + "\"}";

                        String datt = "{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
                        fragment.getData(ApiConfig.typeList.get(position).getApi(), data, true);
                        fragment.textView6.setText(ApiConfig.typeList.get(position).getApi());
                    }
                }
//                if(!fragment.datas.equals("")){
//                    if(!ApiConfig.typeList.get(position).getType().equals("关注")){
//                        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\""+ApiConfig.typeList.get(position).getTabId()+"\",\"new_player\":\"fx\",\"page\":\"" + 1 + "\"}";
//                        fragment.getData(ApiConfig.URl,data);
//                    }
//
//                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

//        et_search.setOnKeyListener(new View.OnKeyListener() {
//            @Override
//            public boolean onKey(View view, int i, KeyEvent keyEvent) {
//                if(keyEvent.getKeyCode() == 66){
//                    Toast.makeText(getContext(),"FFFFFFFF:"+keyEvent.getKeyCode(),Toast.LENGTH_LONG).show();
//                }
//
//                return false;
//            }
//        });
//        button.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(getContext(), SearchActivity.class);
//                intent.putExtra("input",et_search.getText().toString());
//                startActivity(intent);
////                showToast(et_search.getText().toString());
////                TypeInfoEntity t = new TypeInfoEntity( "name",  "type",  "api",  "tabId");
////                mFragments.add(VideoFragment.newInstance(t));
//            }
//        });

//        linearL.setOnClickListener(new PlayerActivity());



        layout_search.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
//                HomeFragment.this.m20445e(view2);
                IntentUtil.m9081a(getContext(), SearchActivity.class);
//                Toast.makeText(getContext(),"layout_search",Toast.LENGTH_LONG);
//                Log.e("layout_search","layout_search");
            }
        });

//        img_daily_featured.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g
//            @Override // android.view.View.OnClickListener
//            public final void onClick(View view2) {
////                HomeFragment.this.m20445e(view2);
//                Toast.makeText(getContext(),"img_daily_featured",Toast.LENGTH_LONG);
//                Log.e("img_daily_featured","img_daily_featured");
//            }
//        });
//        layout_post.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g
//            @Override // android.view.View.OnClickListener
//            public final void onClick(View view2) {
////                HomeFragment.this.m20445e(view2);
//                Toast.makeText(getContext(),"layout_post",Toast.LENGTH_LONG);
//                Log.e("layout_post","layout_post");
//            }
//        });
//        img_sort_tag.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g
//            @Override // android.view.View.OnClickListener
//            public final void onClick(View view2) {
////                HomeFragment.this.m20445e(view2);
//                Toast.makeText(getContext(),"img_sort_tag",Toast.LENGTH_LONG);
//                Log.e("img_sort_tag","img_sort_tag");
//            }
//        });



    }



    String d1="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d2="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d3="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d4="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d5="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d6="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"27\",\"new_player\":\"fx\",\"page\":\"1\"}";
    String d7="{\"bundle_id\":\"com.dnedu.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
    String d8="";
}
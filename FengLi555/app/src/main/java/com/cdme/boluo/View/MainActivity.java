package com.cdme.boluo.View;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.cdme.boluo.R;
import com.cdme.boluo.adapter.MyPagerAdapter;
import com.cdme.boluo.entity.TabEntity;
import com.cdme.boluo.fragment.MainVideoFeaturedFragment;
import com.cdme.boluo.fragment.HomeFragment;
import com.cdme.boluo.fragment.MyFragment;
import com.cdme.boluo.fragment.OtherFragment;
import com.flyco.tablayout.CommonTabLayout;
import com.flyco.tablayout.listener.CustomTabEntity;
import com.flyco.tablayout.listener.OnTabSelectListener;

import java.util.ArrayList;

public class MainActivity extends BaseActivity {

    private String[] mTitles = {"首页", "精选", "直播", "我的"};
    private int[] mIconUnselectIds = {
            R.mipmap.tab_home_unselect, R.mipmap.tab_speech_unselect,
            R.mipmap.tab_contact_unselect, R.mipmap.tab_more_unselect};
    private int[] mIconSelectIds = {
            R.mipmap.tab_home_select, R.mipmap.tab_speech_select,
            R.mipmap.tab_contact_select, R.mipmap.tab_more_select};
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private ArrayList<CustomTabEntity> mTabEntities = new ArrayList<>();
    private ViewPager viewPager;
    private CommonTabLayout commonTabLayout;
    private MyPagerAdapter myPagerAdapter;



//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        //getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);//隐藏状态栏
//
//        setContentView(R.layout.activity_main);
//
//        for (TypeInfo t: ApiConfig.typeList) {
//            System.out.println("###############################");
//            System.out.println(t.getApi());
//            System.out.println(t.getName());
//            System.out.println(t.getTabId());
//            System.out.println(t.getType());
//            System.out.println("###############################");
//        }
//    }

    @Override
    protected int initLayout() {

        return R.layout.activity_main;
    }

    @Override
    protected void initView() {
        getSupportActionBar().hide();//隐藏标题栏
        viewPager = findViewById(R.id.viewpager);
        commonTabLayout = findViewById(R.id.commonTabLayout);
    }

    @Override
    protected void initData() {
        mFragments.add(HomeFragment.newInstance());
        mFragments.add(MainVideoFeaturedFragment.newInstance());
        mFragments.add(MyFragment.newInstance());
        mFragments.add(OtherFragment.newInstance());
        for (int i = 0; i < mTitles.length; i++) {
            mTabEntities.add(new TabEntity(mTitles[i], mIconSelectIds[i], mIconUnselectIds[i]));
        }
        commonTabLayout.setTabData(mTabEntities);
        commonTabLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%commonTabLayout" + position );
                viewPager.setCurrentItem(position);
            }

            @Override
            public void onTabReselect(int position) {

            }
        });

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%viewPager" + position );
                commonTabLayout.setCurrentTab(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        myPagerAdapter = new MyPagerAdapter(getSupportFragmentManager(), mTitles, mFragments);

        viewPager.setAdapter(myPagerAdapter);
    }
}
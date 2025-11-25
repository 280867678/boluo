package com.cdme.boluo.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.cdme.boluo.entity.TypeInfoEntity;

import java.util.ArrayList;
import java.util.List;

public class HomeAdapter extends FragmentPagerAdapter {

    //private String[] mTitles;
    private List<TypeInfoEntity> typeList;
    private ArrayList<Fragment> mFragments;

    public HomeAdapter(FragmentManager fm, List<TypeInfoEntity> typeList, ArrayList<Fragment> fragments) {
        super(fm);
        //this.mTitles = titles;
        this.typeList= typeList;
        this.mFragments = fragments;
    }

    @Override
    public int getCount() {
        return mFragments.size();
    }

    @Override
    public CharSequence getPageTitle(int position) {
        //return mTitles[position];
        return typeList.get(position).getName();
    }

    @Override
    public Fragment getItem(int position) {
        return mFragments.get(position);
    }


}

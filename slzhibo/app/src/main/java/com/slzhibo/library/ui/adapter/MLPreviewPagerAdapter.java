package com.slzhibo.library.ui.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

/* loaded from: classes10.dex */
public class MLPreviewPagerAdapter extends FragmentPagerAdapter {
    private List<BaseFragment> mFragments;

    public MLPreviewPagerAdapter(List<BaseFragment> list, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public BaseFragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }
}

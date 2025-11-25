package com.slzhibo.library.ui.adapter;

//import android.support.v4.app.FragmentManager;
//import android.support.v4.app.FragmentStatePagerAdapter;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.StringUtils;
import java.util.List;

public class GiftTagAdapter extends FragmentStatePagerAdapter {
    private final List<GiftDownloadItemEntity> entityList;
    private final List<BaseFragment> mFragments;

    public GiftTagAdapter(List<BaseFragment> list, List<GiftDownloadItemEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
        this.entityList = list2;
    }

    @Override // android.support.v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return StringUtils.formatStrLen(this.entityList.get(i).name, 4);
    }
}

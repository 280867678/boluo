package com.slzhibo.library.ui.adapter;

import androidx.core.app.FragmentManager;
import androidx.core.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.StringUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftTagAdapter extends FragmentStatePagerAdapter {
    private List<GiftDownloadItemEntity> entityList;
    private List<BaseFragment> mFragments;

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

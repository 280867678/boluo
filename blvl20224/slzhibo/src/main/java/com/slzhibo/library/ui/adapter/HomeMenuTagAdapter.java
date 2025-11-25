package com.slzhibo.library.ui.adapter;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeMenuTagAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public List<BaseFragment> f3480a;

    /* renamed from: b  reason: collision with root package name */
    public List<LabelEntity> f3481b;

    public HomeMenuTagAdapter(List<BaseFragment> list, List<LabelEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f3480a = list;
        this.f3481b = list2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.f3480a.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public CharSequence getPageTitle(int i2) {
        return this.f3481b.get(i2).name;
    }

    @Override // android.support.v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i2) {
        return this.f3480a.get(i2);
    }
}

package com.slzhibo.library.ui.adapter;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import java.util.List;

/* loaded from: classes2.dex */
public class MenuTabAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public List<BaseFragment> f3489a;

    /* renamed from: b  reason: collision with root package name */
    public List<String> f3490b;

    public MenuTabAdapter(List<BaseFragment> list, List<String> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f3489a = list;
        this.f3490b = list2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.f3489a.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public CharSequence getPageTitle(int i2) {
        return this.f3490b.get(i2);
    }

    @Override // android.support.v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i2) {
        return this.f3489a.get(i2);
    }
}

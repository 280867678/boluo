package com.comod.baselib.adapter;

import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CommonPagerAdapter extends FragmentPagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public List<Fragment> f941a;

    public CommonPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f941a = new ArrayList();
    }

    public void a(List<Fragment> list) {
        if (!this.f941a.isEmpty()) {
            this.f941a.clear();
        }
        this.f941a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v4.app.FragmentPagerAdapter, android.support.v4.view.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i2, @NonNull Object obj) {
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.f941a;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f941a.size();
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public Fragment getItem(int i2) {
        if (i2 < this.f941a.size()) {
            return this.f941a.get(i2);
        }
        return this.f941a.get(0);
    }

    public CommonPagerAdapter(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.f941a = list;
    }
}

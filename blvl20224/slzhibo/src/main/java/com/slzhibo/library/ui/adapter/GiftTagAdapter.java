package com.slzhibo.library.ui.adapter;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import e.t.a.i.b0;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftTagAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public List<BaseFragment> f3469a;

    /* renamed from: b  reason: collision with root package name */
    public List<GiftDownloadItemEntity> f3470b;

    public GiftTagAdapter(List<BaseFragment> list, List<GiftDownloadItemEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f3469a = list;
        this.f3470b = list2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.f3469a.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public CharSequence getPageTitle(int i2) {
        return b0.a(this.f3470b.get(i2).name, 4);
    }

    @Override // android.support.v4.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i2) {
        return this.f3469a.get(i2);
    }
}

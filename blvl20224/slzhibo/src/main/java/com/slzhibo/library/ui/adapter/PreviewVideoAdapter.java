package com.slzhibo.library.ui.adapter;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.view.ViewGroup;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.VodPlayerFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PreviewVideoAdapter extends FragmentPagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public List<HJProductContentEntity> f3494a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public a f3495b;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i2);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, a aVar) {
        super(fragmentManager);
        this.f3495b = aVar;
    }

    public HJProductContentEntity a(int i2) {
        return this.f3494a.get(i2);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.f3494a.size();
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public Fragment getItem(int i2) {
        return VodPlayerFragment.a(this.f3494a.get(i2));
    }

    @Override // android.support.v4.app.FragmentPagerAdapter, android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i2, Object obj) {
        super.setPrimaryItem(viewGroup, i2, obj);
        a aVar = this.f3495b;
        if (aVar != null) {
            aVar.a(i2);
        }
    }

    public void a(List<HJProductContentEntity> list) {
        this.f3494a.addAll(list);
    }
}

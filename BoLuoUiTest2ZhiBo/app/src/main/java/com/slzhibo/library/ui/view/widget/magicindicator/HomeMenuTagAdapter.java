package com.slzhibo.library.ui.view.widget.magicindicator;



import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HomeMenuTagAdapter */
/* loaded from: classes6.dex */
public class HomeMenuTagAdapter extends FragmentStatePagerAdapter {
    private List<LabelEntity> entityList;
    private List<BaseFragment> mFragments;

    public HomeMenuTagAdapter(List<BaseFragment> list, List<LabelEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
        this.entityList = list2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public BaseFragment getItem(int i) {
        return this.mFragments.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mFragments.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.entityList.get(i).name;
    }
}


package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.fragment.PersonalVideoCollectListFragment;
import com.blmvl.blvl.fragment.PersonalVideoListFragment;
import e.c.a.k.m;
import e.c.a.k.n;
import e.f.a.d.g;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyLikeActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public List<String> f373b = null;

    /* loaded from: classes.dex */
    public class a extends g {
        public a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, MyLikeActivity.this.f373b, viewPager, 16, MyLikeActivity.this.getResources().getColor(R.color.color_999), MyLikeActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.a.d.g
        public c c(Context context) {
            return m.a(context, MyLikeActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.layout_my_like;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_my_collect));
        ArrayList arrayList = new ArrayList();
        this.f373b = new ArrayList();
        arrayList.add(PersonalVideoListFragment.a(2, AppUser.getInstance().getUser().getUid()));
        this.f373b.add(n.a((int) R.string.str_video));
        arrayList.add(PersonalVideoCollectListFragment.a(2, AppUser.getInstance().getUser().getUid()));
        this.f373b.add(n.a((int) R.string.str_set));
        new a(this, this, this.f373b, arrayList, null, getSupportFragmentManager());
    }
}

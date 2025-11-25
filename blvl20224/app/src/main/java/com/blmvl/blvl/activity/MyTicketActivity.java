package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import com.blmvl.blvl.fragment.MyTicketFragment;
import e.c.a.k.m;
import e.f.a.d.g;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyTicketActivity extends AbsActivity {

    /* loaded from: classes.dex */
    public class a extends g {
        public a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, list, viewPager);
        }

        @Override // e.f.a.d.g
        public boolean a() {
            return true;
        }

        @Override // e.f.a.d.g
        public c c(Context context) {
            return m.a(context, MyTicketActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public final void G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.str_available_use));
        arrayList.add(getString(R.string.str_used));
        arrayList.add(getString(R.string.str_expired));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(MyTicketFragment.a(1));
        arrayList2.add(MyTicketFragment.a(2));
        arrayList2.add(MyTicketFragment.a(3));
        new a(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_my_ticket));
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_my_ticket;
    }
}

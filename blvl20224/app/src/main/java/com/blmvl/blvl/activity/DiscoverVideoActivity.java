package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import com.blmvl.blvl.fragment.DiscoverVideoListFragment;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class DiscoverVideoActivity extends AbsActivity {
    public static void a(Context context) {
        s.a(context, DiscoverVideoActivity.class);
    }

    public final void G() {
        try {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, DiscoverVideoListFragment.c(2));
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_latest_upload;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_discover_video));
        G();
    }
}

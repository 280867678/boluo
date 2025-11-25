package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import com.blmvl.blvl.fragment.LatestUploadFragment;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class LatestUploadActivity extends AbsActivity {
    public static void a(Context context) {
        s.a(context, LatestUploadActivity.class);
    }

    public final void G() {
        try {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, LatestUploadFragment.c(2));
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
        d(getString(R.string.str_latest_upload));
        G();
    }
}

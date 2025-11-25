package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import com.blmvl.blvl.dialog.VideoCollectDetailFragment;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCollectDetailActivity extends AbsActivity {
    public static void a(Context context, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i2);
        s.a(context, VideoCollectDetailActivity.class, bundle);
    }

    public final void G() {
        try {
            int i2 = getIntent().getExtras().getInt("VIDEO_COLLECT_ID", -1);
            if (i2 == -1) {
                finish();
                return;
            }
            d(getString(R.string.str_video_collect_detail));
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, VideoCollectDetailFragment.d(i2));
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_collect_detail;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
    }
}

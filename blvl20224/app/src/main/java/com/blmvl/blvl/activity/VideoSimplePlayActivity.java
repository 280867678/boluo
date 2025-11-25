package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.gyf.immersionbar.BarHide;
import e.f.a.d.h;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoSimplePlayActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public LongVideoPlayer f627b;

    /* renamed from: c  reason: collision with root package name */
    public String f628c;

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.a(BarHide.FLAG_HIDE_STATUS_BAR);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        try {
            this.f627b = (LongVideoPlayer) findViewById(R.id.video_play);
            this.f627b.setLooping(true);
            this.f627b.setSimpleView();
            if (Build.VERSION.SDK_INT >= 29) {
                this.f628c = h.a(this, Uri.parse(this.f628c));
            }
            LongVideoPlayer longVideoPlayer = this.f627b;
            longVideoPlayer.setUp("file://" + this.f628c, false, "");
            this.f627b.startPlayLogic();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.f628c = getIntent().getStringExtra("url");
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LongVideoPlayer longVideoPlayer = this.f627b;
        if (longVideoPlayer != null) {
            longVideoPlayer.release();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        LongVideoPlayer longVideoPlayer = this.f627b;
        if (longVideoPlayer != null) {
            longVideoPlayer.onVideoPause();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_simple_play;
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, VideoSimplePlayActivity.class);
        intent.putExtra("url", str);
        context.startActivity(intent);
    }
}

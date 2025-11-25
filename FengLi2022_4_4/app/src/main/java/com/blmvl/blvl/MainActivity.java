package com.blmvl.blvl;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.blmvl.blvl.activity.AbsActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AbsActivity {
    /* renamed from: e */
    public ComViewPagerHelper f598e;

    /* renamed from: f */
    public ImageView f599f;

    /* renamed from: g */
    public ImageView f600g;

    /* renamed from: h */
    public FrameLayout f601h;

    /* renamed from: b */
    public long f595b = 0;

    /* renamed from: c */
    public List<String> f596c = new ArrayList();

    /* renamed from: d */
    public List<Integer> f597d = new ArrayList();

    /* renamed from: i */
    public int f602i = 0;

    /* renamed from: j */
    public boolean f603j = false;

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21042G();
        m21039R();
        m21040Q();
//        SLLiveSDK.getSingleton().loadOperationActivityDialog(this);
//        SLLiveSDK.getSingleton().initAnim();
//        LogUtil.m9410a("BL_MAIN_PAGE");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_main;
    }


    public final void m21042G() {
        this.f596c.add(CustomWordUtil.m9463a((int) R.string.str_home));
        this.f596c.add(CustomWordUtil.m9463a((int) R.string.featured));
        if (SpUtil.m9573D().m9515y()) {
            this.f596c.add(CustomWordUtil.m9463a((int) R.string.live));
        }
        if (SpUtil.m9573D().m9574C() == 1) {
            this.f596c.add(CustomWordUtil.m9463a((int) R.string.str_game));
        }
        this.f596c.add(CustomWordUtil.m9463a((int) R.string.mine));
        ArrayList arrayList = new ArrayList();
        arrayList.add(HomeFragment.newInstance());
        arrayList.add(MainVideoFeaturedFragment.newInstance());
        if (SpUtil.m9573D().m9515y()) {
            arrayList.add(LiveHomeFragment.newInstance(false));
        }
        if (SpUtil.m9573D().m9574C() == 1) {
            arrayList.add(GameFragment.m20456b("/api/game/index", 2));
        }
        arrayList.add(MineFragment.newInstance());
        this.f597d.add(Integer.valueOf((int) R.drawable.ic_video_seletor));
        this.f597d.add(Integer.valueOf((int) R.drawable.ic_featured_seletor));
        if (SpUtil.m9573D().m9515y()) {
            this.f597d.add(Integer.valueOf((int) R.drawable.ic_live_seletor));
        }
        if (SpUtil.m9573D().m9574C() == 1) {
            this.f597d.add(Integer.valueOf((int) R.drawable.ic_game_seletor));
        }
        this.f597d.add(Integer.valueOf((int) R.drawable.ic_mine_seletor));
        this.f598e = new C0639a(this, this, this.f596c, arrayList, this.f597d, getSupportFragmentManager());
    }


}
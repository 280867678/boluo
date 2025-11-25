package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.TagVideoListFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.m;
import e.c.a.k.v;
import e.f.a.d.n;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class TagVideoActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public String f521b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f522c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f523d;

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f524e;

    /* renamed from: f  reason: collision with root package name */
    public MyViewPager f525f;

    /* renamed from: g  reason: collision with root package name */
    public List<String> f526g = null;

    /* renamed from: h  reason: collision with root package name */
    public AppBarLayout f527h;

    /* loaded from: classes.dex */
    public class a implements AppBarLayout.OnOffsetChangedListener {
        public a() {
        }

        @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) TagVideoActivity.this.f524e.getLayoutParams();
            if (i2 == 0) {
                layoutParams.gravity = GravityCompat.START;
                layoutParams.setMargins(20, 0, 0, 0);
                TagVideoActivity.this.f523d.setVisibility(8);
                TagVideoActivity.this.f522c.setVisibility(0);
            } else if (i2 <= (-n.a(TagVideoActivity.this, 44))) {
                layoutParams.gravity = 17;
                TagVideoActivity.this.f523d.setVisibility(0);
                TagVideoActivity.this.f522c.setVisibility(4);
            } else {
                TagVideoActivity.this.f523d.setVisibility(8);
                TagVideoActivity.this.f522c.setVisibility(0);
            }
            TagVideoActivity.this.f524e.setLayoutParams(layoutParams);
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {
        public b() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (TagVideoActivity.this.f526g == null) {
                return 0;
            }
            return TagVideoActivity.this.f526g.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, TagVideoActivity.this.f526g, TagVideoActivity.this.f525f, 17, TagVideoActivity.this.getResources().getColor(R.color.color_999), TagVideoActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, TagVideoActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public final void G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TagVideoListFragment.a(this.f521b, "newest"));
        arrayList.add(TagVideoListFragment.a(this.f521b, "hottest"));
        this.f525f.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    public final void N() {
        this.f526g = new ArrayList();
        this.f526g.add(e.c.a.k.n.a((int) R.string.str_latest));
        this.f526g.add(e.c.a.k.n.a((int) R.string.str_hottest));
    }

    public final void Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new b());
            this.f524e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f524e, this.f525f);
            this.f525f.setCurrentItem(0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        this.f522c = (ImageView) findViewById(R.id.img_back);
        this.f523d = (ImageView) findViewById(R.id.img_back_1);
        this.f522c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagVideoActivity.this.a(view);
            }
        });
        this.f523d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagVideoActivity.this.b(view);
            }
        });
        this.f524e = (MagicIndicator) findViewById(R.id.indicator);
        this.f525f = (MyViewPager) findViewById(R.id.viewPager);
        d(this.f521b);
        N();
        G();
        Q();
        this.f527h = (AppBarLayout) findViewById(R.id.appBarLayout);
        this.f527h.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new a());
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 15 || positionChangeEvent.getFrom() == 16) {
                this.f527h.setExpanded(false, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_tag;
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, TagVideoActivity.class);
        intent.putExtra("key_tag", str);
        context.startActivity(intent);
    }

    public /* synthetic */ void b(View view) {
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            if (getIntent() == null) {
                finish();
                return;
            }
            this.f521b = getIntent().getStringExtra("key_tag");
            if (TextUtils.isEmpty(this.f521b)) {
                finish();
                return;
            }
            R();
            h.a.a.c.d().c(this);
            v.a("BL_TAG_VIDEO_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}

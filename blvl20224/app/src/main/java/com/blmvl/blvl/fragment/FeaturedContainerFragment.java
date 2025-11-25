package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.event.RefreshFeaturedVideoEvent;
import com.blmvl.blvl.event.RefreshFeaturedVideoListEvent;
import com.blmvl.blvl.event.VideoPauseEvent;
import com.blmvl.blvl.fragment.FeaturedContainerFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import e.c.a.k.n;
import e.f.a.d.e0;
import e.f.b.a.e.c.a.d;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class FeaturedContainerFragment extends AbsFragment {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f743b;

    /* renamed from: c  reason: collision with root package name */
    public MyViewPager f744c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f745d = null;

    /* renamed from: e  reason: collision with root package name */
    public FrameLayout f746e;

    /* loaded from: classes.dex */
    public class a implements ViewPager.OnPageChangeListener {
        public a(FeaturedContainerFragment featuredContainerFragment) {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            if (i2 == 0) {
                h.a.a.c.d().a(new VideoPauseEvent(1));
            } else {
                h.a.a.c.d().a(new VideoPauseEvent(2));
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {
        public b() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (FeaturedContainerFragment.this.f745d == null) {
                return 0;
            }
            return FeaturedContainerFragment.this.f745d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) FeaturedContainerFragment.this.f745d.get(i2));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(FeaturedContainerFragment.this.getResources().getColor(R.color.color_80fff));
            scaleTransitionPagerTitleView.setSelectedColor(FeaturedContainerFragment.this.getResources().getColor(R.color.white));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            FeaturedContainerFragment.this.f744c.setCurrentItem(i2);
            if (i2 == 0) {
                h.a.a.c.d().a(new RefreshFeaturedVideoListEvent(2));
            } else {
                h.a.a.c.d().a(new RefreshFeaturedVideoListEvent(1));
            }
        }

        @Override // e.f.b.a.e.c.a.a
        public e.f.b.a.e.c.a.c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(e.f.b.a.e.b.a(context, 3.0d));
            linePagerIndicator.setLineWidth(e.f.b.a.e.b.a(context, 16.0d));
            linePagerIndicator.setRoundRadius(e.f.b.a.e.b.a(context, 5.0d));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            linePagerIndicator.setColors(Integer.valueOf(FeaturedContainerFragment.this.getResources().getColor(R.color.white)));
            return linePagerIndicator;
        }
    }

    /* loaded from: classes.dex */
    public class c extends ColorDrawable {
        public c() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return e.f.b.a.e.b.a((Context) Objects.requireNonNull(FeaturedContainerFragment.this.getContext()), 20.0d);
        }
    }

    public /* synthetic */ void c(View view) {
        SearchActivity.a(getContext());
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onRefreshFeaturedVideoEvent(RefreshFeaturedVideoEvent refreshFeaturedVideoEvent) {
        try {
            if (this.f744c.getCurrentItem() == 0) {
                h.a.a.c.d().a(new RefreshFeaturedVideoListEvent(2));
            } else {
                h.a.a.c.d().a(new RefreshFeaturedVideoListEvent(1));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_featured_container;
    }

    public final void t() {
        this.f745d = new ArrayList();
        this.f745d.add(n.a((int) R.string.follow));
        this.f745d.add(n.a((int) R.string.featured));
        ArrayList arrayList = new ArrayList();
        arrayList.add(FeaturedVideoFragment.b(2));
        arrayList.add(FeaturedVideoFragment.b(1));
        this.f744c.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
        this.f744c.addOnPageChangeListener(new a(this));
    }

    public final void v() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new b());
            this.f743b.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer();
            titleContainer.setShowDividers(2);
            titleContainer.setDividerDrawable(new c());
            e.f.b.a.c.a(this.f743b, this.f744c);
            this.f744c.setCurrentItem(1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        b(view);
        t();
        v();
        h.a.a.c.d().c(this);
    }

    public final void b(View view) {
        this.f743b = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f744c = (MyViewPager) view.findViewById(R.id.viewPager);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f743b.getLayoutParams();
        layoutParams.topMargin = e0.c(getContext());
        this.f743b.setLayoutParams(layoutParams);
        this.f746e = (FrameLayout) view.findViewById(R.id.layout_search);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f746e.getLayoutParams();
        layoutParams2.topMargin = e0.c(getContext());
        this.f746e.setLayoutParams(layoutParams2);
        this.f746e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FeaturedContainerFragment.this.c(view2);
            }
        });
    }
}

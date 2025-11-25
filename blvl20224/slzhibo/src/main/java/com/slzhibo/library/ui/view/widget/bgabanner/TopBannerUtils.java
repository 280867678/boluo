package com.slzhibo.library.ui.view.widget.bgabanner;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class TopBannerUtils implements BGAViewPager.a, ViewPager.OnPageChangeListener {

    /* renamed from: b  reason: collision with root package name */
    public Context f5052b;

    /* renamed from: c  reason: collision with root package name */
    public BGAViewPager f5053c;

    /* renamed from: d  reason: collision with root package name */
    public HdLotteryWindowView f5054d;

    /* renamed from: e  reason: collision with root package name */
    public QMNoticeWindow f5055e;

    /* renamed from: f  reason: collision with root package name */
    public List<View> f5056f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public int f5057g = 5000;

    /* renamed from: h  reason: collision with root package name */
    public c f5058h;

    /* renamed from: i  reason: collision with root package name */
    public int f5059i;
    public float j;
    public d k;
    public QMInteractTaskEntity l;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TopBannerUtils.this.k != null) {
                TopBannerUtils.this.k.onClick(view);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TopBannerUtils.this.k != null) {
                TopBannerUtils.this.k.onClick(view);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<TopBannerUtils> f5062b;

        public /* synthetic */ c(TopBannerUtils topBannerUtils, a aVar) {
            this(topBannerUtils);
        }

        @Override // java.lang.Runnable
        public void run() {
            TopBannerUtils topBannerUtils = this.f5062b.get();
            if (topBannerUtils != null) {
                topBannerUtils.l();
                topBannerUtils.n();
            }
        }

        public c(TopBannerUtils topBannerUtils) {
            this.f5062b = new WeakReference<>(topBannerUtils);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(View view);

        void onClick(View view);
    }

    /* loaded from: classes2.dex */
    public static class e extends PagerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public List<View> f5063a;

        public e(List<View> list) {
            this.f5063a = list;
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            if (this.f5063a.size() > 1) {
                return Integer.MAX_VALUE;
            }
            return this.f5063a.size();
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        @Override // android.support.v4.view.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i2) {
            View view = this.f5063a.get(i2 % this.f5063a.size());
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }
    }

    public TopBannerUtils(BGAViewPager bGAViewPager, Context context) {
        this.f5052b = context;
        this.f5053c = bGAViewPager;
        e();
    }

    public void d() {
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.a();
        }
    }

    public final void e() {
        this.f5053c.setPageChangeDuration(800);
        this.f5053c.addOnPageChangeListener(this);
        this.f5053c.setAutoPlayDelegate(this);
        this.f5053c.setAdapter(new e(this.f5056f));
        this.f5058h = new c(this, null);
    }

    public boolean f() {
        List<View> list = this.f5056f;
        return list == null || list.isEmpty();
    }

    public void g() {
        HdLotteryWindowView hdLotteryWindowView = this.f5054d;
        if (hdLotteryWindowView != null) {
            this.f5056f.remove(hdLotteryWindowView);
            this.f5054d = null;
            this.f5053c.setAdapter(new e(this.f5056f));
            a();
        }
    }

    public void h() {
        HdLotteryWindowView hdLotteryWindowView = this.f5054d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.c();
        }
    }

    public void i() {
        o();
        this.f5056f.clear();
        this.f5053c.setAdapter(null);
        HdLotteryWindowView hdLotteryWindowView = this.f5054d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.d();
            this.f5054d = null;
        }
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.c();
            this.l = null;
            this.f5055e = null;
        }
    }

    public void j() {
        HdLotteryWindowView hdLotteryWindowView = this.f5054d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.d();
            this.f5056f.remove(this.f5054d);
            this.f5054d = null;
            this.f5053c.setAdapter(new e(this.f5056f));
            a();
        }
    }

    public void k() {
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.c();
            this.f5056f.remove(this.f5055e);
            this.f5055e = null;
            this.l = null;
            this.f5053c.setAdapter(new e(this.f5056f));
            a();
        }
    }

    public final void l() {
        BGAViewPager bGAViewPager = this.f5053c;
        bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
    }

    public void m() {
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.d();
        }
    }

    public final void n() {
        o();
        if (this.f5056f.size() > 1) {
            this.f5053c.postDelayed(this.f5058h, this.f5057g);
        }
    }

    public final void o() {
        c cVar = this.f5058h;
        if (cVar != null) {
            this.f5053c.removeCallbacks(cVar);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
        this.f5059i = i2;
        this.j = f2;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
    }

    public void a(d dVar) {
        this.k = dVar;
    }

    public QMInteractTaskEntity b() {
        return this.l;
    }

    public boolean c() {
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        return qMNoticeWindow != null && this.f5056f.contains(qMNoticeWindow);
    }

    public void a(boolean z, String str, long j) {
        HdLotteryWindowView hdLotteryWindowView = this.f5054d;
        if (hdLotteryWindowView != null) {
            hdLotteryWindowView.a(z, j);
            return;
        }
        this.f5054d = new HdLotteryWindowView(this.f5052b);
        this.f5054d.setOnHdLotteryCallback(this.k);
        this.f5054d.a(z, j);
        this.f5054d.setOnClickListener(new a());
        this.f5056f.add(this.f5054d);
        this.f5053c.setAdapter(new e(this.f5056f));
        a();
    }

    public final void a() {
        if (this.f5056f.size() > 1) {
            n();
            this.f5053c.setCurrentItem(this.f5056f.size() - 1);
        } else if (this.f5056f.size() == 0) {
            o();
        } else {
            o();
            this.f5053c.setCurrentItem(0);
        }
    }

    public void a(QMInteractTaskEntity qMInteractTaskEntity) {
        this.l = qMInteractTaskEntity;
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.a(this.l);
            return;
        }
        this.f5055e = new QMNoticeWindow(this.f5052b);
        this.f5055e.a(this.l);
        this.f5055e.setOnClickListener(new b());
        this.f5056f.add(this.f5055e);
        this.f5053c.setAdapter(new e(this.f5056f));
        a();
    }

    public void a(int i2) {
        QMNoticeWindow qMNoticeWindow = this.f5055e;
        if (qMNoticeWindow != null) {
            qMNoticeWindow.setProgressValue(i2);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.a
    public void a(float f2) {
        BGAViewPager bGAViewPager = this.f5053c;
        if (bGAViewPager == null) {
            return;
        }
        if (this.f5059i < bGAViewPager.getCurrentItem()) {
            if (f2 > 400.0f || (this.j < 0.7f && f2 > -400.0f)) {
                this.f5053c.setBannerCurrentItemInternal(this.f5059i, true);
            } else {
                this.f5053c.setBannerCurrentItemInternal(this.f5059i + 1, true);
            }
        } else if (this.f5059i != this.f5053c.getCurrentItem()) {
            this.f5053c.setBannerCurrentItemInternal(this.f5059i, true);
        } else if (f2 < -400.0f || (this.j > 0.3f && f2 < 400.0f)) {
            this.f5053c.setBannerCurrentItemInternal(this.f5059i + 1, true);
        } else {
            this.f5053c.setBannerCurrentItemInternal(this.f5059i, true);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.a
    public void a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            n();
        } else {
            o();
        }
    }
}

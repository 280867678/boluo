package com.slzhibo.library.ui.activity.live;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
import com.slzhibo.library.ui.view.widget.CustomVerticalViewPager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.b.a.b.m;
import e.t.a.i.k0.k;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SLLiveActivity extends BaseActivity<e.t.a.e.a> implements SLLiveFragment.k2 {
    public CustomVerticalViewPager n;
    public FragmentManager o;
    public RelativeLayout p;
    public FrameLayout q;
    public SLLiveFragment r;
    public d s;
    public int u;
    public ArrayList<LiveEntity> x;
    public LiveEntity y;
    public String z;
    public boolean t = false;
    public int v = -1;
    public int w = -1;

    /* loaded from: classes2.dex */
    public class a extends ViewPager.SimpleOnPageChangeListener {
        public a() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            SLLiveActivity.this.u = i2;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements e.t.a.i.l0.c.d {
        public b(SLLiveActivity sLLiveActivity) {
        }

        @Override // e.t.a.i.l0.c.d
        public void a(boolean z, List<String> list, List<String> list2) {
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<List<LiveEntity>> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(List<LiveEntity> list) {
            SLLiveActivity.this.x = new ArrayList(list);
            SLLiveActivity.this.s.notifyDataSetChanged();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends PagerAdapter {
        public d() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
            viewGroup.removeView(viewGroup.findViewById(i2));
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            return (SLLiveActivity.this.x.isEmpty() || SLLiveActivity.this.x.size() == 1) ? 1 : Integer.MAX_VALUE;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i2) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_view_room_item, (ViewGroup) null);
            inflate.setId(i2);
            ImageView imageView = (ImageView) inflate.findViewById(R$id.anchor_img);
            if (SLLiveActivity.this.x.size() > 0) {
                LiveEntity l = SLLiveActivity.this.l(i2);
                if (l != null) {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.f3100c, imageView, TextUtils.isEmpty(l.liveCoverUrl) ? l.avatar : l.liveCoverUrl, R$drawable.fq_shape_default_cover_bg);
                } else {
                    GlideUtils.loadImageBlur(SLLiveActivity.this.f3100c, imageView, null, R$drawable.fq_shape_default_cover_bg);
                }
            }
            viewGroup.addView(inflate);
            return inflate;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public /* synthetic */ d(SLLiveActivity sLLiveActivity, a aVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_sl_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.service.NetworkChangeReceiver.a
    public void h(int i2) {
        try {
            if (i2 != -1) {
                if (i2 == 0) {
                    i0();
                }
            } else if (this.r != null && this.r.isAdded()) {
                this.r.U0();
            }
        } catch (Exception unused) {
        }
    }

    public final void h0() {
        e.t.a.i.l0.b.a(this).a("android.permission.RECORD_AUDIO").a(new b(this));
    }

    public final void i0() {
        if (!m.a().a(ConstantUtils.SHOW_MOBIE_TIP, false)) {
            SLLiveFragment sLLiveFragment = this.r;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
                this.r.O0();
            }
        } else if (!BaseActivity.m) {
            BaseActivity.m = true;
            j(R$string.fq_mobile_tip);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_title_user_watch_live));
        this.p = (RelativeLayout) LayoutInflater.from(this).inflate(R$layout.fq_view_room_container, (ViewGroup) null);
        this.q = (FrameLayout) this.p.findViewById(R$id.fragment_container);
        this.n = (CustomVerticalViewPager) findViewById(R$id.view_pager);
        this.r = SLLiveFragment.b(this.y, this.z);
        this.o = getSupportFragmentManager();
        this.s = new d(this, null);
        this.n.setOnPageChangeListener(new a());
        this.n.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: e.t.a.h.a.b.i
            @Override // android.support.v4.view.ViewPager.PageTransformer
            public final void transformPage(View view, float f2) {
                SLLiveActivity.this.a(view, f2);
            }
        });
        this.n.setAdapter(this.s);
        if (this.x.size() > 1) {
            this.n.setCurrentItem((this.x.size() * 1000) + this.w);
        }
        h0();
    }

    public final int k(int i2) {
        if (i2 < 0 || i2 >= this.x.size()) {
            return 0;
        }
        return i2;
    }

    public final LiveEntity l(int i2) {
        ArrayList<LiveEntity> arrayList = this.x;
        return arrayList.get(k(i2 % arrayList.size()));
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        this.x = k.d().c();
        this.y = k.d().a();
        this.w = k.d().b();
        this.z = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.k2
    public void u() {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle(), new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    @Override // com.slzhibo.library.ui.activity.live.SLLiveFragment.k2
    public void b(boolean z) {
        this.n.setScroll(z);
    }

    public /* synthetic */ void a(View view, float f2) {
        View findViewById;
        ViewGroup viewGroup = (ViewGroup) view;
        if (!(f2 >= 0.0f || viewGroup.getId() == this.u || (findViewById = viewGroup.findViewById(R$id.room_container)) == null || findViewById.getParent() == null || !(findViewById.getParent() instanceof ViewGroup))) {
            SLLiveFragment sLLiveFragment = this.r;
            if (sLLiveFragment != null && sLLiveFragment.isAdded()) {
                this.r.S0();
            }
            ((ViewGroup) findViewById.getParent()).removeView(findViewById);
        }
        int id = viewGroup.getId();
        int i2 = this.u;
        if (id == i2 && f2 == 0.0f && i2 != this.v) {
            if (this.p.getParent() != null && (this.p.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.p.getParent()).removeView(this.p);
            }
            a(viewGroup, this.u);
        }
    }

    public final void a(ViewGroup viewGroup, int i2) {
        if (!this.t) {
            this.o.beginTransaction().add(this.q.getId(), this.r).commitAllowingStateLoss();
            this.t = true;
        } else if (this.x.size() > 0) {
            this.r.a(l(i2), "1");
        }
        viewGroup.addView(this.p);
        this.v = i2;
    }
}

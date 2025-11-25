package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.db.SearchKeywordEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.KeywordEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.activity.home.SearchActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.adapter.MenuTabAdapter;
import com.slzhibo.library.ui.adapter.SearchKeywordAdapter;
import com.slzhibo.library.ui.fragment.SearchAllFragment;
import com.slzhibo.library.ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.ui.fragment.SearchLiveFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.headview.SearchHistoryHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.ui.view.widget.tagview.TagView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.a.a.z;
import e.t.a.h.e.g1;
import e.t.a.h.f.g.y0;
import e.t.a.h.f.k.u.e.c.a.d;
import e.t.a.i.a0;
import e.t.a.i.h;
import e.t.a.i.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchActivity extends BaseActivity<g1> implements y0, SearchAllFragment.a {
    public boolean A;
    public RecyclerView n;
    public RecyclerView o;
    public LinearLayout p;
    public ViewPager q;
    public EditText r;
    public FrameLayout s;
    public MagicIndicator t;
    public List<BaseFragment> u;
    public HomeLiveAdapter v;
    public SearchHistoryHeadView w;
    public SearchKeywordAdapter x;
    public boolean y;
    public boolean z;

    /* loaded from: classes2.dex */
    public class a implements TagView.c {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2, String str) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void b(int i2, String str) {
            SearchActivity.this.y = true;
            SearchActivity.this.z = true;
            SearchActivity.this.A = false;
            SearchActivity.this.k(str);
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void c(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements TagView.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2, String str) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void b(int i2, String str) {
            SearchActivity.this.y = true;
            SearchActivity.this.A = true;
            SearchActivity.this.z = false;
            SearchActivity.this.k(str);
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void c(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f3139b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f3140c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ViewPager f3141d;

        public c(SearchActivity searchActivity, List list, List list2, ViewPager viewPager) {
            this.f3139b = list;
            this.f3140c = list2;
            this.f3141d = viewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            List list = this.f3139b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText((CharSequence) this.f3140c.get(i2));
            simplePagerTitleView.setTextSize(18.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color));
            final ViewPager viewPager = this.f3141d;
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i2);
                }
            });
            return simplePagerTitleView;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public e.t.a.h.f.k.u.e.c.a.c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(e.b.a.b.d.a(2.0f));
            linePagerIndicator.setRoundRadius(e.t.a.h.f.k.u.e.b.a(context, 3.0d));
            linePagerIndicator.setLineWidth(e.b.a.b.d.a(18.0f));
            linePagerIndicator.setMode(2);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_search;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.a.c0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                SearchActivity.this.l0();
            }
        });
        findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.this.a(view);
            }
        });
        this.w.setOnTagClickListener(new a(), new b());
        this.w.findViewById(R$id.tv_clear).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.this.b(view);
            }
        });
        this.r.setOnClickListener(z.f11908b);
        this.r.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.t.a.h.a.a.d0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return SearchActivity.this.a(textView, i2, keyEvent);
            }
        });
        this.x.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.a0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                SearchActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.v.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.a.y
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                SearchActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.ui.fragment.SearchAllFragment.a
    public void e(int i2) {
        if (i2 >= 0) {
            this.q.setCurrentItem(i2);
        }
    }

    @Override // e.t.a.h.f.g.y0
    public void h(List<LabelEntity> list) {
        this.w.b(list);
    }

    public final void h0() {
        ((DefaultItemAnimator) this.n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.w = new SearchHistoryHeadView(this.f3100c);
        this.v = new HomeLiveAdapter(R$layout.fq_item_list_live_view_new);
        this.n.setLayoutManager(new GridLayoutManager(this.f3100c, 2));
        this.n.setHasFixedSize(true);
        this.n.addItemDecoration(new RVDividerLive(this.f3100c, R$color.fq_colorWhite, true, false));
        this.n.setAdapter(this.v);
        this.v.bindToRecyclerView(this.n);
        this.v.addHeaderView(this.w);
        this.w.a(h.a(SearchKeywordEntity.class, "insertTime desc"));
    }

    public final void i0() {
        this.u = new ArrayList();
        this.u.add(SearchAllFragment.newInstance());
        this.u.add(SearchAnchorFragment.newInstance());
        this.u.add(SearchLiveFragment.newInstance());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_hit_home_search));
        this.n = (RecyclerView) findViewById(R$id.recycler_view);
        this.o = (RecyclerView) findViewById(R$id.recycler_view_keyword);
        this.p = (LinearLayout) findViewById(R$id.ll_view_pager);
        this.t = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.q = (ViewPager) findViewById(R$id.view_pager);
        this.r = (EditText) findViewById(R$id.et_search);
        this.s = (FrameLayout) findViewById(R$id.fl_keyword_bg);
        j0();
        h0();
        ((g1) this.f3101d).a(this.f3103f);
        ((g1) this.f3101d).i();
        k0();
    }

    public final void j(String str) {
        if (this.u == null) {
            i0();
            a(this.f3100c, getSupportFragmentManager(), this.t, this.q, this.u, Arrays.asList(this.f3100c.getResources().getStringArray(R$array.fq_search_tab_menu)), 0);
        }
        int i2 = 4;
        this.s.setVisibility(4);
        this.p.setVisibility(TextUtils.isEmpty(str) ? 4 : 0);
        RecyclerView recyclerView = this.n;
        if (TextUtils.isEmpty(str)) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        h.a.a.c.d().b(new SearchEvent(str, this.z, this.A));
    }

    public final void j0() {
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.o.addItemDecoration(new RVDividerLinear(this.f3100c, R$color.fq_view_divider_color));
        this.x = new SearchKeywordAdapter(R$layout.fq_item_list_search_keyword);
        this.o.setAdapter(this.x);
        this.x.bindToRecyclerView(this.o);
    }

    public final void k(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.r.setText(str);
            this.r.setSelection(str.length());
            h.j(str);
            j(str);
        }
    }

    public final void k0() {
    }

    public /* synthetic */ void l0() {
        ((g1) this.f3101d).a(this.f3103f);
        ((g1) this.f3101d).i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof KeywordEvent) {
            this.w.a(h.a(SearchKeywordEntity.class, "insertTime desc"));
        }
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    @Override // e.t.a.h.f.g.y0
    public void q(List<LiveEntity> list) {
        this.v.setNewData(list);
    }

    public /* synthetic */ void b(View view) {
        h.a(SearchKeywordEntity.class);
        this.w.a(new ArrayList());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public g1 z() {
        return new g1(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        a0.a(this.f3099b);
        onBackPressed();
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            a0.a(this.f3099b);
            AppUtils.startSLLiveActivity(this.f3100c, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    public /* synthetic */ boolean a(TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 == 3) {
            String trim = this.r.getText().toString().trim();
            if (j.a(trim)) {
                j(R$string.fq_no_emoji_search);
                return true;
            } else if (TextUtils.isEmpty(trim)) {
                j(R$string.fq_text_search_content);
                return false;
            } else {
                a0.a(this.f3099b);
                h.j(trim);
                this.A = false;
                this.z = false;
                j(trim);
            }
        }
        return true;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LabelEntity item = this.x.getItem(i2);
        if (item != null && !TextUtils.isEmpty(item.keyword)) {
            this.A = false;
            this.z = false;
            j(item.keyword);
        }
    }

    public final void a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<String> list2, int i2) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
        viewPager.setAdapter(new MenuTabAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new c(this, list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        e.t.a.h.f.k.u.c.a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i2);
    }
}

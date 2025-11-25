package com.blmvl.blvl.fragment;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SearchNormalTagAdapter;
import com.blmvl.blvl.bean.SearchNormalInfoBean;
import com.blmvl.blvl.event.SearchKeyWordEvent;
import com.blmvl.blvl.fragment.SearchNormalFragment;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.view.banner.XBanner;
import com.comod.baselib.view.flow.AutoFlowLayout;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.c.a.k.i;
import e.c.a.k.v;
import h.a.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SearchNormalFragment extends AbsFragment {

    /* renamed from: b  reason: collision with root package name */
    public XBanner f837b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f838c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f839d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f840e;

    /* renamed from: f  reason: collision with root package name */
    public AutoFlowLayout f841f;

    /* renamed from: g  reason: collision with root package name */
    public SearchNormalTagAdapter f842g;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            SearchNormalInfoBean searchNormalInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (searchNormalInfoBean = (SearchNormalInfoBean) JSON.parseObject(str, SearchNormalInfoBean.class)) != null) {
                    List<AdBannerBean> ads = searchNormalInfoBean.getAds();
                    if (ads == null || ads.isEmpty()) {
                        SearchNormalFragment.this.f837b.setVisibility(8);
                    } else {
                        SearchNormalFragment.this.f837b.setVisibility(0);
                        i.a(SearchNormalFragment.this.getContext(), SearchNormalFragment.this.f837b, R.layout.xbanner_item_image, ads);
                    }
                    SearchNormalFragment.this.f842g.refreshAddItems(searchNormalInfoBean.getList());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f844b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List list, List list2) {
            super(list);
            this.f844b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                if (!TextUtils.isEmpty(((String) this.f844b.get(i2)).trim())) {
                    View inflate = LayoutInflater.from(SearchNormalFragment.this.getContext()).inflate(R.layout.item_bg_search_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f844b.get(i2)).trim()));
                    return inflate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public static SearchNormalFragment newInstance() {
        return new SearchNormalFragment();
    }

    public /* synthetic */ void c(View view) {
        b0.D().b();
        v();
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_search_normal;
    }

    public final void t() {
        d.q(new a());
    }

    public final void v() {
        List<String> p = b0.D().p();
        if (p == null || p.isEmpty()) {
            this.f840e.setVisibility(8);
            this.f841f.setVisibility(8);
            return;
        }
        this.f840e.setVisibility(0);
        this.f841f.setVisibility(0);
        b(p);
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        b(view);
        v();
        t();
        v.a("BL_SEARCH_NORMAL_PAGE");
    }

    public final void b(final List<String> list) {
        try {
            this.f841f.a();
            this.f841f.setAdapter(new b(list, list));
            this.f841f.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.g.w
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                public final void a(int i2, View view) {
                    SearchNormalFragment.a(list, i2, view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                c.d().a(new SearchKeyWordEvent((String) list.get(i2)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f837b = (XBanner) view.findViewById(R.id.banner);
        this.f837b.setVisibility(8);
        i.c(getContext(), this.f837b);
        this.f838c = (ImageView) view.findViewById(R.id.img_del);
        this.f838c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchNormalFragment.this.c(view2);
            }
        });
        this.f840e = (LinearLayout) view.findViewById(R.id.layout_history_tags_title);
        this.f841f = (AutoFlowLayout) view.findViewById(R.id.layout_history_tags);
        this.f840e.setVisibility(8);
        this.f841f.setVisibility(8);
        this.f839d = (RecyclerView) view.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f839d.setLayoutManager(linearLayoutManager);
        this.f842g = new SearchNormalTagAdapter();
        this.f839d.setAdapter(this.f842g);
    }
}

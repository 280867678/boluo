package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.ui.adapter.WeekStarRankingAdapter;
import com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerWeekStarReward;
import com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.h.f.k.u.e.c.a.d;
import e.t.a.i.b0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WeekStarRankingAdapter extends BaseMultiItemQuickAdapter<WeekStarRankingEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public FragmentManager f3511a;

    /* renamed from: b  reason: collision with root package name */
    public RVDividerHorizontalLinear f3512b;

    /* renamed from: c  reason: collision with root package name */
    public RVDividerWeekStarReward f3513c;

    /* renamed from: d  reason: collision with root package name */
    public RVDividerWeekStarReward f3514d;

    /* renamed from: g  reason: collision with root package name */
    public CommonNavigator f3517g;

    /* renamed from: h  reason: collision with root package name */
    public e.t.a.h.f.k.u.e.c.a.a f3518h;

    /* renamed from: i  reason: collision with root package name */
    public GiftTagAdapter f3519i;
    public c k;

    /* renamed from: e  reason: collision with root package name */
    public List<BaseFragment> f3515e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public List<GiftDownloadItemEntity> f3516f = new ArrayList();
    public int j = 0;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ WrapContentHeightViewPager f3520b;

        /* renamed from: com.slzhibo.library.ui.adapter.WeekStarRankingAdapter$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0028a implements CommonPagerTitleView.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f3522a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ View f3523b;

            public C0028a(TextView textView, View view) {
                this.f3522a = textView;
                this.f3523b = view;
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3) {
                this.f3522a.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_text_black));
                this.f3523b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_week_star_gift_tab_normal));
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3, float f2, boolean z) {
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3) {
                this.f3522a.setTextColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_tab_menu_text_select_color));
                this.f3523b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingAdapter.this.mContext, R$color.fq_week_star_gift_tab_selected));
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3, float f2, boolean z) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements View.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ int f3525b;

            public b(int i2) {
                this.f3525b = i2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WeekStarRankingAdapter.this.j = this.f3525b;
                a.this.f3520b.setCurrentItem(this.f3525b, false);
            }
        }

        public a(WrapContentHeightViewPager wrapContentHeightViewPager) {
            this.f3520b = wrapContentHeightViewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (WeekStarRankingAdapter.this.f3515e == null) {
                return 0;
            }
            return WeekStarRankingAdapter.this.f3515e.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public e.t.a.h.f.k.u.e.c.a.c a(Context context) {
            return null;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, int i2) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingAdapter.this.f3516f.get(i2);
            if (giftDownloadItemEntity == null) {
                return null;
            }
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R$layout.fq_layout_gift_tab_label_view, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R$id.tv_gift_name);
            textView.setText(b0.a(giftDownloadItemEntity.name, 3));
            GlideUtils.loadImage(WeekStarRankingAdapter.this.mContext, (ImageView) inflate.findViewById(R$id.iv_gift_img), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0028a(textView, inflate));
            commonPagerTitleView.setOnClickListener(new b(i2));
            return commonPagerTitleView;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewPager.OnPageChangeListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ MagicIndicator f3527b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ WrapContentHeightViewPager f3528c;

        public b(MagicIndicator magicIndicator, WrapContentHeightViewPager wrapContentHeightViewPager) {
            this.f3527b = magicIndicator;
            this.f3528c = wrapContentHeightViewPager;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            this.f3527b.a(i2);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            this.f3527b.a(i2, f2, i3);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            WeekStarRankingAdapter.this.j = i2;
            this.f3527b.b(i2);
            this.f3528c.a(i2);
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a();

        void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2);
    }

    public WeekStarRankingAdapter(FragmentManager fragmentManager, List<WeekStarRankingEntity> list) {
        super(list);
        this.f3511a = fragmentManager;
        a();
    }

    public void setListener(c cVar) {
        this.k = cVar;
    }

    public String b() {
        List<GiftDownloadItemEntity> list = this.f3516f;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f3516f.get(this.j).markId;
    }

    public final void a() {
        addItemType(1, R$layout.fq_layout_week_star_shine);
        addItemType(2, R$layout.fq_layout_week_star_contest);
        addItemType(3, R$layout.fq_layout_week_star_reward);
        addItemType(4, R$layout.fq_layout_week_star_reward);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, WeekStarRankingEntity weekStarRankingEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                List<GiftDownloadItemEntity> list = weekStarRankingEntity.giftLabelList;
                if (list != null) {
                    MagicIndicator magicIndicator = (MagicIndicator) baseViewHolder.getView(R$id.magic_indicator_contest);
                    WrapContentHeightViewPager wrapContentHeightViewPager = (WrapContentHeightViewPager) baseViewHolder.getView(R$id.view_pager_contest);
                    if (this.f3518h == null || this.f3519i == null) {
                        a(magicIndicator, wrapContentHeightViewPager);
                    }
                    a(list, wrapContentHeightViewPager);
                    this.f3518h.b();
                    this.f3519i.notifyDataSetChanged();
                    wrapContentHeightViewPager.setOffscreenPageLimit(this.f3515e.size());
                    wrapContentHeightViewPager.setCurrentItem(this.j, false);
                    baseViewHolder.getView(R$id.tv_week_star_rule_tip).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.b.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            WeekStarRankingAdapter.this.a(view);
                        }
                    });
                }
            } else if (itemViewType == 3) {
                baseViewHolder.setText(R$id.tv_reward_title, R$string.fq_week_star_anchor_reward);
                if (weekStarRankingEntity.anchorRewardList != null) {
                    if (this.f3514d == null) {
                        this.f3514d = new RVDividerWeekStarReward(this.mContext, R$color.fq_colorWhite);
                    }
                    RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_reward);
                    WeekStarRewardAdapter weekStarRewardAdapter = new WeekStarRewardAdapter(R$layout.fq_item_list_week_star_reward);
                    recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView.setHasFixedSize(true);
                    if (recyclerView.getItemDecorationCount() > 0) {
                        recyclerView.removeItemDecoration(this.f3514d);
                    }
                    recyclerView.addItemDecoration(this.f3514d);
                    recyclerView.setAdapter(weekStarRewardAdapter);
                    weekStarRewardAdapter.bindToRecyclerView(recyclerView);
                    weekStarRewardAdapter.setNewData(weekStarRankingEntity.anchorRewardList);
                }
            } else if (itemViewType == 4) {
                baseViewHolder.setText(R$id.tv_reward_title, R$string.fq_week_star_user_reward);
                if (weekStarRankingEntity.userRewardList != null) {
                    if (this.f3513c == null) {
                        this.f3513c = new RVDividerWeekStarReward(this.mContext, R$color.fq_colorWhite);
                    }
                    RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_reward);
                    WeekStarRewardAdapter weekStarRewardAdapter2 = new WeekStarRewardAdapter(R$layout.fq_item_list_week_star_reward);
                    recyclerView2.setLayoutManager(new GridLayoutManager(this.mContext, 2));
                    recyclerView2.setHasFixedSize(true);
                    if (recyclerView2.getItemDecorationCount() > 0) {
                        recyclerView2.removeItemDecoration(this.f3513c);
                    }
                    recyclerView2.addItemDecoration(this.f3513c);
                    recyclerView2.setAdapter(weekStarRewardAdapter2);
                    weekStarRewardAdapter2.bindToRecyclerView(recyclerView2);
                    weekStarRewardAdapter2.setNewData(weekStarRankingEntity.userRewardList);
                }
            }
        } else if (weekStarRankingEntity.shineList != null) {
            if (this.f3512b == null) {
                this.f3512b = new RVDividerHorizontalLinear(this.mContext, R$color.fq_color_transparent, 10.0f);
            }
            RecyclerView recyclerView3 = (RecyclerView) baseViewHolder.getView(R$id.recycler_view_shine);
            WeekStarShineAdapter weekStarShineAdapter = new WeekStarShineAdapter(R$layout.fq_item_list_week_star_shine);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            if (recyclerView3.getItemDecorationCount() > 0) {
                recyclerView3.removeItemDecoration(this.f3512b);
            }
            recyclerView3.addItemDecoration(this.f3512b);
            recyclerView3.setAdapter(weekStarShineAdapter);
            recyclerView3.setLayoutManager(linearLayoutManager);
            weekStarShineAdapter.bindToRecyclerView(recyclerView3);
            weekStarShineAdapter.setNewData(weekStarRankingEntity.shineList);
            weekStarShineAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: e.t.a.h.b.g
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    WeekStarRankingAdapter.this.a(baseQuickAdapter, view, i2);
                }
            });
        }
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        c cVar = this.k;
        if (cVar != null) {
            cVar.onItemClick(baseQuickAdapter, view, i2);
        }
    }

    public /* synthetic */ void a(View view) {
        c cVar = this.k;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void a(MagicIndicator magicIndicator, WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.f3519i = new GiftTagAdapter(this.f3515e, this.f3516f, this.f3511a);
        this.f3517g = new CommonNavigator(this.mContext);
        this.f3518h = new a(wrapContentHeightViewPager);
        this.f3517g.setAdapter(this.f3518h);
        magicIndicator.setNavigator(this.f3517g);
        wrapContentHeightViewPager.addOnPageChangeListener(new b(magicIndicator, wrapContentHeightViewPager));
        wrapContentHeightViewPager.setAdapter(this.f3519i);
        wrapContentHeightViewPager.a(0);
    }

    public final void a(List<GiftDownloadItemEntity> list, WrapContentHeightViewPager wrapContentHeightViewPager) {
        List<BaseFragment> list2 = this.f3515e;
        if (list2 != null) {
            list2.clear();
        }
        List<GiftDownloadItemEntity> list3 = this.f3516f;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                GiftDownloadItemEntity giftDownloadItemEntity = list.get(i2);
                a(RankingWeekStarAnchorFragment.a(giftDownloadItemEntity.markId, false, i2, wrapContentHeightViewPager), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl, giftDownloadItemEntity.markId);
            }
        }
    }

    public final void a(BaseFragment baseFragment, String str, String str2, String str3) {
        if (this.f3515e == null) {
            this.f3515e = new ArrayList();
        }
        if (this.f3516f == null) {
            this.f3516f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f3515e.add(baseFragment);
            GiftItemEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.name = str;
            giftItemEntity.imgurl = str2;
            giftItemEntity.markId = str3;
            this.f3516f.add(giftItemEntity);
        }
    }
}

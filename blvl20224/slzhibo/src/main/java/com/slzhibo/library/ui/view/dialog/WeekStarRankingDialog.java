package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.ui.adapter.GiftTagAdapter;
import com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.h.d.m;
import e.t.a.i.b0;
import f.a.a0.h;
import f.a.p;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WeekStarRankingDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public MagicIndicator f4548f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPager f4549g;
    public CommonNavigator j;
    public e.t.a.h.f.k.u.e.c.a.a k;
    public GiftTagAdapter l;
    public AnchorEntity m;

    /* renamed from: h  reason: collision with root package name */
    public List<BaseFragment> f4550h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public List<GiftDownloadItemEntity> f4551i = new ArrayList();
    public m n = null;

    /* loaded from: classes2.dex */
    public class a implements r<List<GiftDownloadItemEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(List<GiftDownloadItemEntity> list) {
            WeekStarRankingDialog.this.initFragmentLabelList(list);
            WeekStarRankingDialog.this.notifyDataSetChangedViewPager();
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements h<List<GiftDownloadItemEntity>, p<List<GiftDownloadItemEntity>>> {
        public b() {
        }

        /* renamed from: a */
        public p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return f.a.m.a(AppUtils.formatWeekStarGiftList(WeekStarRankingDialog.this.mContext, list));
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public c(WeekStarRankingDialog weekStarRankingDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewPager f4554b;

        /* loaded from: classes2.dex */
        public class a implements CommonPagerTitleView.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f4556a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ View f4557b;

            public a(TextView textView, View view) {
                this.f4556a = textView;
                this.f4557b = view;
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3) {
                this.f4556a.setTextColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_text_black));
                this.f4557b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_week_star_gift_tab_normal));
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3, float f2, boolean z) {
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3) {
                this.f4556a.setTextColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_tab_menu_text_select_color));
                this.f4557b.setBackgroundColor(ContextCompat.getColor(WeekStarRankingDialog.this.mContext, R$color.fq_week_star_gift_tab_selected));
            }

            @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3, float f2, boolean z) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements View.OnClickListener {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ int f4559b;

            public b(int i2) {
                this.f4559b = i2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.this.f4554b.setCurrentItem(this.f4559b);
            }
        }

        public d(ViewPager viewPager) {
            this.f4554b = viewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (WeekStarRankingDialog.this.f4550h == null) {
                return 0;
            }
            return WeekStarRankingDialog.this.f4550h.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public e.t.a.h.f.k.u.e.c.a.c a(Context context) {
            return null;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public e.t.a.h.f.k.u.e.c.a.d a(Context context, int i2) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingDialog.this.f4551i.get(i2);
            if (giftDownloadItemEntity == null) {
                return null;
            }
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R$layout.fq_layout_gift_tab_label_view, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R$id.tv_gift_name);
            textView.setText(b0.a(giftDownloadItemEntity.name, 3));
            GlideUtils.loadImage(WeekStarRankingDialog.this.mContext, (ImageView) inflate.findViewById(R$id.iv_gift_img), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnPagerTitleChangeListener(new a(textView, inflate));
            commonPagerTitleView.setOnClickListener(new b(i2));
            return commonPagerTitleView;
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.m = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.56d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_week_star_ranking;
    }

    public final void initFragmentLabelList(List<GiftDownloadItemEntity> list) {
        List<BaseFragment> list2 = this.f4550h;
        if (list2 != null) {
            list2.clear();
        }
        List<GiftDownloadItemEntity> list3 = this.f4551i;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                a(RankingWeekStarLiveFragment.a(this.m, giftDownloadItemEntity.markId, this.n), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl);
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4548f = (MagicIndicator) view.findViewById(R$id.magic_indicator_rank);
        this.f4549g = (ViewPager) view.findViewById(R$id.view_pager_rank);
        a(this.f4548f, this.f4549g);
        r();
    }

    public final void notifyDataSetChangedViewPager() {
        this.k.b();
        this.l.notifyDataSetChanged();
        this.f4549g.setOffscreenPageLimit(this.f4550h.size());
        this.f4549g.setCurrentItem(0, false);
    }

    public final void r() {
        ApiRetrofit.getInstance().getApiService().getStarGifListService(new RequestParams().getAppIdParams()).c(new c(this)).a(new b()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a());
    }

    public static WeekStarRankingDialog a(AnchorEntity anchorEntity, m mVar) {
        Bundle bundle = new Bundle();
        WeekStarRankingDialog weekStarRankingDialog = new WeekStarRankingDialog();
        weekStarRankingDialog.setArguments(bundle);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        weekStarRankingDialog.a(mVar);
        return weekStarRankingDialog;
    }

    public void a(m mVar) {
        this.n = mVar;
    }

    public final void a(MagicIndicator magicIndicator, ViewPager viewPager) {
        this.l = new GiftTagAdapter(this.f4550h, this.f4551i, getChildFragmentManager());
        this.j = new CommonNavigator(this.mContext);
        this.k = new d(viewPager);
        this.j.setAdapter(this.k);
        magicIndicator.setNavigator(this.j);
        e.t.a.h.f.k.u.c.a(magicIndicator, viewPager);
        viewPager.setAdapter(this.l);
    }

    public final void a(BaseFragment baseFragment, String str, String str2) {
        if (this.f4550h == null) {
            this.f4550h = new ArrayList();
        }
        if (this.f4551i == null) {
            this.f4551i = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f4550h.add(baseFragment);
            GiftItemEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.name = str;
            giftItemEntity.imgurl = str2;
            this.f4551i.add(giftItemEntity);
        }
    }
}

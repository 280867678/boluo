package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.ui.view.headview.HomeHotHeadView;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import e.t.a.h.b.i;
import f.a.a0.e;
import f.a.a0.h;
import f.a.f0.b;
import f.a.m;
import f.a.x.c.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeHotHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public BGABanner f4746b;

    /* renamed from: c  reason: collision with root package name */
    public BGABanner f4747c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4748d;

    /* renamed from: e  reason: collision with root package name */
    public Context f4749e;

    /* renamed from: f  reason: collision with root package name */
    public List<BannerEntity> f4750f;

    public HomeHotHeadView(Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_home_hot, this);
        this.f4749e = context;
        RoundRelativeLayout roundRelativeLayout = (RoundRelativeLayout) findViewById(R$id.rl_banner_view_bg);
        this.f4746b = (BGABanner) findViewById(R$id.banner);
        this.f4747c = (BGABanner) findViewById(R$id.banner_top);
        this.f4748d = (ImageView) findViewById(R$id.iv_default_cover);
    }

    public void b(List<BannerEntity> list) {
        boolean z = false;
        if (list == null || list.isEmpty()) {
            this.f4746b.setVisibility(4);
            this.f4748d.setVisibility(0);
            GlideUtils.loadRoundCornersImage(this.f4749e, this.f4748d, R$drawable.fq_shape_default_banner_cover_bg, 6, RoundedCornersTransformation.CornerType.ALL);
            return;
        }
        this.f4746b.setVisibility(0);
        this.f4748d.setVisibility(4);
        this.f4750f = AppUtils.getImgBannerItem(list);
        List<BannerEntity> list2 = this.f4750f;
        if (list2 != null && list2.size() != 0) {
            this.f4746b.setAdapter(new BGABanner.b() { // from class: e.t.a.h.f.e.d
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.b
                public final void a(BGABanner bGABanner, View view, Object obj, int i2) {
                    HomeHotHeadView.this.a(bGABanner, (ImageView) view, (BannerEntity) obj, i2);
                }
            });
            BGABanner bGABanner = this.f4746b;
            if (this.f4750f.size() > 1) {
                z = true;
            }
            bGABanner.setAutoPlayAble(z);
            this.f4746b.setData(this.f4750f, null);
            this.f4746b.setDelegate(new BGABanner.d() { // from class: e.t.a.h.f.e.a
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.d
                public final void a(BGABanner bGABanner2, View view, Object obj, int i2) {
                    HomeHotHeadView.this.b(bGABanner2, (ImageView) view, (BannerEntity) obj, i2);
                }
            });
        }
    }

    public void c(List<IndexRankEntity> list) {
        final ArrayList arrayList = new ArrayList();
        m.a(list).c(new h() { // from class: e.t.a.h.f.e.c
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return HomeHotHeadView.this.a(arrayList, (List) obj);
            }
        }).b(b.b()).a(a.a()).b(new e() { // from class: e.t.a.h.f.e.b
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                HomeHotHeadView.this.b(arrayList, (List) obj);
            }
        });
    }

    public HomeHotHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeHotHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public /* synthetic */ void a(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i2) {
        GlideUtils.loadAdBannerImageForRoundView(this.f4749e, imageView, bannerEntity.img, R$drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ List a(List list, List list2) throws Exception {
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            list.add("index:" + i2);
        }
        a(list2);
        return list2;
    }

    public final List<IndexRankEntity> a(List<IndexRankEntity> list) {
        for (IndexRankEntity indexRankEntity : list) {
            if (TextUtils.equals(indexRankEntity.getType(), ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                List<String> avatars = indexRankEntity.getAvatars();
                if (avatars.size() > 5) {
                    avatars = avatars.subList(0, 4);
                }
                Collections.reverse(avatars);
                indexRankEntity.setAvatars(avatars);
            } else {
                List<String> avatars2 = indexRankEntity.getAvatars();
                if (avatars2.size() > 3) {
                    avatars2 = avatars2.subList(0, 2);
                }
                Collections.reverse(avatars2);
                indexRankEntity.setAvatars(avatars2);
            }
        }
        return list;
    }

    public /* synthetic */ void b(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i2) {
        AppUtils.clickBannerEvent(this.f4749e, bannerEntity);
    }

    public /* synthetic */ void b(List list, List list2) throws Exception {
        BGABanner bGABanner = this.f4747c;
        boolean z = true;
        if (list.size() <= 1) {
            z = false;
        }
        bGABanner.setAutoPlayAble(z);
        this.f4747c.setData(R$layout.fq_layout_head_view_rank_enter, list, (List<String>) null);
        this.f4747c.setAdapter(new i(list2, getContext()));
    }
}

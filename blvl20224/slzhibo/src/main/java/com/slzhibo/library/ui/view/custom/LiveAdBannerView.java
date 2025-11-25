package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.ui.view.custom.LiveAdBannerView;
import com.slzhibo.library.ui.view.widget.BannerWebView;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.h.d.g;
import e.t.a.i.v;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveAdBannerView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3798b;

    /* renamed from: c  reason: collision with root package name */
    public BGABanner f3799c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3800d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f3801e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f3802f;

    /* renamed from: g  reason: collision with root package name */
    public RelativeLayout f3803g;

    /* renamed from: h  reason: collision with root package name */
    public RelativeLayout f3804h;

    /* renamed from: i  reason: collision with root package name */
    public BannerWebView f3805i;
    public g j;

    public LiveAdBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3798b = context;
        a();
    }

    public final void a() {
        LinearLayout.inflate(this.f3798b, R$layout.fq_layout_live_banner_view, this);
        this.f3799c = (BGABanner) findViewById(R$id.banner_top);
        this.f3802f = (ImageView) findViewById(R$id.iv_ad);
        this.f3800d = (ImageView) findViewById(R$id.iv_banner_close);
        this.f3801e = (ImageView) findViewById(R$id.iv_ad_close);
        this.f3803g = (RelativeLayout) findViewById(R$id.rl_ad_bg);
        this.f3804h = (RelativeLayout) findViewById(R$id.rl_banner_bg);
        this.f3805i = (BannerWebView) findViewById(R$id.wv_vertical_ad);
        this.f3801e.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerView.this.a(view);
            }
        });
        this.f3800d.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerView.this.b(view);
            }
        });
    }

    public /* synthetic */ void b(View view) {
        this.f3804h.setVisibility(8);
    }

    public void setOnAdBannerClickListener(g gVar) {
        this.j = gVar;
    }

    public void b(String str, String str2, List<BannerEntity> list) {
        if (list == null || list.isEmpty()) {
            this.f3803g.setVisibility(4);
            return;
        }
        List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
        if (imgBannerItem.size() > 0) {
            final BannerEntity bannerEntity = imgBannerItem.get(0);
            this.f3803g.setVisibility(0);
            this.f3801e.setVisibility(bannerEntity.isAllowClose() ? 4 : 0);
            if (bannerEntity.isWebH5View()) {
                this.f3802f.setVisibility(4);
                this.f3805i.setVisibility(0);
                this.f3805i.a(a(bannerEntity.img, str, str2));
            } else {
                this.f3805i.setVisibility(4);
                this.f3802f.setVisibility(0);
                a(bannerEntity.img, this.f3802f);
            }
            v.a().a(this.f3803g, 500, new v.c() { // from class: e.t.a.h.f.a.n
                @Override // e.t.a.i.v.c
                public final void a(Object obj) {
                    LiveAdBannerView.this.a(bannerEntity, obj);
                }
            });
        }
    }

    public /* synthetic */ void a(View view) {
        this.f3803g.setVisibility(8);
    }

    public void a(final String str, final String str2, List<BannerEntity> list) {
        if (this.f3799c != null) {
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem == null || imgBannerItem.isEmpty()) {
                this.f3804h.setVisibility(8);
                return;
            }
            this.f3804h.setVisibility(0);
            this.f3800d.setVisibility(b(list) ? 0 : 4);
            this.f3799c.setAdapter(new BGABanner.b() { // from class: e.t.a.h.f.a.p
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.b
                public final void a(BGABanner bGABanner, View view, Object obj, int i2) {
                    LiveAdBannerView.this.a(str, str2, bGABanner, view, (BannerEntity) obj, i2);
                }
            });
            BGABanner bGABanner = this.f3799c;
            boolean z = true;
            if (imgBannerItem.size() <= 1) {
                z = false;
            }
            bGABanner.setAutoPlayAble(z);
            this.f3799c.setDataWithWebView(a(imgBannerItem), imgBannerItem);
            this.f3799c.setDelegate(new BGABanner.d() { // from class: e.t.a.h.f.a.o
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.d
                public final void a(BGABanner bGABanner2, View view, Object obj, int i2) {
                    LiveAdBannerView.this.a(bGABanner2, view, (BannerEntity) obj, i2);
                }
            });
        }
    }

    public final boolean b(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    public /* synthetic */ void a(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i2) {
        if (view instanceof ImageView) {
            a(bannerEntity.img, (ImageView) view);
        }
        if (view instanceof BannerWebView) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (!bannerWebView.b()) {
                bannerWebView.a(a(bannerEntity.img, str, str2));
            }
        }
    }

    public /* synthetic */ void a(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i2) {
        a(bannerEntity);
    }

    public /* synthetic */ void a(BannerEntity bannerEntity, Object obj) {
        a(bannerEntity);
    }

    public final List<View> a(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    public final void a(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.f3798b, bannerEntity.id, "2");
        g gVar = this.j;
        if (gVar != null) {
            gVar.a(bannerEntity);
        }
    }

    public final void a(String str, ImageView imageView) {
        GlideUtils.loadAdBannerImageForRoundView(this.f3798b, imageView, str, R$drawable.fq_shape_default_banner_cover_bg);
    }

    public final String a(String str, String str2, String str3) {
        return str + "?appId=" + str2 + "&openId=" + str3;
    }
}

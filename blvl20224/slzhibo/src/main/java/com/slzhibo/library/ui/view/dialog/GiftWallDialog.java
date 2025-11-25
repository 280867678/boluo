package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.adapter.GiftWallAdapter;
import com.slzhibo.library.ui.adapter.GiftWallAnchorRankingAdapter;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftWallDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4155f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4156g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4157h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4158i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public LinearLayout p;
    public RecyclerView q;
    public RecyclerView r;
    public Html5WebView s;
    public GiftWallAdapter t;
    public GiftWallAnchorRankingAdapter u;
    public AnchorEntity w;
    public String x;
    public String y;
    public int v = 1;
    public boolean z = false;
    public List<GiftWallEntity.GiftWallGiftItemEntity> A = null;

    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<List<GiftWallEntity.GiftWallGiftItemEntity>> {
        public a(GiftWallDialog giftWallDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<GiftWallEntity> {
        public b(GiftWallDialog giftWallDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<GiftWallEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(GiftWallEntity giftWallEntity) {
            if (giftWallEntity != null) {
                GlideUtils.loadAvatar(GiftWallDialog.this.mContext, GiftWallDialog.this.f4157h, giftWallEntity.avatar);
                GiftWallDialog.this.l.setText(giftWallEntity.name);
                GiftWallDialog.this.n.setText(GiftWallDialog.this.getString(R$string.fq_achieve_ranking_num, giftWallEntity.getRankStr()));
                GiftWallDialog.this.m.setText(Html.fromHtml(GiftWallDialog.this.getString(R$string.fq_achieve_gift_wall_light_color, String.valueOf(giftWallEntity.getGiftLightCount()))));
                GiftWallDialog.this.t.setNewData(giftWallEntity.giftList);
                GiftWallDialog.this.A();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.b(1);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements f.a.a0.b<List<GiftWallEntity.GiftWallGiftItemEntity>, GiftWallEntity, GiftWallEntity> {
        public d() {
        }

        /* renamed from: a */
        public GiftWallEntity apply(List<GiftWallEntity.GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) throws Exception {
            return GiftWallDialog.this.a(list, giftWallEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<List<GiftWallEntity>> {
        public e(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.b(2);
        }

        public void accept(List<GiftWallEntity> list) {
            if (list != null && !list.isEmpty()) {
                GiftWallDialog.this.u.setNewData(list);
                GiftWallDialog.this.A();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<List<GiftWallEntity>> {
        public f(GiftWallDialog giftWallDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class g extends SimpleRxObserver<H5WebDataEntity> {
        public g() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                GiftWallDialog.this.A();
                GiftWallDialog.this.s.a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            GiftWallDialog.this.D();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftWallDialog.this.b(3);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ServerResultFunction<H5WebDataEntity> {
        public h(GiftWallDialog giftWallDialog) {
        }
    }

    public final void A() {
        int i2 = 4;
        this.f4158i.setVisibility(4);
        this.j.setVisibility(4);
        this.p.setVisibility(this.v == 1 ? 0 : 4);
        this.r.setVisibility(this.v == 2 ? 0 : 4);
        this.s.setVisibility(this.v == 3 ? 0 : 4);
        this.f4155f.setImageResource(this.v == 1 ? R$drawable.fq_ic_achieve_close_black : R$drawable.fq_ic_achieve_back_black);
        this.k.setText(a(this.v));
        ImageView imageView = this.f4156g;
        if (this.v == 1) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
    }

    public final void D() {
        this.j.setVisibility(0);
        this.f4158i.setVisibility(4);
        this.p.setVisibility(4);
        this.r.setVisibility(4);
        this.s.setVisibility(4);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.w = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.z = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        if (this.z) {
            return super.getDimAmount();
        }
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_achieve_gift_wall_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4155f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.a(view2);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.b(view2);
            }
        });
        this.f4156g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.c(view2);
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftWallDialog.this.d(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4155f = (ImageView) view.findViewById(R$id.iv_close);
        this.f4156g = (ImageView) view.findViewById(R$id.iv_help);
        this.f4157h = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f4158i = (TextView) view.findViewById(R$id.tv_loading);
        this.j = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.k = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.l = (TextView) view.findViewById(R$id.tv_anchor_nickname);
        this.m = (TextView) view.findViewById(R$id.tv_light_count);
        this.n = (TextView) view.findViewById(R$id.tv_ranking);
        this.o = (TextView) view.findViewById(R$id.tv_ranking_top);
        this.p = (LinearLayout) view.findViewById(R$id.ll_gift_wall_bg);
        this.q = (RecyclerView) view.findViewById(R$id.recycler_view_gift);
        this.r = (RecyclerView) view.findViewById(R$id.recycler_view_ranking);
        this.s = (Html5WebView) view.findViewById(R$id.web_view);
        this.s.getSettings().setLoadWithOverviewMode(false);
        this.s.getSettings().setUseWideViewPort(false);
        r();
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        x();
    }

    public final void r() {
        this.t = new GiftWallAdapter(R$layout.fq_item_grid_achieve_gift_wall_view);
        this.q.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.q.setHasFixedSize(true);
        this.q.setAdapter(this.t);
        this.t.bindToRecyclerView(this.q);
    }

    public final void t() {
        this.u = new GiftWallAnchorRankingAdapter(R$layout.fq_item_list_achieve_anchor_ranking_view);
        this.r.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.r.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_color_transparent, 16.0f));
        this.r.setHasFixedSize(true);
        this.r.setAdapter(this.u);
        this.u.bindToRecyclerView(this.r);
        this.t.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getGiftWallAnchorListService(new RequestParams().getAppIdParams(this.y)).c(new f(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new e(this.mContext));
    }

    public final void w() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_GIFT_WALL_RULE)).c(new h(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new g());
    }

    public final void x() {
        m mVar;
        AnchorEntity anchorEntity = this.w;
        String str = "";
        this.x = anchorEntity == null ? str : anchorEntity.userId;
        AnchorEntity anchorEntity2 = this.w;
        if (anchorEntity2 != null) {
            str = anchorEntity2.appId;
        }
        this.y = str;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        List<GiftWallEntity.GiftWallGiftItemEntity> list = this.A;
        if (list == null) {
            mVar = apiService.getGiftWallListService(new RequestParams().getAppIdParams()).c(new a(this)).d(new HttpResultFunction());
        } else {
            mVar = m.a(list);
        }
        m.b(mVar, apiService.getGiftWallService(new RequestParams().getAnchorIdParams(this.x)).c(new b(this)).d(new HttpResultFunction()), new d()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }

    public static GiftWallDialog b(AnchorEntity anchorEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    public /* synthetic */ void c(View view) {
        w();
    }

    public /* synthetic */ void d(View view) {
        int i2 = this.v;
        if (i2 == 1) {
            x();
        } else if (i2 == 2) {
            v();
        } else if (i2 == 3) {
            w();
        }
    }

    public static GiftWallDialog a(AnchorEntity anchorEntity, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    public /* synthetic */ void b(View view) {
        v();
    }

    public final void b(int i2) {
        this.v = i2;
        int i3 = 0;
        this.f4158i.setVisibility(0);
        this.j.setVisibility(4);
        this.p.setVisibility(4);
        this.r.setVisibility(4);
        this.s.setVisibility(4);
        this.f4155f.setImageResource(i2 == 1 ? R$drawable.fq_ic_achieve_close_black : R$drawable.fq_ic_achieve_back_black);
        this.k.setText(a(i2));
        ImageView imageView = this.f4156g;
        if (i2 != 1) {
            i3 = 4;
        }
        imageView.setVisibility(i3);
    }

    public /* synthetic */ void a(View view) {
        if (this.v == 1) {
            dismiss();
            return;
        }
        this.v = 1;
        A();
    }

    public final GiftWallEntity a(List<GiftWallEntity.GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) {
        this.A = list;
        if (giftWallEntity == null) {
            GiftWallEntity giftWallEntity2 = new GiftWallEntity();
            AnchorEntity anchorEntity = this.w;
            giftWallEntity2.avatar = anchorEntity == null ? "" : anchorEntity.avatar;
            AnchorEntity anchorEntity2 = this.w;
            giftWallEntity2.name = anchorEntity2 == null ? "" : anchorEntity2.nickname;
            giftWallEntity2.markIds = "";
            giftWallEntity2.rank = 0;
            giftWallEntity2.num = "0";
            giftWallEntity2.giftList = b(list);
            return giftWallEntity2;
        } else if (TextUtils.isEmpty(giftWallEntity.markIds)) {
            GiftWallEntity giftWallEntity3 = new GiftWallEntity();
            AnchorEntity anchorEntity3 = this.w;
            giftWallEntity3.avatar = anchorEntity3 == null ? "" : anchorEntity3.avatar;
            AnchorEntity anchorEntity4 = this.w;
            giftWallEntity3.name = anchorEntity4 == null ? "" : anchorEntity4.nickname;
            giftWallEntity3.markIds = "";
            giftWallEntity3.num = "0";
            giftWallEntity3.rank = giftWallEntity.rank;
            giftWallEntity3.giftList = b(list);
            return giftWallEntity3;
        } else {
            GiftWallEntity giftWallEntity4 = new GiftWallEntity();
            AnchorEntity anchorEntity5 = this.w;
            giftWallEntity4.avatar = anchorEntity5 == null ? giftWallEntity.avatar : anchorEntity5.avatar;
            AnchorEntity anchorEntity6 = this.w;
            giftWallEntity4.name = anchorEntity6 == null ? giftWallEntity.name : anchorEntity6.nickname;
            giftWallEntity4.markIds = giftWallEntity.markIds;
            giftWallEntity4.rank = giftWallEntity.rank;
            giftWallEntity4.num = giftWallEntity.num;
            if (list == null || list.isEmpty()) {
                giftWallEntity4.giftList = new ArrayList();
                return giftWallEntity4;
            }
            String str = giftWallEntity4.markIds;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
                String str2 = giftWallGiftItemEntity.markId;
                boolean z = true;
                if (str.contains(giftWallEntity4.getUnitCommaStr())) {
                    boolean z2 = false;
                    for (String str3 : TextUtils.split(str, giftWallEntity4.getUnitCommaStr())) {
                        if (TextUtils.equals(str3, str2)) {
                            z2 = true;
                        }
                    }
                    z = z2;
                } else if (!TextUtils.equals(str, str2)) {
                    z = false;
                }
                giftWallGiftItemEntity.isLight = z;
            }
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity2 : list) {
                if (giftWallGiftItemEntity2.isLight) {
                    arrayList.add(giftWallGiftItemEntity2);
                } else {
                    arrayList2.add(giftWallGiftItemEntity2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            giftWallEntity4.giftList = arrayList3;
            return giftWallEntity4;
        }
    }

    public final List<GiftWallEntity.GiftWallGiftItemEntity> b(List<GiftWallEntity.GiftWallGiftItemEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
            giftWallGiftItemEntity.isLight = false;
        }
        return list;
    }

    public final String a(int i2) {
        if (i2 == 2) {
            return getString(R$string.fq_achieve_top_50);
        }
        if (i2 != 3) {
            return getString(R$string.fq_achieve_he_gift_wall);
        }
        return getString(R$string.fq_achieve_gift_wall_desc);
    }
}

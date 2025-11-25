package com.slzhibo.library.ui.view.dialog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.StringRes;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftNumPopDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.progress.AnimDownCountProgressButton;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import e.t.a.f.k;
import e.t.a.h.f.d.g.c;
import e.t.a.h.f.d.g.d;
import e.t.a.h.f.k.r.a.b;
import e.t.a.i.e0;
import e.t.a.i.p;
import e.t.a.i.v;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GiftBackpackDialog extends BaseBottomDialogFragment {
    public View A;
    public GiftDownloadItemEntity D;
    public BackpackItemEntity E;
    public List<GiftDownloadItemEntity> F;
    public e.t.a.h.f.d.g.d G;
    public e.t.a.h.f.d.g.c H;
    public h I;
    public RelativeLayout J;
    public int[] K;
    public int[] L;
    public SVGAImageView M;
    public SVGAParser N;
    public View O;
    public View P;
    public volatile boolean S;
    @LayoutRes

    /* renamed from: f  reason: collision with root package name */
    public int f4127f;

    /* renamed from: g  reason: collision with root package name */
    public AnimDownCountProgressButton f4128g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4129h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4130i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public LinearLayout n;
    public LinearLayout o;
    public ViewPager p;
    public ViewPager q;
    public LinearLayout r;
    public LinearLayout s;
    public TextView t;
    public RelativeLayout u;
    public GiftNumPopDialog v;
    public TextView w;
    public TextView x;
    public View y;
    public ViewStub z;
    public int B = 1;
    public boolean C = true;
    public double Q = 0.0d;
    public double R = 0.0d;

    /* loaded from: classes2.dex */
    public class a extends BasePopupWindow.f {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            GiftBackpackDialog.this.a(R$drawable.fq_icon_arrow_up);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GiftBackpackDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements r<HttpResultPageModel<BackpackItemEntity>> {
        public e() {
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<BackpackItemEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                GiftBackpackDialog.this.H.b(httpResultPageModel.dataList);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            int i2 = 8;
            if (GiftBackpackDialog.this.C) {
                GiftBackpackDialog.this.m.setVisibility(8);
                GiftBackpackDialog.this.l.setVisibility(8);
                GiftBackpackDialog.this.q.setVisibility(8);
                return;
            }
            GiftBackpackDialog.this.m.setVisibility(8);
            GiftBackpackDialog.this.l.setVisibility(!GiftBackpackDialog.this.H.c() ? 0 : 8);
            ViewPager viewPager = GiftBackpackDialog.this.q;
            if (GiftBackpackDialog.this.H.c()) {
                i2 = 0;
            }
            viewPager.setVisibility(i2);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            GiftBackpackDialog.this.m.setVisibility(8);
            GiftBackpackDialog.this.l.setVisibility(0);
            GiftBackpackDialog.this.q.setVisibility(8);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            GiftBackpackDialog.this.m.setVisibility(0);
            GiftBackpackDialog.this.l.setVisibility(8);
            GiftBackpackDialog.this.q.setVisibility(8);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<HttpResultPageModel<BackpackItemEntity>> {
        public f(GiftBackpackDialog giftBackpackDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SysConfigInfoManager.getInstance().setEnableShakeGiftGuide(true);
            GiftBackpackDialog.this.A.setVisibility(8);
        }
    }

    /* loaded from: classes2.dex */
    public interface h {
        void a();

        void a(View view);

        void a(GiftDownloadItemEntity giftDownloadItemEntity);

        void a(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity);

        void b();

        void b(View view);

        void c();

        void d();
    }

    public void A() {
        List<GiftDownloadItemEntity> list = this.F;
        if (list != null) {
            list.clear();
            this.F = null;
        }
        SVGAImageView sVGAImageView = this.M;
        if (sVGAImageView != null) {
            sVGAImageView.clearAnimation();
            this.M = null;
        }
        if (this.N != null) {
            this.N = null;
        }
        e.t.a.h.f.d.g.d dVar = this.G;
        if (dVar != null) {
            dVar.c();
        }
        e.t.a.h.f.d.g.c cVar = this.H;
        if (cVar != null) {
            cVar.e();
        }
        a((h) null);
    }

    public final void D() {
        if (this.D != null) {
            this.y.setVisibility(0);
            this.w.setVisibility(8);
            this.x.setText(this.D.caption);
            if (!TextUtils.isEmpty(this.D.caption)) {
                this.x.setSelected(true);
            }
            if (this.D.isLastWeekStarGift()) {
                TextView textView = this.x;
                int i2 = R$string.fq_last_week_star_tip;
                GiftDownloadItemEntity giftDownloadItemEntity = this.D;
                textView.setText(Html.fromHtml(getString(i2, giftDownloadItemEntity.anchorName, giftDownloadItemEntity.userName)));
                this.x.setSelected(true);
            }
            if (this.D.isCurWeekStarGift() && AppUtils.isEnableWeekStar()) {
                this.w.setVisibility(0);
                this.w.setText(R$string.fq_goto_week_star_list);
                this.w.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorRed));
                Drawable drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_icon_arrow_r);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                this.w.setCompoundDrawables(null, null, drawable, null);
            }
            if (this.D.isShakeGiftFlag() && this.S) {
                this.w.setVisibility(0);
                this.w.setText(R$string.fq_ly_play_desc);
                this.w.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
                Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_arrow_right);
                drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                this.w.setCompoundDrawables(null, null, drawable2, null);
                if (TextUtils.isEmpty(this.D.caption)) {
                    this.D.caption = getString(R$string.fq_ly_send_gift_device_tips);
                }
                this.x.setText(Html.fromHtml(getString(R$string.fq_ly_shake_gift_tips, this.D.caption)));
                this.x.setSelected(true);
            }
        }
    }

    public void E() {
        d(false);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        this.f4127f = R$layout.fq_dialog_gift_backpack;
        return this.f4127f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.rl_gift_anim_bg).setOnClickListener(new c());
        this.G.a(new d());
        this.H.a(new c.b() { // from class: e.t.a.h.f.b.s
            @Override // e.t.a.h.f.d.g.c.b
            public final void a(int[] iArr, BackpackItemEntity backpackItemEntity) {
                GiftBackpackDialog.this.a(iArr, backpackItemEntity);
            }
        });
        this.f4128g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.a(view2);
            }
        });
        v.a().a(this.f4129h, 500, new v.c() { // from class: e.t.a.h.f.b.t
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBackpackDialog.this.a(obj);
            }
        });
        v.a().a(this.f4130i, 500, new v.c() { // from class: e.t.a.h.f.b.p
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBackpackDialog.this.b(obj);
            }
        });
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.b(view2);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GiftBackpackDialog.this.c(view2);
            }
        });
        v.a().a(this.t, 500, new v.c() { // from class: e.t.a.h.f.b.x
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBackpackDialog.this.c(obj);
            }
        });
        v.a().a(this.w, 500, new v.c() { // from class: e.t.a.h.f.b.u
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBackpackDialog.this.d(obj);
            }
        });
        v.a().a(this.M, 500, new v.c() { // from class: e.t.a.h.f.b.y
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBackpackDialog.this.e(obj);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.J = (RelativeLayout) view.findViewById(R$id.rl_dialog_root);
        this.n = (LinearLayout) view.findViewById(R$id.ll_gift_view);
        this.u = (RelativeLayout) view.findViewById(R$id.rl_tip_root);
        this.o = (LinearLayout) view.findViewById(R$id.ll_backpack_view);
        this.j = (TextView) view.findViewById(R$id.tv_gift);
        this.M = (SVGAImageView) view.findViewById(R$id.open_svga);
        this.k = (TextView) view.findViewById(R$id.tv_backpack);
        this.f4129h = (TextView) view.findViewById(R$id.tv_price);
        this.f4130i = (TextView) view.findViewById(R$id.tv_score);
        this.l = (TextView) view.findViewById(R$id.tv_empty_view);
        this.m = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f4128g = (AnimDownCountProgressButton) view.findViewById(R$id.tv_gift_send);
        this.t = (TextView) view.findViewById(R$id.tv_gift_num_choose);
        this.p = (ViewPager) view.findViewById(R$id.view_pager_gift);
        this.q = (ViewPager) view.findViewById(R$id.view_pager_backpack);
        this.r = (LinearLayout) view.findViewById(R$id.dots_gift);
        this.s = (LinearLayout) view.findViewById(R$id.dots_backpack);
        this.G = new e.t.a.h.f.d.g.d(this.mContext, this.p, this.r, this.F, this.S);
        this.H = new e.t.a.h.f.d.g.c(this.mContext, this.q, this.s);
        this.w = (TextView) view.findViewById(R$id.tv_goto_week_star);
        this.x = (TextView) view.findViewById(R$id.tv_gift_tip);
        this.y = view.findViewById(R$id.ll_root_tip);
        this.O = view.findViewById(R$id.gift_line);
        this.P = view.findViewById(R$id.backpack_line);
        this.z = (ViewStub) view.findViewById(R$id.gift_guide_view);
        int i2 = 0;
        this.f4128g.setEnabled(false);
        this.O.setVisibility(0);
        this.P.setVisibility(4);
        this.v = new GiftNumPopDialog(this);
        this.v.a(new GiftNumPopDialog.a() { // from class: e.t.a.h.f.b.r
            @Override // com.slzhibo.library.ui.view.dialog.GiftNumPopDialog.a
            public final void a(GiftBatchItemEntity giftBatchItemEntity) {
                GiftBackpackDialog.this.a(giftBatchItemEntity);
            }
        }).b(new a()).d(0).q(48).m(-20);
        TextView textView = this.f4130i;
        if (!AppUtils.isEnableScore()) {
            i2 = 4;
        }
        textView.setVisibility(i2);
        a(this.f4129h, R$drawable.fq_ic_placeholder_gold);
        a(this.f4130i, R$drawable.fq_ic_score_star);
        this.N = new SVGAParser(this.mContext);
        d(true);
        w();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f4127f = bundle.getInt("bottom_layout_res");
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!(!AppUtils.isEnableNobility() || this.N == null || this.M == null)) {
            p.a("openSvga>>startAnimation");
            this.M.e();
        }
        TextView textView = this.f4129h;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(this.Q, true));
        }
        TextView textView2 = this.f4130i;
        if (textView2 != null) {
            textView2.setText(a(this.R));
        }
        x();
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.f4127f);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        SVGAImageView sVGAImageView = this.M;
        if (sVGAImageView != null && sVGAImageView.c()) {
            this.M.f();
        }
    }

    public int r() {
        return this.B;
    }

    public final boolean t() {
        if (this.C) {
            if (this.D != null) {
                return true;
            }
        } else if (this.E != null) {
            return true;
        }
        return false;
    }

    public final void v() {
        GiftDownloadItemEntity giftDownloadItemEntity = this.D;
        if (giftDownloadItemEntity == null || !giftDownloadItemEntity.isBatchGiftFlag()) {
            this.t.setVisibility(4);
            this.f4128g.setFullCorner(true);
            return;
        }
        this.t.setVisibility(0);
        this.f4128g.setFullCorner(false);
    }

    public final void w() {
        if (this.M != null) {
            if (!AppUtils.isEnableNobility()) {
                this.M.setVisibility(4);
                return;
            }
            this.M.setVisibility(0);
            if (this.N == null) {
                this.N = new SVGAParser(this.mContext);
            }
            this.N.b(ConstantUtils.GIFT_GIFT_DIALOG_OPEN_ANIM_PATH, new b());
        }
    }

    public final void x() {
        if (this.z != null) {
            boolean isEnableShakeGiftGuide = SysConfigInfoManager.getInstance().isEnableShakeGiftGuide();
            GiftDownloadItemEntity e2 = k.g().e();
            if (!isEnableShakeGiftGuide && this.S && e2 != null) {
                if (this.A == null) {
                    this.A = this.z.inflate();
                }
                this.A.findViewById(R$id.iv_guide_know).setOnClickListener(new g());
            }
        }
    }

    public /* synthetic */ void b(Object obj) {
        if (isRestrictionUser() && this.I != null) {
            dismiss();
            this.I.b(this.f4130i);
        }
    }

    public /* synthetic */ void c(View view) {
        d(false);
    }

    public /* synthetic */ void d(Object obj) {
        dismiss();
        GiftDownloadItemEntity giftDownloadItemEntity = this.D;
        if (giftDownloadItemEntity == null || !giftDownloadItemEntity.isShakeGiftFlag()) {
            h hVar = this.I;
            if (hVar != null) {
                hVar.b();
                return;
            }
            return;
        }
        h hVar2 = this.I;
        if (hVar2 != null) {
            hVar2.c();
        }
    }

    public /* synthetic */ void e(Object obj) {
        h hVar;
        if (isRestrictionUser() && (hVar = this.I) != null) {
            hVar.d();
        }
    }

    public final void f(List<GiftDownloadItemEntity> list) {
        this.F = b(list);
    }

    public void g(boolean z) {
        this.S = z;
        e.t.a.h.f.d.g.d dVar = this.G;
        if (dVar != null) {
            dVar.a(this.S);
        }
    }

    public void h(boolean z) {
        if (this.f4128g.isEnabled()) {
            this.f4128g.a(50);
        }
        e.t.a.h.f.k.r.a.c cVar = new e.t.a.h.f.k.r.a.c(b.a.a((int) ((this.C ? this.K[0] : this.L[0]) + e0.a(10.0f)), this.C ? this.K[1] : this.L[1]));
        ImageView imageView = new ImageView(getContext());
        GlideUtils.loadImage(getContext(), imageView, this.C ? this.D.imgurl : this.E.coverUrl, R$drawable.fq_ic_gift_default);
        cVar.a(z, imageView, this.J);
    }

    public /* synthetic */ void c(Object obj) {
        a(R$drawable.fq_icon_arrow_down);
        GiftNumPopDialog giftNumPopDialog = this.v;
        if (giftNumPopDialog != null) {
            giftNumPopDialog.d(this.t);
        }
    }

    public static GiftBackpackDialog a(boolean z, List<GiftDownloadItemEntity> list, h hVar) {
        GiftBackpackDialog giftBackpackDialog = new GiftBackpackDialog();
        giftBackpackDialog.f(list);
        giftBackpackDialog.g(z);
        giftBackpackDialog.a(hVar);
        return giftBackpackDialog;
    }

    public final void e(boolean z) {
        if (!z) {
            if (!AppUtils.isConsumptionPermissionUser()) {
                this.l.setVisibility(0);
                this.q.setVisibility(8);
                return;
            }
            this.f4128g.setEnabled(false);
            ApiRetrofit.getInstance().getApiService().getUserPropsListService(new RequestParams().getUserIdParams()).c(new f(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindUntilEvent(FragmentEvent.DESTROY)).a((r) new e());
        }
    }

    public void g(List<GiftDownloadItemEntity> list) {
        f(list);
        e.t.a.h.f.d.g.d dVar = this.G;
        if (dVar != null) {
            dVar.a(list, this.S);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements SVGAParser.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            if (GiftBackpackDialog.this.M != null) {
                GiftBackpackDialog.this.M.setClearsAfterDetached(false);
                GiftBackpackDialog.this.M.setVisibility(0);
                GiftBackpackDialog.this.M.setImageDrawable(new e.t.a.h.f.k.b0.d(sVGAVideoEntity));
                GiftBackpackDialog.this.M.e();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
            if (GiftBackpackDialog.this.M != null) {
                p.a("openSvga>>onError");
                GiftBackpackDialog.this.M.setVisibility(4);
            }
        }
    }

    public /* synthetic */ void b(View view) {
        d(true);
    }

    public void c(double d2) {
        this.R = d2;
        TextView textView = this.f4130i;
        if (textView != null) {
            textView.setText(a(d2));
        }
    }

    public void b(@StringRes int i2) {
        TextView textView = this.f4129h;
        if (textView != null) {
            textView.setText(i2);
        }
        TextView textView2 = this.f4130i;
        if (textView2 != null) {
            textView2.setText("-");
        }
    }

    /* loaded from: classes2.dex */
    public class d implements d.AbstractC0132d {
        public d() {
        }

        @Override // e.t.a.h.f.d.g.d.AbstractC0132d
        public void a(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity) {
            if (giftDownloadItemEntity != null) {
                GiftBackpackDialog.this.D = giftDownloadItemEntity;
                GiftBackpackDialog.this.v.a(giftDownloadItemEntity.giftBatchItemList);
                GiftBackpackDialog.this.t.setText("1");
                GiftBackpackDialog.this.D();
                GiftBackpackDialog.this.f4128g.setEnabled(GiftBackpackDialog.this.C && GiftBackpackDialog.this.D != null);
                GiftBackpackDialog.this.f4128g.setCurrentText(R$string.fq_text_send);
                GiftBackpackDialog.this.v();
                GiftBackpackDialog.this.K = iArr;
            }
        }

        @Override // e.t.a.h.f.d.g.d.AbstractC0132d
        public void a(GiftDownloadItemEntity giftDownloadItemEntity) {
            if (GiftBackpackDialog.this.I != null) {
                GiftBackpackDialog.this.I.a(giftDownloadItemEntity);
            }
        }

        @Override // e.t.a.h.f.d.g.d.AbstractC0132d
        public void a() {
            if (GiftBackpackDialog.this.I != null) {
                GiftBackpackDialog.this.I.a();
            }
        }
    }

    public void d(boolean z) {
        if (this.u != null) {
            int i2 = 0;
            this.O.setVisibility(z ? 0 : 4);
            this.P.setVisibility(z ? 4 : 0);
            this.C = z;
            this.u.bringChildToFront(z ? this.n : this.o);
            this.n.setSelected(z);
            this.j.setSelected(z);
            this.o.setSelected(!z);
            this.k.setSelected(!z);
            this.p.setVisibility(z ? 0 : 4);
            this.r.setVisibility(z ? 0 : 4);
            this.q.setVisibility((z || !this.H.c()) ? 8 : 0);
            LinearLayout linearLayout = this.s;
            if (z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            this.f4128g.setCurrentText(R$string.fq_text_send);
            this.f4128g.setEnabled(t());
            this.l.setVisibility(8);
            if (z) {
                v();
                D();
            } else {
                this.y.setVisibility(4);
                this.t.setVisibility(8);
                this.f4128g.setFullCorner(true);
            }
            e(z);
        }
    }

    public /* synthetic */ void a(GiftBatchItemEntity giftBatchItemEntity) {
        this.t.setText(String.valueOf(giftBatchItemEntity.num));
    }

    public /* synthetic */ void a(int[] iArr, BackpackItemEntity backpackItemEntity) {
        if (backpackItemEntity == null) {
            this.f4128g.setCurrentText(R$string.fq_text_send);
            this.f4128g.setEnabled(false);
            return;
        }
        this.E = backpackItemEntity;
        BackpackItemEntity backpackItemEntity2 = this.E;
        if (backpackItemEntity2 == null) {
            this.f4128g.setEnabled(false);
            this.f4128g.setCurrentText(R$string.fq_text_send);
        } else if (backpackItemEntity2.isNobilityTrumpetBoolean()) {
            this.f4128g.setCurrentText(R$string.fq_matisse_button_apply_default);
            this.f4128g.setEnabled(!this.E.isFreeze());
        } else if (this.E.isPropFragmentBoolean()) {
            this.f4128g.setCurrentText(R$string.fq_matisse_button_apply_default);
            this.f4128g.setEnabled(true);
        } else {
            this.f4128g.setEnabled(true);
            this.f4128g.setCurrentText(R$string.fq_text_send);
            this.L = iArr;
        }
    }

    public void b(double d2) {
        this.Q = d2;
        TextView textView = this.f4129h;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d2, true));
        }
    }

    public final List<GiftDownloadItemEntity> b(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList(list);
        int i2 = 0;
        if (arrayList.isEmpty()) {
            while (i2 < 8) {
                arrayList.add(new GiftDownloadItemEntity(e0.a(R$string.fq_come_soon), "0", true));
                i2++;
            }
            return arrayList;
        }
        int size = arrayList.size() % 8;
        if (size <= 0) {
            return arrayList;
        }
        int i3 = 8 - size;
        while (i2 < i3) {
            arrayList.add(new GiftDownloadItemEntity(e0.a(R$string.fq_come_soon), "0", true));
            i2++;
        }
        return arrayList;
    }

    public /* synthetic */ void a(View view) {
        boolean z;
        if (this.I != null && isRestrictionUser()) {
            this.B = 1;
            if (this.C && this.t.getVisibility() == 0) {
                String charSequence = this.t.getText().toString();
                this.B = NumberUtils.string2int(charSequence);
                this.D.giftNum = charSequence;
            }
            if (!this.C) {
                z = this.H.f();
                if (this.H.d()) {
                    this.l.setVisibility(0);
                    this.q.setVisibility(8);
                }
            } else {
                z = false;
            }
            h hVar = this.I;
            boolean z2 = this.C;
            hVar.a(z, z2, z2 ? this.D : this.E);
            GiftDownloadItemEntity giftDownloadItemEntity = this.D;
            if (giftDownloadItemEntity != null && giftDownloadItemEntity.isLuckyGift()) {
                SLLiveSDK.getSingleton().statisticsReport("Gift_quantity_lucky");
            }
        }
    }

    public /* synthetic */ void a(Object obj) {
        if (isRestrictionUser() && this.I != null) {
            dismiss();
            this.I.a(this.f4129h);
        }
    }

    public final void a(int i2) {
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.t.setCompoundDrawables(null, null, drawable, null);
    }

    public final void a(h hVar) {
        this.I = hVar;
    }

    public final String a(double d2) {
        return NumberUtils.formatThreeNumStr(d2);
    }

    public void a(String str, boolean z) {
        e.t.a.h.f.d.g.d dVar = this.G;
        if (dVar != null) {
            dVar.a(str, z);
        }
    }

    public final void a(TextView textView, @DrawableRes int i2) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, i2);
        drawable.setBounds(0, 0, e.b.a.b.d.a(20.0f), e.b.a.b.d.a(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_arrow_right);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}

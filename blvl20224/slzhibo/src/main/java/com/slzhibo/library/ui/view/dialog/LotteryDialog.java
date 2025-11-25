package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.StringRes;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.model.LotteryTurntableDrawEntity;
import com.slzhibo.library.model.LotteryTurntableInfoEntity;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.model.LuckValueEntity;
import com.slzhibo.library.model.TurntableMode;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.LotteryRecordAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopAnchorAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopUserAdapter;
import com.slzhibo.library.ui.view.custom.LotteryBoomView;
import com.slzhibo.library.ui.view.custom.LotteryTicketBtnView;
import com.slzhibo.library.ui.view.custom.luckpan.LuckPanView;
import com.slzhibo.library.ui.view.dialog.LotteryDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLotteryRecord;
import com.slzhibo.library.ui.view.emptyview.LotteryTopEmptyView;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView;
import com.slzhibo.library.ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.tencent.smtt.sdk.WebView;
import e.t.a.h.f.a.x1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class LotteryDialog extends BaseBottomDialogFragment {
    public FrameLayout A;
    public boolean A0;
    public LinearLayout B;
    public boolean B0;
    public LinearLayout C;
    public RelativeLayout D;
    public Html5WebView E;
    public RecyclerView F;
    public RecyclerView G;
    public RecyclerView H;
    public SmartRefreshLayout I;
    public LotteryTicketBtnView J;
    public LotteryTicketBtnView K;
    public LotteryTicketBtnView L;
    public LotteryTopAnchorAdapter M;
    public LotteryTopUserAdapter N;
    public LotteryRecordAdapter O;
    public LotteryTopEmptyView P;
    public LotteryTopEmptyView Q;
    public LotteryAnchorTopHeadView R;
    public LotteryRecordHeadView S;
    public LuckPanView T;
    public LuckPanView U;
    public LotteryBoomView V;
    public LotteryBoomView W;
    public MorePopDialog X;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4269f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4270g;
    public String g0;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4271h;
    public p0 h0;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4272i;
    public SVGAImageView i0;
    public TextView j;
    public ArrayList<LotteryPrizeEntity> j0;
    public TextView k;
    public TextView l;
    public e.t.a.h.f.k.v.a<LinearLayout, LotteryLuckReportEntity> l0;
    public TextView m;
    public View m0;
    public TextView n;
    public String n0;
    public TextView o;
    public String o0;
    public TextView p;
    public String p0;
    public ImageView q;
    public String q0;
    public ImageView r;
    public Bitmap r0;
    public ImageView s;
    public boolean s0;
    public ImageView t;
    public boolean t0;
    public MarqueeView u;
    public FrameLayout v;
    public LinearLayout w;
    public String w0;
    public LinearLayout x;
    public double x0;
    public LinearLayout y;
    public SVGAParser y0;
    public LinearLayout z;
    public e.t.a.h.d.q.j z0;
    public int Y = 1;
    public int Z = 1;
    public int a0 = 1;
    public int b0 = 0;
    public int c0 = 0;
    public boolean d0 = false;
    public boolean e0 = false;
    public boolean f0 = false;
    public List<LotteryLuckReportEntity> k0 = new ArrayList();
    public boolean u0 = true;
    public boolean v0 = true;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.C.getVisibility() != 0) {
                LotteryDialog.this.v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
                LotteryDialog.this.s.setVisibility(4);
                LotteryDialog.this.l.setSelected(true);
                LotteryDialog.this.m.setSelected(false);
                LotteryDialog.this.b(2);
                LotteryDialog.this.Y();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class a0 implements f.a.r<HttpResultPageModel<LotteryRecordEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4274b;

        public a0(boolean z) {
            this.f4274b = z;
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<LotteryRecordEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                if (this.f4274b) {
                    LotteryDialog.this.O.replaceData(httpResultPageModel.dataList);
                } else {
                    LotteryDialog.this.O.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(LotteryDialog.this.I, httpResultPageModel.isMorePage(), this.f4274b);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            if (this.f4274b) {
                LotteryDialog.this.f4271h.setVisibility(4);
                LotteryDialog.this.I.setVisibility(0);
                LotteryDialog.this.E.setVisibility(4);
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (!this.f4274b) {
                LotteryDialog.this.I.finishLoadMore();
                return;
            }
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog.this.I.setVisibility(0);
            LotteryDialog.this.E.setVisibility(4);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (this.f4274b) {
                LotteryDialog.this.f4271h.setVisibility(0);
                LotteryDialog.this.I.setVisibility(4);
                LotteryDialog.this.E.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i2 = 4;
            if (!LotteryDialog.this.d0) {
                LotteryDialog.this.v.setBackgroundResource(LotteryDialog.this.L() ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
                ImageView imageView = LotteryDialog.this.s;
                if (LotteryDialog.this.L()) {
                    i2 = 0;
                }
                imageView.setVisibility(i2);
            } else {
                LotteryDialog.this.v.setBackgroundResource(LotteryDialog.this.O() ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
                ImageView imageView2 = LotteryDialog.this.s;
                if (LotteryDialog.this.O()) {
                    i2 = 0;
                }
                imageView2.setVisibility(i2);
            }
            LotteryDialog.this.l.setSelected(true);
            LotteryDialog.this.m.setSelected(false);
            LotteryDialog.this.b(1);
        }
    }

    /* loaded from: classes2.dex */
    public class b0 extends ServerResultFunction<HttpResultPageModel<LotteryRecordEntity>> {
        public b0(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.h(true);
            LotteryDialog.this.Y();
        }
    }

    /* loaded from: classes2.dex */
    public class c0 extends SimpleRxObserver<LuckValueEntity> {
        public c0() {
        }

        /* renamed from: a */
        public void accept(LuckValueEntity luckValueEntity) {
            if (luckValueEntity != null) {
                int i2 = luckValueEntity.normalLuckValue;
                if (i2 == 0) {
                    LotteryDialog.this.b0 = i2;
                } else {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.b0 = Math.max(lotteryDialog.b0, luckValueEntity.normalLuckValue);
                }
                int i3 = luckValueEntity.richLuckValue;
                if (i3 == 0) {
                    LotteryDialog.this.c0 = i3;
                } else {
                    LotteryDialog lotteryDialog2 = LotteryDialog.this;
                    lotteryDialog2.c0 = Math.max(lotteryDialog2.c0, luckValueEntity.richLuckValue);
                }
                LotteryDialog.this.U.setProgress(LotteryDialog.this.c0);
                LotteryDialog.this.T.setProgress(LotteryDialog.this.b0);
                LotteryDialog.this.g0();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.h(false);
            LotteryDialog.this.b0();
        }
    }

    /* loaded from: classes2.dex */
    public class d0 implements f.a.a0.h<f.a.m<Object>, f.a.p<?>> {

        /* loaded from: classes2.dex */
        public class a implements f.a.a0.h<Object, f.a.p<?>> {
            public a(d0 d0Var) {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // f.a.a0.h
            public f.a.p<?> apply(Object obj) throws Exception {
                return f.a.m.a(1).b(10L, TimeUnit.SECONDS);
            }
        }

        public d0(LotteryDialog lotteryDialog) {
        }

        /* renamed from: a */
        public f.a.p<?> apply(f.a.m<Object> mVar) throws Exception {
            return mVar.a((f.a.a0.h<? super Object, ? extends f.a.p<? extends R>>) new a(this));
        }
    }

    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.C.getVisibility() != 0 && LotteryDialog.this.X != null) {
                LotteryDialog.this.X.d(LotteryDialog.this.f4272i);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e0 extends ServerResultFunction<LuckValueEntity> {
        public e0(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.h0 != null) {
                LotteryDialog.this.dismiss();
                LotteryDialog.this.h0.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f0 implements f.a.r<HttpResultPageModel<LotteryLuckReportEntity>> {
        public f0() {
        }

        /* renamed from: a */
        public void onNext(HttpResultPageModel<LotteryLuckReportEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                List<LotteryLuckReportEntity> list = httpResultPageModel.dataList;
                if (LotteryDialog.this.u.isFlipping()) {
                    LotteryDialog.this.u.stopFlipping();
                }
                if (list == null || list.size() <= 0) {
                    LotteryDialog.this.m0.setVisibility(4);
                    return;
                }
                LotteryDialog.this.m0.setVisibility(0);
                LotteryDialog.this.k0.clear();
                LotteryDialog.this.k0.addAll(list);
                LotteryDialog.this.E();
            }
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.m0.setVisibility(4);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class g0 implements f.a.r<LotteryTurntableDrawEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4285b;

        public g0(boolean z) {
            this.f4285b = z;
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableDrawEntity lotteryTurntableDrawEntity) {
            LotteryDialog.this.j0 = (ArrayList) lotteryTurntableDrawEntity.awardList;
            int i2 = lotteryTurntableDrawEntity.code;
            if (this.f4285b) {
                LotteryDialog.this.U.a(i2);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.c0 = Math.max(lotteryDialog.c0, lotteryTurntableDrawEntity.luckValue);
                LotteryDialog.this.U.setProgress(LotteryDialog.this.c0);
                if (LotteryDialog.this.O()) {
                    LotteryDialog.this.d(true);
                }
            } else {
                LotteryDialog.this.T.a(i2);
                LotteryDialog lotteryDialog2 = LotteryDialog.this;
                lotteryDialog2.b0 = Math.max(lotteryDialog2.b0, lotteryTurntableDrawEntity.luckValue);
                LotteryDialog.this.T.setProgress(LotteryDialog.this.b0);
                if (LotteryDialog.this.L()) {
                    LotteryDialog.this.d(false);
                }
            }
            LotteryDialog.this.g0();
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            th.printStackTrace();
            if (this.f4285b) {
                LotteryDialog.this.s0 = false;
            } else {
                LotteryDialog.this.t0 = false;
            }
            LotteryDialog.this.c(true);
            if (th instanceof ApiException) {
                ApiException apiException = (ApiException) th;
                int code = apiException.getCode();
                String msg = apiException.getMsg();
                if (!TextUtils.isEmpty(msg)) {
                    LotteryDialog.this.showToast(msg);
                }
                if (code != 200038) {
                    return;
                }
                if (this.f4285b) {
                    LotteryDialog.this.W();
                } else {
                    LotteryDialog.this.X();
                }
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class h0 extends ServerResultFunction<HttpResultPageModel<LotteryLuckReportEntity>> {
        public h0(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class i implements e.t.a.h.d.i {
        public i() {
        }

        @Override // e.t.a.h.d.i
        public void a() {
            LotteryDialog.this.B0 = false;
            LotteryDialog.this.b0 = 0;
            if (!LotteryDialog.this.d0) {
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.e(lotteryDialog.L());
            }
            LotteryDialog.this.T.b();
            LotteryDialog.this.X();
        }
    }

    /* loaded from: classes2.dex */
    public class i0 extends ServerResultFunction<LotteryTurntableDrawEntity> {
        public i0(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class j implements e.t.a.h.d.i {
        public j() {
        }

        @Override // e.t.a.h.d.i
        public void a() {
            LotteryDialog.this.A0 = false;
            LotteryDialog.this.c0 = 0;
            if (LotteryDialog.this.d0) {
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.e(lotteryDialog.O());
            }
            LotteryDialog.this.U.b();
            LotteryDialog.this.W();
        }
    }

    /* loaded from: classes2.dex */
    public class j0 implements View.OnClickListener {
        public j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.s0 || LotteryDialog.this.t0) {
                LotteryDialog.this.showToast(R$string.fq_luck_draw);
                return;
            }
            if (!LotteryDialog.this.d0 || !LotteryDialog.this.i0.c()) {
                LotteryDialog.this.i0.setVisibility(0);
            } else {
                LotteryDialog.this.i0.setVisibility(4);
            }
            LotteryDialog.this.g(false);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.e(lotteryDialog.L());
            LotteryDialog.this.D();
            LotteryDialog.this.k(true);
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppUtils.onRechargeListener(LotteryDialog.this.mContext);
            e.t.a.i.o.d(LotteryDialog.this.getString(R$string.fq_lottery_recharge_entrance));
        }
    }

    /* loaded from: classes2.dex */
    public class k0 implements View.OnClickListener {
        public k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryDialog.this.t0 || LotteryDialog.this.s0) {
                LotteryDialog.this.showToast(R$string.fq_luck_draw);
                return;
            }
            if (LotteryDialog.this.d0 || !LotteryDialog.this.i0.c()) {
                LotteryDialog.this.i0.setVisibility(0);
            } else {
                LotteryDialog.this.i0.setVisibility(4);
            }
            LotteryDialog.this.g(true);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.e(lotteryDialog.O());
            LotteryDialog.this.D();
            LotteryDialog.this.l(true);
        }
    }

    /* loaded from: classes2.dex */
    public class l extends e.t.a.h.d.q.j {
        public l() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            super.a();
            LotteryDialog.this.D();
        }
    }

    /* loaded from: classes2.dex */
    public class l0 implements View.OnClickListener {
        public l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.d(1);
        }
    }

    /* loaded from: classes2.dex */
    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.C.setVisibility(4);
            if (LotteryDialog.this.d0) {
                LotteryDialog.this.l(true);
            } else {
                LotteryDialog.this.k(true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m0 implements View.OnClickListener {
        public m0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.d(10);
        }
    }

    /* loaded from: classes2.dex */
    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.l.setSelected(true);
            LotteryDialog.this.m.setSelected(false);
            LotteryDialog.this.b(1);
        }
    }

    /* loaded from: classes2.dex */
    public class n0 implements View.OnClickListener {
        public n0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.d(100);
        }
    }

    /* loaded from: classes2.dex */
    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LotteryDialog.this.l.setSelected(true);
            LotteryDialog.this.m.setSelected(false);
            LotteryDialog.this.b(1);
        }
    }

    /* loaded from: classes2.dex */
    public class o0 extends Html5WebView.b {
        public o0() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog.this.I.setVisibility(4);
            LotteryDialog.this.E.setVisibility(0);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LotteryDialog.this.f4271h.setVisibility(0);
            LotteryDialog.this.I.setVisibility(4);
            LotteryDialog.this.E.setVisibility(4);
        }

        public /* synthetic */ o0(LotteryDialog lotteryDialog, k kVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class p implements f.a.r<LotteryTurntableInfoEntity> {
        public p() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            Map<String, LotteryPrizeEntity> map;
            if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                LotteryDialog.this.u0 = false;
                LotteryDialog.this.p0 = lotteryTurntableInfoEntity.version;
                LotteryDialog.this.a(lotteryTurntableInfoEntity);
                LotteryDialog.this.e0 = true;
                LotteryDialog.this.c0();
            }
            LotteryDialog.this.t();
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LotteryDialog.this.t();
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (LotteryDialog.this.u0) {
                LotteryDialog.this.e0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface p0 {
        void a();

        void a(AnchorEntity anchorEntity);

        void a(UserEntity userEntity);
    }

    /* loaded from: classes2.dex */
    public class q implements f.a.r<LotteryTurntableInfoEntity> {
        public q() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            if (lotteryTurntableInfoEntity == null) {
                LotteryDialog.this.e0 = false;
                if (LotteryDialog.this.u0) {
                    LotteryDialog.this.d0();
                    return;
                }
                return;
            }
            LotteryDialog.this.a(lotteryTurntableInfoEntity);
        }

        @Override // f.a.r
        public void onComplete() {
            LotteryDialog.this.e0 = true;
            LotteryDialog.this.c0();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.e0 = false;
            if (LotteryDialog.this.u0) {
                LotteryDialog.this.d0();
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (LotteryDialog.this.u0) {
                LotteryDialog.this.e0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class r extends ServerResultFunction<LotteryTurntableInfoEntity> {
        public r(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class s implements f.a.r<LotteryTurntableInfoEntity> {
        public s() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            Map<String, LotteryPrizeEntity> map;
            if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                LotteryDialog.this.v0 = false;
                LotteryDialog.this.q0 = lotteryTurntableInfoEntity.version;
                LotteryDialog.this.b(lotteryTurntableInfoEntity);
                LotteryDialog.this.f0 = true;
                LotteryDialog.this.c0();
            }
            LotteryDialog.this.w();
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LotteryDialog.this.w();
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (LotteryDialog.this.v0) {
                LotteryDialog.this.e0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class t implements f.a.r<LotteryTurntableInfoEntity> {
        public t() {
        }

        /* renamed from: a */
        public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
            if (lotteryTurntableInfoEntity == null) {
                LotteryDialog.this.f0 = false;
                if (LotteryDialog.this.v0) {
                    LotteryDialog.this.d0();
                    return;
                }
                return;
            }
            LotteryDialog.this.b(lotteryTurntableInfoEntity);
        }

        @Override // f.a.r
        public void onComplete() {
            LotteryDialog.this.f0 = true;
            LotteryDialog.this.c0();
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            th.printStackTrace();
            LotteryDialog.this.f0 = false;
            if (LotteryDialog.this.v0) {
                LotteryDialog.this.d0();
            }
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            if (LotteryDialog.this.v0) {
                LotteryDialog.this.e0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class u extends ServerResultFunction<LotteryTurntableInfoEntity> {
        public u(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class v implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4306b;

        public v(boolean z) {
            this.f4306b = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.b.a.b.m.a().b(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP, true);
            LotteryDialog.this.j(this.f4306b);
        }
    }

    /* loaded from: classes2.dex */
    public class w implements f.a.r<List<AnchorEntity>> {
        public w() {
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                LotteryDialog.this.R.a(list);
                if (!list.isEmpty() && list.size() <= 3) {
                    LotteryDialog.this.M.setNewData(LotteryDialog.this.r());
                } else if (list.size() > 3) {
                    LotteryDialog.this.M.setNewData(list.subList(3, list.size()));
                }
            }
        }

        @Override // f.a.r
        public void onComplete() {
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.i(lotteryDialog.l.isSelected());
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.i(lotteryDialog.l.isSelected());
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            LotteryDialog.this.f4271h.setVisibility(0);
            LotteryDialog.this.y.setVisibility(4);
            LotteryDialog.this.G.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class x extends ServerResultFunction<List<AnchorEntity>> {
        public x(LotteryDialog lotteryDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class y implements f.a.r<List<LotteryUserRankEntity>> {
        public y() {
        }

        /* renamed from: a */
        public void onNext(List<LotteryUserRankEntity> list) {
            if (list != null) {
                LotteryDialog.this.N.setNewData(list);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.i(lotteryDialog.l.isSelected());
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LotteryDialog.this.f4271h.setVisibility(4);
            LotteryDialog lotteryDialog = LotteryDialog.this;
            lotteryDialog.i(lotteryDialog.l.isSelected());
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            LotteryDialog.this.f4271h.setVisibility(0);
            LotteryDialog.this.y.setVisibility(4);
            LotteryDialog.this.G.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class z extends ServerResultFunction<List<LotteryUserRankEntity>> {
        public z(LotteryDialog lotteryDialog) {
        }
    }

    public final void W() {
        this.f0 = false;
        this.v0 = false;
        l(false);
    }

    public final void X() {
        this.e0 = false;
        this.u0 = false;
        k(false);
    }

    public final void Y() {
        ApiRetrofit.getInstance().getApiService().getTurntableAnchorRankService(new RequestParams().getDefaultParams()).c(new x(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new w());
    }

    public final void Z() {
        ApiRetrofit.getInstance().getApiService().getTurntableLuckReportService(new RequestParams().getDefaultParams()).c(new h0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.PAUSE)).a((f.a.r) new f0());
    }

    public final void a0() {
        ApiRetrofit.getInstance().getApiService().getLuckValueService(new RequestParams().getTurntableLuckValueList(this.g0)).c(new e0(this)).d(new HttpResultFunction()).b(10L, TimeUnit.SECONDS).f(new d0(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.PAUSE)).a((f.a.r) new c0());
    }

    public final void b0() {
        ApiRetrofit.getInstance().getApiService().getTurntableUserRankService(new RequestParams().getDefaultParams()).c(new z(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new y());
    }

    public final void c0() {
        int i2 = 4;
        this.f4271h.setVisibility(4);
        this.C.setVisibility(4);
        if (this.x.getVisibility() != 0) {
            LinearLayout linearLayout = this.x;
            if (this.Y == 1) {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
        }
        if (this.A.getVisibility() != 0) {
            this.A.setVisibility(0);
            this.B.setVisibility(0);
            this.j.setVisibility(0);
        }
    }

    public final void d0() {
        this.f4271h.setVisibility(4);
        this.C.setVisibility(0);
    }

    public final void e0() {
        this.f4271h.setVisibility(0);
        if (this.x.getVisibility() == 0) {
            this.A.setVisibility(4);
            this.B.setVisibility(4);
            this.j.setVisibility(4);
            return;
        }
        this.x.setVisibility(4);
    }

    public final void f0() {
        String str;
        if (this.d0) {
            if (O()) {
                int i2 = this.a0;
                if (i2 == 1) {
                    str = "ZP_luxury_eggs_1";
                } else if (i2 != 10) {
                    if (i2 == 100) {
                        str = "ZP_luxury_eggs_100";
                    }
                    str = "";
                } else {
                    str = "ZP_luxury_eggs_10";
                }
            } else {
                int i3 = this.a0;
                if (i3 == 1) {
                    str = "ZP_luxury_1";
                } else if (i3 != 10) {
                    if (i3 == 100) {
                        str = "ZP_luxury_100";
                    }
                    str = "";
                } else {
                    str = "ZP_luxury_10";
                }
            }
        } else if (L()) {
            int i4 = this.Z;
            if (i4 == 1) {
                str = "ZP_ordinary_eggs_1";
            } else if (i4 != 10) {
                if (i4 == 100) {
                    str = "ZP_ordinary_eggs_100";
                }
                str = "";
            } else {
                str = "ZP_ordinary_eggs_10";
            }
        } else {
            int i5 = this.Z;
            if (i5 == 1) {
                str = "ZP_ordinary_1";
            } else if (i5 != 10) {
                if (i5 == 100) {
                    str = "ZP_ordinary_100";
                }
                str = "";
            } else {
                str = "ZP_ordinary_10";
            }
        }
        if (!TextUtils.isEmpty(str)) {
            SLLiveSDK.getSingleton().statisticsReport(str);
        }
    }

    public final void g0() {
        int i2 = this.d0 ? this.c0 : this.b0;
        if (i2 > 400) {
            i2 = 400;
        }
        this.j.setText(getString(R$string.fq_lottery_lucky_value, String.valueOf(i2), String.valueOf(400)));
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.g0 = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return (this.mHeightPixels == 1280 && this.mWidthPixels == 720) ? 0.82d : 0.75d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery;
    }

    public final void h0() {
        int x2 = x();
        this.J.setItemSelected(x2 == 1);
        this.K.setItemSelected(x2 == 10);
        this.L.setItemSelected(x2 == 100);
        String string = getString(R$string.fq_lottery_use_tips);
        if (x2 == 1) {
            string = this.d0 ? a(3) : a(0);
        } else if (x2 != 10) {
            if (x2 == 100) {
                string = a(this.d0 ? 5 : 2);
            }
            this.p.setText(string);
        } else {
            string = this.d0 ? a(4) : a(1);
        }
        this.p.setText(string);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.f4269f.setOnClickListener(new j0());
        this.f4270g.setOnClickListener(new k0());
        this.J.setOnClickListener(new l0());
        this.K.setOnClickListener(new m0());
        this.L.setOnClickListener(new n0());
        view.findViewById(R$id.tv_lucky_top).setOnClickListener(new a());
        this.q.setOnClickListener(new b());
        this.l.setOnClickListener(new c());
        this.m.setOnClickListener(new d());
        this.f4272i.setOnClickListener(new e());
        view.findViewById(R$id.tv_my_backpack).setOnClickListener(new f());
        this.T.setRotateListener(new g());
        this.U.setRotateListener(new h());
        this.V.setOnLotteryBoomCallback(new i());
        this.W.setOnLotteryBoomCallback(new j());
        this.z0 = new l();
        this.i0.setCallback(this.z0);
        view.findViewById(R$id.tv_reload).setOnClickListener(new m());
        this.I.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.f.b.r1
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                LotteryDialog.this.a(refreshLayout);
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.a(view2);
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.b(view2);
            }
        });
        view.findViewById(R$id.iv_notice_bell).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryDialog.this.c(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.T = (LuckPanView) view.findViewById(R$id.general_rotate);
        this.U = (LuckPanView) view.findViewById(R$id.luxury_rotate);
        this.k = (TextView) view.findViewById(R$id.tv_price);
        this.i0 = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.y0 = new SVGAParser(this.mContext);
        this.f4269f = (TextView) view.findViewById(R$id.tv_general_roulette);
        this.f4270g = (TextView) view.findViewById(R$id.tv_luxury_roulette);
        this.f4271h = (TextView) view.findViewById(R$id.tv_loading_text);
        this.f4272i = (TextView) view.findViewById(R$id.tv_more);
        this.j = (TextView) view.findViewById(R$id.tv_lucky_value);
        this.p = (TextView) view.findViewById(R$id.tv_ticket_tips);
        this.t = (ImageView) view.findViewById(R$id.iv_dot);
        this.J = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_1);
        this.K = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_10);
        this.L = (LotteryTicketBtnView) view.findViewById(R$id.btn_ticket_100);
        this.q = (ImageView) view.findViewById(R$id.iv_back);
        this.r = (ImageView) view.findViewById(R$id.iv_lottery_top_luck);
        this.s = (ImageView) view.findViewById(R$id.iv_full_stars);
        this.u = (MarqueeView) view.findViewById(R$id.marquee_notice_tips);
        this.m0 = view.findViewById(R$id.ll_marquee_root);
        this.v = (FrameLayout) view.findViewById(R$id.fl_lottery_dialog_bg);
        this.w = (LinearLayout) view.findViewById(R$id.ll_top_content_bg);
        this.x = (LinearLayout) view.findViewById(R$id.ll_lottery_content_bg);
        this.y = (LinearLayout) view.findViewById(R$id.ll_top_anchor_bg);
        this.z = (LinearLayout) view.findViewById(R$id.ll_more_content_bg);
        this.A = (FrameLayout) view.findViewById(R$id.fl_rotate_content_view);
        this.B = (LinearLayout) view.findViewById(R$id.ll_ticket_btn_bg);
        this.C = (LinearLayout) view.findViewById(R$id.ll_loading_fail_bg);
        this.D = (RelativeLayout) view.findViewById(R$id.rl_notice_bell_bg);
        this.E = (Html5WebView) view.findViewById(R$id.web_view);
        this.l = (TextView) view.findViewById(R$id.tv_top_anchor);
        this.m = (TextView) view.findViewById(R$id.tv_top_user);
        this.n = (TextView) view.findViewById(R$id.tv_top_tips);
        this.o = (TextView) view.findViewById(R$id.tv_more_title);
        this.F = (RecyclerView) view.findViewById(R$id.recycler_view_anchor);
        this.G = (RecyclerView) view.findViewById(R$id.recycler_view_user);
        this.H = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        this.I = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.V = (LotteryBoomView) view.findViewById(R$id.general_boom_view);
        this.W = (LotteryBoomView) view.findViewById(R$id.luxury_boom_view);
        this.l0 = new x1(this.mContext);
        this.u.setMarqueeFactory(this.l0);
        this.f4269f.setSelected(true);
        this.J.setTicketName(getString(R$string.fq_lottery_1));
        this.K.setTicketName(getString(R$string.fq_lottery_10));
        this.L.setTicketName(getString(R$string.fq_lottery_100));
        this.r0 = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_gift_default);
        int i2 = 0;
        this.t.setVisibility(e.b.a.b.m.a().a(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true) ? 0 : 4);
        RelativeLayout relativeLayout = this.D;
        if (!SysConfigInfoManager.getInstance().isEnableTurntableUpdateTip()) {
            i2 = 4;
        }
        relativeLayout.setVisibility(i2);
        a(this.k);
        g0();
        h0();
        F();
        A();
        I();
        H();
        J();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        MorePopDialog morePopDialog = this.X;
        if (morePopDialog != null && morePopDialog.e()) {
            this.X.a();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.u.isFlipping()) {
            this.u.stopFlipping();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.Y != 1) {
            this.Y = 1;
            b(this.Y);
        }
        this.x.setVisibility(4);
        this.C.setVisibility(4);
        this.e0 = false;
        this.f0 = false;
        a0();
        Z();
        if (this.d0) {
            l(true);
        } else {
            k(true);
        }
    }

    public final void A() {
        this.P = new LotteryTopEmptyView(this.mContext, 43);
        this.R = new LotteryAnchorTopHeadView(this.mContext);
        this.M = new LotteryTopAnchorAdapter(R$layout.fq_item_list_lottery_top_anchor);
        this.F.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.F.setAdapter(this.M);
        this.M.bindToRecyclerView(this.F);
        this.M.addHeaderView(this.R);
        this.M.setEmptyView(this.P);
        this.P.setOnEventListener(new n());
        this.R.setOnAvatarClickListener(new LotteryAnchorTopHeadView.d() { // from class: e.t.a.h.f.b.m1
            @Override // com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView.d
            public final void a(AnchorEntity anchorEntity) {
                LotteryDialog.this.b(anchorEntity);
            }
        });
        this.M.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.k1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                LotteryDialog.this.a(baseQuickAdapter, view, i2);
            }
        });
    }

    public final void D() {
        int i2 = 0;
        this.V.setVisibility((this.d0 || !L()) ? 4 : 0);
        LotteryBoomView lotteryBoomView = this.W;
        if (!this.d0 || !O()) {
            i2 = 4;
        }
        lotteryBoomView.setVisibility(i2);
    }

    public final void E() {
        this.l0.a(this.k0);
        this.u.startFlipping();
    }

    public final void F() {
        this.X = new MorePopDialog(this);
        this.X.d(0).a(BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE, 5);
        this.X.b(R$id.tv_plate_play).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LotteryDialog.this.d(view);
            }
        });
        this.X.b(R$id.tv_lottery_record).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LotteryDialog.this.e(view);
            }
        });
    }

    public final void H() {
        this.S = new LotteryRecordHeadView(this.mContext);
        this.O = new LotteryRecordAdapter(R$layout.fq_item_list_lottery_record);
        this.H.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.H.addItemDecoration(new RVDividerLotteryRecord(this.mContext));
        this.H.setAdapter(this.O);
        this.O.bindToRecyclerView(this.H);
        this.O.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 45));
        this.O.addHeaderView(this.S);
        this.O.setHeaderAndEmpty(true);
        this.S.setOnDateSelectedListener(new LotteryRecordHeadView.b() { // from class: e.t.a.h.f.b.u1
            @Override // com.slzhibo.library.ui.view.headview.LotteryRecordHeadView.b
            public final void a(Date date) {
                LotteryDialog.this.a(date);
            }
        });
    }

    public final void I() {
        this.Q = new LotteryTopEmptyView(this.mContext, 44);
        this.N = new LotteryTopUserAdapter(R$layout.fq_item_list_lottery_top_user);
        this.G.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.G.setAdapter(this.N);
        this.N.bindToRecyclerView(this.G);
        this.N.setEmptyView(this.Q);
        this.Q.setOnEventListener(new o());
        this.N.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.f.b.t1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                LotteryDialog.this.b(baseQuickAdapter, view, i2);
            }
        });
    }

    public final void J() {
        this.E.setWebViewClient(new o0(this, null));
        this.E.setBackgroundColor(0);
        this.E.getBackground().setAlpha(0);
        this.E.setHorizontalScrollBarEnabled(false);
        this.E.setVerticalScrollBarEnabled(false);
    }

    public final boolean L() {
        return this.b0 >= 400;
    }

    public final boolean O() {
        return this.c0 >= 400;
    }

    public void P() {
        e.t.a.i.c0.a(e.t.a.f.o.b().a("lottery_anim_boom.svga"), this.i0, this.y0, this.z0);
    }

    public void T() {
        this.V.a();
        this.W.a();
        this.T.a();
        this.U.a();
        this.u.stopFlipping();
        e.b.a.b.m.a().b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
        e.b.a.b.m.a().b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
    }

    public final void t() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.g0, false)).c(new r(this)).a(new f.a.a0.h() { // from class: e.t.a.h.f.b.o1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LotteryDialog.this.c((LotteryTurntableInfoEntity) obj);
            }
        }).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new q());
    }

    public final long v() {
        GiftDownloadItemEntity d2 = e.t.a.f.k.g().d();
        if (d2 != null) {
            return NumberUtils.string2long(d2.price);
        }
        return 100L;
    }

    public final void w() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.g0, true)).c(new u(this)).a(new f.a.a0.h() { // from class: e.t.a.h.f.b.q1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LotteryDialog.this.d((LotteryTurntableInfoEntity) obj);
            }
        }).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new t());
    }

    public final int x() {
        return this.d0 ? this.a0 : this.Z;
    }

    public /* synthetic */ void e(View view) {
        if (isRestrictionUser()) {
            SLLiveSDK.getSingleton().statisticsReport("ZP_more_record");
            this.v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
            this.s.setVisibility(4);
            this.X.a();
            this.o.setText(R$string.fq_lottery_record);
            b(4);
            if (TextUtils.isEmpty(this.w0)) {
                this.w0 = e.t.a.i.i.c("yyyy-MM-dd");
            }
            a(this.w0, true);
        }
    }

    public /* synthetic */ void f(View view) {
        AppUtils.onRechargeListener(this.mContext);
        e.t.a.i.o.d(getString(R$string.fq_lottery_recharge_entrance));
    }

    public final void g(boolean z2) {
        this.d0 = z2;
        this.f4269f.setSelected(!z2);
        this.f4270g.setSelected(z2);
        int i2 = 0;
        this.T.setVisibility(!z2 ? 0 : 4);
        LuckPanView luckPanView = this.U;
        if (!z2) {
            i2 = 4;
        }
        luckPanView.setVisibility(i2);
        g0();
        h0();
    }

    public final void h(boolean z2) {
        this.l.setSelected(z2);
        this.m.setSelected(!z2);
        this.n.setText(z2 ? R$string.fq_lottery_anchor_top_tips : R$string.fq_lottery_user_top_tips);
    }

    public final void i(boolean z2) {
        int i2 = 0;
        this.y.setVisibility(z2 ? 0 : 4);
        RecyclerView recyclerView = this.G;
        if (z2) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
    }

    public final void j(boolean z2) {
        if (this.s0 || this.t0) {
            showToast(R$string.fq_luck_draw);
            return;
        }
        if (z2) {
            this.s0 = true;
        } else {
            this.t0 = true;
        }
        c(false);
        f0();
        ApiRetrofit.getInstance().getApiService().getTurntableDrawService(new RequestParams().getTurntableDrawParams(this.g0, this.d0, x(), this.d0 ? this.n0 : this.o0)).c(new i0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new g0(z2));
    }

    @SuppressLint({"CheckResult"})
    public final void k(boolean z2) {
        if (this.e0) {
            c0();
        } else if (z2) {
            f.a.m.a(true).c(new f.a.a0.h() { // from class: e.t.a.h.f.b.p1
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return LotteryDialog.this.a((Boolean) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new p());
        } else {
            t();
        }
    }

    @SuppressLint({"CheckResult"})
    public final void l(boolean z2) {
        if (this.f0) {
            c0();
        } else if (z2) {
            f.a.m.a(true).c(new f.a.a0.h() { // from class: e.t.a.h.f.b.x1
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return LotteryDialog.this.b((Boolean) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new s());
        } else {
            w();
        }
    }

    public final void m(boolean z2) {
        if (isRestrictionUser()) {
            if (x() == 0) {
                showToast(R$string.fq_select_lottery_type);
            } else if (e.t.a.f.k.g().d() == null) {
                showToast(R$string.fq_luck_gift_error_tips);
            } else {
                double mul = NumberUtils.mul(this.d0 ? this.a0 * 20 : this.Z, v());
                double d2 = this.x0;
                if (d2 <= 0.0d || d2 < mul) {
                    SureCancelDialog.a(getString(R$string.fq_virtual_gold_short), getString(R$string.fq_text_whether_recharge), getString(R$string.fq_btn_cancel), getString(R$string.fq_go_recharge), new k()).show(getChildFragmentManager());
                } else if (!e.b.a.b.m.a().a(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP)) {
                    SureCancelDialog.a(getString(R$string.fq_virtual_gold_lottery), getString(R$string.fq_virtual_gold_lottery_tips), getString(R$string.fq_think_again), getString(R$string.fq_allow), new v(z2)).show(getChildFragmentManager());
                } else {
                    j(z2);
                }
            }
        }
    }

    public final List<AnchorEntity> r() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = "";
        arrayList.add(anchorEntity);
        return arrayList;
    }

    public /* synthetic */ void c(View view) {
        if (e.b.a.b.m.a().a(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true)) {
            this.t.setVisibility(4);
            e.b.a.b.m.a().b(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, false);
        }
        LotteryNoticeCenterDialog.newInstance().show(getChildFragmentManager());
    }

    public /* synthetic */ void d(View view) {
        SLLiveSDK.getSingleton().statisticsReport("ZP_more_desc");
        this.v.setBackgroundResource(R$drawable.fq_shape_lottery_dialog_bg);
        this.s.setVisibility(4);
        this.X.a();
        this.o.setText(R$string.fq_lottery_plate_play_desc);
        b(3);
        this.E.loadUrl(AppUtils.getApiURl() + "static/turntableIntroduce.htm");
    }

    public /* synthetic */ void b(View view) {
        if (isRestrictionUser()) {
            SureCancelDialog.a(getString(R$string.fq_text_whether_recharge), new View.OnClickListener() { // from class: e.t.a.h.f.b.l1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LotteryDialog.this.f(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class g implements e.t.a.h.f.a.y1.c {

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LotteryDialog.this.m(false);
            }
        }

        public g() {
        }

        @Override // e.t.a.h.f.a.y1.c
        public void a(int i2, String str) {
            LotteryDialog.this.t0 = false;
            LotteryDialog.this.c(true);
            if (LotteryDialog.this.isAdded()) {
                if (LotteryDialog.this.j0 == null || LotteryDialog.this.j0.isEmpty()) {
                    LotteryDialog.this.showToast(R$string.fq_lottery_no_winning_tips);
                } else {
                    LotteryResultTipsDialog.a(LotteryDialog.this.j0, new a()).show(LotteryDialog.this.getChildFragmentManager());
                }
            }
        }

        @Override // e.t.a.h.f.a.y1.c
        public void a() {
            LotteryDialog.this.m(false);
        }
    }

    /* loaded from: classes2.dex */
    public class h implements e.t.a.h.f.a.y1.c {

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LotteryDialog.this.m(true);
            }
        }

        public h() {
        }

        @Override // e.t.a.h.f.a.y1.c
        public void a(int i2, String str) {
            LotteryDialog.this.s0 = false;
            LotteryDialog.this.c(true);
            if (LotteryDialog.this.isAdded()) {
                if (LotteryDialog.this.j0 == null || LotteryDialog.this.j0.isEmpty()) {
                    LotteryDialog.this.showToast(R$string.fq_lottery_no_winning_tips);
                } else {
                    LotteryResultTipsDialog.a(LotteryDialog.this.j0, new a()).show(LotteryDialog.this.getChildFragmentManager());
                }
            }
        }

        @Override // e.t.a.h.f.a.y1.c
        public void a() {
            LotteryDialog.this.m(true);
        }
    }

    public static LotteryDialog a(String str, p0 p0Var) {
        Bundle bundle = new Bundle();
        LotteryDialog lotteryDialog = new LotteryDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        lotteryDialog.setArguments(bundle);
        lotteryDialog.a(p0Var);
        return lotteryDialog;
    }

    public /* synthetic */ f.a.p c(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        a(false, ConstantUtils.GENERAL_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return f.a.m.a(lotteryTurntableInfoEntity);
    }

    public /* synthetic */ void b(AnchorEntity anchorEntity) {
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.h0 != null) {
            dismiss();
            this.h0.a(anchorEntity);
        }
    }

    public final String c(int i2, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a2 = a(String.valueOf(i2), map);
        return a2 != null ? a2.propName : "";
    }

    public void c(@StringRes int i2) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(i2);
        }
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        this.pageNum++;
        a(this.w0, false);
    }

    public /* synthetic */ f.a.p d(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        a(true, ConstantUtils.LUXURY_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return f.a.m.a(lotteryTurntableInfoEntity);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        p0 p0Var;
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (anchorEntity != null) {
            if ((view.getId() == R$id.iv_avatar || view.getId() == R$id.tv_anchor_name) && (p0Var = this.h0) != null) {
                p0Var.a(AppUtils.formatUserEntity(anchorEntity));
            }
        }
    }

    public void d(boolean z2) {
        if (z2) {
            if (!this.A0) {
                this.A0 = true;
                e.b.a.b.m.a().b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
                W();
            }
        } else if (!this.B0) {
            this.B0 = true;
            e.b.a.b.m.a().b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
            X();
        }
    }

    public final void e(boolean z2) {
        this.v.setBackgroundResource(z2 ? R$drawable.fq_shape_lottery_dialog_full_bg : R$drawable.fq_shape_lottery_dialog_bg);
        this.s.setVisibility(z2 ? 0 : 4);
        this.J.a(z2);
        this.K.a(z2);
        this.L.a(z2);
    }

    public /* synthetic */ void a(View view) {
        LotteryLuckyValueTipsDialog.newInstance().show(getChildFragmentManager());
    }

    public void a(p0 p0Var) {
        this.h0 = p0Var;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.h0 != null) {
            dismiss();
            this.h0.a(anchorEntity);
        }
    }

    public /* synthetic */ LotteryTurntableInfoEntity b(Boolean bool) throws Exception {
        return a(true, ConstantUtils.LUXURY_TURNTABLE_KEY);
    }

    public final void b(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i2 = lotteryTurntableInfoEntity.luckValue;
        if (i2 == 0) {
            this.c0 = i2;
        } else {
            this.c0 = Math.max(this.c0, i2);
        }
        this.n0 = lotteryTurntableInfoEntity.version;
        LuckPanView.c cVar = new LuckPanView.c();
        cVar.a(turntableMode.bgColors);
        cVar.b(turntableMode.prizeNum);
        cVar.a(turntableMode.prizeNames);
        cVar.b(turntableMode.bitmaps);
        cVar.c(turntableMode.bgColors.length);
        cVar.a(turntableMode.codes);
        cVar.b(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        cVar.a(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        cVar.a();
        this.U.setConfig(cVar);
        this.U.setProgress(this.c0);
        this.W.a(lotteryTurntableInfoEntity.boomDetail);
        g0();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.c0 = 400;
            this.U.setProgress(this.c0);
            this.U.c();
            this.W.setVisibility(4);
            this.W.b();
            if (this.d0) {
                e(O());
                if (e.b.a.b.m.a().a(ConstantUtils.LOAD_LUXURY_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    D();
                    return;
                }
                e.b.a.b.m.a().b(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, true);
                P();
            }
        }
    }

    public final Bitmap e(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.r0;
        }
        try {
            return Glide.with(this).asBitmap().load(GlideUtils.formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            return this.r0;
        } catch (ExecutionException e3) {
            e3.printStackTrace();
            return this.r0;
        }
    }

    public /* synthetic */ void a(Date date) {
        this.pageNum = 1;
        this.w0 = e.t.a.i.i.a(date, "yyyy-MM-dd");
        a(this.w0, true);
    }

    public final void d(int i2) {
        if (this.d0) {
            this.a0 = i2;
        } else {
            this.Z = i2;
        }
        h0();
    }

    public /* synthetic */ LotteryTurntableInfoEntity a(Boolean bool) throws Exception {
        return a(false, ConstantUtils.GENERAL_TURNTABLE_KEY);
    }

    public final void a(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        this.o0 = lotteryTurntableInfoEntity.version;
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i2 = lotteryTurntableInfoEntity.luckValue;
        this.b0 = i2;
        if (i2 == 0) {
            this.b0 = i2;
        } else {
            this.b0 = Math.max(this.b0, i2);
        }
        LuckPanView.c cVar = new LuckPanView.c();
        cVar.a(turntableMode.bgColors);
        cVar.b(turntableMode.prizeNum);
        cVar.a(turntableMode.prizeNames);
        cVar.b(turntableMode.bitmaps);
        cVar.c(turntableMode.bgColors.length);
        cVar.a(turntableMode.codes);
        cVar.b(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        cVar.a(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        cVar.a();
        this.T.setConfig(cVar);
        this.T.setProgress(this.b0);
        this.V.a(lotteryTurntableInfoEntity.boomDetail);
        g0();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.B0 = true;
            this.b0 = 400;
            this.T.setProgress(this.b0);
            this.T.c();
            this.V.setVisibility(4);
            this.V.b();
            if (!this.d0) {
                e(L());
                if (e.b.a.b.m.a().a(ConstantUtils.LOAD_GENERAL_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    D();
                    return;
                }
                e.b.a.b.m.a().b(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, true);
                P();
            }
        }
    }

    public final String d(int i2, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a2 = a(String.valueOf(i2), map);
        return a2 != null ? a2.propNum : "";
    }

    public final void b(int i2) {
        this.Y = i2;
        int i3 = 0;
        this.q.setVisibility(i2 == 1 ? 4 : 0);
        this.r.setVisibility(i2 == 1 ? 0 : 4);
        this.x.setVisibility(i2 == 1 ? 0 : 4);
        this.w.setVisibility(i2 == 2 ? 0 : 4);
        LinearLayout linearLayout = this.z;
        if (!(i2 == 3 || i2 == 4)) {
            i3 = 4;
        }
        linearLayout.setVisibility(i3);
    }

    public final String b(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == -734239628) {
            if (str.equals("yellow")) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode != 112785) {
            if (hashCode == 3027034 && str.equals("blue")) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals("red")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        return c2 != 0 ? c2 != 1 ? c2 != 2 ? "#FFFFFF" : "#D4E9FF" : "#FFD4D4" : "#FFECA2";
    }

    public final Bitmap b(int i2, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a2 = a(String.valueOf(i2), map);
        if (a2 == null) {
            return this.r0;
        }
        if (NumberUtils.string2int(a2.propNum) == 0) {
            return BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_xxcy);
        }
        return e(a2.propUrl);
    }

    public final void a(String str, boolean z2) {
        ApiRetrofit.getInstance().getApiService().getLotteryDrawRecordService(new RequestParams().getTurntableDrawRecordParams(this.pageNum, str)).c(new b0(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new a0(z2));
    }

    public final String a(int i2) {
        return String.format(getResources().getStringArray(R$array.fq_lottery_ticket_tips)[i2], a(getResources().getStringArray(R$array.fq_lottery_ticket_gold)[i2]));
    }

    public TurntableMode a(boolean z2, Map<String, LotteryPrizeEntity> map) {
        TurntableMode turntableMode = new TurntableMode();
        if (map == null) {
            return null;
        }
        Integer[] numArr = new Integer[9];
        String[] strArr = new String[9];
        String[] strArr2 = new String[9];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z2) {
            numArr[0] = a(0, map);
            strArr[0] = d(0, map);
            strArr2[0] = c(0, map);
            arrayList.add(b(0, map));
            arrayList2.add(0);
            numArr[1] = a(5, map);
            strArr[1] = d(5, map);
            strArr2[1] = c(5, map);
            arrayList.add(b(5, map));
            arrayList2.add(5);
            numArr[2] = a(2, map);
            strArr[2] = d(2, map);
            strArr2[2] = c(2, map);
            arrayList.add(b(2, map));
            arrayList2.add(2);
            numArr[3] = a(7, map);
            strArr[3] = d(7, map);
            strArr2[3] = c(7, map);
            arrayList.add(b(7, map));
            arrayList2.add(7);
            numArr[4] = a(4, map);
            strArr[4] = d(4, map);
            strArr2[4] = c(4, map);
            arrayList.add(b(4, map));
            arrayList2.add(4);
            numArr[5] = a(1, map);
            strArr[5] = d(1, map);
            strArr2[5] = c(1, map);
            arrayList.add(b(1, map));
            arrayList2.add(1);
            numArr[6] = a(8, map);
            strArr[6] = d(8, map);
            strArr2[6] = c(8, map);
            arrayList.add(b(8, map));
            arrayList2.add(8);
            numArr[7] = a(3, map);
            strArr[7] = d(3, map);
            strArr2[7] = c(3, map);
            arrayList.add(b(3, map));
            arrayList2.add(3);
            numArr[8] = a(6, map);
            strArr[8] = d(6, map);
            strArr2[8] = c(6, map);
            arrayList.add(b(6, map));
            arrayList2.add(6);
        } else {
            numArr[0] = a(0, map);
            strArr[0] = d(0, map);
            strArr2[0] = c(0, map);
            arrayList.add(b(0, map));
            arrayList2.add(0);
            numArr[1] = a(7, map);
            strArr[1] = d(7, map);
            strArr2[1] = c(7, map);
            arrayList.add(b(7, map));
            arrayList2.add(7);
            numArr[2] = a(2, map);
            strArr[2] = d(2, map);
            strArr2[2] = c(2, map);
            arrayList.add(b(2, map));
            arrayList2.add(2);
            numArr[3] = a(5, map);
            strArr[3] = d(5, map);
            strArr2[3] = c(5, map);
            arrayList.add(b(5, map));
            arrayList2.add(5);
            numArr[4] = a(6, map);
            strArr[4] = d(6, map);
            strArr2[4] = c(6, map);
            arrayList.add(b(6, map));
            arrayList2.add(6);
            numArr[5] = a(1, map);
            strArr[5] = d(1, map);
            strArr2[5] = c(1, map);
            arrayList.add(b(1, map));
            arrayList2.add(1);
            numArr[6] = a(4, map);
            strArr[6] = d(4, map);
            strArr2[6] = c(4, map);
            arrayList.add(b(4, map));
            arrayList2.add(4);
            numArr[7] = a(8, map);
            strArr[7] = d(8, map);
            strArr2[7] = c(8, map);
            arrayList.add(b(8, map));
            arrayList2.add(8);
            numArr[8] = a(3, map);
            strArr[8] = d(3, map);
            strArr2[8] = c(3, map);
            arrayList.add(b(3, map));
            arrayList2.add(3);
        }
        turntableMode.bgColors = numArr;
        turntableMode.prizeNum = strArr;
        turntableMode.prizeNames = strArr2;
        turntableMode.bitmaps = arrayList;
        turntableMode.codes = arrayList2;
        return turntableMode;
    }

    public final LotteryPrizeEntity a(String str, Map<String, LotteryPrizeEntity> map) {
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public final Integer a(int i2, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity a2 = a(String.valueOf(i2), map);
        if (a2 == null) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
        try {
            return Integer.valueOf(Color.parseColor(b(a2.color)));
        } catch (Exception unused) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
    }

    public final LotteryTurntableInfoEntity a(boolean z2, String str) {
        Map<String, LotteryPrizeEntity> map;
        LotteryTurntableInfoEntity lotteryTurntableInfoEntity = (LotteryTurntableInfoEntity) e.b.a.b.c.c().a(str, (Parcelable.Creator<Object>) LotteryTurntableInfoEntity.CREATOR);
        if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.isEmpty())) {
            lotteryTurntableInfoEntity.turntableInfoData = a(z2, lotteryTurntableInfoEntity.turntableAward);
        }
        return lotteryTurntableInfoEntity;
    }

    public final LotteryTurntableInfoEntity a(boolean z2, String str, LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            e.b.a.b.c.c().a(str, (Parcelable) new LotteryTurntableInfoEntity());
        } else {
            e.b.a.b.c.c().a(str, (Parcelable) lotteryTurntableInfoEntity);
        }
        lotteryTurntableInfoEntity.turntableInfoData = a(z2, lotteryTurntableInfoEntity.turntableAward);
        return lotteryTurntableInfoEntity;
    }

    public void a(double d2) {
        this.x0 = d2;
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d2, true));
        }
    }

    public final String a(String str) {
        return String.valueOf(new Double(NumberUtils.mul(AppUtils.changeF2Y(String.valueOf(v())), NumberUtils.string2Double(str))).longValue());
    }

    public final void a(TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_placeholder_gold);
        drawable.setBounds(0, 0, e.b.a.b.d.a(20.0f), e.b.a.b.d.a(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_lottery_arrow_y);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}

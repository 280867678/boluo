package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.dialog.CarBuyDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.o;
import e.t.a.i.v;
import f.a.m;
import f.a.q;
import f.a.r;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes2.dex */
public class CarBuyDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public h f4072b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4073c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4074d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4075e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4076f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4077g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f4078h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f4079i;
    public SVGAImageView j;
    public CarEntity k;
    public SVGAParser l;
    public String m = "0";

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CarBuyDialog.this.c(true);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CarBuyDialog.this.c(false);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            if (CarBuyDialog.this.f4072b != null && CarBuyDialog.this.k != null && CarBuyDialog.this.k.isPublicCar()) {
                String weekPrice = (!CarBuyDialog.this.f4078h.isSelected() || CarBuyDialog.this.f4079i.isSelected()) ? "0" : CarBuyDialog.this.k.getWeekPrice();
                if (CarBuyDialog.this.f4078h.isSelected() || !CarBuyDialog.this.f4079i.isSelected()) {
                    str = "7";
                } else {
                    weekPrice = CarBuyDialog.this.k.getMonthPrice();
                    str = ConstantUtils.CAR_TIMES_30;
                }
                if (NumberUtils.string2long(CarBuyDialog.this.m) == 0 || NumberUtils.string2long(CarBuyDialog.this.m) < NumberUtils.string2long(weekPrice)) {
                    CarBuyDialog.this.t();
                    return;
                }
                CarBuyDialog.this.dismiss();
                CarBuyDialog.this.f4072b.a(str, weekPrice);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<InputStream> {

        /* loaded from: classes2.dex */
        public class a implements SVGAParser.c {
            public a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                CarBuyDialog.this.j.setVisibility(0);
                CarBuyDialog.this.j.setVideoItem(sVGAVideoEntity);
                CarBuyDialog.this.j.e();
            }
        }

        public d() {
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                CarBuyDialog.this.v();
                return;
            }
            if (CarBuyDialog.this.l == null) {
                CarBuyDialog carBuyDialog = CarBuyDialog.this;
                carBuyDialog.l = new SVGAParser(carBuyDialog.mContext);
            }
            CarBuyDialog.this.l.a(inputStream, CarBuyDialog.this.k.id, new a(), true);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            CarBuyDialog.this.v();
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements SVGAParser.c {
        public e() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            CarBuyDialog.this.j.setVideoItem(sVGAVideoEntity);
            CarBuyDialog.this.j.e();
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<MyAccountEntity> {
        public f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            String str = "0";
            String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
            CarBuyDialog carBuyDialog = CarBuyDialog.this;
            if (myAccountEntity != null) {
                str = myAccountEntity.getAccountBalance();
            }
            carBuyDialog.m = str;
            CarBuyDialog.this.f4077g.setText(AppUtils.formatDisplayPrice(accountBalance, true));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            CarBuyDialog.this.f4077g.setText(R$string.fq_userover_loading_fail);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<MyAccountEntity> {
        public g(CarBuyDialog carBuyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public interface h {
        void a(String str, String str2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_car_buy;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4078h.setOnClickListener(new a());
        this.f4079i.setOnClickListener(new b());
        v.a().a(this.f4077g, 500, new v.c() { // from class: e.t.a.h.f.b.d
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                CarBuyDialog.this.a(obj);
            }
        });
        view.findViewById(R$id.tv_now_buy).setOnClickListener(new c());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.k = (CarEntity) getArguments().getSerializable("ITEM");
        }
        TextView textView = (TextView) view.findViewById(R$id.tv_name);
        this.f4073c = (TextView) view.findViewById(R$id.tv_price_7);
        this.f4074d = (TextView) view.findViewById(R$id.tv_time_7);
        this.f4075e = (TextView) view.findViewById(R$id.tv_price_30);
        this.f4076f = (TextView) view.findViewById(R$id.tv_time_30);
        this.f4077g = (TextView) view.findViewById(R$id.tv_buy_gold);
        this.f4078h = (LinearLayout) view.findViewById(R$id.ll_price_7_bg);
        this.f4079i = (LinearLayout) view.findViewById(R$id.ll_price_30_bg);
        this.j = (SVGAImageView) view.findViewById(R$id.iv_anim);
        r();
        CarEntity carEntity = this.k;
        if (carEntity != null) {
            textView.setText(carEntity.name);
            this.f4073c.setText(Html.fromHtml(this.mContext.getString(R$string.fq_car_buy_gold, getString(R$string.fq_sl_money_str) + a(this.k.getWeekPrice()))));
            this.f4075e.setText(Html.fromHtml(this.mContext.getString(R$string.fq_car_buy_gold, getString(R$string.fq_sl_money_str) + a(this.k.getMonthPrice()))));
            this.f4074d.setText(this.mContext.getString(R$string.fq_count_day, "7"));
            this.f4076f.setText(this.mContext.getString(R$string.fq_count_day, ConstantUtils.CAR_TIMES_30));
            c(true);
            w();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView sVGAImageView = this.j;
        if (sVGAImageView != null) {
            sVGAImageView.a(true);
        }
        if (this.l != null) {
            this.l = null;
        }
    }

    public final CarDownloadEntity q() {
        if (this.k == null) {
            return null;
        }
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        CarEntity carEntity = this.k;
        carDownloadEntity.id = carEntity.id;
        carDownloadEntity.imgUrl = carEntity.imgUrl;
        carDownloadEntity.name = carEntity.name;
        carDownloadEntity.animalUrl = carEntity.animalUrl;
        return carDownloadEntity;
    }

    public final void r() {
        this.f4077g.setText(getString(R$string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).c(new g(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new f(this.mContext));
    }

    public void setBuyListener(h hVar) {
        this.f4072b = hVar;
    }

    public final void t() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.f.b.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarBuyDialog.this.a(view);
                }
            }).show(getFragmentManager());
        }
    }

    public final void v() {
        CarDownloadEntity q = q();
        if (q != null) {
            e.t.a.f.g.c().a(q);
            if (this.l == null) {
                this.l = new SVGAParser(this.mContext);
            }
            try {
                this.l.a(new URL(q.getAnimalUrl()), new e());
            } catch (MalformedURLException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void w() {
        try {
            m.a(true).c(new f.a.a0.h() { // from class: e.t.a.h.f.b.c
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return CarBuyDialog.this.a((Boolean) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(boolean z) {
        this.f4078h.setSelected(z);
        this.f4073c.setSelected(z);
        this.f4074d.setSelected(z);
        this.f4079i.setSelected(!z);
        this.f4075e.setSelected(!z);
        this.f4076f.setSelected(!z);
    }

    public static CarBuyDialog a(CarEntity carEntity, h hVar) {
        Bundle bundle = new Bundle();
        CarBuyDialog carBuyDialog = new CarBuyDialog();
        carBuyDialog.setArguments(bundle);
        bundle.putSerializable("ITEM", carEntity);
        carBuyDialog.setBuyListener(hVar);
        return carBuyDialog;
    }

    public /* synthetic */ void a(Object obj) {
        r();
    }

    public /* synthetic */ InputStream a(Boolean bool) throws Exception {
        CarEntity carEntity = this.k;
        if (carEntity == null) {
            return null;
        }
        return AppUtils.getCarSVGAFileInputStream(carEntity.id, carEntity.versionCode);
    }

    public final String a(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    public /* synthetic */ void a(View view) {
        dismiss();
        AppUtils.onRechargeListener(this.mContext);
        o.d(getString(R$string.fq_car_buy_recharge_entrance));
    }
}

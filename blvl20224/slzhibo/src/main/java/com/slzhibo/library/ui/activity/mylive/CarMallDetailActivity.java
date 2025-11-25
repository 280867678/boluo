package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.f.g;
import e.t.a.h.e.r;
import e.t.a.h.f.g.k;
import e.t.a.i.o;
import f.a.a0.h;
import f.a.m;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes2.dex */
public class CarMallDetailActivity extends BaseActivity<r> implements k {
    public SVGAImageView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public RelativeLayout t;
    public LinearLayout u;
    public TextView v;
    public TextView w;
    public CarEntity x;
    public SVGAParser y;
    public String z = "0";
    public String A = "0";

    /* loaded from: classes2.dex */
    public class a implements f.a.r<InputStream> {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.CarMallDetailActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0026a implements SVGAParser.c {
            public C0026a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                CarMallDetailActivity.this.n.setVisibility(0);
                CarMallDetailActivity.this.n.setVideoItem(sVGAVideoEntity);
                CarMallDetailActivity.this.n.e();
            }
        }

        public a() {
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (CarMallDetailActivity.this.y == null) {
                CarMallDetailActivity carMallDetailActivity = CarMallDetailActivity.this;
                carMallDetailActivity.y = new SVGAParser(carMallDetailActivity.f3100c);
            }
            if (inputStream == null) {
                CarMallDetailActivity.this.k0();
            } else {
                CarMallDetailActivity.this.y.a(inputStream, CarMallDetailActivity.this.x.id, new C0026a(), true);
            }
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            CarMallDetailActivity.this.k0();
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements SVGAParser.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            CarMallDetailActivity.this.n.setVideoItem(sVGAVideoEntity);
            CarMallDetailActivity.this.n.e();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_car_mall_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.b(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.c(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.d(view);
            }
        });
        this.s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarMallDetailActivity.this.e(view);
            }
        });
    }

    public final void f(boolean z) {
        if (this.x != null) {
            this.p.setSelected(z);
            this.q.setSelected(!z);
            CarEntity carEntity = this.x;
            k(z ? carEntity.getWeekPrice() : carEntity.getMonthPrice());
            this.A = z ? this.x.getWeekPrice() : this.x.getMonthPrice();
        }
    }

    public final CarDownloadEntity h0() {
        if (this.x == null) {
            return null;
        }
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        CarEntity carEntity = this.x;
        carDownloadEntity.id = carEntity.id;
        carDownloadEntity.imgUrl = carEntity.imgUrl;
        carDownloadEntity.name = carEntity.name;
        carDownloadEntity.animalUrl = carEntity.animalUrl;
        return carDownloadEntity;
    }

    public final String i0() {
        return this.p.isSelected() ? "7" : ConstantUtils.CAR_TIMES_30;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_car_mall_detail);
        this.x = (CarEntity) getIntent().getSerializableExtra(ConstantUtils.RESULT_ITEM);
        this.n = (SVGAImageView) findViewById(R$id.iv_anim);
        this.o = (TextView) findViewById(R$id.tv_name_gold);
        this.p = (TextView) findViewById(R$id.tv_day_7);
        this.q = (TextView) findViewById(R$id.tv_day_30);
        TextView textView = (TextView) findViewById(R$id.tv_desc);
        this.r = (TextView) findViewById(R$id.tv_buy_gold);
        this.s = (TextView) findViewById(R$id.tv_now_buy);
        this.t = (RelativeLayout) findViewById(R$id.ll_week_star_bg);
        this.v = (TextView) findViewById(R$id.tv_week_star_gold);
        this.w = (TextView) findViewById(R$id.tv_week_star_7_day);
        this.u = (LinearLayout) findViewById(R$id.ll_day_tab_bg);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        l0();
        CarEntity carEntity = this.x;
        if (carEntity != null) {
            textView.setText(carEntity.description);
            m0();
            if (this.x.isWeekStarCar()) {
                this.o.setText(this.x.name);
                this.s.setVisibility(4);
                this.u.setVisibility(4);
                this.w.setVisibility(0);
                this.t.setVisibility(0);
                this.v.setText(Html.fromHtml(getString(R$string.fq_week_star_car_gold_tips, new Object[]{j(this.x.getWeekPrice())})));
                return;
            }
            f(true);
            this.p.setText(getString(R$string.fq_count_day, new Object[]{"7"}));
            this.q.setText(getString(R$string.fq_count_day, new Object[]{ConstantUtils.CAR_TIMES_30}));
        }
    }

    public final String j(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    public final void j0() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.a.c.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarMallDetailActivity.this.a(view);
                }
            }).show(getSupportFragmentManager());
        }
    }

    public final void k(String str) {
        this.o.setText(Html.fromHtml(getString(R$string.fq_car_buy_gold_tips, new Object[]{this.x.name, getString(R$string.fq_sl_money_str) + j(str)})));
    }

    public final void k0() {
        CarDownloadEntity h0 = h0();
        if (h0 != null) {
            g.c().a(h0);
            if (this.y == null) {
                this.y = new SVGAParser(this.f3100c);
            }
            try {
                this.y.a(new URL(h0.getAnimalUrl()), new b());
            } catch (MalformedURLException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void l0() {
        this.r.setText(getString(R$string.fq_userover_loading));
        ((r) this.f3101d).i();
    }

    public final void m0() {
        try {
            m.a(true).c(new h() { // from class: e.t.a.h.a.c.j0
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return CarMallDetailActivity.this.a((Boolean) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView sVGAImageView = this.n;
        if (sVGAImageView != null) {
            sVGAImageView.f();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            l0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SVGAImageView sVGAImageView = this.n;
        if (sVGAImageView != null) {
            sVGAImageView.f();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SVGAImageView sVGAImageView = this.n;
        if (sVGAImageView != null) {
            sVGAImageView.e();
        }
    }

    public /* synthetic */ void b(View view) {
        f(true);
    }

    public /* synthetic */ void c(View view) {
        f(false);
    }

    public /* synthetic */ void d(View view) {
        l0();
    }

    public /* synthetic */ void e(View view) {
        CarEntity carEntity = this.x;
        if (carEntity != null) {
            if (!carEntity.isPublicCar()) {
                j(R$string.fq_private_car_buy_tips);
            } else if (NumberUtils.string2long(this.z) == 0 || NumberUtils.string2long(this.z) < NumberUtils.string2long(this.A)) {
                j0();
            } else {
                ((r) this.f3101d).a(this.x.id, i0(), this.A);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public r z() {
        return new r(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.k
    public void a(String str, String str2) {
        j(R$string.fq_purchase_succeeded);
        String string = getString(this.x.isPrivatePermission() ? R$string.fq_private_car : R$string.fq_public_car);
        CarEntity carEntity = this.x;
        o.a(carEntity.id, string, str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
        finish();
    }

    @Override // e.t.a.h.f.g.k
    public void b() {
        this.r.setText(R$string.fq_userover_loading_fail);
    }

    public /* synthetic */ void a(View view) {
        AppUtils.onRechargeListener(this.f3100c);
        o.d(getString(R$string.fq_car_mall_detail_recharge_entrance));
    }

    @Override // e.t.a.h.f.g.k
    public void e(String str) {
        this.z = str;
        this.r.setText(AppUtils.formatDisplayPrice(str, true));
    }

    public /* synthetic */ InputStream a(Boolean bool) throws Exception {
        CarEntity carEntity = this.x;
        if (carEntity == null) {
            return null;
        }
        return AppUtils.getCarSVGAFileInputStream(carEntity.id, carEntity.versionCode);
    }
}

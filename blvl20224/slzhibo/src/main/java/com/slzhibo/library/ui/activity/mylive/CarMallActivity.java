package com.slzhibo.library.ui.activity.mylive;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.ui.activity.mylive.CarMallActivity;
import com.slzhibo.library.ui.adapter.CarMallAdapter;
import com.slzhibo.library.ui.view.dialog.CarBuyDialog;
import com.slzhibo.library.ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.CarMallHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.s;
import e.t.a.h.f.g.l;
import e.t.a.i.m;
import e.t.a.i.o;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class CarMallActivity extends BaseActivity<s> implements l, Handler.Callback {
    public RecyclerView n;
    public SmartRefreshLayout o;
    public Handler p;
    public CarMallAdapter q;
    public CarMallHeadView r;
    public ArrayList<CarHistoryRecordEntity> s = new ArrayList<>();
    public boolean t = true;
    public boolean u = true;
    public AtomicInteger v = new AtomicInteger(0);

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            CarMallActivity carMallActivity = CarMallActivity.this;
            carMallActivity.f3105h++;
            carMallActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            CarMallActivity carMallActivity = CarMallActivity.this;
            carMallActivity.f3105h = 1;
            carMallActivity.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends e.t.a.h.d.q.b {
        public b() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            CarMallActivity.this.t = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CarMallActivity.this.t = true;
            if (CarMallActivity.this.s.isEmpty()) {
                CarMallActivity.this.r.setVisibility(8);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CarMallActivity.this.t = false;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_car_mall;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.a0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                CarMallActivity.this.j0();
            }
        });
        this.o.setOnRefreshLoadMoreListener(new a());
        this.r.setCarNoticeAnimListener(new b());
        this.q.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.b0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                CarMallActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.q.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.c0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                CarMallActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void U() {
        super.U();
        a(false, true);
    }

    @Override // e.t.a.h.f.g.l
    public void f(int i2) {
    }

    @Override // e.t.a.h.f.g.l
    public void g(List<CarHistoryRecordEntity> list) {
        ArrayList<CarHistoryRecordEntity> arrayList = this.s;
        if (arrayList == null) {
            this.s = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        this.s.addAll(list);
        if (this.p.hasMessages(10004) || list.isEmpty()) {
            this.r.setVisibility(8);
        } else {
            this.p.sendEmptyMessage(10004);
        }
    }

    public final void h0() {
        Handler handler;
        if (this.t) {
            this.t = false;
            if (this.v.get() == this.s.size()) {
                this.v.set(0);
            }
            int i2 = this.v.get();
            if (i2 < this.s.size()) {
                final CarHistoryRecordEntity carHistoryRecordEntity = this.s.get(i2);
                this.v.incrementAndGet();
                if (carHistoryRecordEntity != null) {
                    runOnUiThread(new Runnable() { // from class: e.t.a.h.a.c.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            CarMallActivity.this.a(carHistoryRecordEntity);
                        }
                    });
                }
            } else {
                return;
            }
        }
        ArrayList<CarHistoryRecordEntity> arrayList = this.s;
        if (arrayList != null && !arrayList.isEmpty() && (handler = this.p) != null) {
            handler.sendEmptyMessage(10004);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 10004) {
            return true;
        }
        h0();
        return true;
    }

    public final void i0() {
        this.q = new CarMallAdapter(R$layout.fq_item_list_car_mall);
        this.r = new CarMallHeadView(this.f3100c);
        ((DefaultItemAnimator) this.n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.n.setLayoutManager(new GridLayoutManager(this.f3100c, 2));
        this.n.addItemDecoration(new RVDividerCarMall(this.f3100c, 17170445, true));
        this.n.setAdapter(this.q);
        this.q.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 41));
        this.q.addHeaderView(this.r);
        this.q.bindToRecyclerView(this.n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.u = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        this.n = (RecyclerView) findViewById(R$id.recycler_view);
        this.o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.p = m.b().a(CarMallActivity.class.getName(), this);
        if (this.u) {
            d(getString(R$string.fq_my_live_car_mall));
        } else {
            a(getString(R$string.fq_my_live_car_mall), getString(R$string.fq_my_live_my_garage), new View.OnClickListener() { // from class: e.t.a.h.a.c.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CarMallActivity.this.a(view);
                }
            });
        }
        i0();
        ((s) this.f3101d).i();
        ((s) this.f3101d).a(this.f3103f, this.f3105h, true, true);
    }

    public /* synthetic */ void j0() {
        this.f3105h = 1;
        a(true, true);
    }

    @Override // e.t.a.h.f.g.l
    public void m() {
        this.r.setVisibility(8);
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m.b().a();
        ArrayList<CarHistoryRecordEntity> arrayList = this.s;
        if (arrayList != null) {
            arrayList.clear();
        }
        CarMallHeadView carMallHeadView = this.r;
        if (carMallHeadView != null) {
            carMallHeadView.a();
        }
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        final CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i2);
        if (view.getId() == R$id.tv_money && carEntity != null) {
            if (!carEntity.isPublicCar()) {
                j(R$string.fq_private_car_buy_tips);
            } else {
                CarBuyDialog.a(carEntity, new CarBuyDialog.h() { // from class: e.t.a.h.a.c.d0
                    @Override // com.slzhibo.library.ui.view.dialog.CarBuyDialog.h
                    public final void a(String str, String str2) {
                        CarMallActivity.this.b(carEntity, str, str2);
                    }
                }).show(getSupportFragmentManager());
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public s z() {
        return new s(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        a(MyCarActivity.class);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        CarEntity carEntity = (CarEntity) baseQuickAdapter.getItem(i2);
        if (carEntity != null) {
            Intent intent = new Intent(this.f3100c, CarMallDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, carEntity);
            startActivity(intent);
        }
    }

    public /* synthetic */ void b(CarEntity carEntity, String str, String str2) {
        ((s) this.f3101d).a(carEntity, str, str2);
    }

    public final void a(boolean z, boolean z2) {
        ((s) this.f3101d).a(this.f3103f, this.f3105h, z, z2);
    }

    @Override // e.t.a.h.f.g.l
    public void a(CarEntity carEntity, String str, String str2) {
        j(R$string.fq_purchase_succeeded);
        o.a(carEntity.id, getString(carEntity.isPrivatePermission() ? R$string.fq_private_car : R$string.fq_public_car), str, carEntity.name, str2, UserInfoManager.getInstance().getExpGrade());
    }

    @Override // e.t.a.h.f.g.l
    public void a(List<CarEntity> list, boolean z, boolean z2) {
        this.q.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.o, z, z2);
    }

    @Override // e.t.a.h.f.g.l
    public void a(boolean z) {
        if (!z) {
            this.o.finishLoadMore();
        }
    }

    public /* synthetic */ void a(CarHistoryRecordEntity carHistoryRecordEntity) {
        this.r.setVisibility(0);
        this.r.setCarNoticeNoticeAnim(carHistoryRecordEntity.getUserName(), carHistoryRecordEntity.getPostTime(), carHistoryRecordEntity.getCarName(), 9000L);
    }
}

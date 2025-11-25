package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.ui.adapter.LYModelAdapter;
import com.slzhibo.library.ui.view.custom.FQPaintView;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.chart.SuitLines;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.b0;
import e.t.a.i.i;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LYControlWindowDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4218f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4219g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4220h;

    /* renamed from: i  reason: collision with root package name */
    public View f4221i;
    public ImageView j;
    public SuitLines k;
    public FQPaintView l;
    public RecyclerView m;
    public LYModelAdapter n;
    public List<LYModelDataEntity.Data> p;
    public LYModelDataEntity.Data q;
    public String r;
    public e.t.a.h.d.f s;
    public String t;
    public int o = 0;
    public boolean u = true;

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowDialog.this.s != null) {
                if (LYControlWindowDialog.this.v()) {
                    LYControlWindowDialog.this.s.a(LYControlWindowDialog.this.o, LYControlWindowDialog.this.r());
                } else {
                    LYControlWindowDialog.this.s.a(LYControlWindowDialog.this.o, LYControlWindowDialog.this.q);
                }
                LYControlWindowDialog.this.u = true;
                LYControlWindowDialog.this.dismiss();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowDialog.this.s != null) {
                LYControlWindowDialog.this.u = false;
                LYControlWindowDialog.this.dismiss();
                LYControlWindowDialog.this.s.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYControlWindowDialog.this.w();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements BaseQuickAdapter.OnItemClickListener {
        public e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            LYModelDataEntity.Data data = (LYModelDataEntity.Data) baseQuickAdapter.getItem(i2);
            if (data != null) {
                LYControlWindowDialog.this.q = data;
                LYControlWindowDialog.this.n.a(i2);
                LYControlWindowDialog.this.o = data.modelType;
                if (LYControlWindowDialog.this.v()) {
                    LYControlWindowDialog lYControlWindowDialog = LYControlWindowDialog.this;
                    lYControlWindowDialog.a(lYControlWindowDialog.o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog lYControlWindowDialog2 = LYControlWindowDialog.this;
                lYControlWindowDialog2.a(lYControlWindowDialog2.o, data);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<LYModelDataEntity> {
        public f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LYModelDataEntity lYModelDataEntity) {
            if (lYModelDataEntity != null) {
                LYControlWindowDialog.this.p = lYModelDataEntity.modelData;
                LYControlWindowDialog.this.t = lYModelDataEntity.secondPrice;
                LYControlWindowDialog.this.n.setNewData(LYControlWindowDialog.this.p);
                LYModelDataEntity.Data data = new LYModelDataEntity.Data();
                data.modelType = -2;
                data.name = LYControlWindowDialog.this.getString(R$string.fq_ly_mode_custom);
                LYControlWindowDialog.this.n.addData((LYModelAdapter) data);
                if (LYControlWindowDialog.this.v()) {
                    LYControlWindowDialog.this.n.a(LYControlWindowDialog.this.n.getData().size() - 1);
                    LYControlWindowDialog lYControlWindowDialog = LYControlWindowDialog.this;
                    lYControlWindowDialog.a(lYControlWindowDialog.o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog.this.n.a(0);
                LYControlWindowDialog lYControlWindowDialog2 = LYControlWindowDialog.this;
                lYControlWindowDialog2.q = lYControlWindowDialog2.n.getData().get(0);
                LYControlWindowDialog lYControlWindowDialog3 = LYControlWindowDialog.this;
                lYControlWindowDialog3.o = lYControlWindowDialog3.q.modelType;
                if (LYControlWindowDialog.this.v()) {
                    LYControlWindowDialog lYControlWindowDialog4 = LYControlWindowDialog.this;
                    lYControlWindowDialog4.a(lYControlWindowDialog4.o, (LYModelDataEntity.Data) null);
                    return;
                }
                LYControlWindowDialog lYControlWindowDialog5 = LYControlWindowDialog.this;
                lYControlWindowDialog5.a(lYControlWindowDialog5.o, LYControlWindowDialog.this.q);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<LYModelDataEntity> {
        public g(LYControlWindowDialog lYControlWindowDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.r = bundle.getString(ConstantUtils.RESULT_ID);
        this.o = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.5d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_ly_control_window;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.l.setMoveListener(new a());
        this.f4218f.setOnClickListener(new b());
        view.findViewById(R$id.iv_scaling_shrink).setOnClickListener(new c());
        this.j.setOnClickListener(new d());
        this.n.setOnItemClickListener(new e());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4218f = (TextView) view.findViewById(R$id.tv_send);
        this.f4219g = (TextView) view.findViewById(R$id.tv_time);
        this.f4220h = (TextView) view.findViewById(R$id.tv_money);
        this.f4221i = view.findViewById(R$id.rl_preview_bg);
        this.j = (ImageView) view.findViewById(R$id.iv_edit);
        this.k = (SuitLines) view.findViewById(R$id.chart_view);
        this.l = (FQPaintView) view.findViewById(R$id.fq_paint_view);
        this.m = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.k.setMinAndMaxOfY(0.0f, 20.0f);
        this.f4221i.setVisibility(8);
        t();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.u) {
            w();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.u = true;
        x();
    }

    public final LYModelDataEntity.Data r() {
        LYModelDataEntity.Data customLYModelDataEntity = this.k.getCustomLYModelDataEntity();
        customLYModelDataEntity.totalPrice = String.valueOf(NumberUtils.string2int(customLYModelDataEntity.duration) * NumberUtils.string2int(this.t));
        customLYModelDataEntity.id = "";
        return customLYModelDataEntity;
    }

    public final void t() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.n = new LYModelAdapter(R$layout.fq_item_list_ly_model);
        this.m.setAdapter(this.n);
        this.m.setLayoutManager(linearLayoutManager);
        this.n.bindToRecyclerView(this.m);
    }

    public final boolean v() {
        return this.o == -2;
    }

    public void w() {
        this.k.f();
        this.f4219g.setText(i.c(0L));
        this.f4220h.setText(AppUtils.formatMoneyUnitStr(this.mContext, "0", false));
        this.l.a();
        this.f4218f.setEnabled(false);
    }

    public final void x() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.r)).c(new g(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new f(this.mContext));
    }

    /* loaded from: classes2.dex */
    public class a implements FQPaintView.b {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.custom.FQPaintView.b
        public void a(float f2) {
            if (LYControlWindowDialog.this.v()) {
                LYControlWindowDialog.this.k.a(new e.t.a.h.f.k.m.a(f2 * 20.0f));
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.FQPaintView.b
        public void a() {
            if (LYControlWindowDialog.this.v()) {
                LYControlWindowDialog.this.f4219g.setText(i.c(LYControlWindowDialog.this.k.getCustomTime() * 1000));
                LYControlWindowDialog.this.f4220h.setText(AppUtils.formatMoneyUnitStr(LYControlWindowDialog.this.mContext, String.valueOf(LYControlWindowDialog.this.k.getCustomTime() * NumberUtils.string2int(LYControlWindowDialog.this.t)), false));
                if (LYControlWindowDialog.this.k.i()) {
                    LYControlWindowDialog.this.f4218f.setEnabled(true);
                }
            }
        }
    }

    public static LYControlWindowDialog a(String str, int i2, e.t.a.h.d.f fVar) {
        LYControlWindowDialog lYControlWindowDialog = new LYControlWindowDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i2);
        lYControlWindowDialog.setArguments(bundle);
        lYControlWindowDialog.a(fVar);
        return lYControlWindowDialog;
    }

    public void a(e.t.a.h.d.f fVar) {
        this.s = fVar;
    }

    public final void a(int i2, LYModelDataEntity.Data data) {
        this.o = i2;
        this.l.setFrozen(i2 != -2);
        if (i2 != -2) {
            this.f4218f.setEnabled(true);
        } else {
            this.f4218f.setEnabled(this.k.i());
        }
        this.j.setVisibility(v() ? 0 : 4);
        if (data != null) {
            this.f4219g.setText(i.c(NumberUtils.string2long(data.duration) * 1000));
            this.f4220h.setText(AppUtils.formatMoneyUnitStr(this.mContext, data.totalPrice, false));
            this.k.setDynamicMode(false);
            this.k.a(a(data.waveBand));
            return;
        }
        this.k.setDynamicMode(true);
        this.f4219g.setText(i.c(this.k.getCustomTime() * 1000));
        this.f4220h.setText(AppUtils.formatMoneyUnitStr(this.mContext, String.valueOf(this.k.getCustomTime() * NumberUtils.string2int(this.t)), false));
    }

    public final List<e.t.a.h.f.k.m.a> a(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : b0.c(str)) {
            arrayList.add(new e.t.a.h.f.k.m.a(NumberUtils.string2int(str2)));
        }
        return arrayList;
    }
}

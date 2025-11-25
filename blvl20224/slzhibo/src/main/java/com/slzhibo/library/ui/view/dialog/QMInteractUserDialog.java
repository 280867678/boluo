package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractRecordAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.view.dialog.QMInteractUserDialog;
import com.slzhibo.library.ui.view.dialog.SpinnerDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.headview.QMHdRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import e.t.a.i.b0;
import e.t.a.i.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class QMInteractUserDialog extends BaseDialogFragment {
    public QMInteractRecordAdapter A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public e.t.a.h.d.l H;

    /* renamed from: c  reason: collision with root package name */
    public View f4406c;

    /* renamed from: d  reason: collision with root package name */
    public View f4407d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f4408e;

    /* renamed from: f  reason: collision with root package name */
    public EditText f4409f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f4410g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4411h;

    /* renamed from: i  reason: collision with root package name */
    public View f4412i;
    public RecyclerView j;
    public View k;
    public ImageView l;
    public TextView m;
    public EditText n;
    public ImageView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public RecyclerView s;
    public RecyclerView t;
    public TextView u;
    public Html5WebView v;
    public ImageView w;
    public SpinnerDialog x;
    public HdGiftSelectAdapter y;
    public QMTagAdapter z;

    /* renamed from: b  reason: collision with root package name */
    public int f4405b = 1;
    public long G = 600;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.a((String) null);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements SpinnerDialog.b {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.b
        public void a(String str, int i2) {
            if (i2 == 0) {
                QMInteractUserDialog.this.a(4);
                QMInteractUserDialog.this.A();
            } else if (i2 == 1) {
                QMInteractUserDialog.this.a(3);
                QMInteractUserDialog.this.E();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<QMInteractTaskConfigEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
            List<QMInteractTaskEntity> list;
            if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                QMInteractUserDialog.this.G = NumberUtils.string2long(qMInteractTaskConfigEntity.threshold) * 100;
                TextView textView = QMInteractUserDialog.this.p;
                Context context = QMInteractUserDialog.this.mContext;
                int i2 = R$string.fq_qm_target_gift_price_tips;
                textView.setText(Html.fromHtml(context.getString(i2, AppUtils.formatDisplayPrice(String.valueOf(QMInteractUserDialog.this.G), false) + QMInteractUserDialog.this.mContext.getString(R$string.fq_qm_gift_price_unit))));
                QMInteractUserDialog.this.z.setNewData(list);
                QMInteractUserDialog.this.H();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<QMInteractTaskConfigEntity> {
        public d(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public e(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }

        public void accept(List<QMInteractTaskEntity> list) {
            if (list != null) {
                QMInteractUserDialog.this.A.setNewData(list);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public f(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class g extends SimpleRxObserver<H5WebDataEntity> {
        public g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                QMInteractUserDialog.this.v.a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ServerResultFunction<H5WebDataEntity> {
        public h(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public i(Context context) {
            super(context);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                QMInteractUserDialog.this.y.setNewData(list);
                QMInteractUserDialog.this.F();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public j(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.a(1);
        }
    }

    /* loaded from: classes2.dex */
    public class l implements f.a.a0.h<List<GiftDownloadItemEntity>, f.a.p<List<GiftDownloadItemEntity>>> {
        public l() {
        }

        /* renamed from: a */
        public f.a.p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            e.t.a.f.k.g().b(list);
            return f.a.m.a(QMInteractUserDialog.this.f(list));
        }
    }

    /* loaded from: classes2.dex */
    public class m extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public m(QMInteractUserDialog qMInteractUserDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class n implements f.a.a0.e<List<GiftDownloadItemEntity>> {
        public n() {
        }

        /* renamed from: a */
        public void accept(List<GiftDownloadItemEntity> list) throws Exception {
            if (list != null) {
                QMInteractUserDialog.this.y.setNewData(list);
                QMInteractUserDialog.this.F();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class o implements f.a.a0.h<List<GiftDownloadItemEntity>, f.a.p<List<GiftDownloadItemEntity>>> {
        public o() {
        }

        /* renamed from: a */
        public f.a.p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return f.a.m.a(QMInteractUserDialog.this.b(list));
        }
    }

    /* loaded from: classes2.dex */
    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.a(1);
        }
    }

    /* loaded from: classes2.dex */
    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMInteractUserDialog.this.x != null) {
                QMInteractUserDialog.this.x.d(view);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class s implements View.OnClickListener {
        public s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractUserDialog.this.a(2);
        }
    }

    /* loaded from: classes2.dex */
    public class t implements BaseQuickAdapter.OnItemClickListener {
        public t() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i2);
            if (giftDownloadItemEntity != null) {
                QMInteractUserDialog.this.y.a(i2);
                QMInteractUserDialog.this.E = giftDownloadItemEntity.price;
                QMInteractUserDialog.this.D = giftDownloadItemEntity.markId;
                QMInteractUserDialog.this.m.setText(QMInteractUserDialog.this.y.a(giftDownloadItemEntity));
                QMInteractUserDialog.this.a(1);
                QMInteractUserDialog.this.o.setVisibility(NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.E), NumberUtils.string2Double(QMInteractUserDialog.this.n.getText().toString().trim())) >= ((double) QMInteractUserDialog.this.G) ? 0 : 4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class u implements f.a.a0.e<Boolean> {
        public u() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            QMInteractUserDialog.this.o.setVisibility(bool.booleanValue() ? 0 : 4);
        }
    }

    /* loaded from: classes2.dex */
    public class v implements f.a.a0.h<CharSequence, Boolean> {
        public v() {
        }

        /* renamed from: a */
        public Boolean apply(CharSequence charSequence) throws Exception {
            boolean z = false;
            if (TextUtils.isEmpty(QMInteractUserDialog.this.D) || TextUtils.isEmpty(QMInteractUserDialog.this.E)) {
                return false;
            }
            if (NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.E), NumberUtils.string2Double(charSequence.toString())) >= QMInteractUserDialog.this.G) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes2.dex */
    public class w implements BaseQuickAdapter.OnItemClickListener {
        public w() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null) {
                QMInteractUserDialog.this.z.a(i2);
                QMInteractUserDialog.this.a(qMInteractTaskEntity.taskName);
            }
        }
    }

    public final void A() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_QM_RULE)).c(new h(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new g(this.mContext));
    }

    public final void D() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(this.B)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new c(this.mContext));
    }

    public final void E() {
        ApiRetrofit.getInstance().getApiService().userRecordListService(new RequestParams().getDefaultParams()).c(new f(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new e(this.mContext));
    }

    public final void F() {
        List<GiftDownloadItemEntity> data = this.y.getData();
        if (data == null || data.isEmpty()) {
            this.y.a(-1);
            this.D = "";
            this.E = "";
            this.m.setText("");
            return;
        }
        GiftDownloadItemEntity giftDownloadItemEntity = data.get(0);
        this.y.a(0);
        this.E = giftDownloadItemEntity.price;
        this.D = giftDownloadItemEntity.markId;
        TextView textView = this.m;
        textView.setText(b0.a(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
    }

    public final void H() {
        int i2 = 4;
        this.f4412i.setVisibility(this.z.getData().isEmpty() ? 4 : 0);
        View view = this.k;
        if (this.z.getData().isEmpty()) {
            i2 = 0;
        }
        view.setVisibility(i2);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        bundle.getString(ConstantUtils.RESULT_ID);
        this.B = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_interact_user;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.w.setOnClickListener(new k());
        this.u.setOnClickListener(new p());
        view.findViewById(R$id.tv_more).setOnClickListener(new q());
        view.findViewById(R$id.iv_dialog_close).setOnClickListener(new r());
        this.m.setOnClickListener(new s());
        this.y.setOnItemClickListener(new t());
        e.t.a.h.f.k.a0.d.a.a(this.n).c(new v()).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).b(new u());
        e.t.a.i.v.a().a(this.q, 500, new v.c() { // from class: e.t.a.h.f.b.j2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                QMInteractUserDialog.this.a(obj);
            }
        });
        this.z.setOnItemClickListener(new w());
        view.findViewById(R$id.iv_tag_close).setOnClickListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4408e = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f4406c = view.findViewById(R$id.ll_task_send_bg);
        this.f4407d = view.findViewById(R$id.ll_tab_record_bg);
        this.f4409f = (EditText) view.findViewById(R$id.et_task_name);
        this.f4410g = (LinearLayout) view.findViewById(R$id.ll_tag_select_bg);
        this.f4411h = (TextView) view.findViewById(R$id.tv_task_name);
        this.f4412i = view.findViewById(R$id.rl_task_tag_bg);
        TextView textView = (TextView) view.findViewById(R$id.tv_task_change);
        this.j = (RecyclerView) view.findViewById(R$id.rv_task_tag_list);
        this.k = view.findViewById(R$id.fl_task_tag_empty);
        this.l = (ImageView) view.findViewById(R$id.iv_task_tag_empty);
        this.m = (TextView) view.findViewById(R$id.tv_gift_name);
        this.n = (EditText) view.findViewById(R$id.et_gift_num);
        this.o = (ImageView) view.findViewById(R$id.iv_gift_right);
        this.p = (TextView) view.findViewById(R$id.tv_gift_price_tips);
        this.q = (TextView) view.findViewById(R$id.tv_send_invitation);
        this.r = (TextView) view.findViewById(R$id.tv_tab_title);
        this.s = (RecyclerView) view.findViewById(R$id.rv_gift_list);
        this.t = (RecyclerView) view.findViewById(R$id.rv_record_list);
        this.u = (TextView) view.findViewById(R$id.tv_now_practice);
        this.v = (Html5WebView) view.findViewById(R$id.web_view);
        this.w = (ImageView) view.findViewById(R$id.iv_back);
        this.v.getSettings().setLoadWithOverviewMode(false);
        this.v.getSettings().setUseWideViewPort(false);
        GlideUtils.loadRoundCornersImage(this.mContext, this.f4408e, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, this.l, R$drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        a(1);
        r();
        v();
        w();
        t();
        D();
    }

    public final void t() {
        this.x = new SpinnerDialog(this, Arrays.asList(this.mContext.getResources().getStringArray(R$array.fq_qm_more_menu)));
        this.x.d(0);
        this.x.r(e.b.a.b.d.a(86.0f));
        this.x.setOnSpinnerItemClickListener(new b());
    }

    public final void v() {
        ((DefaultItemAnimator) this.j.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.h(0);
        flexboxLayoutManager.i(1);
        flexboxLayoutManager.j(0);
        flexboxLayoutManager.g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.j.setLayoutManager(flexboxLayoutManager);
        this.z = new QMTagAdapter(R$layout.fq_item_list_qm_recommend_tag);
        this.j.setAdapter(this.z);
        this.z.bindToRecyclerView(this.j);
    }

    public final void w() {
        ((DefaultItemAnimator) this.t.getItemAnimator()).setSupportsChangeAnimations(false);
        this.t.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.t.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_colorWhite, 15.0f));
        this.A = new QMInteractRecordAdapter(R$layout.fq_item_list_qm_hd_record);
        this.t.setAdapter(this.A);
        this.A.bindToRecyclerView(this.t);
        this.A.addHeaderView(new QMHdRecordHeadView(this.mContext));
        this.A.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    public void x() {
        this.C = "";
        this.F = "";
        this.f4409f.setText("");
        this.n.setText("");
        this.z.a(-1);
        this.o.setVisibility(4);
        this.f4410g.setVisibility(8);
        this.f4409f.setVisibility(0);
        F();
    }

    public final List<GiftDownloadItemEntity> f(List<GiftDownloadItemEntity> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift() && !giftDownloadItemEntity.isScoreGift()) {
                    arrayList.add(giftDownloadItemEntity);
                }
            }
            return b(arrayList);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String q() {
        int i2 = this.f4405b;
        if (i2 == 2) {
            this.w.setImageResource(R$drawable.fq_ic_qm_back_red);
            this.r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_qm_primary));
            return this.mContext.getString(R$string.fq_qm_add_gift_title);
        } else if (i2 == 3) {
            this.w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return this.mContext.getString(R$string.fq_qm_hd_record_title);
        } else if (i2 != 4) {
            this.w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return "";
        } else {
            this.w.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.r.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            return this.mContext.getString(R$string.fq_qm_play_desc_title);
        }
    }

    public final void r() {
        this.y = new HdGiftSelectAdapter(R$layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R$color.fq_qm_primary_light);
        this.s.setAdapter(this.y);
        this.s.setLayoutManager(gridLayoutManager);
        this.s.addItemDecoration(rVDividerGiftAdapter);
        this.y.bindToRecyclerView(this.s);
        c(false);
    }

    public void c(boolean z) {
        List<GiftDownloadItemEntity> c2 = e.t.a.f.k.g().c();
        if (z || c2 == null || c2.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).c(new m(this)).a(new l()).d(new j(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new i(this.mContext));
        } else {
            f.a.m.a(e.t.a.f.k.g().c()).a((f.a.a0.h) new o()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new n());
        }
    }

    public final List<GiftDownloadItemEntity> b(List<GiftDownloadItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.isEmpty() || (size = arrayList.size() % 4) <= 0) {
            return arrayList;
        }
        int i2 = 4 - size;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    public static QMInteractUserDialog a(String str, String str2, e.t.a.h.d.l lVar) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        QMInteractUserDialog qMInteractUserDialog = new QMInteractUserDialog();
        qMInteractUserDialog.setArguments(bundle);
        qMInteractUserDialog.a(lVar);
        return qMInteractUserDialog;
    }

    public /* synthetic */ void a(Object obj) {
        this.C = this.f4409f.getText().toString().trim();
        this.F = this.n.getText().toString().trim();
        if (TextUtils.isEmpty(this.C) || this.C.length() < 2 || this.C.length() > 15) {
            showToast(R$string.fq_qm_task_empty_tips_2_hint);
        } else if (e.t.a.i.j.a(this.C)) {
            showToast(R$string.fq_qm_input_emoji_tips);
        } else if (TextUtils.isEmpty(this.D)) {
            showToast(R$string.fq_qm_select_gift_tips);
        } else if (TextUtils.isEmpty(this.F)) {
            showToast(R$string.fq_qm_input_gift_num_tips);
        } else if (NumberUtils.string2long(this.F) > 9999) {
            showToast(R$string.fq_qm_count_empty_tips);
        } else if (NumberUtils.mul(NumberUtils.string2Double(this.E), NumberUtils.string2Double(this.n.getText().toString().trim())) < this.G) {
            showToast(R$string.fq_qm_conform_lowest_gift_price_tips);
        } else {
            e.t.a.h.d.l lVar = this.H;
            if (lVar != null) {
                lVar.a(this.C, this.D, this.E, this.F);
            }
        }
    }

    public void a(e.t.a.h.d.l lVar) {
        this.H = lVar;
    }

    public final void a(int i2) {
        SpinnerDialog spinnerDialog;
        this.f4405b = i2;
        int i3 = 0;
        this.f4406c.setVisibility(i2 == 1 ? 0 : 4);
        this.f4407d.setVisibility((i2 == 2 || i2 == 3 || i2 == 4) ? 0 : 4);
        this.s.setVisibility(i2 == 2 ? 0 : 4);
        this.t.setVisibility(i2 == 3 ? 0 : 4);
        this.v.setVisibility(i2 == 4 ? 0 : 4);
        TextView textView = this.u;
        if (!(i2 == 4 || i2 == 3)) {
            i3 = 4;
        }
        textView.setVisibility(i3);
        if (this.f4407d.getVisibility() == 0) {
            this.r.setText(q());
        }
        if (i2 == 1 && (spinnerDialog = this.x) != null) {
            spinnerDialog.s(-1);
        }
    }

    public final void a(String str) {
        this.C = str;
        if (TextUtils.isEmpty(str)) {
            this.f4410g.setVisibility(8);
            this.f4409f.setVisibility(0);
            this.f4409f.setText("");
            this.f4409f.setEnabled(true);
            this.f4411h.setText("");
            this.z.a(-1);
            return;
        }
        this.f4410g.setVisibility(0);
        this.f4409f.setVisibility(8);
        this.f4409f.setEnabled(false);
        this.f4409f.setText(str);
        this.f4411h.setText(str);
    }
}

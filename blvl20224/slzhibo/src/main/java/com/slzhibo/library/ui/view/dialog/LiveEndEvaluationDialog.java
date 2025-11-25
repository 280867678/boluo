package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.LiveEvaluationEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGridItem4;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveEndEvaluationDialog extends BaseDialogFragment {
    public long C;

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f4243b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4244c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4245d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4246e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4247f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4248g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4249h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4250i;
    public TextView j;
    public RecyclerView k;
    public EditText l;
    public ImageView m;
    public ImageView n;
    public ImageView o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public Html5WebView t;
    public View.OnClickListener u;
    public ImageView[] v;
    public p w;
    public String x;
    public String y;
    public String z;
    public String A = "0";
    public String B = "5";
    public long D = 0;
    public long E = 0;
    public int F = 150;

    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<Object> {
        public a(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<LiveEvaluationEntity> {
        public b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LiveEvaluationEntity liveEvaluationEntity) {
            if (liveEvaluationEntity == null || TextUtils.isEmpty(liveEvaluationEntity.score)) {
                LiveEndEvaluationDialog.this.w.setNewData(LiveEndEvaluationDialog.this.a(4));
                LiveEndEvaluationDialog.this.f4244c.setText(LiveEndEvaluationDialog.this.b(4));
                return;
            }
            int string2int = NumberUtils.string2int(liveEvaluationEntity.score, 5) - 1;
            LiveEndEvaluationDialog.this.w.a(LiveEndEvaluationDialog.this.b(string2int, liveEvaluationEntity.tags));
            LiveEndEvaluationDialog.this.f4244c.setText(LiveEndEvaluationDialog.this.b(string2int));
            for (int i2 = 0; i2 < LiveEndEvaluationDialog.this.v.length; i2++) {
                ImageView imageView = LiveEndEvaluationDialog.this.v[i2];
                if (i2 <= string2int) {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_on);
                } else {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_off);
                }
            }
            LiveEndEvaluationDialog.this.l.setText(liveEvaluationEntity.evaluationContent);
            LiveEndEvaluationDialog.this.c(true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            LiveEndEvaluationDialog.this.w.setNewData(LiveEndEvaluationDialog.this.a(4));
            LiveEndEvaluationDialog.this.f4244c.setText(LiveEndEvaluationDialog.this.b(4));
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<LiveEvaluationEntity> {
        public c(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<H5WebDataEntity> {
        public d(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                LiveEndEvaluationDialog.this.t.a(h5WebDataEntity.value);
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
    public class e extends ServerResultFunction<H5WebDataEntity> {
        public e(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int measuredHeight = LiveEndEvaluationDialog.this.f4243b.getMeasuredHeight();
            if (measuredHeight > 0) {
                ViewGroup.LayoutParams layoutParams = LiveEndEvaluationDialog.this.t.getLayoutParams();
                layoutParams.height = measuredHeight;
                LiveEndEvaluationDialog.this.t.setLayoutParams(layoutParams);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements BaseQuickAdapter.OnItemClickListener {
        public g() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
            if (menuEntity != null) {
                LiveEndEvaluationDialog.this.w.a(String.valueOf(i2), menuEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.x();
        }
    }

    /* loaded from: classes2.dex */
    public class j extends SimpleRxObserver<Integer> {
        public j() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            LiveEndEvaluationDialog.this.f4247f.setText(LiveEndEvaluationDialog.this.mContext.getString(R$string.fq_text_other_comment, String.valueOf(LiveEndEvaluationDialog.this.F - num.intValue())));
        }
    }

    /* loaded from: classes2.dex */
    public class k implements f.a.a0.h<CharSequence, Integer> {
        public k(LiveEndEvaluationDialog liveEndEvaluationDialog) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.length());
        }
    }

    /* loaded from: classes2.dex */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.c(2);
        }
    }

    /* loaded from: classes2.dex */
    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEndEvaluationDialog.this.c(1);
        }
    }

    /* loaded from: classes2.dex */
    public class n extends SimpleRxObserver<Object> {
        public n(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            LiveEndEvaluationDialog.this.showToast(R$string.fq_submit_suc);
            LiveEndEvaluationDialog.this.c(true);
            LiveEndEvaluationDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            LiveEndEvaluationDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            for (int i2 = 0; i2 < LiveEndEvaluationDialog.this.v.length; i2++) {
                ImageView imageView = LiveEndEvaluationDialog.this.v[i2];
                if (i2 <= intValue) {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_on);
                } else {
                    imageView.setImageResource(R$drawable.fq_ic_pay_score_off);
                }
            }
            LiveEndEvaluationDialog.this.w.a();
            LiveEndEvaluationDialog.this.w.setNewData(LiveEndEvaluationDialog.this.a(intValue));
            LiveEndEvaluationDialog.this.f4244c.setText(LiveEndEvaluationDialog.this.b(intValue));
            LiveEndEvaluationDialog.this.B = String.valueOf(intValue + 1);
        }

        public /* synthetic */ o(LiveEndEvaluationDialog liveEndEvaluationDialog, f fVar) {
            this();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.x = bundle.getString("liveId");
        this.y = bundle.getString("liveCount");
        this.z = bundle.getString("chargeType");
        this.A = bundle.getString("ticketPrice");
        this.C = bundle.getLong("watchDuration", 0L);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_end_evaluation;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.w.setOnItemClickListener(new g());
        this.s.setOnClickListener(new h());
        this.f4249h.setOnClickListener(new i());
        e.t.a.h.f.k.a0.d.a.a(this.l).c(new k(this)).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((r) new j());
        this.f4250i.setOnClickListener(new l());
        this.r.setOnClickListener(new m());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4243b = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.f4244c = (TextView) view.findViewById(R$id.fq_text_score_description);
        this.f4245d = (TextView) view.findViewById(R$id.tv_watch_time);
        this.f4246e = (TextView) view.findViewById(R$id.tv_ticket_price);
        this.f4247f = (TextView) view.findViewById(R$id.tv_other_comment);
        this.k = (RecyclerView) view.findViewById(R$id.fq_rv_comment);
        this.f4248g = (TextView) view.findViewById(R$id.tv_score_result);
        this.f4249h = (TextView) view.findViewById(R$id.tv_submit);
        this.j = (TextView) view.findViewById(R$id.tv_dialog_title);
        this.m = (ImageView) view.findViewById(R$id.fq_img_star_0);
        this.n = (ImageView) view.findViewById(R$id.fq_img_star_1);
        this.o = (ImageView) view.findViewById(R$id.fq_img_star_2);
        this.p = (ImageView) view.findViewById(R$id.fq_img_star_3);
        this.q = (ImageView) view.findViewById(R$id.fq_img_star_4);
        this.r = (ImageView) view.findViewById(R$id.iv_back);
        this.s = (ImageView) view.findViewById(R$id.iv_close);
        this.l = (EditText) view.findViewById(R$id.et_content);
        this.f4250i = (TextView) view.findViewById(R$id.tv_rule_desc);
        this.t = (Html5WebView) view.findViewById(R$id.web_view);
        this.v = new ImageView[]{this.m, this.n, this.o, this.p, this.q};
        this.u = new o(this, null);
        int i2 = 0;
        while (true) {
            ImageView[] imageViewArr = this.v;
            if (i2 < imageViewArr.length) {
                ImageView imageView = imageViewArr[i2];
                imageView.setTag(Integer.valueOf(i2));
                imageView.setOnClickListener(this.u);
                i2++;
            } else {
                t();
                this.t.getSettings().setLoadWithOverviewMode(false);
                this.t.getSettings().setUseWideViewPort(false);
                this.f4243b.post(new f());
                c(1);
                w();
                v();
                return;
            }
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f4245d.setText(q());
        this.f4246e.setText(AppUtils.formatMoneyUnitStr(this.mContext, this.A, true));
        this.f4247f.setText(this.mContext.getString(R$string.fq_text_other_comment, String.valueOf(this.F)));
    }

    public final String q() {
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.C;
        this.D = currentTimeMillis - j2;
        if (j2 <= 0) {
            return "00'00'";
        }
        long j3 = this.D;
        if (j3 <= 0) {
            return "00'00'";
        }
        this.E = j3 / 1000;
        return e.t.a.i.i.c(j3);
    }

    public final List<String> r() {
        return this.w.b();
    }

    public final void t() {
        ((DefaultItemAnimator) this.k.getItemAnimator()).setSupportsChangeAnimations(false);
        this.k.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.w = new p(this, R$layout.fq_item_comment, false);
        this.k.addItemDecoration(new RVDividerGridItem4(this.mContext, 17170445));
        this.k.setAdapter(this.w);
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PAY_LIVE)).c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(this.mContext));
    }

    public final void w() {
        ApiRetrofit.getInstance().getApiService().getLiveEvaluationService(new RequestParams().getTicketRoomBaseInfoParams(this.x, this.y)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b(this.mContext));
    }

    public final void x() {
        String trim = this.l.getText().toString().trim();
        List<String> r = r();
        e.b.a.b.j.d(r);
        ApiRetrofit.getInstance().getApiService().getLiveEndEvaluationService(new RequestParams().getLiveEndEvaluationParams(this.x, this.y, this.z, this.E, this.B, trim, r)).c(new a(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new n(this.mContext));
    }

    public final List<MenuEntity> b(int i2, String str) {
        if (i2 == 0) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_1_tips), str);
        }
        if (i2 == 1) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_2_tips), str);
        }
        if (i2 == 2) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_3_tips), str);
        }
        if (i2 == 3) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_4_tips), str);
        }
        if (i2 != 4) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips), str);
        }
        return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips), str);
    }

    public final void c(int i2) {
        int i3 = 0;
        this.f4243b.setVisibility(i2 == 1 ? 0 : 4);
        this.f4250i.setVisibility(i2 == 1 ? 0 : 4);
        this.s.setVisibility(i2 == 1 ? 0 : 4);
        this.t.setVisibility(i2 == 2 ? 0 : 4);
        ImageView imageView = this.r;
        if (i2 != 2) {
            i3 = 4;
        }
        imageView.setVisibility(i3);
        this.j.setText(i2 == 1 ? R$string.fq_pay_live_score_title : R$string.fq_week_star_rule_desc);
    }

    /* loaded from: classes2.dex */
    public class p extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public boolean f4262a;

        /* renamed from: b  reason: collision with root package name */
        public List<String> f4263b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        public List<String> f4264c = new ArrayList();

        public p(LiveEndEvaluationDialog liveEndEvaluationDialog, int i2, boolean z) {
            super(i2);
            this.f4262a = z;
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.f4263b.contains(String.valueOf(baseViewHolder.getAdapterPosition())) && menuEntity.isSelected;
            TextView textView = (TextView) baseViewHolder.getView(R$id.fq_tv_comment);
            textView.setText(menuEntity.menuTitle);
            textView.setSelected(z);
            textView.setEnabled(!this.f4262a);
        }

        public List<String> b() {
            return this.f4264c;
        }

        public void a(boolean z) {
            this.f4262a = z;
            notifyDataSetChanged();
        }

        public void a(String str, MenuEntity menuEntity) {
            if (this.f4263b.contains(str)) {
                this.f4263b.remove(str);
                this.f4264c.remove(menuEntity.menuTitle);
                menuEntity.setSelected(false);
            } else {
                if (this.f4263b.size() == 3) {
                    this.f4263b.remove(0);
                    this.f4264c.remove(0);
                    menuEntity.setSelected(false);
                }
                this.f4263b.add(str);
                this.f4264c.add(menuEntity.menuTitle);
                menuEntity.setSelected(true);
            }
            notifyDataSetChanged();
        }

        public void a() {
            this.f4263b.clear();
            this.f4264c.clear();
        }

        public void a(List<MenuEntity> list) {
            if (!(list == null || list.isEmpty())) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (list.get(i2).isSelected) {
                        this.f4263b.add(String.valueOf(i2));
                        this.f4264c.add(list.get(i2).menuTitle);
                    }
                }
                setNewData(list);
            }
        }
    }

    public static LiveEndEvaluationDialog a(String str, String str2, String str3, long j2, String str4) {
        Bundle bundle = new Bundle();
        LiveEndEvaluationDialog liveEndEvaluationDialog = new LiveEndEvaluationDialog();
        bundle.putString("liveId", str);
        bundle.putString("liveCount", str2);
        bundle.putString("chargeType", str3);
        bundle.putLong("watchDuration", j2);
        bundle.putString("ticketPrice", str4);
        liveEndEvaluationDialog.setArguments(bundle);
        return liveEndEvaluationDialog;
    }

    public final String b(int i2) {
        return this.mContext.getResources().getStringArray(R$array.fq_live_end_score_menu)[i2];
    }

    public final void c(boolean z) {
        float f2;
        this.f4248g.setText(z ? R$string.fq_pay_score_result : R$string.fq_text_rate_this_live);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ImageView[] imageViewArr = this.v;
            f2 = 1.0f;
            if (i3 >= imageViewArr.length) {
                break;
            }
            ImageView imageView = imageViewArr[i3];
            if (z) {
                f2 = 0.4f;
            }
            imageView.setAlpha(f2);
            imageView.setEnabled(!z);
            i3++;
        }
        this.f4244c.setAlpha(z ? 0.4f : 1.0f);
        this.f4249h.setEnabled(!z);
        this.f4249h.setText(z ? R$string.fq_pay_submit_yes : R$string.fq_pay_anonymous_submit);
        EditText editText = this.l;
        if (!z) {
            i2 = R$drawable.fq_shape_anchor_pay_et_bg;
        }
        editText.setBackgroundResource(i2);
        this.l.setEnabled(!z);
        RecyclerView recyclerView = this.k;
        if (z) {
            f2 = 0.4f;
        }
        recyclerView.setAlpha(f2);
        this.k.setEnabled(!z);
        this.w.a(z);
    }

    public final List<MenuEntity> a(int i2) {
        if (i2 == 0) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_1_tips));
        }
        if (i2 == 1) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_2_tips));
        }
        if (i2 == 2) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_3_tips));
        }
        if (i2 == 3) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_4_tips));
        }
        if (i2 != 4) {
            return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips));
        }
        return a(this.mContext.getResources().getStringArray(R$array.fq_live_end_score_5_tips));
    }

    public final List<MenuEntity> a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = str;
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    public final List<MenuEntity> a(String[] strArr, String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = str2;
            menuEntity.isSelected = !TextUtils.isEmpty(str) && str.contains(str2);
            arrayList.add(menuEntity);
        }
        return arrayList;
    }
}

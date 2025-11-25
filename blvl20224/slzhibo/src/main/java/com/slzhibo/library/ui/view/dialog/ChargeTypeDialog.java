package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.RelationLastLiveEntity;
import com.slzhibo.library.model.StartLiveVerifyEntity;
import com.slzhibo.library.ui.view.dialog.SpinnerDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.q;
import f.a.r;
import java.math.BigDecimal;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ChargeTypeDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f4087b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f4088c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f4089d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4090e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4091f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4092g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4093h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4094i;
    public TextView j;
    public TextView k;
    public EditText l;
    public String n;
    public StartLiveVerifyEntity q;
    public SpinnerDialog r;
    public SpinnerDialog s;
    public SpinnerDialog t;
    public RelationLastLiveEntity u;
    public e.t.a.h.d.j v;
    public String m = "0";
    public String o = "0";
    public String p = "0";

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            double d2;
            if (!TextUtils.equals(ChargeTypeDialog.this.m, "0")) {
                ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
                chargeTypeDialog.n = chargeTypeDialog.l.getText().toString().trim();
                if (TextUtils.isEmpty(ChargeTypeDialog.this.n)) {
                    ChargeTypeDialog.this.showToast(R$string.fq_pay_tickets_price_empty_tips);
                } else if (ChargeTypeDialog.this.n.startsWith("0") || ChargeTypeDialog.this.n.startsWith(InstructionFileId.DOT)) {
                    ChargeTypeDialog.this.showToast(R$string.fq_pay_live_price_error);
                } else {
                    double string2Double = NumberUtils.string2Double(ChargeTypeDialog.this.n);
                    if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
                        d2 = NumberUtils.mul(string2Double, 100.0d);
                    } else {
                        d2 = BigDecimal.valueOf(NumberUtils.mul(string2Double, 100.0d)).divide(new BigDecimal(10)).doubleValue();
                    }
                    if (ChargeTypeDialog.this.v != null) {
                        if (ChargeTypeDialog.this.u == null) {
                            ChargeTypeDialog.this.p = "0";
                        }
                        ChargeTypeDialog.this.v.a(ChargeTypeDialog.this.m, String.valueOf(new Double(d2).longValue()), ChargeTypeDialog.this.o, ChargeTypeDialog.this.p, ChargeTypeDialog.this.u);
                        ChargeTypeDialog.this.r();
                        ChargeTypeDialog.this.dismiss();
                    }
                }
            } else if (ChargeTypeDialog.this.v != null) {
                ChargeTypeDialog.this.dismiss();
                ChargeTypeDialog.this.v.a("0", "", ChargeTypeDialog.this.o, ChargeTypeDialog.this.p, null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<RelationLastLiveEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(RelationLastLiveEntity relationLastLiveEntity) {
            if (relationLastLiveEntity == null || TextUtils.isEmpty(relationLastLiveEntity.relationStartLiveId)) {
                ChargeTypeDialog.this.v();
                return;
            }
            ChargeTypeDialog.this.u = relationLastLiveEntity;
            ChargeTypeDialog.this.f4094i.setText(ChargeTypeDialog.this.mContext.getString(R$string.fq_pay_relation_live_times, relationLastLiveEntity.getCreateTime() + ConstantUtils.PLACEHOLDER_STR_ONE + relationLastLiveEntity.relationStartLiveTopic));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            ChargeTypeDialog.this.v();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            ChargeTypeDialog.this.f4094i.setVisibility(0);
            ChargeTypeDialog.this.f4094i.setText(R$string.fq_pay_relation_live_times_loading);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<RelationLastLiveEntity> {
        public d(ChargeTypeDialog chargeTypeDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.f4094i.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.r.r(ChargeTypeDialog.this.f4090e.getMeasuredWidth());
        }
    }

    /* loaded from: classes2.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.s.r(ChargeTypeDialog.this.f4091f.getMeasuredWidth());
        }
    }

    /* loaded from: classes2.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChargeTypeDialog.this.t.r(ChargeTypeDialog.this.f4092g.getMeasuredWidth());
        }
    }

    /* loaded from: classes2.dex */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.r.d(view);
        }
    }

    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.s.d(view);
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChargeTypeDialog.this.t.d(view);
        }
    }

    /* loaded from: classes2.dex */
    public class l implements SpinnerDialog.b {
        public l() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.b
        public void a(String str, int i2) {
            ChargeTypeDialog.this.f4090e.setText(str);
            ChargeTypeDialog.this.m = i2 == 0 ? "0" : "1";
            ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            chargeTypeDialog.c(z);
        }
    }

    /* loaded from: classes2.dex */
    public class m implements SpinnerDialog.b {
        public m() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.b
        public void a(String str, int i2) {
            ChargeTypeDialog.this.f4091f.setText(str);
            ChargeTypeDialog.this.o = i2 == 1 ? "1" : "0";
        }
    }

    /* loaded from: classes2.dex */
    public class n implements SpinnerDialog.b {
        public n() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.b
        public void a(String str, int i2) {
            ChargeTypeDialog.this.f4092g.setText(str);
            if (i2 == 1) {
                ChargeTypeDialog.this.p = "1";
                ChargeTypeDialog.this.t();
                return;
            }
            ChargeTypeDialog.this.p = "0";
            ChargeTypeDialog.this.f4094i.setVisibility(4);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.q = (StartLiveVerifyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pay_charge_type;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.72d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4090e.post(new f());
        this.f4091f.post(new g());
        this.f4092g.post(new h());
        this.f4090e.setOnClickListener(new i());
        this.f4091f.setOnClickListener(new j());
        this.f4092g.setOnClickListener(new k());
        this.r.setOnSpinnerItemClickListener(new l());
        this.s.setOnSpinnerItemClickListener(new m());
        this.t.setOnSpinnerItemClickListener(new n());
        this.j.setOnClickListener(new a());
        this.k.setOnClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4087b = (LinearLayout) view.findViewById(R$id.ll_tickets_price_bg);
        this.f4088c = (LinearLayout) view.findViewById(R$id.ll_use_props_bg);
        this.f4089d = (LinearLayout) view.findViewById(R$id.ll_last_live_bg);
        this.f4090e = (TextView) view.findViewById(R$id.tv_charge_type);
        this.f4091f = (TextView) view.findViewById(R$id.tv_use_props);
        this.f4092g = (TextView) view.findViewById(R$id.tv_relation_live);
        this.f4094i = (TextView) view.findViewById(R$id.tv_query_tips);
        this.j = (TextView) view.findViewById(R$id.tv_cancel);
        this.k = (TextView) view.findViewById(R$id.tv_submit);
        this.f4093h = (TextView) view.findViewById(R$id.tv_price_times);
        this.l = (EditText) view.findViewById(R$id.et_tickets_price);
        StartLiveVerifyEntity startLiveVerifyEntity = this.q;
        if (startLiveVerifyEntity != null && !TextUtils.isEmpty(startLiveVerifyEntity.getTicketPriceIntervalTips())) {
            this.l.setHint(this.mContext.getString(R$string.fq_pay_tickets_price_interval_tips, this.q.getTicketPriceIntervalTips()));
        }
        TextView textView = this.f4093h;
        Context context = this.mContext;
        textView.setText(context.getString(R$string.fq_pay_ticket_price, context.getString(R$string.fq_sl_money_str)));
        q();
    }

    public final void t() {
        ApiRetrofit.getInstance().getApiService().getRecentlyTicketRoomService(new RequestParams().getStartPayLiveVerifyParams()).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }

    public final void v() {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_relation_type_menu);
        this.p = "0";
        this.t.s(0);
        this.f4092g.setText(stringArray[0]);
        this.f4094i.setText(R$string.fq_pay_relation_live_times_empty);
        this.f4094i.postDelayed(new e(), 1000L);
    }

    public final void q() {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_charge_type_menu);
        String[] stringArray2 = this.mContext.getResources().getStringArray(R$array.fq_allow_type_menu);
        String[] stringArray3 = this.mContext.getResources().getStringArray(R$array.fq_relation_type_menu);
        this.r = new SpinnerDialog(this, Arrays.asList(stringArray));
        this.r.d(0);
        this.s = new SpinnerDialog(this, Arrays.asList(stringArray2));
        this.s.d(0);
        this.t = new SpinnerDialog(this, Arrays.asList(stringArray3));
        this.t.d(0);
        this.f4090e.setText(stringArray[0]);
        this.f4091f.setText(stringArray2[0]);
        this.f4092g.setText(stringArray3[0]);
    }

    public final void r() {
        this.m = "0";
        this.f4090e.setText(this.r.r());
        this.r.s(0);
        this.o = "0";
        this.f4091f.setText(this.s.r());
        this.s.s(0);
        this.p = "0";
        this.f4092g.setText(this.t.r());
        this.t.s(0);
        this.f4094i.setText("");
        this.f4094i.setVisibility(4);
        this.n = "";
        this.l.setText("");
        c(false);
        this.u = null;
    }

    public final void c(boolean z) {
        int i2 = 0;
        this.f4087b.setVisibility(z ? 0 : 4);
        this.f4088c.setVisibility(z ? 0 : 4);
        this.f4089d.setVisibility(z ? 0 : 4);
        TextView textView = this.f4094i;
        if (!z) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }
}

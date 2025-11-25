package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.ui.activity.mylive.AwardDetailActivity;
import com.slzhibo.library.ui.adapter.LeaveMessageAdapter;
import com.slzhibo.library.ui.view.dialog.AddAddressDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.headview.LeaveMsgHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.a.c.w2;
import e.t.a.h.e.n;
import e.t.a.i.a0;
import e.t.a.i.i;
import f.a.m;
import f.a.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class AwardDetailActivity extends BaseActivity<n> implements e.t.a.h.f.g.g {
    public String n;
    public TextView o;
    public EditText p;
    public SmartRefreshLayout q;
    public RecyclerView r;
    public LeaveMsgHeadView s;
    public AwardDetailEntity t;
    public LeaveMessageAdapter v;
    public List<MessageDetailEntity> u = new ArrayList();
    public boolean w = true;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardDetailActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0025a implements AddAddressDialog.c {
            public C0025a() {
            }

            @Override // com.slzhibo.library.ui.view.dialog.AddAddressDialog.c
            public void a(String str) {
                ((n) AwardDetailActivity.this.f3101d).a(AwardDetailActivity.this.n, str);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AwardDetailActivity.this.w) {
                AddAddressDialog.a(new C0025a()).show(AwardDetailActivity.this.getSupportFragmentManager());
            } else if (AwardDetailActivity.this.t != null) {
                String winningStatus = AwardDetailActivity.this.t.getWinningStatus();
                char c2 = 65535;
                int hashCode = winningStatus.hashCode();
                if (hashCode != 48) {
                    if (hashCode == 49 && winningStatus.equals("1")) {
                        c2 = 1;
                    }
                } else if (winningStatus.equals("0")) {
                    c2 = 0;
                }
                if (c2 == 0) {
                    AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
                    awardDetailActivity.j(awardDetailActivity.f3100c.getString(R$string.fq_hd_pls_add_address));
                } else if (c2 == 1) {
                    AwardDetailActivity.this.n0();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnRefreshLoadMoreListener {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f3105h++;
            ((n) awardDetailActivity.f3101d).a(AwardDetailActivity.this.n, AwardDetailActivity.this.f3105h, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f3105h = 1;
            awardDetailActivity.f(false);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements StateView.e {
        public c() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
            awardDetailActivity.f3105h = 1;
            awardDetailActivity.f(true);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AwardDetailActivity.this.n0();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements TextView.OnEditorActionListener {
        public e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 4) {
                return true;
            }
            AwardDetailActivity.this.j(AwardDetailActivity.this.p.getText().toString().trim());
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<Boolean> {
        public f() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            AwardDetailActivity.this.v.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<Object> {
            public a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                AwardDetailActivity awardDetailActivity = AwardDetailActivity.this;
                awardDetailActivity.j(awardDetailActivity.f3100c.getString(R$string.fq_hd_prize_deliver_tips));
                AwardDetailActivity.this.k0();
                AwardDetailActivity.this.s.a(AwardDetailActivity.this.w, "2");
                AwardDetailActivity.this.m0();
            }
        }

        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((n) AwardDetailActivity.this.f3101d).b(AwardDetailActivity.this.n, new a());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_award_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardDetailActivity.this.a(view);
            }
        });
        this.s.setAddressOnClickListener(new a());
        this.q.setOnRefreshLoadMoreListener(new b());
        this.f3103f.setOnRetryClickListener(new c());
        this.v.setOnGivenPrizeClickListener(new d());
        this.p.setOnEditorActionListener(new e());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.g
    public void d(int i2, String str) {
    }

    public final void h0() {
        this.s = new LeaveMsgHeadView(this.f3100c);
        this.v = new LeaveMessageAdapter(this.u);
        this.r.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.r.setHasFixedSize(true);
        this.r.addItemDecoration(new RVDividerListMsg(this.f3100c, 17170445));
        this.v.bindToRecyclerView(this.r);
        this.r.setAdapter(this.v);
        this.v.addHeaderView(this.s);
    }

    @Override // e.t.a.h.f.g.g
    public void i(int i2, String str) {
    }

    public final boolean i0() {
        AwardDetailEntity awardDetailEntity = this.t;
        if (awardDetailEntity == null) {
            return false;
        }
        return TextUtils.equals(awardDetailEntity.getWinningStatus(), "1") || TextUtils.equals(this.t.getWinningStatus(), "2");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        final String stringExtra = intent.getStringExtra(ConstantUtils.RESULT_ITEM);
        this.n = intent.getStringExtra(ConstantUtils.RESULT_ID);
        this.w = intent.getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.w) {
            a(stringExtra, getString(R$string.fq_hd_appeal), new View.OnClickListener() { // from class: e.t.a.h.a.c.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AwardDetailActivity.this.a(stringExtra, view);
                }
            });
        } else {
            d(stringExtra);
        }
        this.p = (EditText) findViewById(R$id.et_input_message);
        this.o = (TextView) findViewById(R$id.tv_send_btn);
        this.r = (RecyclerView) findViewById(R$id.rv_msg_detail_list);
        this.q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        h0();
        f(true);
    }

    public final boolean j0() {
        AwardDetailEntity awardDetailEntity = this.t;
        if (awardDetailEntity == null) {
            return true;
        }
        return i.a((Object) new Date(NumberUtils.string2long(awardDetailEntity.getWinningTime()) * 1000), (Object) new Date()) > 7;
    }

    public final void k0() {
        m.a(this.v.getData()).c(e.t.a.h.a.c.g.f12096b).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new f());
    }

    public final void l0() {
    }

    public final void m0() {
        h.a.a.c.d().a(new AwardDetailEvent());
    }

    public final void n0() {
        SureCancelDialog.a(this.f3100c.getString(R$string.fq_hd_ensure_give_prize), this.f3100c.getString(R$string.fq_hd_ensure_give_prize_content), this.f3100c.getString(R$string.fq_btn_cancel), this.f3100c.getString(R$string.fq_hd_has_given_award), R$color.fq_text_black, new g()).show(getSupportFragmentManager());
    }

    public static /* synthetic */ Boolean c(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessageDetailEntity messageDetailEntity = (MessageDetailEntity) it.next();
            if (messageDetailEntity.getType() == 290) {
                messageDetailEntity.setSelected(true);
            }
        }
        return true;
    }

    @Override // e.t.a.h.f.g.g
    public void b(List<MessageDetailEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.v.setNewData(list);
            if (!TextUtils.isEmpty(this.t.getAddress()) && i0()) {
                this.v.addData(0, (int) ((n) this.f3101d).a(this.t.getUserId(), this.t.getAddress(), this.t.getSaveAddressTime(), TextUtils.equals(this.t.getWinningStatus(), "2"), this.w));
            }
            l0();
        } else {
            this.v.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.q, z, z2);
    }

    public final void f(boolean z) {
        ((n) this.f3101d).a(this.f3103f, this.n, z);
    }

    public final void j(String str) {
        AwardDetailEntity awardDetailEntity;
        if (!TextUtils.isEmpty(str) && (awardDetailEntity = this.t) != null) {
            ((n) this.f3101d).a(awardDetailEntity.getWinningRecordId(), str, this.w ? this.t.getAnchorId() : this.t.getUserId());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public n z() {
        return new n(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.g
    public void f(int i2, String str) {
        j(R$string.fq_hd_add_address_failure);
    }

    public /* synthetic */ void a(String str, View view) {
        AwardDetailEntity awardDetailEntity = this.t;
        if (awardDetailEntity != null) {
            ((n) this.f3101d).a(awardDetailEntity.getWinningRecordId(), new w2(this, str));
        }
    }

    public /* synthetic */ void a(View view) {
        j(this.p.getText().toString().trim());
    }

    @Override // e.t.a.h.f.g.g
    public void a(MessageDetailEntity messageDetailEntity) {
        j(R$string.fq_hd_add_address_success);
        this.v.addData((LeaveMessageAdapter) messageDetailEntity);
        this.s.a(this.w, "1");
        m0();
    }

    @Override // e.t.a.h.f.g.g
    public void b(MessageDetailEntity messageDetailEntity) {
        this.p.setText("");
        this.v.addData((LeaveMessageAdapter) messageDetailEntity);
        a0.a(this.f3099b);
        l0();
    }

    @Override // e.t.a.h.f.g.g
    public void a(AwardDetailEntity awardDetailEntity) {
        this.t = awardDetailEntity;
        this.s.a(this.w, awardDetailEntity);
        ((n) this.f3101d).f12555e = this.w ? this.t.getAnchorAvatar() : awardDetailEntity.getUserAvatar();
        boolean z = true;
        this.f3105h = 1;
        ((n) this.f3101d).a(this.n, this.f3105h, true);
        EditText editText = this.p;
        if (!TextUtils.equals("0", this.t.getWinningStatus()) && !TextUtils.equals("1", this.t.getWinningStatus())) {
            z = false;
        }
        editText.setEnabled(z);
    }
}

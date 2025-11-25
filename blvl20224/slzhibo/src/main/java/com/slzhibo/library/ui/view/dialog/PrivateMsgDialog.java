package com.slzhibo.library.ui.view.dialog;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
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
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.ShortcutItemEntity;
import com.slzhibo.library.ui.adapter.MsgDetailListAdapter;
import com.slzhibo.library.ui.adapter.MsgListAdapter;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;
import com.slzhibo.library.ui.view.dialog.ShortcutPopDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.PrivateMsgTipsView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.a0;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class PrivateMsgDialog extends BaseBottomDialogFragment {
    public static String P = "CONTENT_TYPE_KEY";
    public static String Q = "TARGET_ID_KEY";
    public static String R = "TARGET_NAME_KEY";
    public static String S = "TYPE_FORM_ANCHOR";
    public static String T = "TYPE_SOCKET_STATUS";
    public MsgListEntity B;
    public List<MsgListEntity> C;
    public List<MsgDetailListEntity> D;
    public ShortcutPopDialog E;
    public String F;
    public ViewStub J;
    public View K;
    public TextView L;
    public TextView M;
    public boolean N;
    public o O;

    /* renamed from: f  reason: collision with root package name */
    public FrameLayout f4352f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4353g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4354h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4355i;
    public TextView j;
    public RecyclerView k;
    public LinearLayout l;
    public LinearLayout m;
    public RecyclerView n;
    public EditText o;
    public TextView p;
    public ImageView q;
    public LinearLayout r;
    public TextView s;
    public EditText t;
    public TextView u;
    public Html5WebView v;
    public ClipboardManager w;
    public MsgListAdapter y;
    public MsgDetailListAdapter z;
    public int x = 1;
    public List<MsgDetailListEntity> A = new ArrayList();
    public String G = "";
    public String H = "";
    public boolean I = false;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PrivateMsgDialog.this.M.setVisibility(4);
            PrivateMsgDialog.this.L.setText(PrivateMsgDialog.this.getString(R$string.fq_conning_socket));
            o oVar = PrivateMsgDialog.this.O;
            if (oVar != null) {
                oVar.l();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<List<MsgListEntity>> {
        public b() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.H();
        }

        public void accept(List<MsgListEntity> list) {
            PrivateMsgDialog.this.C = list;
            PrivateMsgDialog.this.y.setNewData(PrivateMsgDialog.this.C);
            PrivateMsgDialog.this.F();
            PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
            privateMsgDialog.d(!privateMsgDialog.N);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<List<MsgDetailListEntity>> {
        public c() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.H();
        }

        public void accept(List<MsgDetailListEntity> list) {
            if (list != null) {
                PrivateMsgDialog.this.D = list;
                PrivateMsgDialog.this.z.setNewData(PrivateMsgDialog.this.D);
                ((LinearLayoutManager) PrivateMsgDialog.this.n.getLayoutManager()).scrollToPositionWithOffset(PrivateMsgDialog.this.D.size() - 1, 0);
                PrivateMsgDialog.this.F();
                PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                privateMsgDialog.d(!privateMsgDialog.N);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<H5WebDataEntity> {
        public d() {
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                PrivateMsgDialog.this.F();
                PrivateMsgDialog.this.v.a(h5WebDataEntity.value);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            PrivateMsgDialog.this.H();
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<H5WebDataEntity> {
        public e(PrivateMsgDialog privateMsgDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.t.a.i.h.b();
                PrivateMsgDialog.this.C.clear();
                PrivateMsgDialog.this.y.notifyDataSetChanged();
            }
        }

        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PrivateMsgDialog.this.x == 1) {
                if (e.t.a.i.h.i()) {
                    SureCancelDialog.a(PrivateMsgDialog.this.getString(R$string.fq_msg_list), PrivateMsgDialog.this.getString(R$string.fq_sure_clear_all_msg_record), PrivateMsgDialog.this.getString(R$string.fq_btn_cancel), PrivateMsgDialog.this.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new a()).show(PrivateMsgDialog.this.getFragmentManager());
                }
            } else if (PrivateMsgDialog.this.x == 2 || PrivateMsgDialog.this.x == 4) {
                a0.a(PrivateMsgDialog.this.o);
                PrivateMsgDialog.this.x = 1;
                PrivateMsgDialog.this.t();
            } else if (PrivateMsgDialog.this.x == 3) {
                a0.a(PrivateMsgDialog.this.t);
                PrivateMsgDialog.this.x = 2;
                PrivateMsgDialog.this.t();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            a0.a(PrivateMsgDialog.this.o);
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class i implements BaseQuickAdapter.OnItemLongClickListener {
        public i() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
        public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) baseQuickAdapter.getItem(i2);
            if (msgDetailListEntity == null) {
                return false;
            }
            if (PrivateMsgDialog.this.w == null) {
                PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                privateMsgDialog.w = (ClipboardManager) privateMsgDialog.mContext.getSystemService("clipboard");
            }
            PrivateMsgDialog.this.w.setPrimaryClip(ClipData.newPlainText("text/plain", msgDetailListEntity.msg));
            PrivateMsgDialog.this.showToast(R$string.fq_copy_success);
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PrivateMsgDialog.this.A();
        }
    }

    /* loaded from: classes2.dex */
    public class k implements TextView.OnEditorActionListener {
        public k() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 4) {
                return true;
            }
            PrivateMsgDialog.this.A();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PrivateMsgDialog.this.E != null && !PrivateMsgDialog.this.E.e()) {
                PrivateMsgDialog.this.E.d(PrivateMsgDialog.this.m);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m implements TextView.OnEditorActionListener {
        public m() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 6) {
                return true;
            }
            PrivateMsgDialog.this.w();
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class n extends SimpleRxObserver<CharSequence> {
        public n() {
        }

        /* renamed from: a */
        public void accept(CharSequence charSequence) {
            int length = charSequence.toString().length();
            if (length <= 20) {
                PrivateMsgDialog.this.u.setText(length + "/20");
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface o {
        void a(MsgDetailListEntity msgDetailListEntity);

        void l();
    }

    public static PrivateMsgDialog newInstance(boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putInt(P, 1);
        bundle.putBoolean(T, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    public final void A() {
        String trim = this.o.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(getString(R$string.fq_msg_not_allow_empty));
        } else if (trim.length() > 52) {
            showToast(getString(R$string.fq_private_msg_length));
        } else {
            MsgDetailListEntity a2 = a(trim);
            this.o.setText("");
            o oVar = this.O;
            if (oVar != null) {
                oVar.a(a2);
            }
        }
    }

    public final void D() {
        f.a.m.a(e.t.a.i.h.c(UserInfoManager.getInstance().getUserId(), this.F)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c());
    }

    public final void E() {
        f.a.m.a(e.t.a.i.h.d()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b());
    }

    public final void F() {
        int i2 = 4;
        this.j.setVisibility(4);
        this.k.setVisibility(this.x == 1 ? 0 : 4);
        this.l.setVisibility(this.x == 2 ? 0 : 4);
        this.r.setVisibility(this.x == 3 ? 0 : 4);
        Html5WebView html5WebView = this.v;
        if (this.x == 4) {
            i2 = 0;
        }
        html5WebView.setVisibility(i2);
    }

    public final void H() {
        this.j.setVisibility(0);
        this.k.setVisibility(4);
        this.l.setVisibility(4);
        this.r.setVisibility(4);
        this.v.setVisibility(4);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.I = bundle.getBoolean(S);
        this.x = bundle.getInt(P, 1);
        this.F = bundle.getString(Q);
        this.G = bundle.getString(R);
        this.N = bundle.getBoolean(T);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.5d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_private_msg;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.f4352f.setOnClickListener(new g());
        this.n.setOnTouchListener(new h());
        this.f4354h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateMsgDialog.this.a(view2);
            }
        });
        this.y.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.h2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                PrivateMsgDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.z.setOnItemLongClickListener(new i());
        this.p.setOnClickListener(new j());
        this.o.setOnEditorActionListener(new k());
        this.q.setOnClickListener(new l());
        this.s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateMsgDialog.this.b(view2);
            }
        });
        this.t.setOnEditorActionListener(new m());
        e.t.a.h.f.k.a0.d.a.a(this.t).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a(bindToLifecycle()).a(new n());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4352f = (FrameLayout) view.findViewById(R$id.fl_left_icon);
        this.f4355i = (TextView) view.findViewById(R$id.tv_title);
        this.f4353g = (ImageView) view.findViewById(R$id.iv_left_icon);
        this.f4354h = (ImageView) view.findViewById(R$id.iv_right_icon);
        this.j = (TextView) view.findViewById(R$id.tv_loading);
        this.k = (RecyclerView) view.findViewById(R$id.rv_msg_list);
        this.n = (RecyclerView) view.findViewById(R$id.rv_msg_detail_list);
        this.y = new MsgListAdapter(R$layout.fq_item_list_msg_center);
        this.z = new MsgDetailListAdapter(this.A);
        this.l = (LinearLayout) view.findViewById(R$id.ll_msg_detail_root);
        this.m = (LinearLayout) view.findViewById(R$id.ll_msg_send_bg);
        this.o = (EditText) view.findViewById(R$id.et_msg_detail);
        this.p = (TextView) view.findViewById(R$id.tv_msg_detail_send);
        this.q = (ImageView) view.findViewById(R$id.iv_shortcut);
        this.r = (LinearLayout) view.findViewById(R$id.ll_msg_shortcut_root);
        this.s = (TextView) view.findViewById(R$id.tv_save);
        this.u = (TextView) view.findViewById(R$id.tv_length);
        this.t = (EditText) view.findViewById(R$id.et_msg_shortcut_detail);
        this.v = (Html5WebView) view.findViewById(R$id.web_view);
        this.J = (ViewStub) view.findViewById(R$id.view_stub);
        this.v.getSettings().setLoadWithOverviewMode(false);
        this.v.getSettings().setUseWideViewPort(false);
        r();
        v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        t();
    }

    public final void w() {
        String trim = this.t.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R$string.fq_create_shortcut_not_empty);
            return;
        }
        a0.a(this.t);
        ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
        shortcutItemEntity.userId = UserInfoManager.getInstance().getUserId();
        shortcutItemEntity.content = trim;
        shortcutItemEntity.createTime = String.valueOf(System.currentTimeMillis());
        e.t.a.i.h.a(shortcutItemEntity);
        showToast(R$string.fq_achieve_save_success);
        ShortcutPopDialog shortcutPopDialog = this.E;
        if (shortcutPopDialog != null) {
            shortcutPopDialog.a(shortcutItemEntity);
        }
        this.t.setText("");
        this.x = 2;
        t();
    }

    public final void x() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PRIVATE_MSG)).c(new e(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new d());
    }

    public void d(boolean z) {
        this.N = !z;
        if (z) {
            View view = this.K;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.K == null) {
            this.K = this.J.inflate();
            this.L = (TextView) this.K.findViewById(R$id.tv_reconn_tip);
            this.M = (TextView) this.K.findViewById(R$id.tv_click_reconn);
            this.M.setOnClickListener(new a());
        }
        this.K.setVisibility(0);
        this.L.setText(getString(R$string.fq_socket_conn_error));
        this.M.setVisibility(0);
    }

    public final void r() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.k.setLayoutManager(linearLayoutManager);
        this.k.setHasFixedSize(true);
        this.y.bindToRecyclerView(this.k);
        this.k.setItemAnimator(null);
        this.y.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 49));
        this.k.setAdapter(this.y);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setAutoMeasureEnabled(false);
        linearLayoutManager2.setOrientation(1);
        this.n.setLayoutManager(linearLayoutManager2);
        this.n.setHasFixedSize(true);
        this.n.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.z.addHeaderView(new PrivateMsgTipsView(this.mContext, this.I));
        this.z.bindToRecyclerView(this.n);
        this.n.setAdapter(this.z);
    }

    public final void t() {
        int i2 = this.x;
        int i3 = 0;
        if (i2 == 1) {
            this.f4355i.setText(R$string.fq_msg_center);
            this.f4353g.setImageResource(R$drawable.fq_ic_delete);
            this.f4354h.setVisibility(0);
            this.s.setVisibility(8);
            E();
        } else if (i2 == 2) {
            this.f4355i.setText(this.G);
            this.f4353g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f4354h.setVisibility(8);
            this.s.setVisibility(8);
            ImageView imageView = this.q;
            if (!this.I) {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            D();
        } else if (i2 == 3) {
            this.f4355i.setText(R$string.fq_create_shortcut);
            this.f4353g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f4354h.setVisibility(8);
            this.s.setVisibility(0);
            F();
        } else if (i2 == 4) {
            this.f4355i.setText(R$string.fq_msg_center_desc);
            this.f4353g.setImageResource(R$drawable.fq_ic_achieve_back_black);
            this.f4354h.setVisibility(8);
            this.s.setVisibility(8);
            x();
        }
    }

    public final void v() {
        String[] stringArray;
        this.E = new ShortcutPopDialog(this);
        this.E.a(new f()).d(0).q(48);
        ArrayList arrayList = new ArrayList();
        for (String str : this.mContext.getResources().getStringArray(R$array.fq_private_msg_shortcut_tips)) {
            ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
            shortcutItemEntity.content = str;
            arrayList.add(shortcutItemEntity);
        }
        arrayList.addAll(e.t.a.i.h.e());
        this.E.a(arrayList);
    }

    /* loaded from: classes2.dex */
    public class f implements ShortcutPopDialog.a {
        public f() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.ShortcutPopDialog.a
        public void a(ShortcutItemEntity shortcutItemEntity) {
            MsgDetailListEntity a2 = PrivateMsgDialog.this.a(shortcutItemEntity.content);
            o oVar = PrivateMsgDialog.this.O;
            if (oVar != null) {
                oVar.a(a2);
            }
        }

        @Override // com.slzhibo.library.ui.view.dialog.ShortcutPopDialog.a
        public void a() {
            PrivateMsgDialog.this.x = 3;
            PrivateMsgDialog.this.t();
        }
    }

    public /* synthetic */ void b(View view) {
        w();
    }

    public static PrivateMsgDialog a(boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(S, z);
        bundle.putInt(P, 1);
        bundle.putBoolean(T, z2);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    public static PrivateMsgDialog a(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(S, true);
        bundle.putInt(P, 2);
        bundle.putString(Q, str2);
        bundle.putString(R, str);
        bundle.putBoolean(T, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    public /* synthetic */ void a(View view) {
        this.x = 4;
        t();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        this.B = (MsgListEntity) baseQuickAdapter.getItem(i2);
        MsgListEntity msgListEntity = this.B;
        if (msgListEntity != null) {
            this.F = msgListEntity.targetId;
            String str = "";
            this.G = msgListEntity.getLastMsgDetailListEntity() == null ? str : this.B.getLastMsgDetailListEntity().targetName;
            if (this.B.getLastMsgDetailListEntity() != null) {
                str = this.B.getLastMsgDetailListEntity().targetAvatar;
            }
            this.H = str;
            this.x = 2;
            t();
        }
    }

    public final MsgDetailListEntity a(String str) {
        MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
        msgDetailListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgDetailListEntity.targetId = this.F;
        msgDetailListEntity.targetAvatar = this.H;
        msgDetailListEntity.targetName = this.G;
        msgDetailListEntity.msg = str;
        msgDetailListEntity.type = 1;
        msgDetailListEntity.time = String.valueOf(System.currentTimeMillis());
        msgDetailListEntity.status = -1;
        msgDetailListEntity.messageId = UUID.randomUUID().toString().replaceAll("-", "") + System.currentTimeMillis();
        e.t.a.i.h.a(msgDetailListEntity);
        MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = this.F;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        e.t.a.i.h.a(msgListEntity);
        this.z.a(msgDetailListEntity);
        return msgDetailListEntity;
    }

    public void a(String str, String str2) {
        MsgDetailListAdapter msgDetailListAdapter = this.z;
        if (msgDetailListAdapter != null) {
            msgDetailListAdapter.a(str, NumberUtils.string2int(str2));
        }
    }

    public void a(o oVar) {
        this.O = oVar;
    }

    public void a(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        int i2 = this.x;
        if (i2 == 1) {
            boolean z = false;
            int i3 = 0;
            while (true) {
                if (i3 >= this.C.size()) {
                    break;
                } else if (TextUtils.equals(this.C.get(i3).targetId, msgListEntity.targetId)) {
                    MsgListAdapter msgListAdapter = this.y;
                    msgListAdapter.notifyItemChanged(i3 + msgListAdapter.getHeaderLayoutCount());
                    z = true;
                    break;
                } else {
                    i3++;
                }
            }
            if (!z) {
                this.y.a(msgListEntity);
            }
        } else if (i2 == 2 && TextUtils.equals(this.F, msgDetailListEntity.targetId)) {
            this.z.a(msgDetailListEntity);
        }
    }
}

package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractTaskAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.adapter.QMTaskTagAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class QMInteractDialog extends BaseBottomDialogFragment {
    public RecyclerView A;
    public EditText B;
    public ImageView C;
    public TextView D;
    public EditText E;
    public TextView F;
    public View G;
    public ImageView H;
    public QMInteractTaskAdapter I;
    public QMTagAdapter J;
    public HdGiftSelectAdapter K;
    public QMTaskListEmptyView L;
    public QMTaskTagAdapter M;
    public String N;
    public String O;
    public String Q;
    public String R;
    public QMInteractTaskEntity U;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4371g;

    /* renamed from: h  reason: collision with root package name */
    public FrameLayout f4372h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f4373i;
    public TextView j;
    public TextView k;
    public RelativeLayout l;
    public RecyclerView m;
    public LinearLayout n;
    public LinearLayout o;
    public TextView p;
    public LinearLayout q;
    public EditText r;
    public RecyclerView s;
    public TextView t;
    public EditText u;
    public TextView v;
    public RecyclerView w;
    public LinearLayout x;
    public TextView y;
    public TextView z;

    /* renamed from: f  reason: collision with root package name */
    public int f4370f = 1;
    public String P = "";
    public String S = "6";
    public List<String> T = new ArrayList();
    public int V = -1;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemChildClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null) {
                int id = view.getId();
                if (id == R$id.iv_more) {
                    qMInteractTaskEntity.isEdit = true;
                    baseQuickAdapter.setData(i2, qMInteractTaskEntity);
                } else if (id == R$id.iv_edit) {
                    qMInteractTaskEntity.isEdit = false;
                    baseQuickAdapter.setData(i2, qMInteractTaskEntity);
                    QMInteractDialog.this.V = i2;
                    QMInteractDialog.this.b(4);
                    QMInteractDialog.this.a(qMInteractTaskEntity);
                } else if (id == R$id.iv_check) {
                    qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                    baseQuickAdapter.setData(i2, qMInteractTaskEntity);
                } else if (id == R$id.iv_delete) {
                    qMInteractTaskEntity.isEdit = false;
                    baseQuickAdapter.setData(i2, qMInteractTaskEntity);
                    QMInteractDialog.this.b(qMInteractTaskEntity.taskId, i2);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class a0 extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public a0(Context context) {
            super(context);
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            if (list != null) {
                QMInteractDialog.this.K.setNewData(list);
                QMInteractDialog.this.K.a(-1);
                QMInteractDialog.this.O = "";
                QMInteractDialog.this.N = "";
                QMInteractDialog.this.t.setText("");
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b(QMInteractDialog qMInteractDialog) {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null) {
                qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                baseQuickAdapter.setData(i2, qMInteractTaskEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b0 extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public b0(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null) {
                QMInteractDialog.this.J.a(i2);
                QMInteractDialog.this.a(qMInteractTaskEntity.taskName);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c0 implements f.a.a0.h<List<GiftDownloadItemEntity>, f.a.p<List<GiftDownloadItemEntity>>> {
        public c0() {
        }

        /* renamed from: a */
        public f.a.p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            e.t.a.f.k.g().b(list);
            return f.a.m.a(QMInteractDialog.this.f(list));
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.a((String) null);
        }
    }

    /* loaded from: classes2.dex */
    public class d0 extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public d0(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QMInteractDialog.this.M.a()) {
                QMInteractDialog.this.z.setText(R$string.fq_qm_edit);
                QMInteractDialog.this.M.a(false);
                QMInteractDialog.this.O();
                return;
            }
            QMInteractDialog.this.z.setText(R$string.fq_qm_done);
            QMInteractDialog.this.M.a(true);
            if (QMInteractDialog.this.T != null) {
                QMInteractDialog.this.T.clear();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e0 implements f.a.a0.e<List<GiftDownloadItemEntity>> {
        public e0() {
        }

        /* renamed from: a */
        public void accept(List<GiftDownloadItemEntity> list) throws Exception {
            if (list != null) {
                QMInteractDialog.this.K.setNewData(list);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f implements BaseQuickAdapter.OnItemChildClickListener {
        public f() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i2);
            if (qMInteractTaskEntity != null && view.getId() == R$id.iv_task_delete) {
                QMInteractDialog.this.T.add(qMInteractTaskEntity.taskId);
                baseQuickAdapter.remove(i2);
                QMInteractDialog.this.P();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f0 implements f.a.a0.h<List<GiftDownloadItemEntity>, f.a.p<List<GiftDownloadItemEntity>>> {
        public f0() {
        }

        /* renamed from: a */
        public f.a.p<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
            return f.a.m.a(QMInteractDialog.this.b(list));
        }
    }

    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.L();
        }
    }

    /* loaded from: classes2.dex */
    public class g0 implements View.OnClickListener {
        public g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.a(7);
        }
    }

    /* loaded from: classes2.dex */
    public class h implements View.OnFocusChangeListener {
        public h() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (!z) {
                QMInteractDialog.this.I();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h0 implements View.OnClickListener {
        public h0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.a(8);
        }
    }

    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<List<QMInteractTaskEntity>> {
        public i(Context context) {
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
            QMInteractDialog.this.I.setNewData(list);
            QMInteractDialog.this.n.setVisibility(QMInteractDialog.this.I.getData().isEmpty() ? 4 : 0);
        }
    }

    /* loaded from: classes2.dex */
    public class i0 implements View.OnClickListener {
        public i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            List r = QMInteractDialog.this.r();
            if (r.isEmpty()) {
                QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_empty_tips);
            } else if (r.size() > 3) {
                QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_max_tips);
            } else {
                QMInteractDialog.this.H();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j extends ServerResultFunction<List<QMInteractTaskEntity>> {
        public j(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class j0 implements View.OnClickListener {
        public j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.t.a.i.a0.a(QMInteractDialog.this.getDialog());
            if (QMInteractDialog.this.w.getVisibility() == 0) {
                QMInteractDialog.this.p.setText(QMInteractDialog.this.f4370f == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
                QMInteractDialog.this.q.setVisibility(0);
                QMInteractDialog.this.w.setVisibility(4);
                return;
            }
            QMInteractDialog.this.b(1);
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.b(3);
        }
    }

    /* loaded from: classes2.dex */
    public class k0 implements View.OnClickListener {
        public k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.p.setText(R$string.fq_qm_add_gift_title);
            QMInteractDialog.this.q.setVisibility(4);
            QMInteractDialog.this.w.setVisibility(0);
        }
    }

    /* loaded from: classes2.dex */
    public class l extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4392b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context, String str) {
            super(context);
            this.f4392b = str;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            e.t.a.i.a0.a(QMInteractDialog.this.getDialog());
            QMInteractDialog.this.b(1);
            if (TextUtils.isEmpty(this.f4392b)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_add_interact_task_success);
                if (qMInteractTaskEntity != null) {
                    QMInteractDialog.this.n.setVisibility(0);
                    QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                    qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                    qMInteractTaskEntity2.giftNum = QMInteractDialog.this.P;
                    qMInteractTaskEntity2.giftMarkId = QMInteractDialog.this.N;
                    qMInteractTaskEntity2.taskName = QMInteractDialog.this.Q;
                    qMInteractTaskEntity2.giftUrl = QMInteractDialog.this.O;
                    QMInteractDialog.this.I.addData(0, (int) qMInteractTaskEntity2);
                    return;
                }
                QMInteractDialog.this.F();
                return;
            }
            QMInteractDialog.this.showToast(R$string.fq_qm_edit_interact_task_success);
            if (QMInteractDialog.this.U != null) {
                QMInteractDialog.this.U.giftNum = QMInteractDialog.this.P;
                QMInteractDialog.this.U.giftMarkId = QMInteractDialog.this.N;
                QMInteractDialog.this.U.taskName = QMInteractDialog.this.Q;
                QMInteractDialog.this.U.giftUrl = QMInteractDialog.this.O;
                if (QMInteractDialog.this.V >= 0) {
                    QMInteractDialog.this.I.setData(QMInteractDialog.this.V, QMInteractDialog.this.U);
                    return;
                }
                return;
            }
            QMInteractDialog.this.F();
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
    public class l0 implements BaseQuickAdapter.OnItemClickListener {
        public l0() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i2);
            if (giftDownloadItemEntity != null) {
                QMInteractDialog.this.K.a(i2);
                QMInteractDialog.this.O = giftDownloadItemEntity.imgurl;
                QMInteractDialog.this.N = giftDownloadItemEntity.markId;
                QMInteractDialog.this.t.setText(QMInteractDialog.this.K.a(giftDownloadItemEntity));
                QMInteractDialog.this.p.setText(QMInteractDialog.this.f4370f == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
                QMInteractDialog.this.q.setVisibility(0);
                QMInteractDialog.this.w.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m extends ServerResultFunction<QMInteractTaskEntity> {
        public m(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class m0 implements View.OnClickListener {
        public m0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog qMInteractDialog = QMInteractDialog.this;
            qMInteractDialog.Q = qMInteractDialog.r.getText().toString().trim();
            QMInteractDialog qMInteractDialog2 = QMInteractDialog.this;
            qMInteractDialog2.P = qMInteractDialog2.u.getText().toString().trim();
            if (TextUtils.isEmpty(QMInteractDialog.this.Q) || QMInteractDialog.this.Q.length() < 2 || QMInteractDialog.this.Q.length() > 10) {
                QMInteractDialog.this.showToast(R$string.fq_qm_task_input_tips);
            } else if (e.t.a.i.j.a(QMInteractDialog.this.Q)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_input_emoji_tips);
            } else if (TextUtils.isEmpty(QMInteractDialog.this.N)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_select_gift_tips);
            } else if (TextUtils.isEmpty(QMInteractDialog.this.P)) {
                QMInteractDialog.this.showToast(R$string.fq_qm_input_gift_num_tips);
            } else if (NumberUtils.string2long(QMInteractDialog.this.P) > 9999) {
                QMInteractDialog.this.showToast(R$string.fq_qm_count_empty_tips);
            } else {
                QMInteractDialog qMInteractDialog3 = QMInteractDialog.this;
                qMInteractDialog3.e(qMInteractDialog3.R);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class n extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f4396b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context, int i2) {
            super(context);
            this.f4396b = i2;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_task_delete_success_tips);
            QMInteractDialog.this.dismissLoadingDialog();
            QMInteractDialog.this.I.remove(this.f4396b);
            QMInteractDialog.this.n.setVisibility(QMInteractDialog.this.I.getData().isEmpty() ? 4 : 0);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            QMInteractDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            QMInteractDialog.this.showLoadingDialog(true);
        }
    }

    /* loaded from: classes2.dex */
    public class o extends ServerResultFunction<Object> {
        public o(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class p extends SimpleRxObserver<Object> {
        public p(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_interact_task_publish_success);
            QMInteractDialog.this.D();
            QMInteractDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            if (TextUtils.equals(String.valueOf(i2), ConstantUtils.GIFT_NEED_UPDATE)) {
                QMInteractDialog.this.dismiss();
                QMInteractDialog.this.d(true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class q extends ServerResultFunction<Object> {
        public q(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class r extends SimpleRxObserver<QMInteractTaskConfigEntity> {
        public r(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
            List<QMInteractTaskEntity> list;
            if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                QMInteractDialog.this.S = qMInteractTaskConfigEntity.threshold;
                QMInteractDialog.this.E.setText(QMInteractDialog.this.S);
                QMInteractDialog.this.E.setHint(QMInteractDialog.this.S);
                QMInteractDialog.this.M.setNewData(list);
                QMInteractDialog.this.J.setNewData(list);
                QMInteractDialog.this.P();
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
    public class s extends ServerResultFunction<QMInteractTaskConfigEntity> {
        public s(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class t extends SimpleRxObserver<QMInteractTaskEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4400b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Context context, String str) {
            super(context);
            this.f4400b = str;
        }

        /* renamed from: a */
        public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
            if (qMInteractTaskEntity != null) {
                e.t.a.i.a0.a(QMInteractDialog.this.getDialog());
                QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                qMInteractTaskEntity2.taskName = this.f4400b;
                QMInteractDialog.this.M.addData(0, (int) qMInteractTaskEntity2);
                QMInteractDialog.this.B.setText("");
                QMInteractDialog.this.P();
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
    public class u extends ServerResultFunction<QMInteractTaskEntity> {
        public u(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QMInteractDialog.this.b(3);
        }
    }

    /* loaded from: classes2.dex */
    public class w extends SimpleRxObserver<Object> {
        public w(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.T();
            if (QMInteractDialog.this.T != null) {
                QMInteractDialog.this.T.clear();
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
    public class x extends ServerResultFunction<Object> {
        public x(QMInteractDialog qMInteractDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class y extends SimpleRxObserver<Object> {
        public y(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            QMInteractDialog.this.showToast(R$string.fq_qm_lowest_gift_price_set_success);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            QMInteractDialog.this.showToast(R$string.fq_qm_lowest_gift_price_set_fail);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class z extends ServerResultFunction<Object> {
        public z(QMInteractDialog qMInteractDialog) {
        }
    }

    public final void H() {
        ApiRetrofit.getInstance().getApiService().chargeTaskPublishService(new RequestParams().getTaskIdParams(t())).c(new q(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new p(this.mContext));
    }

    public final void I() {
        String trim = this.E.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            ApiRetrofit.getInstance().getApiService().configGiftThresholdService(new RequestParams().getConfigGiftThresholdParams(trim)).c(new z(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new y(this.mContext));
        }
    }

    public final void J() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(UserInfoManager.getInstance().getUserId())).c(new s(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new r(this.mContext));
    }

    public final void L() {
        if (this.M.getData().size() >= 9) {
            showToast(R$string.fq_qm_custom_task_max_add);
            return;
        }
        String trim = this.B.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() < 2 || trim.length() > 6) {
            showToast(R$string.fq_qm_custom_task_max_word_hint);
        } else if (e.t.a.i.j.a(trim)) {
            showToast(R$string.fq_qm_input_emoji_tips);
        } else if (b(trim)) {
            showToast(R$string.fq_qm_custom_repeat_task_tips);
        } else {
            ApiRetrofit.getInstance().getApiService().taskConfigAddService(new RequestParams().getTaskNameTagParams(trim)).c(new u(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new t(this.mContext, trim));
        }
    }

    public final void O() {
        List<String> list = this.T;
        if (list != null && !list.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().taskConfigDelService(new RequestParams().getTaskTagDelParams(this.T)).c(new x(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new w(this.mContext));
        }
    }

    public final void P() {
        int i2 = 0;
        this.A.setVisibility(!this.M.getData().isEmpty() ? 0 : 4);
        View view = this.G;
        if (!this.M.getData().isEmpty()) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    public final void T() {
        List<QMInteractTaskEntity> data = this.J.getData();
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            for (String str : this.T) {
                if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                    data.remove(qMInteractTaskEntity);
                }
            }
        }
        this.J.setNewData(data);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_qm_interact;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.L.setTaskAddListener(new k());
        view.findViewById(R$id.tv_add_new_task).setOnClickListener(new v());
        this.j.setOnClickListener(new g0());
        this.k.setOnClickListener(new h0());
        view.findViewById(R$id.tv_publish).setOnClickListener(new i0());
        view.findViewById(R$id.iv_back).setOnClickListener(new j0());
        this.t.setOnClickListener(new k0());
        this.K.setOnItemClickListener(new l0());
        this.v.setOnClickListener(new m0());
        this.I.setOnItemChildClickListener(new a());
        this.I.setOnItemClickListener(new b(this));
        this.J.setOnItemClickListener(new c());
        view.findViewById(R$id.iv_tag_close).setOnClickListener(new d());
        this.z.setOnClickListener(new e());
        this.M.setOnItemChildClickListener(new f());
        this.C.setOnClickListener(new g());
        this.E.setOnFocusChangeListener(new h());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4371g = (ImageView) view.findViewById(R$id.iv_dialog_bg);
        this.f4372h = (FrameLayout) view.findViewById(R$id.fl_hd_task_content_bg);
        this.f4373i = (LinearLayout) view.findViewById(R$id.ll_qm_task_content_bg);
        this.l = (RelativeLayout) view.findViewById(R$id.rl_task_list_bg);
        this.m = (RecyclerView) view.findViewById(R$id.rv_task_list);
        this.n = (LinearLayout) view.findViewById(R$id.ll_publish_bg);
        this.o = (LinearLayout) view.findViewById(R$id.ll_add_edit_task_bg);
        this.p = (TextView) view.findViewById(R$id.tv_add_task);
        this.q = (LinearLayout) view.findViewById(R$id.ll_task_edit_bg);
        this.r = (EditText) view.findViewById(R$id.et_task_name);
        this.s = (RecyclerView) view.findViewById(R$id.rv_recommend_tag);
        this.t = (TextView) view.findViewById(R$id.tv_gift_name);
        this.u = (EditText) view.findViewById(R$id.et_count_name);
        this.v = (TextView) view.findViewById(R$id.tv_submit);
        this.w = (RecyclerView) view.findViewById(R$id.rv_gift);
        this.j = (TextView) view.findViewById(R$id.tv_hd_task);
        this.k = (TextView) view.findViewById(R$id.tv_qm_task);
        this.x = (LinearLayout) view.findViewById(R$id.ll_tag_select_bg);
        this.y = (TextView) view.findViewById(R$id.tv_task_name);
        this.z = (TextView) view.findViewById(R$id.tv_tag_edit);
        this.A = (RecyclerView) view.findViewById(R$id.rv_task_tag_list);
        this.B = (EditText) view.findViewById(R$id.et_custom_task_name);
        this.C = (ImageView) view.findViewById(R$id.iv_custom_task_add);
        this.D = (TextView) view.findViewById(R$id.tv_lowest_gift_price);
        this.E = (EditText) view.findViewById(R$id.et_lowest_gift_price);
        this.F = (TextView) view.findViewById(R$id.tv_lowest_gift_price_tips);
        this.G = view.findViewById(R$id.fl_task_tag_empty);
        this.H = (ImageView) view.findViewById(R$id.iv_task_tag_empty);
        this.D.setText(this.mContext.getString(R$string.fq_qm_lowest_gift_price));
        TextView textView = this.F;
        Context context = this.mContext;
        int i2 = R$string.fq_qm_lowest_gift_price_tips;
        textView.setText(Html.fromHtml(context.getString(i2, "1 - 3000")));
        GlideUtils.loadRoundCornersImage(this.mContext, this.f4371g, R$drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        GlideUtils.loadRoundCornersImage(this.mContext, this.H, R$drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        b(1);
        w();
        v();
        x();
        A();
        a(7);
        F();
        J();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        QMTaskTagAdapter qMTaskTagAdapter = this.M;
        if (qMTaskTagAdapter != null && qMTaskTagAdapter.a()) {
            this.z.setText(R$string.fq_qm_edit);
            this.M.a(false);
        }
    }

    public final void A() {
        ((DefaultItemAnimator) this.A.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.h(0);
        flexboxLayoutManager.i(1);
        flexboxLayoutManager.j(0);
        flexboxLayoutManager.g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.A.setLayoutManager(flexboxLayoutManager);
        this.M = new QMTaskTagAdapter(R$layout.fq_item_list_qm_status_tag);
        this.A.setAdapter(this.M);
        this.M.bindToRecyclerView(this.A);
    }

    public final void D() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.I.getData()) {
            qMInteractTaskEntity.isSelected = false;
        }
        this.I.notifyDataSetChanged();
    }

    public final void E() {
        this.R = "";
        this.N = "";
        this.P = "";
        this.O = "";
        this.Q = "";
        this.r.setText("");
        this.u.setText("");
        this.t.setText("");
        this.U = null;
        this.V = -1;
        this.J.a(-1);
        this.K.a(-1);
        a((String) null);
        List<String> list = this.T;
        if (list != null) {
            list.clear();
        }
    }

    public final void F() {
        ApiRetrofit.getInstance().getApiService().chargeTaskListService(new RequestParams().getDefaultParams()).c(new j(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new i(this.mContext));
    }

    public final List<String> r() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.I.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return arrayList;
    }

    public final String t() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.I.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return e.t.a.i.b0.a(arrayList);
    }

    public final void v() {
        this.K = new HdGiftSelectAdapter(R$layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R$color.fq_qm_primary_light, true);
        this.w.setAdapter(this.K);
        this.w.setLayoutManager(gridLayoutManager);
        this.w.addItemDecoration(rVDividerGiftAdapter);
        this.K.bindToRecyclerView(this.w);
        d(false);
    }

    public final void w() {
        this.L = new QMTaskListEmptyView(this.mContext, 57);
        ((DefaultItemAnimator) this.m.getItemAnimator()).setSupportsChangeAnimations(false);
        this.m.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.I = new QMInteractTaskAdapter(R$layout.fq_item_list_qm_hd_task);
        this.m.setAdapter(this.I);
        this.I.bindToRecyclerView(this.m);
        this.I.setEmptyView(this.L);
    }

    public final void x() {
        ((DefaultItemAnimator) this.s.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.h(0);
        flexboxLayoutManager.i(1);
        flexboxLayoutManager.j(0);
        flexboxLayoutManager.g(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R$drawable.fq_qm_list_item_divider));
        this.s.setLayoutManager(flexboxLayoutManager);
        this.J = new QMTagAdapter(R$layout.fq_item_list_qm_recommend_tag);
        this.s.setAdapter(this.J);
        this.J.bindToRecyclerView(this.s);
    }

    public final void d(boolean z2) {
        List<GiftDownloadItemEntity> c2 = e.t.a.f.k.g().c();
        if (z2 || c2 == null || c2.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).c(new d0(this)).a(new c0()).d(new b0(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a0(this.mContext));
        } else {
            f.a.m.a(e.t.a.f.k.g().c()).a((f.a.a0.h) new f0()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new e0());
        }
    }

    public final void e(String str) {
        ApiRetrofit.getInstance().getApiService().chargeTaskUpdateService(new RequestParams().getInteractTaskUpdateParams(str, this.Q, this.N, this.O, this.P)).c(new m(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new l(this.mContext, str));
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

    public final void b(int i2) {
        this.f4370f = i2;
        int i3 = 0;
        this.l.setVisibility(i2 == 1 ? 0 : 4);
        this.o.setVisibility((i2 == 3 || i2 == 4 || i2 == 5) ? 0 : 4);
        this.q.setVisibility((i2 == 3 || i2 == 4) ? 0 : 4);
        RecyclerView recyclerView = this.w;
        if (i2 != 5) {
            i3 = 4;
        }
        recyclerView.setVisibility(i3);
        this.p.setText(i2 == 4 ? R$string.fq_qm_edit_interact_task : R$string.fq_qm_add_interact_task);
        if (i2 == 3) {
            E();
        }
    }

    public final void a(int i2) {
        int i3 = 0;
        boolean z2 = i2 == 7;
        this.j.setTextColor(ContextCompat.getColor(this.mContext, z2 ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        this.j.setBackgroundResource(z2 ? R$drawable.fq_qm_tab_white_bg : 0);
        this.k.setTextColor(ContextCompat.getColor(this.mContext, !z2 ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        this.k.setBackgroundResource(!z2 ? R$drawable.fq_qm_tab_white_bg : 0);
        this.f4372h.setVisibility(z2 ? 0 : 4);
        LinearLayout linearLayout = this.f4373i;
        if (z2) {
            i3 = 4;
        }
        linearLayout.setVisibility(i3);
        e.t.a.i.a0.a(getDialog());
    }

    public final void b(String str, int i2) {
        ApiRetrofit.getInstance().getApiService().chargeTaskDelService(new RequestParams().getTaskIdParams(str)).c(new o(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindToLifecycle()).a((f.a.r) new n(this.mContext, i2));
    }

    public final void a(String str) {
        this.Q = str;
        if (TextUtils.isEmpty(str)) {
            this.x.setVisibility(8);
            this.r.setVisibility(0);
            this.r.setText("");
            this.r.setEnabled(true);
            this.y.setText("");
            this.J.a(-1);
            return;
        }
        this.x.setVisibility(0);
        this.r.setVisibility(8);
        this.r.setEnabled(false);
        this.r.setText(str);
        this.y.setText(str);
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

    public final boolean b(String str) {
        List<QMInteractTaskEntity> data = this.M.getData();
        if (data == null || data.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            if (TextUtils.equals(str, qMInteractTaskEntity.taskName)) {
                return true;
            }
        }
        return false;
    }

    public final void a(QMInteractTaskEntity qMInteractTaskEntity) {
        List<QMInteractTaskEntity> data;
        if (qMInteractTaskEntity != null) {
            a(qMInteractTaskEntity.taskName);
            this.U = qMInteractTaskEntity;
            this.R = qMInteractTaskEntity.taskId;
            this.O = qMInteractTaskEntity.giftUrl;
            this.P = qMInteractTaskEntity.giftNum;
            this.N = qMInteractTaskEntity.giftMarkId;
            String str = "";
            int i2 = 0;
            if (!TextUtils.isEmpty(this.N)) {
                List<GiftDownloadItemEntity> data2 = this.K.getData();
                GiftDownloadItemEntity giftDownloadItemEntity = null;
                int i3 = 0;
                while (true) {
                    if (i3 >= data2.size()) {
                        i3 = -1;
                        break;
                    }
                    giftDownloadItemEntity = data2.get(i3);
                    if (giftDownloadItemEntity != null && TextUtils.equals(this.N, giftDownloadItemEntity.markId)) {
                        break;
                    }
                    i3++;
                }
                if (giftDownloadItemEntity == null || i3 <= -1) {
                    this.K.a(-1);
                    this.t.setText(str);
                } else {
                    this.K.a(i3);
                    this.t.setText(this.K.a(giftDownloadItemEntity));
                }
            }
            if (!TextUtils.isEmpty(this.Q) && (data = this.J.getData()) != null && !data.isEmpty()) {
                while (true) {
                    if (i2 >= data.size()) {
                        i2 = -1;
                        break;
                    } else if (TextUtils.equals(this.Q, data.get(i2).taskName)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                this.J.a(i2);
            }
            EditText editText = this.u;
            if (!TextUtils.isEmpty(this.P)) {
                str = this.P;
            }
            editText.setText(str);
        }
    }
}

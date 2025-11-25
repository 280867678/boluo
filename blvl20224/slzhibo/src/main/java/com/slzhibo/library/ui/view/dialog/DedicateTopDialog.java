package com.slzhibo.library.ui.view.dialog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.view.dialog.DedicateTopDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.h;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class DedicateTopDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4121f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4122g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4123h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4124i;
    public RecyclerView j;
    public ProgressBar k;
    public LinearLayout l;
    public DedicateTopAdapter m;
    public String p;
    public AnchorEntity q;
    public h s;
    public int n = 1;
    public SparseArray<List<AnchorEntity>> o = new SparseArray<>();
    public int r = 2;

    /* loaded from: classes2.dex */
    public class a implements r<List<AnchorEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f4125b;

        public a(int i2) {
            this.f4125b = i2;
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                DedicateTopDialog.this.a(list, this.f4125b);
                DedicateTopDialog.this.m.setNewData(list);
            }
        }

        @Override // f.a.r
        public void onComplete() {
            DedicateTopDialog.this.d(false);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            DedicateTopDialog.this.d(false);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            DedicateTopDialog.this.d(true);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<List<AnchorEntity>> {
        public b(DedicateTopDialog dedicateTopDialog) {
        }
    }

    public /* synthetic */ void b(View view) {
        b(2);
    }

    public /* synthetic */ void c(View view) {
        b(3);
    }

    public /* synthetic */ void d(View view) {
        dismiss();
        DedicateTopAllDialog.a(this.r, this.q, this.s).show(getFragmentManager());
    }

    public /* synthetic */ void e(View view) {
        h hVar;
        if (!AppUtils.isAnchorLiveType(this.r) && (hVar = this.s) != null) {
            hVar.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r7.equals(com.slzhibo.library.utils.ConstantUtils.TOP_DAY) != false) goto L_0x0045;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f(List<String> r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x004f
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L_0x000a
            goto L_0x004f
        L_0x000a:
            r1 = 0
            java.lang.Object r7 = r7.get(r1)
            java.lang.String r7 = (java.lang.String) r7
            r2 = -1
            int r3 = r7.hashCode()
            r4 = 99228(0x1839c, float:1.39048E-40)
            r5 = 2
            if (r3 == r4) goto L_0x003b
            r1 = 3645428(0x379ff4, float:5.108333E-39)
            if (r3 == r1) goto L_0x0031
            r1 = 104080000(0x6342280, float:3.3879584E-35)
            if (r3 == r1) goto L_0x0027
            goto L_0x0044
        L_0x0027:
            java.lang.String r1 = "month"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 2
            goto L_0x0045
        L_0x0031:
            java.lang.String r1 = "week"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x003b:
            java.lang.String r3 = "day"
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r1 = -1
        L_0x0045:
            if (r1 == 0) goto L_0x004f
            if (r1 == r0) goto L_0x004d
            if (r1 == r5) goto L_0x004c
            return r0
        L_0x004c:
            return r5
        L_0x004d:
            r7 = 3
            return r7
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.DedicateTopDialog.f(java.util.List):int");
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.r = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.q = (AnchorEntity) bundle.getParcelable("anchorId_key");
        AnchorEntity anchorEntity = this.q;
        this.p = anchorEntity != null ? anchorEntity.userId : "";
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f4614e;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_dedicate_top;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4121f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.a(view2);
            }
        });
        this.f4123h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.b(view2);
            }
        });
        this.f4122g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.c(view2);
            }
        });
        view.findViewById(R$id.tv_bottom_top).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.d(view2);
            }
        });
        this.m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.n
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                DedicateTopDialog.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4121f = (TextView) view.findViewById(R$id.tv_day_top);
        this.f4122g = (TextView) view.findViewById(R$id.tv_week_top);
        this.f4123h = (TextView) view.findViewById(R$id.tv_month_top);
        this.f4124i = (TextView) view.findViewById(R$id.tv_bottom_top);
        this.j = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.k = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.l = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.m = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top_live, true);
        this.j.setAdapter(this.m);
        this.m.bindToRecyclerView(this.j);
        this.m.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        this.f4124i.getPaint().setFlags(8);
        this.f4124i.getPaint().setAntiAlias(true);
        t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.o;
        if (sparseArray != null) {
            sparseArray.clear();
            this.o = null;
        }
    }

    public final String r() {
        int i2 = this.n;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_WEEK : "month" : ConstantUtils.TOP_DAY;
    }

    public final void t() {
        if (AppUtils.isAnchorLiveType(getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2))) {
            this.f4121f.setVisibility(0);
            this.f4122g.setVisibility(0);
            this.f4123h.setVisibility(0);
            this.f4124i.setVisibility(0);
            b(1);
            return;
        }
        ArrayList<String> liveRankConfig = SysConfigInfoManager.getInstance().getLiveRankConfig();
        if (liveRankConfig == null || liveRankConfig.isEmpty()) {
            this.f4121f.setVisibility(0);
            this.f4122g.setVisibility(0);
            this.f4123h.setVisibility(0);
            b(1);
            return;
        }
        Iterator<String> it = liveRankConfig.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c2 = 65535;
            switch (next.hashCode()) {
                case 96673:
                    if (next.equals("all")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 99228:
                    if (next.equals(ConstantUtils.TOP_DAY)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 3645428:
                    if (next.equals(ConstantUtils.TOP_WEEK)) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 104080000:
                    if (next.equals("month")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                this.f4121f.setVisibility(0);
            } else if (c2 == 1) {
                this.f4122g.setVisibility(0);
            } else if (c2 == 2) {
                this.f4123h.setVisibility(0);
            } else if (c2 == 3) {
                this.f4124i.setVisibility(0);
            }
        }
        b(f(liveRankConfig));
    }

    public final void b(int i2) {
        this.n = i2;
        boolean z = false;
        this.f4121f.setSelected(i2 == 1);
        this.f4123h.setSelected(i2 == 2);
        TextView textView = this.f4122g;
        if (i2 == 3) {
            z = true;
        }
        textView.setSelected(z);
        c(i2);
        b(this.p, i2);
    }

    public final void c(int i2) {
        Drawable drawable = getResources().getDrawable(R$drawable.fq_shape_top_tag_red_divider);
        this.f4121f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 1 ? drawable : null);
        this.f4123h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i2 == 2 ? drawable : null);
        TextView textView = this.f4122g;
        if (i2 != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    public final void d(boolean z) {
        int i2 = 0;
        this.k.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.l;
        if (z) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
    }

    public static DedicateTopDialog a(int i2, AnchorEntity anchorEntity, h hVar) {
        Bundle bundle = new Bundle();
        DedicateTopDialog dedicateTopDialog = new DedicateTopDialog();
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i2);
        bundle.putParcelable("anchorId_key", anchorEntity);
        dedicateTopDialog.setArguments(bundle);
        dedicateTopDialog.a(hVar);
        return dedicateTopDialog;
    }

    public final void b(String str, int i2) {
        List<AnchorEntity> a2 = a(i2);
        if (a2 != null) {
            this.m.setNewData(a2);
        } else {
            ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams(r(), str)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a(i2));
        }
    }

    public /* synthetic */ void a(View view) {
        b(1);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (anchorEntity != null) {
            if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                h hVar = this.s;
                if (hVar != null) {
                    hVar.a(AppUtils.formatUserEntity(anchorEntity));
                    return;
                }
                return;
            }
            NobilityOpenTipsDialog.a(13, new View.OnClickListener() { // from class: e.t.a.h.f.b.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DedicateTopDialog.this.e(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    public final void a(List<AnchorEntity> list, int i2) {
        if (this.o == null) {
            this.o = new SparseArray<>();
        }
        if (i2 == 1) {
            this.o.put(11, b(list));
        } else if (i2 == 2) {
            this.o.put(13, b(list));
        } else if (i2 == 3) {
            this.o.put(12, b(list));
        }
    }

    public final List<AnchorEntity> b(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.isEmpty() ? new ArrayList() : list;
    }

    public final List<AnchorEntity> a(int i2) {
        SparseArray<List<AnchorEntity>> sparseArray = this.o;
        if (sparseArray == null) {
            return null;
        }
        if (i2 == 1) {
            return sparseArray.get(11);
        }
        if (i2 == 2) {
            return sparseArray.get(13);
        }
        if (i2 != 3) {
            return new ArrayList();
        }
        return sparseArray.get(12);
    }

    public void a(h hVar) {
        this.s = hVar;
    }
}

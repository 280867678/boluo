package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.ui.activity.shelf.ProductContentActivity;
import com.slzhibo.library.ui.adapter.HJProductContentAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.a.e.j;
import e.t.a.h.a.e.k;
import e.t.a.h.e.v0;
import e.t.a.h.f.g.o0;
import e.t.a.i.g0;
import e.t.a.i.k0.m;
import e.t.a.i.k0.o;
import f.a.a0.h;
import f.a.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ProductContentActivity extends BaseActivity<v0> implements o0 {
    public e.a.r.a.a.f A;
    public SmartRefreshLayout B;
    public String C;
    public TransferNetworkLossHandler D;
    public TextView n;
    public RecyclerView o;
    public RelativeLayout p;
    public ImageView q;
    public TextView r;
    public HJProductContentAdapter s;
    public boolean t;
    public List<HJProductContentEntity> v;
    public String x;
    public boolean y;
    public o z;
    public List<HJProductContentEntity> u = new ArrayList();
    public List<HJProductContentEntity> w = new ArrayList();

    /* loaded from: classes2.dex */
    public class a implements OnLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            ProductContentActivity productContentActivity = ProductContentActivity.this;
            productContentActivity.f3105h++;
            ProductContentActivity productContentActivity2 = ProductContentActivity.this;
            ((v0) productContentActivity.f3101d).a(productContentActivity2.f3105h, productContentActivity2.C, false);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductContentActivity.this.j0();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d(ProductContentActivity productContentActivity) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements f.a.a0.e<List<HJProductContentEntity>> {
        public e() {
        }

        /* renamed from: a */
        public void accept(List<HJProductContentEntity> list) throws Exception {
            ProductContentActivity productContentActivity = ProductContentActivity.this;
            productContentActivity.k(productContentActivity.v.size() - 1);
            for (int i2 = 0; i2 < list.size(); i2++) {
                HJProductContentEntity hJProductContentEntity = list.get(i2);
                hJProductContentEntity.selectStatus = 3;
                ((v0) ProductContentActivity.this.f3101d).a(hJProductContentEntity);
            }
            ProductContentActivity.this.s.notifyDataSetChanged();
            m.g().a();
        }
    }

    /* loaded from: classes2.dex */
    public class f implements h<List<HJProductContentEntity>, p<List<HJProductContentEntity>>> {
        public f() {
        }

        /* renamed from: a */
        public p<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
            Iterator<HJProductContentEntity> it = list.iterator();
            while (it.hasNext()) {
                HJProductContentEntity next = it.next();
                for (HJProductContentEntity hJProductContentEntity : ProductContentActivity.this.v) {
                    if (next.cursor_id == hJProductContentEntity.cursor_id) {
                        it.remove();
                    }
                }
            }
            ProductContentActivity.this.w.addAll(0, list);
            ProductContentActivity.this.v.addAll(1, list);
            return f.a.m.a(list);
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3447a = new int[TransferState.values().length];

        static {
            try {
                f3447a[TransferState.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3447a[TransferState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3447a[TransferState.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // e.t.a.h.f.g.o0
    public void A() {
        this.B.finishLoadMore();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_product_content;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.z.a(new o.c() { // from class: e.t.a.h.a.e.d
            @Override // e.t.a.i.k0.o.c
            public final void a(HJProductContentEntity hJProductContentEntity) {
                ProductContentActivity.this.e(hJProductContentEntity);
            }
        });
        this.B.setOnLoadMoreListener(new a());
        this.A = new b();
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.e.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.a(view);
            }
        });
        this.s.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.e.c
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                ProductContentActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.s.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.e.e
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                ProductContentActivity.this.b(baseQuickAdapter, view, i2);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.b(view);
            }
        });
    }

    public final List<HJProductContentEntity> h0() {
        ArrayList arrayList = new ArrayList();
        for (HJProductContentEntity hJProductContentEntity : this.s.getData()) {
            if (hJProductContentEntity.isS3UploadSucBoolean() || hJProductContentEntity.isOnlineTranscodingSucBoolean()) {
                arrayList.add(hJProductContentEntity);
            }
        }
        return arrayList;
    }

    public final void i0() {
        this.B = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.s = new HJProductContentAdapter(R$layout.fq_hj_item_grid_product_content);
        ((SimpleItemAnimator) this.o.getItemAnimator()).setSupportsChangeAnimations(false);
        this.o.setLayoutManager(new GridLayoutManager(this.f3100c, 3));
        this.o.addItemDecoration(new MediaGridInset(3, e.b.a.b.d.a(10.0f), true));
        this.o.setAdapter(this.s);
        this.s.bindToRecyclerView(this.o);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.x = getIntent().getStringExtra("name");
        this.C = getIntent().getStringExtra("product_id");
        this.y = getIntent().getBooleanExtra("modify_mode", false);
        this.v = new ArrayList();
        this.v.add(new HJProductContentEntity(true));
        k(this.v.size() - 1);
        this.z = new o(this);
        if (this.y) {
            ((v0) this.f3101d).a(this.f3105h, this.C, true);
        } else {
            this.B.finishLoadMoreWithNoMoreData();
        }
        List<HJProductContentEntity> d2 = m.g().d();
        this.w.addAll(d2);
        if (d2.size() > 0) {
            this.v.addAll(1, d2);
        }
        d2.clear();
        this.s.setNewData(this.v);
        ((v0) this.f3101d).j();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        a(R$string.fq_hj_product_content, R$string.fq_hj_deal, new View.OnClickListener() { // from class: e.t.a.h.a.e.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductContentActivity.this.c(view);
            }
        });
        this.n = (TextView) findViewById(R$id.tv_product_name);
        this.o = (RecyclerView) findViewById(R$id.rv_pic);
        this.p = (RelativeLayout) findViewById(R$id.rl_all_select);
        this.q = (ImageView) findViewById(R$id.iv_all_select);
        this.r = (TextView) findViewById(R$id.tv_del_count);
        i0();
    }

    @Override // e.t.a.h.f.g.o0
    public void j() {
    }

    public final void j0() {
        o oVar = this.z;
        if (oVar != null) {
            oVar.a();
        }
        ((v0) this.f3101d).i();
        m.g().c(this.w);
        m.g().a(this.w);
        setResult(-1);
        super.onBackPressed();
    }

    public final void k(int i2) {
        this.n.setText(getString(R$string.fq_hj_product_name_count, new Object[]{this.x, Integer.valueOf(i2)}));
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        if (i3 == -1 && i2 == 100) {
            f.a.m.a(m.g().f()).a((h) new f()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new e());
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.s.a()) {
            SureCancelDialog.a(null, getString(R$string.fq_hj_goOut), getString(R$string.fq_btn_confirm), getString(R$string.fq_btn_cancel), R$color.fq_text_black, new c(), new d(this)).show(getSupportFragmentManager());
        } else {
            j0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.D = TransferNetworkLossHandler.a(getApplicationContext());
        registerReceiver(this.D, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.D);
    }

    public /* synthetic */ void c(View view) {
        this.t = !this.t;
        f(this.t);
    }

    public final void d(HJProductContentEntity hJProductContentEntity) {
        this.z.a(hJProductContentEntity.s3TaskId);
        if (this.w.contains(hJProductContentEntity)) {
            this.w.remove(hJProductContentEntity);
        }
        if (this.y && !TextUtils.isEmpty(hJProductContentEntity.id)) {
            m.g().a(hJProductContentEntity.id);
        }
    }

    public /* synthetic */ void e(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.uploadStatus = 8;
        HJProductContentAdapter hJProductContentAdapter = this.s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    public final void f(boolean z) {
        int i2;
        if (z) {
            this.v.remove(0);
            this.s.setNewData(this.v);
            this.s.a(2);
            this.s.a(true);
            c(getString(R$string.fq_hj_out_deal));
            i2 = this.v.size();
            this.p.setVisibility(0);
        } else {
            this.v.add(0, new HJProductContentEntity(true));
            this.s.setNewData(this.v);
            this.s.a(false);
            c(getString(R$string.fq_hj_deal));
            i2 = this.v.size() - 1;
            this.q.setImageResource(R$drawable.fq_hj_icon_manage_frame_gray);
            this.p.setVisibility(8);
        }
        k(i2);
        this.u.clear();
        this.r.setText(getString(R$string.fq_hj_del_count, new Object[]{0}));
        this.s.notifyDataSetChanged();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public v0 z() {
        return new v0(this.f3100c, this);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HJProductContentEntity hJProductContentEntity;
        if (view.getId() == R$id.iv_del && (hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i2)) != null) {
            if (hJProductContentEntity.isPreUpLoadFailBoolean() || hJProductContentEntity.isOnLineFileTranscodeFail() || hJProductContentEntity.isS3UpLoadFailBoolean()) {
                a(hJProductContentEntity, i2);
            } else {
                SureCancelDialog.a((String) null, getString(R$string.fq_hj_del_product), getString(R$string.fq_btn_confirm), new j(this, hJProductContentEntity, i2)).show(getSupportFragmentManager());
            }
        }
    }

    @Override // e.t.a.h.f.g.o0
    public void c(List<HJProductContentEntity> list, boolean z, boolean z2) {
        this.v.addAll(list);
        this.s.notifyDataSetChanged();
        k(this.v.size() - 1);
        AppUtils.updateRefreshLayoutFinishStatus(this.B, z, z2);
    }

    public /* synthetic */ void a(View view) {
        view.setSelected(!view.isSelected());
        this.q.setImageResource(view.isSelected() ? R$drawable.fq_hj_icon_manage_selected : R$drawable.fq_hj_icon_manage_frame_gray);
        this.s.a(view.isSelected() ? 1 : 2);
        this.u.clear();
        if (view.isSelected()) {
            this.u.addAll(this.s.getData());
        }
        this.r.setText(getString(R$string.fq_hj_del_count, new Object[]{Integer.valueOf(this.u.size())}));
        this.s.a(this.u);
        this.s.notifyDataSetChanged();
    }

    @Override // e.t.a.h.f.g.o0
    public void c(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* loaded from: classes2.dex */
    public class b implements e.a.r.a.a.f {
        public b() {
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, TransferState transferState) {
            HJProductContentEntity b2 = ProductContentActivity.this.z.b(i2);
            if (b2 != null) {
                int i3 = g.f3447a[transferState.ordinal()];
                if (i3 == 1) {
                    b2.uploadStatus = 8;
                } else if (i3 != 2) {
                    if (i3 == 3) {
                        b2.uploadStatus = 6;
                    }
                } else if (!b2.hasUploadS3CompleteBoolean()) {
                    b2.uploadStatus = 9;
                    b2.hasUploadS3Complete = true;
                    ((v0) ProductContentActivity.this.f3101d).b(b2);
                }
                ProductContentActivity.this.s.notifyItemChanged(ProductContentActivity.this.s.getData().indexOf(b2));
            }
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, long j, long j2) {
            double d2 = j;
            Double.isNaN(d2);
            double d3 = j2;
            Double.isNaN(d3);
            int i3 = (int) ((d2 * 100.0d) / d3);
            HJProductContentEntity b2 = ProductContentActivity.this.z.b(i2);
            if (b2 != null) {
                b2.progress = i3;
                if (b2.uploadStatus == 8) {
                    b2.uploadStatus = 6;
                }
                ProductContentActivity.this.s.notifyItemChanged(ProductContentActivity.this.s.getData().indexOf(b2));
            }
        }

        @Override // e.a.r.a.a.f
        public void a(int i2, Exception exc) {
            HJProductContentEntity b2 = ProductContentActivity.this.z.b(i2);
            if (b2 != null) {
                b2.uploadStatus = 8;
                ProductContentActivity.this.s.notifyItemChanged(ProductContentActivity.this.s.getData().indexOf(b2));
            }
        }
    }

    public /* synthetic */ void b(View view) {
        if (this.u.size() != 0) {
            SureCancelDialog.a(getString(R$string.fq_hj_del_product), new k(this)).show(getSupportFragmentManager());
        }
    }

    @Override // e.t.a.h.f.g.o0
    public void b(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.isPreUpLoadSuc = false;
        hJProductContentEntity.uploadStatus = 5;
        HJProductContentAdapter hJProductContentAdapter = this.s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i2);
        if (this.t) {
            this.s.a(0);
            if (hJProductContentEntity.isSelect()) {
                hJProductContentEntity.selectStatus = 0;
                this.u.remove(hJProductContentEntity);
                this.q.setSelected(false);
                this.q.setImageResource(R$drawable.fq_hj_icon_manage_frame_gray);
            } else {
                hJProductContentEntity.selectStatus = 1;
                this.u.add(hJProductContentEntity);
                if (this.u.size() == this.s.getData().size()) {
                    this.q.setSelected(true);
                    this.q.setImageResource(R$drawable.fq_hj_icon_manage_selected);
                }
            }
            this.s.a(this.u);
            this.s.notifyDataSetChanged();
            this.r.setText(getString(R$string.fq_hj_del_count, new Object[]{Integer.valueOf(this.u.size())}));
        } else if (i2 == 0) {
            startActivityForResult(new Intent(this.f3100c, ProductContentUploadActivity.class), 100);
        } else {
            switch (hJProductContentEntity.getUploadStatus()) {
                case 3:
                    hJProductContentEntity.uploadStatus = 4;
                    break;
                case 4:
                    if (!hJProductContentEntity.isPreUpLoadSucBoolean()) {
                        hJProductContentEntity.uploadStatus = 3;
                        break;
                    } else {
                        hJProductContentEntity.uploadStatus = 6;
                        this.z.a(g0.a(hJProductContentEntity.getUri()), hJProductContentEntity, this.A);
                        break;
                    }
                case 5:
                    hJProductContentEntity.uploadStatus = 3;
                    ((v0) this.f3101d).a(hJProductContentEntity);
                    break;
                case 6:
                    hJProductContentEntity.uploadStatus = 7;
                    this.z.c(hJProductContentEntity.s3TaskId);
                    break;
                case 7:
                case 8:
                    hJProductContentEntity.uploadStatus = 6;
                    this.z.a(hJProductContentEntity.s3TaskId, this.A);
                    break;
                case 9:
                case 11:
                    Intent intent = new Intent(this.f3100c, VodPreviewPlayerActivity.class);
                    intent.putExtra("hide_index", true);
                    List<HJProductContentEntity> h0 = h0();
                    intent.putExtra("pos", h0.indexOf(hJProductContentEntity));
                    m.g().b(h0);
                    startActivity(intent);
                    break;
                case 10:
                    j(R$string.fq_hj_file_upload_retry_tips);
                    ((v0) this.f3101d).b(hJProductContentEntity);
                    break;
            }
            this.s.notifyItemChanged(i2);
        }
    }

    @Override // e.t.a.h.f.g.o0
    public void a(HJProductKeyEntity hJProductKeyEntity) {
        this.z.a(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
        e.b.a.b.m.a().b(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
        e.b.a.b.m.a().b(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
    }

    @Override // e.t.a.h.f.g.o0
    public void a(HJProductContentEntity hJProductContentEntity, File file) {
        hJProductContentEntity.isPreUpLoadSuc = true;
        if (hJProductContentEntity.isFastUpload()) {
            hJProductContentEntity.uploadStatus = 9;
            hJProductContentEntity.hasUploadS3Complete = true;
            hJProductContentEntity.isUploadComplete = true;
            HJProductContentAdapter hJProductContentAdapter = this.s;
            hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
        } else if (!hJProductContentEntity.isPreUpLoadPauseBoolean()) {
            hJProductContentEntity.uploadStatus = 6;
            this.z.a(file, hJProductContentEntity, this.A);
        }
    }

    @Override // e.t.a.h.f.g.o0
    public void a(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.s;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    public final void a(HJProductContentEntity hJProductContentEntity, int i2) {
        d(hJProductContentEntity);
        this.s.remove(i2);
        k(this.v.size() - 1);
    }
}

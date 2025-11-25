package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity;
import com.slzhibo.library.ui.adapter.HJProductVideoAdapter;
import com.slzhibo.library.ui.adapter.HJProductVideoSelectDragAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.callback.ItemDragAndSwipeCallback;
import com.slzhibo.library.utils.adapter.listener.OnItemDragListener;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import com.slzhibo.library.utils.picker.MimeType;
import e.t.a.i.k0.m;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ProductContentUploadActivity extends BaseActivity {
    public List<HJProductContentEntity> n = new ArrayList();
    public List<HJProductContentEntity> o = new ArrayList();
    public TextView p;
    public TextView q;
    public RecyclerView r;
    public HJProductVideoAdapter s;
    public HJProductVideoSelectDragAdapter t;
    public RecyclerView u;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductContentUploadActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI), 0);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnItemDragListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragEnd(RecyclerView.ViewHolder viewHolder, int i2) {
            ProductContentUploadActivity.this.t.notifyDataSetChanged();
            ProductContentUploadActivity.this.s.notifyDataSetChanged();
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragMoving(RecyclerView.ViewHolder viewHolder, int i2, RecyclerView.ViewHolder viewHolder2, int i3) {
        }

        @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
        public void onItemDragStart(RecyclerView.ViewHolder viewHolder, int i2) {
        }
    }

    /* loaded from: classes2.dex */
    public class c implements e.t.a.i.l0.c.d {

        /* loaded from: classes2.dex */
        public class a implements MediaItemsDataSource.e {
            public a() {
            }

            @Override // com.slzhibo.library.utils.picker.MediaItemsDataSource.e
            public void a(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
                ProductContentUploadActivity.this.s.setNewData(arrayList);
                ProductContentUploadActivity.this.o.addAll(arrayList);
            }
        }

        public c() {
        }

        @Override // e.t.a.i.l0.c.d
        public void a(boolean z, List<String> list, List<String> list2) {
            if (z) {
                e.t.a.i.m0.b.a(ProductContentUploadActivity.this, MimeType.ofVideo(), new a());
            } else {
                ProductContentUploadActivity.this.j(R$string.fq_no_permission_write);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements BaseQuickAdapter.OnItemClickListener {
        public d() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            int i3;
            Intent intent = new Intent(ProductContentUploadActivity.this.f3100c, VodPreviewPlayerActivity.class);
            HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i2);
            if (hJProductContentEntity.isSelect()) {
                m.g().b(ProductContentUploadActivity.this.n);
                i3 = ProductContentUploadActivity.this.n.indexOf(hJProductContentEntity);
            } else {
                m.g().b(ProductContentUploadActivity.this.o);
                i3 = ProductContentUploadActivity.this.o.indexOf(hJProductContentEntity);
                intent.putExtra("APPEND_MODE", true);
                intent.putExtra("START_INDEX", ProductContentUploadActivity.this.n.size());
            }
            intent.putExtra("pos", i3);
            ProductContentUploadActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements BaseQuickAdapter.OnItemChildClickListener {
        public e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            if (view.getId() == R$id.tv_index) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i2);
                if (hJProductContentEntity.selectStatus == 1) {
                    hJProductContentEntity.selectStatus = 0;
                    ProductContentUploadActivity.this.n.remove(hJProductContentEntity);
                    ProductContentUploadActivity.this.o.add(hJProductContentEntity);
                } else {
                    hJProductContentEntity.selectStatus = 1;
                    ProductContentUploadActivity.this.n.add(hJProductContentEntity);
                    ProductContentUploadActivity.this.o.remove(hJProductContentEntity);
                }
                ProductContentUploadActivity.this.s.notifyDataSetChanged();
                ProductContentUploadActivity.this.j0();
                ProductContentUploadActivity.this.t.setNewData(ProductContentUploadActivity.this.n);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f implements BaseQuickAdapter.OnItemClickListener {
        public f() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            m.g().b(ProductContentUploadActivity.this.t.getData());
            Intent intent = new Intent(ProductContentUploadActivity.this.f3100c, VodPreviewPlayerActivity.class);
            intent.putExtra("pos", i2);
            ProductContentUploadActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* loaded from: classes2.dex */
    public class g implements BaseQuickAdapter.OnItemChildClickListener {
        public g() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            if (view.getId() == R$id.iv_del) {
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i2);
                ProductContentUploadActivity.this.n.remove(hJProductContentEntity);
                hJProductContentEntity.selectStatus = 0;
                ProductContentUploadActivity.this.s.notifyDataSetChanged();
                ProductContentUploadActivity.this.t.notifyItemRemoved(i2);
                ProductContentUploadActivity.this.j0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ProductContentUploadActivity.this.n.size() > 0) {
                m.g().d(ProductContentUploadActivity.this.n);
                ProductContentUploadActivity.this.setResult(-1);
                ProductContentUploadActivity.this.finish();
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_product_content_upload;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.s.setOnItemClickListener(new d());
        this.s.setOnItemChildClickListener(new e());
        this.t.setOnItemClickListener(new f());
        this.t.setOnItemChildClickListener(new g());
        this.p.setOnClickListener(new h());
    }

    public final void h0() {
        this.s = new HJProductVideoAdapter(R$layout.fq_hj_item_grid_product_video);
        ((SimpleItemAnimator) this.r.getItemAnimator()).setSupportsChangeAnimations(false);
        this.s.setHasStableIds(true);
        this.r.setLayoutManager(new GridLayoutManager(this.f3100c, 3));
        this.r.addItemDecoration(new MediaGridInset(3, e.b.a.b.d.a(10.0f), true));
        this.r.setAdapter(this.s);
        this.r.setHasFixedSize(true);
        this.s.bindToRecyclerView(this.r);
        this.s.a(this.n);
        this.t = new HJProductVideoSelectDragAdapter(R$layout.fq_hj_item_product_video_select, this.n);
        ((SimpleItemAnimator) this.u.getItemAnimator()).setSupportsChangeAnimations(false);
        this.u.setLayoutManager(new LinearLayoutManager(this.f3100c, 0, false));
        this.u.setAdapter(this.t);
        this.t.bindToRecyclerView(this.u);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemDragAndSwipeCallback(this.t));
        itemTouchHelper.attachToRecyclerView(this.u);
        this.t.enableDragItem(itemTouchHelper);
        this.t.setOnItemDragListener(new b());
    }

    public final void i0() {
        e.t.a.i.l0.b.a(this).a("android.permission.WRITE_EXTERNAL_STORAGE").a(new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.p.setText(getString(R$string.fq_hj_product_publish, new Object[]{String.valueOf(this.n.size())}));
        i0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        a(R$drawable.fq_ic_title_close, "", getString(R$string.fq_hj_doc), new a());
        this.p = (TextView) findViewById(R$id.tv_publish);
        this.q = (TextView) findViewById(R$id.tv_count_tips);
        this.r = (RecyclerView) findViewById(R$id.rv_video);
        this.u = (RecyclerView) findViewById(R$id.rv_select_list);
        h0();
    }

    public final void j0() {
        int i2 = 0;
        this.p.setEnabled(this.n.size() > 0);
        this.p.setText(getString(R$string.fq_hj_product_publish, new Object[]{String.valueOf(this.n.size())}));
        this.u.setVisibility(this.n.size() > 0 ? 0 : 8);
        this.q.setText(getString(R$string.fq_hj_publish_tip, new Object[]{String.valueOf(this.n.size())}));
        TextView textView = this.q;
        if (this.n.size() <= 0) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 0) {
            if (i3 == -1) {
                final Uri data = intent.getData();
                f.a.m.a(data).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).c(new f.a.a0.h() { // from class: e.t.a.h.a.e.h
                    @Override // f.a.a0.h
                    public final Object apply(Object obj) {
                        return ProductContentUploadActivity.this.a((Uri) obj);
                    }
                }).b(new f.a.a0.e() { // from class: e.t.a.h.a.e.i
                    @Override // f.a.a0.e
                    public final void accept(Object obj) {
                        ProductContentUploadActivity.this.a(data, (HJProductContentEntity) obj);
                    }
                });
            }
        } else if (i2 == 1) {
            if (!intent.getBooleanExtra("APPEND_MODE", false)) {
                this.n.clear();
            }
            this.n.addAll(m.g().f());
            this.o.clear();
            this.o.addAll(this.s.getData());
            this.o.removeAll(this.n);
            m.g().a();
            this.t.setNewData(this.n);
            this.t.notifyDataSetChanged();
            this.s.notifyDataSetChanged();
            j0();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    public /* synthetic */ HJProductContentEntity a(Uri uri) throws Exception {
        return e.t.a.i.m0.b.a(getApplicationContext(), uri);
    }

    public /* synthetic */ void a(Uri uri, HJProductContentEntity hJProductContentEntity) throws Exception {
        if (hJProductContentEntity != null) {
            this.n.clear();
            hJProductContentEntity.setUriPath(uri.toString());
            this.n.add(hJProductContentEntity);
            m.g().d(this.n);
            setResult(-1);
            finish();
        }
    }
}

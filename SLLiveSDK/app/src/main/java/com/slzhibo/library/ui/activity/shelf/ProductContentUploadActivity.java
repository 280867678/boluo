package com.slzhibo.library.ui.activity.shelf;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
//import android.support.v7.widget.SimpleItemAnimator;
//import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.blankj.utilcode.util.ConvertUtils;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.adapter.HJProductVideoAdapter;
import com.slzhibo.library.ui.adapter.HJProductVideoSelectDragAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.callback.ItemDragAndSwipeCallback;
import com.slzhibo.library.utils.adapter.listener.OnItemDragListener;
import com.slzhibo.library.utils.live.ProductEntityManage;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import com.slzhibo.library.utils.picker.MimeType;
import com.slzhibo.library.utils.picker.VideoPicker;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class ProductContentUploadActivity extends BaseActivity {
    private HJProductVideoAdapter adapter;
    private RecyclerView rvSelect;
    private RecyclerView rvVideo;
    private HJProductVideoSelectDragAdapter selectAdapter;
    private final List<HJProductContentEntity> selectList = new ArrayList();
    private TextView tvPublish;
    private TextView tvPublishTip;
    private final List<HJProductContentEntity> unSelectList = new ArrayList();

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_hj_activity_product_content_upload;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.drawable.fq_ic_title_close, "", getString(R.string.fq_hj_doc), new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass1 */

            public void onClick(View view) {
                ProductContentUploadActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI), 0);
            }
        });
        this.tvPublish = (TextView) findViewById(R.id.tv_publish);
        this.tvPublishTip = (TextView) findViewById(R.id.tv_count_tips);
        this.rvVideo = (RecyclerView) findViewById(R.id.rv_video);
        this.rvSelect = (RecyclerView) findViewById(R.id.rv_select_list);
        initAdapter();
    }

    private void initAdapter() {
        this.adapter = new HJProductVideoAdapter(R.layout.fq_hj_item_grid_product_video);
        ((SimpleItemAnimator) this.rvVideo.getItemAnimator()).setSupportsChangeAnimations(false);
        this.adapter.setHasStableIds(true);
        this.rvVideo.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.rvVideo.addItemDecoration(new MediaGridInset(3, ConvertUtils.dp2px(10.0f), true));
        this.rvVideo.setAdapter(this.adapter);
        this.rvVideo.setHasFixedSize(true);
        this.adapter.bindToRecyclerView(this.rvVideo);
        this.adapter.setSelectList(this.selectList);
        this.selectAdapter = new HJProductVideoSelectDragAdapter(R.layout.fq_hj_item_product_video_select, this.selectList);
        ((SimpleItemAnimator) this.rvSelect.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelect.setLayoutManager(new LinearLayoutManager(this.mContext, RecyclerView.HORIZONTAL, false));
        this.rvSelect.setAdapter(this.selectAdapter);
        this.selectAdapter.bindToRecyclerView(this.rvSelect);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemDragAndSwipeCallback(this.selectAdapter));
        itemTouchHelper.attachToRecyclerView(this.rvSelect);
        this.selectAdapter.enableDragItem(itemTouchHelper);
        this.selectAdapter.setOnItemDragListener(new OnItemDragListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
            public void onItemDragMoving(RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2) {
            }

            @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
            public void onItemDragStart(RecyclerView.ViewHolder viewHolder, int i) {
            }

            @Override // com.slzhibo.library.utils.adapter.listener.OnItemDragListener
            public void onItemDragEnd(RecyclerView.ViewHolder viewHolder, int i) {
                ProductContentUploadActivity.this.selectAdapter.notifyDataSetChanged();
                ProductContentUploadActivity.this.adapter.notifyDataSetChanged();
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.tvPublish.setText(getString(R.string.fq_hj_product_publish, String.valueOf(this.selectList.size())));
        initPermission();
    }

    private void initPermission() {
        PermissionX.init(this).permissions("android.permission.WRITE_EXTERNAL_STORAGE").request(new RequestCallback() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.permission.callback.RequestCallback
            public void onResult(boolean z, List<String> list, List<String> list2) {
                if (z) {
                    VideoPicker.provideAllMediaItems(ProductContentUploadActivity.this, MimeType.ofVideo(), new MediaItemsDataSource.MediaItemProvider() {
                        /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass3.AnonymousClass1 */

                        @Override // com.slzhibo.library.utils.picker.MediaItemsDataSource.MediaItemProvider
                        public void providerMediaItems(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
                            ProductContentUploadActivity.this.adapter.setNewData(arrayList);
                            ProductContentUploadActivity.this.unSelectList.addAll(arrayList);
                        }
                    });
                } else {
                    ProductContentUploadActivity.this.showToast(R.string.fq_no_permission_write);
                }
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                int i2;
                Intent intent = new Intent(( ProductContentUploadActivity.this).mContext, VodPreviewPlayerActivity.class);
                HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                if (hJProductContentEntity.isSelect()) {
                    ProductEntityManage.getInstance().setPreviewList(ProductContentUploadActivity.this.selectList);
                    i2 = ProductContentUploadActivity.this.selectList.indexOf(hJProductContentEntity);
                } else {
                    ProductEntityManage.getInstance().setPreviewList(ProductContentUploadActivity.this.unSelectList);
                    i2 = ProductContentUploadActivity.this.unSelectList.indexOf(hJProductContentEntity);
                    intent.putExtra("APPEND_MODE", true);
                    intent.putExtra("START_INDEX", ProductContentUploadActivity.this.selectList.size());
                }
                intent.putExtra("pos", i2);
                ProductContentUploadActivity.this.startActivityForResult(intent, 1);
            }
        });
        this.adapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass5 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.tv_index) {
                    HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                    if (hJProductContentEntity.selectStatus == 1) {
                        hJProductContentEntity.selectStatus = 0;
                        ProductContentUploadActivity.this.selectList.remove(hJProductContentEntity);
                        ProductContentUploadActivity.this.unSelectList.add(hJProductContentEntity);
                    } else {
                        hJProductContentEntity.selectStatus = 1;
                        ProductContentUploadActivity.this.selectList.add(hJProductContentEntity);
                        ProductContentUploadActivity.this.unSelectList.remove(hJProductContentEntity);
                    }
                    ProductContentUploadActivity.this.adapter.notifyDataSetChanged();
                    ProductContentUploadActivity.this.setBottomInfo();
                    ProductContentUploadActivity.this.selectAdapter.setNewData(ProductContentUploadActivity.this.selectList);
                }
            }
        });
        this.selectAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass6 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductEntityManage.getInstance().setPreviewList(ProductContentUploadActivity.this.selectAdapter.getData());
                Intent intent = new Intent(( ProductContentUploadActivity.this).mContext, VodPreviewPlayerActivity.class);
                intent.putExtra("pos", i);
                ProductContentUploadActivity.this.startActivityForResult(intent, 1);
            }
        });
        this.selectAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass7 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() == R.id.iv_del) {
                    HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
                    ProductContentUploadActivity.this.selectList.remove(hJProductContentEntity);
                    hJProductContentEntity.selectStatus = 0;
                    ProductContentUploadActivity.this.adapter.notifyDataSetChanged();
                    ProductContentUploadActivity.this.selectAdapter.notifyItemRemoved(i);
                    ProductContentUploadActivity.this.setBottomInfo();
                }
            }
        });
        this.tvPublish.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentUploadActivity.AnonymousClass8 */

            public void onClick(View view) {
                if (ProductContentUploadActivity.this.selectList.size() > 0) {
                    ProductEntityManage.getInstance().setUploadList(ProductContentUploadActivity.this.selectList);
                    ProductContentUploadActivity.this.setResult(-1);
                    ProductContentUploadActivity.this.finish();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void setBottomInfo() {
        int i = 0;
        this.tvPublish.setEnabled(this.selectList.size() > 0);
        this.tvPublish.setText(getString(R.string.fq_hj_product_publish, String.valueOf(this.selectList.size())));
        this.rvSelect.setVisibility(this.selectList.size() > 0 ? View.VISIBLE : View.GONE);
        this.tvPublishTip.setText(getString(R.string.fq_hj_publish_tip, String.valueOf(this.selectList.size())));
        TextView textView = this.tvPublishTip;
        if (this.selectList.size() <= 0) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            if (i2 == -1) {
                final Uri data = intent.getData();
                Observable.just(data).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new Function() { // from class: com.slzhibo.library.ui.activity.shelf.-$$Lambda$ProductContentUploadActivity$3Fmx-xxl4uiie8kPoWG8Jm-nPGk
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) throws Exception {
                        return ProductContentUploadActivity.this.lambda$onActivityResult$0$ProductContentUploadActivity((Uri) obj);
                    }
                }).subscribe(new Consumer() { // from class: com.slzhibo.library.ui.activity.shelf.-$$Lambda$ProductContentUploadActivity$iGPfYqWfhHUdljxnWtSHlnDArVw
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) throws Exception {
                        ProductContentUploadActivity.this.lambda$onActivityResult$1$ProductContentUploadActivity(data, (HJProductContentEntity) obj);
                    }
                });
            }
        } else if (i == 1) {
            if (!intent.getBooleanExtra("APPEND_MODE", false)) {
                this.selectList.clear();
            }
            this.selectList.addAll(ProductEntityManage.getInstance().getUploadList());
            this.unSelectList.clear();
            this.unSelectList.addAll(this.adapter.getData());
            this.unSelectList.removeAll(this.selectList);
            ProductEntityManage.getInstance().clear();
            this.selectAdapter.setNewData(this.selectList);
            this.selectAdapter.notifyDataSetChanged();
            this.adapter.notifyDataSetChanged();
            setBottomInfo();
        }
    }

    public /* synthetic */ HJProductContentEntity lambda$onActivityResult$0$ProductContentUploadActivity(Uri uri) throws Exception {
        return VideoPicker.getLocalFileInfo(getApplicationContext(), uri);
    }

    public /* synthetic */ void lambda$onActivityResult$1$ProductContentUploadActivity(Uri uri, HJProductContentEntity hJProductContentEntity) throws Exception {
        if (hJProductContentEntity != null) {
            this.selectList.clear();
            hJProductContentEntity.setUriPath(uri.toString());
            this.selectList.add(hJProductContentEntity);
            ProductEntityManage.getInstance().setUploadList(this.selectList);
            setResult(-1);
            finish();
        }
    }
}

package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.annotation.Nullable;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.RecyclerView;
//import android.support.v7.widget.SimpleItemAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.ui.adapter.HJProductContentAdapter;
import com.slzhibo.library.ui.presenter.ProductContentPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.iview.IProductContentView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGridInset;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UriUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.ProductEntityManage;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.live.UploadAmazonUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductContentActivity extends BaseActivity<ProductContentPresenter> implements IProductContentView {
    private HJProductContentAdapter adapter;
    private List<HJProductContentEntity> allProductContentList;
    private RelativeLayout allSelectRoot;
    private boolean isEdit;
    private boolean isModifyMode;
    private ImageView ivAllSelectIcon;
    private TransferListener listener;
    private SmartRefreshLayout mSmartRefreshLayout;
    private final List<HJProductContentEntity> orderList = new ArrayList();
    private String productId;
    private String productName;
    private RecyclerView recyclerView;
    private final List<HJProductContentEntity> selectDelList = new ArrayList();
    private TransferNetworkLossHandler transferNetworkLossHandler;
    private TextView tvDelCount;
    private TextView tvProductName;
    private UploadAmazonUtils uploadAmazonUtils;

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onProductKeyFail() {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public ProductContentPresenter createPresenter() {
        return new ProductContentPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_hj_activity_product_content;
    }

    @Override // android.support.v4.app.SupportActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.transferNetworkLossHandler = TransferNetworkLossHandler.getInstance(getApplicationContext());
        registerReceiver(this.transferNetworkLossHandler, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.transferNetworkLossHandler);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityRightTitle(R.string.fq_hj_product_content, R.string.fq_hj_deal, new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$5TW2WU6SIGuAkC643UV9snUqK6Q */

            public final void onClick(View view) {
                ProductContentActivity.this.lambda$initView$0$ProductContentActivity(view);
            }
        });
        this.tvProductName = (TextView) findViewById(R.id.tv_product_name);
        this.recyclerView = (RecyclerView) findViewById(R.id.rv_pic);
        this.allSelectRoot = (RelativeLayout) findViewById(R.id.rl_all_select);
        this.ivAllSelectIcon = (ImageView) findViewById(R.id.iv_all_select);
        this.tvDelCount = (TextView) findViewById(R.id.tv_del_count);
        initAdapter();
    }

    public /* synthetic */ void lambda$initView$0$ProductContentActivity(View view) {
        this.isEdit = !this.isEdit;
        updateEditStatusView(this.isEdit);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.productName = getIntent().getStringExtra("name");
        this.productId = getIntent().getStringExtra("product_id");
        this.isModifyMode = getIntent().getBooleanExtra("modify_mode", false);
        this.allProductContentList = new ArrayList();
        this.allProductContentList.add(new HJProductContentEntity(true));
        setTvProductName(this.allProductContentList.size() - 1);
        this.uploadAmazonUtils = new UploadAmazonUtils(this);
        if (this.isModifyMode) {
            ((ProductContentPresenter) this.mPresenter).getOnLineProductList(this.pageNum, this.productId, true);
        } else {
            this.mSmartRefreshLayout.finishLoadMoreWithNoMoreData();
        }
        List<HJProductContentEntity> saveList = ProductEntityManage.getInstance().getSaveList();
        this.orderList.addAll(saveList);
        if (saveList.size() > 0) {
            this.allProductContentList.addAll(1, saveList);
        }
        saveList.clear();
        this.adapter.setNewData(this.allProductContentList);
        ((ProductContentPresenter) this.mPresenter).getProductKey();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.uploadAmazonUtils.setUpdateKeyListener(new UploadAmazonUtils.UpdateKeyListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$HRE15NtQIdBuv9Zyx66xmaKm1M */

            @Override // com.slzhibo.library.utils.live.UploadAmazonUtils.UpdateKeyListener
            public final void updateFail(HJProductContentEntity hJProductContentEntity) {
                ProductContentActivity.this.lambda$initListener$1$ProductContentActivity(hJProductContentEntity);
            }
        });
        this.mSmartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                ProductContentActivity productContentActivity = ProductContentActivity.this;
                productContentActivity.pageNum++;
                ProductContentActivity productContentActivity2 = ProductContentActivity.this;
                ((ProductContentPresenter) ( productContentActivity).mPresenter).getOnLineProductList(productContentActivity2.pageNum, productContentActivity2.productId, false);
            }
        });
        this.listener = new TransferListener() {
            /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass2 */

            @Override // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onStateChanged(int i, TransferState transferState) {
                HJProductContentEntity entityById = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (entityById != null) {
                    int i2 = AnonymousClass9.$SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState[transferState.ordinal()];
                    if (i2 == 1) {
                        entityById.uploadStatus = 8;
                    } else if (i2 != 2) {
                        if (i2 == 3) {
                            entityById.uploadStatus = 6;
                        }
                    } else if (!entityById.hasUploadS3CompleteBoolean()) {
                        entityById.uploadStatus = 9;
                        entityById.hasUploadS3Complete = true;
                        ((ProductContentPresenter) ( ProductContentActivity.this).mPresenter).uploadComplete(entityById);
                    }
                    ProductContentActivity.this.adapter.notifyItemChanged(ProductContentActivity.this.adapter.getData().indexOf(entityById));
                }
            }

            @Override // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onProgressChanged(int i, long j, long j2) {
                int i2 = (int) ((((double) j) * 100.0d) / ((double) j2));
                HJProductContentEntity entityById = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (entityById != null) {
                    entityById.progress = (float) i2;
                    if (entityById.uploadStatus == 8) {
                        entityById.uploadStatus = 6;
                    }
                    ProductContentActivity.this.adapter.notifyItemChanged(ProductContentActivity.this.adapter.getData().indexOf(entityById));
                }
            }

            @Override // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onError(int i, Exception exc) {
                HJProductContentEntity entityById = ProductContentActivity.this.uploadAmazonUtils.getEntityById(i);
                if (entityById != null) {
                    entityById.uploadStatus = 8;
                    ProductContentActivity.this.adapter.notifyItemChanged(ProductContentActivity.this.adapter.getData().indexOf(entityById));
                }
            }
        };
        this.ivAllSelectIcon.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$alkaKR0pcIw89JlfE3u02dU9cBs */

            public final void onClick(View view) {
                ProductContentActivity.this.lambda$initListener$2$ProductContentActivity(view);
            }
        });
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$6msuZ8tFWH0LleImysC6el2mg8 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductContentActivity.this.lambda$initListener$3$ProductContentActivity(baseQuickAdapter, view, i);
            }
        });
        this.adapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$KTpEJTV_mKYfFkPVn_Cqd7Ujda4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ProductContentActivity.this.lambda$initListener$4$ProductContentActivity(baseQuickAdapter, view, i);
            }
        });
        this.tvDelCount.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.$$Lambda$ProductContentActivity$mnBcUN7f6jvQ5Pc98Gsq7f71BEg */

            public final void onClick(View view) {
                ProductContentActivity.this.lambda$initListener$5$ProductContentActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$ProductContentActivity(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.uploadStatus = 8;
        HJProductContentAdapter hJProductContentAdapter = this.adapter;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    @Override
    public void onResultError(int i) {

    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.ProductContentActivity$9  reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState = new int[TransferState.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|8) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        static {
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState[TransferState.FAILED.ordinal()] = 1;
            $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState[TransferState.COMPLETED.ordinal()] = 2;
            try {
                $SwitchMap$com$amazonaws$mobileconnectors$s3$transferutility$TransferState[TransferState.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public /* synthetic */ void lambda$initListener$2$ProductContentActivity(View view) {
        view.setSelected(!view.isSelected());
        this.ivAllSelectIcon.setImageResource(view.isSelected() ? R.drawable.fq_hj_icon_manage_selected : R.drawable.fq_hj_icon_manage_frame_gray);
        this.adapter.setSelectStatus(view.isSelected() ? 1 : 2);
        this.selectDelList.clear();
        if (view.isSelected()) {
            this.selectDelList.addAll(this.adapter.getData());
        }
        this.tvDelCount.setText(getString(R.string.fq_hj_del_count, Integer.valueOf(this.selectDelList.size())));
        this.adapter.setSelectList(this.selectDelList);
        this.adapter.notifyDataSetChanged();
    }

    public /* synthetic */ void lambda$initListener$3$ProductContentActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HJProductContentEntity hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i);
        if (this.isEdit) {
            this.adapter.setSelectStatus(0);
            if (hJProductContentEntity.isSelect()) {
                hJProductContentEntity.selectStatus = 0;
                this.selectDelList.remove(hJProductContentEntity);
                this.ivAllSelectIcon.setSelected(false);
                this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_frame_gray);
            } else {
                hJProductContentEntity.selectStatus = 1;
                this.selectDelList.add(hJProductContentEntity);
                if (this.selectDelList.size() == this.adapter.getData().size()) {
                    this.ivAllSelectIcon.setSelected(true);
                    this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_selected);
                }
            }
            this.adapter.setSelectList(this.selectDelList);
            this.adapter.notifyDataSetChanged();
            this.tvDelCount.setText(getString(R.string.fq_hj_del_count, Integer.valueOf(this.selectDelList.size())));
        } else if (i == 0) {
            startActivityForResult(new Intent(this.mContext, ProductContentUploadActivity.class), 100);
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
                        this.uploadAmazonUtils.beginUpload(UriUtils.uri2File(hJProductContentEntity.getUri()), hJProductContentEntity, this.listener);
                        break;
                    }
                case 5:
                    hJProductContentEntity.uploadStatus = 3;
                    ((ProductContentPresenter) this.mPresenter).preUpload(hJProductContentEntity);
                    break;
                case 6:
                    hJProductContentEntity.uploadStatus = 7;
                    this.uploadAmazonUtils.pauseTask(hJProductContentEntity.s3TaskId);
                    break;
                case 7:
                case 8:
                    hJProductContentEntity.uploadStatus = 6;
                    this.uploadAmazonUtils.resumeTask(hJProductContentEntity.s3TaskId, this.listener);
                    break;
                case 9:
                case 11:
                    Intent intent = new Intent(this.mContext, VodPreviewPlayerActivity.class);
                    intent.putExtra("hide_index", true);
                    List<HJProductContentEntity> preViewList = getPreViewList();
                    intent.putExtra("pos", preViewList.indexOf(hJProductContentEntity));
                    ProductEntityManage.getInstance().setPreviewList(preViewList);
                    startActivity(intent);
                    break;
                case 10:
                    showToast(R.string.fq_hj_file_upload_retry_tips);
                    ((ProductContentPresenter) this.mPresenter).uploadComplete(hJProductContentEntity);
                    break;
            }
            this.adapter.notifyItemChanged(i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r4 = (com.slzhibo.library.model.HJProductContentEntity) r4.getItem(r6);
     */
    public /* synthetic */ void lambda$initListener$4$ProductContentActivity(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final HJProductContentEntity hJProductContentEntity;
        if (view.getId() == R.id.iv_del && (hJProductContentEntity = (HJProductContentEntity) baseQuickAdapter.getItem(i)) != null) {
            if (hJProductContentEntity.isPreUpLoadFailBoolean() || hJProductContentEntity.isOnLineFileTranscodeFail() || hJProductContentEntity.isS3UpLoadFailBoolean()) {
                deleteSingleTask(hJProductContentEntity, i);
            } else {
                SureCancelDialog.newInstance((String) null, getString(R.string.fq_hj_del_product), getString(R.string.fq_btn_confirm), new View.OnClickListener() { // from class: com.slzhibo.library.ui.activity.shelf.ProductContentActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ProductContentActivity.this.deleteSingleTask(hJProductContentEntity, i);
                    }
                }).show(getSupportFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$initListener$5$ProductContentActivity(View view) {
        if (this.selectDelList.size() != 0) {
            SureCancelDialog.newInstance(getString(R.string.fq_hj_del_product), new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass4 */

                public void onClick(View view) {
                    Observable.just(ProductContentActivity.this.selectDelList).flatMap(new Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>>() {
                        /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass4.AnonymousClass2 */

                        public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
                            for (HJProductContentEntity hJProductContentEntity : list) {
                                ProductContentActivity.this.delUploadTask(hJProductContentEntity);
                            }
                            return Observable.just(list);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<HJProductContentEntity>>() {
                        /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass4.AnonymousClass1 */

                        public void accept(List<HJProductContentEntity> list) {
                            ProductContentActivity.this.allProductContentList.removeAll(list);
                            ProductContentActivity.this.isEdit = false;
                            ProductContentActivity.this.updateEditStatusView(false);
                        }
                    });
                }
            }).show(getSupportFragmentManager());
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setTvProductName(int i) {
        this.tvProductName.setText(getString(R.string.fq_hj_product_name_count, this.productName, Integer.valueOf(i)));
    }

    private List<HJProductContentEntity> getPreViewList() {
        ArrayList arrayList = new ArrayList();
        for (HJProductContentEntity hJProductContentEntity : this.adapter.getData()) {
            if (hJProductContentEntity.isS3UploadSucBoolean() || hJProductContentEntity.isOnlineTranscodingSucBoolean()) {
                arrayList.add(hJProductContentEntity);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void delUploadTask(HJProductContentEntity hJProductContentEntity) {
        this.uploadAmazonUtils.delTask(hJProductContentEntity.s3TaskId);
        this.orderList.remove(hJProductContentEntity);
        if (this.isModifyMode && !TextUtils.isEmpty(hJProductContentEntity.id)) {
            ProductEntityManage.getInstance().addDeleteId(hJProductContentEntity.id);
        }
    }

    private void initAdapter() {
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.adapter = new HJProductContentAdapter(R.layout.fq_hj_item_grid_product_content);
        ((SimpleItemAnimator) this.recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.recyclerView.addItemDecoration(new MediaGridInset(3, ConvertUtils.dp2px(10.0f), true));
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        if (this.adapter.hasUploadStatus()) {
            SureCancelDialog.newInstance(null, getString(R.string.fq_hj_goOut), getString(R.string.fq_btn_confirm), getString(R.string.fq_btn_cancel), R.color.fq_text_black, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass5 */

                public void onClick(View view) {
                    ProductContentActivity.this.onRelease();
                }
            }, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.shelf.ProductContentActivity.AnonymousClass6 */

                public void onClick(View view) {
                }
            }).show(getSupportFragmentManager());
        } else {
            onRelease();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onRelease() {
        UploadAmazonUtils uploadAmazonUtils2 = this.uploadAmazonUtils;
        if (uploadAmazonUtils2 != null) {
            uploadAmazonUtils2.delAll();
        }
        ((ProductContentPresenter) this.mPresenter).clearCompositeDisposable();
        ProductEntityManage.getInstance().setUploadIds(this.orderList);
        ProductEntityManage.getInstance().saveList(this.orderList);
        setResult(-1);
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 100) {
            Observable.just(ProductEntityManage.getInstance().getUploadList()).flatMap(new Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>>() { // from class: com.slzhibo.library.ui.activity.shelf.ProductContentActivity.8
                public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
                    Iterator<HJProductContentEntity> it2 = list.iterator();
                    while (it2.hasNext()) {
                        HJProductContentEntity next = it2.next();
                        for (HJProductContentEntity hJProductContentEntity : ProductContentActivity.this.allProductContentList) {
                            if (next.cursor_id == hJProductContentEntity.cursor_id) {
                                it2.remove();
                            }
                        }
                    }
                    ProductContentActivity.this.orderList.addAll(0, list);
                    ProductContentActivity.this.allProductContentList.addAll(1, list);
                    return Observable.just(list);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<HJProductContentEntity>>() { // from class: com.slzhibo.library.ui.activity.shelf.ProductContentActivity.7
                public void accept(List<HJProductContentEntity> list) throws Exception {
                    ProductContentActivity productContentActivity = ProductContentActivity.this;
                    productContentActivity.setTvProductName(productContentActivity.allProductContentList.size() - 1);
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        HJProductContentEntity hJProductContentEntity = list.get(i3);
                        hJProductContentEntity.selectStatus = 3;
                        ((ProductContentPresenter) (ProductContentActivity.this).mPresenter).preUpload(hJProductContentEntity);
                    }
                    ProductContentActivity.this.adapter.notifyDataSetChanged();
                    ProductEntityManage.getInstance().clear();
                }
            });
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onProductKeySuccess(HJProductKeyEntity hJProductKeyEntity) {
        this.uploadAmazonUtils.initTransferUtility(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
        SPUtils.getInstance().put(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
        SPUtils.getInstance().put(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onPreUploadSuccess(HJProductContentEntity hJProductContentEntity, File file) {
        hJProductContentEntity.isPreUpLoadSuc = true;
        if (hJProductContentEntity.isFastUpload()) {
            hJProductContentEntity.uploadStatus = 9;
            hJProductContentEntity.hasUploadS3Complete = true;
            hJProductContentEntity.isUploadComplete = true;
            HJProductContentAdapter hJProductContentAdapter = this.adapter;
            hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
        } else if (!hJProductContentEntity.isPreUpLoadPauseBoolean()) {
            hJProductContentEntity.uploadStatus = 6;
            this.uploadAmazonUtils.beginUpload(file, hJProductContentEntity, this.listener);
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onPreUploadFail(HJProductContentEntity hJProductContentEntity) {
        hJProductContentEntity.isPreUpLoadSuc = false;
        hJProductContentEntity.uploadStatus = 5;
        HJProductContentAdapter hJProductContentAdapter = this.adapter;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onLineListSuccess(List<HJProductContentEntity> list, boolean z, boolean z2) {
        this.allProductContentList.addAll(list);
        this.adapter.notifyDataSetChanged();
        setTvProductName(this.allProductContentList.size() - 1);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onLineListFail() {
        this.mSmartRefreshLayout.finishLoadMore();
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onUploadComplete(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.adapter;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    @Override // com.slzhibo.library.ui.view.iview.IProductContentView
    public void onUploadCompleteFail(HJProductContentEntity hJProductContentEntity) {
        HJProductContentAdapter hJProductContentAdapter = this.adapter;
        hJProductContentAdapter.notifyItemChanged(hJProductContentAdapter.getData().indexOf(hJProductContentEntity));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void deleteSingleTask(HJProductContentEntity hJProductContentEntity, int i) {
        delUploadTask(hJProductContentEntity);
        this.adapter.remove(i);
        setTvProductName(this.allProductContentList.size() - 1);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateEditStatusView(boolean z) {
        int i;
        if (z) {
            this.allProductContentList.remove(0);
            this.adapter.setNewData(this.allProductContentList);
            this.adapter.setSelectStatus(2);
            this.adapter.setEdit(true);
            setActivityRightStr(getString(R.string.fq_hj_out_deal));
            i = this.allProductContentList.size();
            this.allSelectRoot.setVisibility(View.VISIBLE);
        } else {
            this.allProductContentList.add(0, new HJProductContentEntity(true));
            this.adapter.setNewData(this.allProductContentList);
            this.adapter.setEdit(false);
            setActivityRightStr(getString(R.string.fq_hj_deal));
            i = this.allProductContentList.size() - 1;
            this.ivAllSelectIcon.setImageResource(R.drawable.fq_hj_icon_manage_frame_gray);
            this.allSelectRoot.setVisibility(View.GONE);
        }
        setTvProductName(i);
        this.selectDelList.clear();
        this.tvDelCount.setText(getString(R.string.fq_hj_del_count, 0));
        this.adapter.notifyDataSetChanged();
    }
}

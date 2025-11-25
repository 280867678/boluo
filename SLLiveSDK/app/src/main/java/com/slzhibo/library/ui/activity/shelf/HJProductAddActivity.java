package com.slzhibo.library.ui.activity.shelf;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
//import com.slzhibo.library.R$array;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import com.slzhibo.library.ui.presenter.HJProductAddPresenter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.iview.IHJProductAddView;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.Matisse;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.ProductEntityManage;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class HJProductAddActivity extends BaseActivity<HJProductAddPresenter> implements IHJProductAddView {
    private CheckBox cbPromotion;
    private CheckBox cbProtocol;
    private CheckBox cbUpShelf;
    private String coverImg;
    private List<String> deleteProductItemIds;
    private EditText etProductDesc;
    private EditText etProductName;
    private EditText etProductPrice;
    private EditText etPromotionPrice;
    private ImageView ivProductCover;
    private MediaStoreCompat mediaStoreCompat;
    private String parentImgPath = "";
    private HJProductEntity productEntity = null;
    private File tempImgFile;
    private TextView tvContentManage;
    private TextView tvContentManageTitle;
    private TextView tvDescNum;
    private TextView tvNameNum;
    private TextView tvPromotionPriceTips;
    private TextView tvPromotionPriceTitle;
    private TextView tvProtocol;
    private TextView tvSubmitModify;
    private List<String> upLoadIds;

    @Override // com.slzhibo.library.ui.view.iview.IHJProductAddView
    public void onSubmitProductFail() {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public HJProductAddPresenter createPresenter() {
        return new HJProductAddPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_hj_activity_product_add;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hj_live_product_manage);
        this.productEntity = (HJProductEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.etProductName = (EditText) findViewById(R.id.et_product_name);
        this.etProductDesc = (EditText) findViewById(R.id.et_product_desc);
        this.etProductPrice = (EditText) findViewById(R.id.et_product_price);
        this.etPromotionPrice = (EditText) findViewById(R.id.et_promotion_price);
        this.tvNameNum = (TextView) findViewById(R.id.tv_name_num);
        this.tvDescNum = (TextView) findViewById(R.id.tv_desc_num);
        this.tvPromotionPriceTitle = (TextView) findViewById(R.id.tv_promotion_price_title);
        this.tvContentManageTitle = (TextView) findViewById(R.id.tv_content_manage_title);
        this.tvContentManage = (TextView) findViewById(R.id.tv_content_manage);
        this.tvSubmitModify = (TextView) findViewById(R.id.tv_submit_modify);
        this.cbPromotion = (CheckBox) findViewById(R.id.cb_promotion);
        this.cbUpShelf = (CheckBox) findViewById(R.id.cb_up_shelf);
        this.cbProtocol = (CheckBox) findViewById(R.id.cb_protocol);
        this.ivProductCover = (ImageView) findViewById(R.id.iv_product_cover);
        this.tvProtocol = (TextView) findViewById(R.id.tv_protocol);
        this.tvPromotionPriceTips = (TextView) findViewById(R.id.tv_promotion_price_tips);
        this.upLoadIds = new ArrayList();
        this.deleteProductItemIds = new ArrayList();
        this.tvProtocol.setText(Html.fromHtml(getString(R.string.fq_hj_product_manage_protocol)));
        this.cbProtocol.setChecked(SysConfigInfoManager.getInstance().isCheckedProductProtocol());
        initFile();
        HJProductEntity hJProductEntity = this.productEntity;
        if (hJProductEntity != null) {
            this.coverImg = hJProductEntity.image;
            boolean isPromotionFlag = hJProductEntity.isPromotionFlag();
            this.etProductName.setText(this.productEntity.name);
            this.etProductDesc.setText(this.productEntity.description);
            this.etProductPrice.setText(AppUtils.formatDisplayPrice(this.productEntity.price, false));
            this.cbPromotion.setChecked(isPromotionFlag);
            this.cbUpShelf.setChecked(this.productEntity.isPutAwayFlag());
            GlideUtils.loadRoundCornersImage(this.mContext, this.ivProductCover, this.productEntity.image, 6, R.drawable.fq_ic_hj_cover_default);
            ((HJProductAddPresenter) this.mPresenter).sendProductItemCountRequest(this.productEntity.id);
            updatePromotionPriceView(isPromotionFlag);
            if (isPromotionFlag) {
                this.etPromotionPrice.setText(AppUtils.formatDisplayPrice(this.productEntity.promotionPrice, false));
            } else {
                this.etPromotionPrice.setText("");
            }
        } else {
            updatePromotionPriceView(false);
            updateContentManageTitle(0);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.cbPromotion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass1 */

            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HJProductAddActivity.this.updatePromotionPriceView(z);
                if (z) {
                    HJProductAddActivity.this.tvSubmitModify.setEnabled(HJProductAddActivity.this.isEnableSubmit() && !TextUtils.isEmpty(HJProductAddActivity.this.etPromotionPrice.getText().toString().trim()));
                    return;
                }
                HJProductAddActivity.this.tvSubmitModify.setEnabled(HJProductAddActivity.this.isEnableSubmit());
            }
        });
        this.cbProtocol.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass2 */

            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SysConfigInfoManager.getInstance().setCheckedProductProtocol(z);
            }
        });
        RxTextView.textChanges(this.etProductName).map(new Function<CharSequence, Integer>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass4 */

            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.toString().trim().length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass3 */

            public void accept(Integer num) {
                int intValue = num.intValue();
                if (num.intValue() <= 0) {
                    intValue = 0;
                }
                TextView textView = HJProductAddActivity.this.tvNameNum;
                textView.setText(intValue + "/" + 20);
            }
        });
        RxTextView.textChanges(this.etProductDesc).map(new Function<CharSequence, Integer>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass6 */

            public Integer apply(CharSequence charSequence) throws Exception {
                return Integer.valueOf(charSequence.toString().trim().length());
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass5 */

            public void accept(Integer num) {
                int intValue = num.intValue();
                if (num.intValue() <= 0) {
                    intValue = 0;
                }
                TextView textView = HJProductAddActivity.this.tvDescNum;
                textView.setText(intValue + "/" + 50);
            }
        });
        this.etProductDesc.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass7 */

            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return keyEvent.getKeyCode() == 66;
            }
        });
        Observable.combineLatest(RxTextView.textChanges(this.etProductName), RxTextView.textChanges(this.etProductDesc), RxTextView.textChanges(this.etProductPrice), RxTextView.textChanges(this.etPromotionPrice), new Function4<CharSequence, CharSequence, CharSequence, CharSequence, Boolean>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass9 */

            public Boolean apply(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
                boolean z = false;
                boolean z2 = !TextUtils.isEmpty(charSequence.toString().trim()) && !TextUtils.isEmpty(charSequence2.toString().trim()) && !TextUtils.isEmpty(charSequence3);
                boolean z3 = !HJProductAddActivity.this.cbPromotion.isChecked() || !TextUtils.isEmpty(charSequence4);
                if (z2 && z3) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Consumer<Boolean>() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass8 */

            public void accept(Boolean bool) throws Exception {
                HJProductAddActivity.this.tvSubmitModify.setEnabled(bool.booleanValue());
            }
        });
        this.ivProductCover.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass10 */

            public void onClick(View view) {
                HJProductAddActivity hJProductAddActivity = HJProductAddActivity.this;
                hJProductAddActivity.showTakePhotoDialog(new UploadImageActionListener(hJProductAddActivity, hJProductAddActivity.mediaStoreCompat));
            }
        });
        this.tvSubmitModify.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass11 */

            public void onClick(View view) {
                if (TextUtils.isEmpty(HJProductAddActivity.this.coverImg)) {
                    HJProductAddActivity.this.showToast(R.string.fq_hj_upload_img_tips);
                } else if (!HJProductAddActivity.this.cbProtocol.isChecked()) {
                    HJProductAddActivity.this.showToast(R.string.fq_hj_product_manage_protocol_tips);
                } else {
                    HJProductEntity addProductEntityParams = HJProductAddActivity.this.getAddProductEntityParams();
                    if (NumberUtils.string2long(addProductEntityParams.promotionPrice) > NumberUtils.string2long(addProductEntityParams.price)) {
                        HJProductAddActivity.this.showToast(R.string.fq_hj_promotion_more_than_price_tips);
                    } else if (HJProductAddActivity.this.productEntity != null) {
                        ((HJProductAddPresenter) ( HJProductAddActivity.this).mPresenter).sendEditProductRequest(HJProductAddActivity.this.getEditProductEntityParams(), HJProductAddActivity.this.upLoadIds, HJProductAddActivity.this.deleteProductItemIds);
                    } else if (HJProductAddActivity.this.upLoadIds == null || HJProductAddActivity.this.upLoadIds.isEmpty()) {
                        HJProductAddActivity.this.showToast(R.string.fq_hj_add_product_content_empty_tips);
                    } else {
                        ((HJProductAddPresenter) ( HJProductAddActivity.this).mPresenter).sendSubmitProductRequest(addProductEntityParams, HJProductAddActivity.this.upLoadIds);
                    }
                }
            }
        });
        this.tvProtocol.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass12 */

            public void onClick(View view) {
                Intent intent = new Intent(( HJProductAddActivity.this).mContext, WebViewActivity.class);
                intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
                intent.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
                intent.putExtra(ConstantUtils.WEB_VIEW_TITLE, HJProductAddActivity.this.getString(R.string.fq_hj_product_manage_protocol_title));
                ( HJProductAddActivity.this).mContext.startActivity(intent);
            }
        });
        this.tvContentManage.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass13 */

            public void onClick(View view) {
                boolean z = HJProductAddActivity.this.productEntity != null;
                String trim = HJProductAddActivity.this.etProductName.getText().toString().trim();
                Intent intent = new Intent(HJProductAddActivity.this, ProductContentActivity.class);
                String str = "";
                if (TextUtils.isEmpty(trim)) {
                    trim = str;
                }
                intent.putExtra("name", trim);
                if (HJProductAddActivity.this.productEntity != null) {
                    str = HJProductAddActivity.this.productEntity.id;
                }
                intent.putExtra("product_id", str);
                intent.putExtra("modify_mode", z);
                HJProductAddActivity.this.startActivityForResult(intent, 16);
            }
        });
    }

    private void updateContentManageTitle(int i) {
        this.tvContentManageTitle.setText(Html.fromHtml(getString(R.string.fq_hj_add_product_content_manage, String.valueOf(i))));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isEnableSubmit() {
        return !TextUtils.isEmpty(this.etProductName.getText().toString().trim()) && !TextUtils.isEmpty(this.etProductDesc.getText().toString().trim()) && !TextUtils.isEmpty(this.etProductPrice.getText().toString().trim());
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void updatePromotionPriceView(boolean z) {
        this.tvPromotionPriceTitle.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_text_black : R.color.fq_text_gray));
        this.etPromotionPrice.setEnabled(z);
        int i = 8;
        this.tvPromotionPriceTips.setVisibility(z ? View.GONE : View.VISIBLE);
        EditText editText = this.etPromotionPrice;
        if (z) {
            i = 0;
        }
        editText.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private HJProductEntity getAddProductEntityParams() {
        HJProductEntity hJProductEntity = new HJProductEntity();
        hJProductEntity.name = this.etProductName.getText().toString().trim();
        hJProductEntity.description = this.etProductDesc.getText().toString().trim();
        hJProductEntity.price = formatPrice(this.etProductPrice.getText().toString().trim());
        String str = "1";
        hJProductEntity.isPromotion = this.cbPromotion.isChecked() ? str : "0";
        hJProductEntity.promotionPrice = formatPrice(this.etPromotionPrice.getText().toString().trim());
        if (!this.cbUpShelf.isChecked()) {
            str = "0";
        }
        hJProductEntity.isPutAway = str;
        hJProductEntity.image = this.coverImg;
        return hJProductEntity;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private HJProductEntity getEditProductEntityParams() {
        HJProductEntity addProductEntityParams = getAddProductEntityParams();
        addProductEntityParams.id = this.productEntity.id;
        return addProductEntityParams;
    }

    private String formatPrice(String str) {
        double d;
        double string2Double = NumberUtils.string2Double(str);
        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
            d = NumberUtils.mul(string2Double, 100.0d);
        } else {
            d = new BigDecimal(Double.toString(NumberUtils.mul(string2Double, 100.0d))).divide(new BigDecimal(10)).doubleValue();
        }
        return String.valueOf(new Double(d).longValue());
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(this.mActivity);
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        this.tempImgFile = new File(this.parentImgPath, "tempProductImg.jpg");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showTakePhotoDialog(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.mContext, arrayList, actionSheetOperateListener);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 16) {
                this.upLoadIds = ProductEntityManage.getInstance().getUploadIds();
                this.deleteProductItemIds = ProductEntityManage.getInstance().getDeleteIds();
                int size = this.upLoadIds.size();
                if (size > 0) {
                    this.tvContentManage.setText(getString(R.string.fq_hj_current_add_count, String.valueOf(size)));
                }
                if (size == 0) {
                    this.tvContentManage.setHint(R.string.fq_hj_add_manage_content);
                    this.tvContentManage.setText("");
                }
            } else if (i == 69) {
                picPress(this.tempImgFile);
            } else if (i == 908) {
                onCameraActivityResult();
            } else if (i == 909) {
                onAlbumActivityResult(intent);
            }
        }
    }

    private String getAuthority() {
        return this.mContext.getPackageName() + ".provider";
    }

    public void onCameraActivityResult() {
        Uri currentPhotoUri = this.mediaStoreCompat.getCurrentPhotoUri();
        if (currentPhotoUri == null) {
            showToast(R.string.fq_pic_take_fail);
        } else {
            picCrop(currentPhotoUri);
        }
    }

    public void onAlbumActivityResult(Intent intent) {
        if (intent != null) {
            if (!isPicUseAge(Matisse.obtainPathResult(intent).get(0))) {
                showToast(R.string.fq_pic_format_error);
                return;
            }
            Uri uri = Matisse.obtainResult(intent).get(0);
            if (uri == null) {
                showToast(R.string.fq_pic_format_error);
            } else {
                picCrop(uri);
            }
        }
    }

    private void picCrop(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.tempImgFile)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.mActivity);
    }

    private boolean isPicUseAge(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    private void picPress(File file) {
        if (file == null || !file.exists()) {
            showToast(R.string.fq_pic_compress_fail);
            return;
        }
        try {
            Luban.Builder with = Luban.with(this);
            with.load(file);
            with.ignoreBy(50);
            with.setTargetDir(this.parentImgPath);
            with.setCompressListener(new OnCompressListener() {
                /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass14 */

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onStart() {
                }

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onSuccess(File file) {
                    GlideUtils.loadRoundCornersImage(( HJProductAddActivity.this).mContext, HJProductAddActivity.this.ivProductCover, file, 6);
                    ((HJProductAddPresenter) ( HJProductAddActivity.this).mPresenter).sendUploadCoverImgRequest(file.getAbsolutePath());
                }

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onError(Throwable th) {
                    HJProductAddActivity.this.showToast(R.string.fq_pic_compress_fail);
                }
            });
            with.launch();
        } catch (Exception e) {
            e.printStackTrace();
            showToast(R.string.fq_pic_compress_fail);
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IHJProductAddView
    public void onSubmitProductSuccess() {
        ProductEntityManage.getInstance().getSaveList().clear();
        showToast(R.string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    @Override // com.slzhibo.library.ui.view.iview.IHJProductAddView
    public void onUploadCoverImgSuccess(UploadFileEntity uploadFileEntity) {
        if (uploadFileEntity == null) {
            showToast(R.string.fq_pic_upload_fail);
        } else {
            this.coverImg = uploadFileEntity.getFilename();
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IHJProductAddView
    public void onUploadCoverImgFail() {
        showToast(R.string.fq_pic_upload_fail);
    }

    @Override // com.slzhibo.library.ui.view.iview.IHJProductAddView
    public void onProductItemCountSuccess(int i) {
        updateContentManageTitle(i);
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        if (isShowBackTipsDialog()) {
            SureCancelDialog.newInstance(null, this.mContext.getString(R.string.fq_hj_product_change_back_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_btn_confirm), R.color.fq_text_black, true, null, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.shelf.HJProductAddActivity.AnonymousClass15 */

                public void onClick(View view) {
                    ProductEntityManage.getInstance().getSaveList().clear();
                    HJProductAddActivity.super.onBackPressed();
                }
            }).show(getSupportFragmentManager());
            return;
        }
        ProductEntityManage.getInstance().getSaveList().clear();
        super.onBackPressed();
    }

    private boolean isShowBackTipsDialog() {
        String trim = this.etProductName.getText().toString().trim();
        String trim2 = this.etProductDesc.getText().toString().trim();
        String trim3 = this.etProductPrice.getText().toString().trim();
        String trim4 = this.etPromotionPrice.getText().toString().trim();
        List<String> list = this.upLoadIds;
        boolean z = list != null && !list.isEmpty();
        if (this.productEntity != null) {
            String str = "1";
            String str2 = this.cbPromotion.isChecked() ? str : "0";
            if (!this.cbUpShelf.isChecked()) {
                str = "0";
            }
            String formatDisplayPrice = AppUtils.formatDisplayPrice(this.productEntity.price, false);
            AppUtils.formatDisplayPrice(this.productEntity.promotionPrice, false);
            return !TextUtils.equals(trim, this.productEntity.name) || !TextUtils.equals(trim2, this.productEntity.description) || !TextUtils.equals(trim3, formatDisplayPrice) || !TextUtils.equals(str2, this.productEntity.isPromotion) || !TextUtils.equals(str, this.productEntity.isPutAway) || !TextUtils.equals(this.coverImg, this.productEntity.image) || z;
        } else return !TextUtils.isEmpty(trim) || !TextUtils.isEmpty(trim2) || !TextUtils.isEmpty(trim3) || !TextUtils.isEmpty(trim4) || this.cbPromotion.isChecked() || this.cbUpShelf.isChecked() || !TextUtils.isEmpty(this.coverImg) || z;
    }

    @Override
    public void onResultError(int i) {
        
    }
}

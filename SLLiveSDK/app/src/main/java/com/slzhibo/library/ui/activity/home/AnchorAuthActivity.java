package com.slzhibo.library.ui.activity.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
//import com.slzhibo.library.R$array;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.interfaces.impl.UploadImageActionListener;
import com.slzhibo.library.ui.presenter.AnchorAuthPresenter;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.iview.IAnchorAuthView;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.ui.view.widget.luban.Luban;
import com.slzhibo.library.ui.view.widget.luban.OnCompressListener;
import com.slzhibo.library.ui.view.widget.matisse.Matisse;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.CaptureStrategy;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.MediaStoreCompat;
import com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.emoji.EmojiParser;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AnchorAuthActivity extends BaseActivity<AnchorAuthPresenter> implements IAnchorAuthView, View.OnClickListener {
    private String countryCode = "86";
    private List<CountryCodeEntity> countryCodeList;
    private EditText etCode;
    private EditText etIdCard;
    private EditText etName;
    private EditText etPhone;
    private FrameLayout flIdCardBack;
    private FrameLayout flIdCardFront;
    private String idCardFront = "";
    private boolean isFront = true;
    private LoadingDialog loadingDialog;
    private ImageView mIdCardBack;
    private ImageView mIdCardFront;
    private MediaStoreCompat mediaStoreCompat;
    private String parentImgPath = "";
    private File tempBackImgFile;
    private File tempFrontImgFile;
    private TextView tvCountryCode;
    private TextView tvSendCode;
    private TextView tvSubmit;
    private File upBackFile;
    private File upFrontFile;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public AnchorAuthPresenter createPresenter() {
        return new AnchorAuthPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_anchor_identy;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_anchor_identy);
        this.mIdCardBack = (ImageView) findViewById(R.id.iv_up_idcrad_back);
        this.mIdCardFront = (ImageView) findViewById(R.id.iv_up_idcrad_front);
        this.etName = (EditText) findViewById(R.id.edit_name);
        this.etIdCard = (EditText) findViewById(R.id.edit_idcard);
        this.etPhone = (EditText) findViewById(R.id.edit_phone);
        this.etCode = (EditText) findViewById(R.id.edit_code);
        this.tvSendCode = (TextView) findViewById(R.id.tv_send_code);
        this.tvSubmit = (TextView) findViewById(R.id.tv_commit_info);
        this.tvCountryCode = (TextView) findViewById(R.id.tv_country_code);
        this.flIdCardFront = (FrameLayout) findViewById(R.id.fl_id_card_front);
        this.flIdCardBack = (FrameLayout) findViewById(R.id.fl_id_card_back);
        initFile();
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext, getString(R.string.hint_text_dialog_loading_data));
        }
        CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R.string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mIdCardFront.setOnClickListener(this);
        this.mIdCardBack.setOnClickListener(this);
        this.tvSendCode.setOnClickListener(this);
        this.flIdCardFront.setOnClickListener(this);
        this.flIdCardBack.setOnClickListener(this);
        RxView.clicks(this.tvSubmit).throttleFirst(3, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() {
            /* class com.slzhibo.library.ui.activity.home.AnchorAuthActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                AnchorAuthActivity.this.commitInfo();
            }
        });
        Observable.combineLatest(RxTextView.textChanges(this.etName), RxTextView.textChanges(this.etIdCard), RxTextView.textChanges(this.etPhone), RxTextView.textChanges(this.etCode), $$Lambda$AnchorAuthActivity$Q59sB15l6fsoPvhj1XiUSSUR5C0.INSTANCE).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Boolean>() {
            /* class com.slzhibo.library.ui.activity.home.AnchorAuthActivity.AnonymousClass2 */

            public void accept(Boolean bool) {
                if (AnchorAuthActivity.this.upFrontFile != null && AnchorAuthActivity.this.upFrontFile.exists() && AnchorAuthActivity.this.upBackFile != null && AnchorAuthActivity.this.upBackFile.exists()) {
                    AnchorAuthActivity.this.tvSubmit.setEnabled(bool.booleanValue());
                }
            }
        });
        RxTextView.textChanges(this.etPhone).map($$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c.INSTANCE).compose(bindToLifecycle()).subscribe(new Observer<Boolean>() {
            /* class com.slzhibo.library.ui.activity.home.AnchorAuthActivity.AnonymousClass3 */

            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Boolean bool) {
                AnchorAuthActivity.this.tvSendCode.setEnabled(bool.booleanValue());
            }
        });
        this.tvCountryCode.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$P1HRoWwxydhiOlRHl9Pzjm8R0 */

            public final void onClick(View view) {
                AnchorAuthActivity.this.lambda$initListener$2$AnchorAuthActivity(view);
            }
        });
    }

    static /* synthetic */ Boolean lambda$initListener$0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
        return Boolean.valueOf(!TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3) && !TextUtils.isEmpty(charSequence4));
    }

    public /* synthetic */ void lambda$initListener$2$AnchorAuthActivity(View view) {
        initTvCountryCodeDrawable(true);
        List<CountryCodeEntity> list = this.countryCodeList;
        if (list == null || list.size() <= 0) {
            ((AnchorAuthPresenter) this.mPresenter).onCountryCode();
        } else {
            showPhoneCountryCodeDialog(this.countryCodeList);
        }
    }

    private void sendPhoneCode() {
        Observable.interval(0, 1, TimeUnit.SECONDS).take(61).map(new Function() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$L6HO0Mt0uVNqPXQTr2rS2nvko */

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) throws Exception {
                return AnchorAuthActivity.this.lambda$sendPhoneCode$3$AnchorAuthActivity((Long) obj);
            }
        }).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$hJca4wNlmy4bCCZQmMYt_Pahrkk */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                AnchorAuthActivity.this.lambda$sendPhoneCode$4$AnchorAuthActivity((Disposable) obj);
            }
        }).compose(bindToLifecycle()).subscribe(new Observer<Long>() {
            /* class com.slzhibo.library.ui.activity.home.AnchorAuthActivity.AnonymousClass4 */

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Long l) {
                AnchorAuthActivity.this.tvSendCode.setText(AnchorAuthActivity.this.getString(R.string.fq_second, String.valueOf(l)));
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                AnchorAuthActivity.this.tvSendCode.setText(R.string.fq_get_code);
                AnchorAuthActivity.this.tvSendCode.setEnabled(true);
            }
        });
    }

    public /* synthetic */ Long lambda$sendPhoneCode$3$AnchorAuthActivity(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    public /* synthetic */ void lambda$sendPhoneCode$4$AnchorAuthActivity(Disposable disposable) throws Exception {
        showToast(R.string.fq_code_send_suc);
        this.tvSendCode.setEnabled(false);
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

    private void picCrop(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.isFront ? this.tempFrontImgFile : this.tempBackImgFile)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.mActivity);
    }

    private void initFile() {
        this.mediaStoreCompat = new MediaStoreCompat(this.mActivity);
        this.mediaStoreCompat.setCaptureStrategy(new CaptureStrategy(true, getAuthority()));
        this.parentImgPath = AppUtils.getUploadPicPath();
        this.tempFrontImgFile = new File(this.parentImgPath, "tempFrontImg.jpg");
        this.tempBackImgFile = new File(this.parentImgPath, "tempBackImg.jpg");
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.iv_up_idcrad_front || id == R.id.fl_id_card_front) {
            this.isFront = true;
            showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
        } else if (id == R.id.iv_up_idcrad_back || id == R.id.fl_id_card_back) {
            this.isFront = false;
            showTakePhotoDialog(new UploadImageActionListener(this, this.mediaStoreCompat));
        } else if (id != R.id.tv_send_code) {
        } else {
            if (TextUtils.isEmpty(this.countryCode)) {
                showToast(R.string.fq_choose_phone_encode);
                return;
            }
            ((AnchorAuthPresenter) this.mPresenter).onSendPhoneCode(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), this.countryCode);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void commitInfo() {
        File file;
        File file2 = this.upFrontFile;
        if (file2 != null && file2.exists() && (file = this.upBackFile) != null && file.exists()) {
            LoadingDialog loadingDialog2 = this.loadingDialog;
            if (loadingDialog2 != null) {
                loadingDialog2.show();
            }
            ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upFrontFile.getAbsolutePath(), true);
        }
    }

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
        if (i2 != -1) {
            return;
        }
        if (i != 69) {
            if (i != 908) {
                if (i == 909 && i2 == -1) {
                    onAlbumActivityResult(intent);
                }
            } else if (i2 == -1) {
                onCameraActivityResult();
            }
        } else if (i2 == -1) {
            picPress(this.isFront ? this.tempFrontImgFile : this.tempBackImgFile, Boolean.valueOf(this.isFront));
        } else if (i2 == 96) {
            showToast(R.string.fq_pic_cut_fail);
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

    private boolean isPicUseAge(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    private void picPress(File file, final Boolean bool) {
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
                /* class com.slzhibo.library.ui.activity.home.AnchorAuthActivity.AnonymousClass5 */

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onStart() {
                }

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onSuccess(File file) {
                    if (bool.booleanValue()) {
                        AnchorAuthActivity.this.upFrontFile = file;
                        AnchorAuthActivity.this.flIdCardFront.setVisibility(View.INVISIBLE);
                        AnchorAuthActivity.this.mIdCardFront.setVisibility(View.VISIBLE);
                        GlideUtils.loadRoundCornersImage((AnchorAuthActivity.this).mContext, AnchorAuthActivity.this.mIdCardFront, AnchorAuthActivity.this.upFrontFile, 6);
                        AnchorAuthActivity.this.setSubmitAble();
                        return;
                    }
                    AnchorAuthActivity.this.upBackFile = file;
                    AnchorAuthActivity.this.flIdCardBack.setVisibility(View.INVISIBLE);
                    AnchorAuthActivity.this.mIdCardBack.setVisibility(View.VISIBLE);
                    GlideUtils.loadRoundCornersImage(( AnchorAuthActivity.this).mContext, AnchorAuthActivity.this.mIdCardBack, AnchorAuthActivity.this.upBackFile, 6);
                    AnchorAuthActivity.this.setSubmitAble();
                }

                @Override // com.slzhibo.library.ui.view.widget.luban.OnCompressListener
                public void onError(Throwable th) {
                    AnchorAuthActivity.this.showToast(R.string.fq_pic_compress_fail);
                }
            });
            with.launch();
        } catch (Exception e) {
            e.printStackTrace();
            showToast(R.string.fq_pic_compress_fail);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSubmitAble() {
        File file;
        File file2;
        String trim = this.etName.getText().toString().trim();
        String trim2 = this.etIdCard.getText().toString().trim();
        String formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        String trim3 = this.etCode.getText().toString().trim();
        String removeAllEmojis = EmojiParser.removeAllEmojis(trim);
        String removeAllEmojis2 = EmojiParser.removeAllEmojis(trim2);
        this.tvSubmit.setEnabled(!TextUtils.isEmpty(removeAllEmojis) && !TextUtils.isEmpty(removeAllEmojis2) && !TextUtils.isEmpty(formatPhoneRemoveSpaces) && !TextUtils.isEmpty(trim3) && (file = this.upFrontFile) != null && file.exists() && (file2 = this.upBackFile) != null && file2.exists());
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
        LogEventUtils.uploadStartRealNameAuthentication("0");
        runOnUiThread(new Runnable() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$WS_UAGXLRfxeSV6vXabQU_dik0 */

            public final void run() {
                AnchorAuthActivity.this.dismissDialog();
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onAuthSuccess() {
        runOnUiThread(new Runnable() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$WS_UAGXLRfxeSV6vXabQU_dik0 */

            public final void run() {
                AnchorAuthActivity.this.dismissDialog();
            }
        });
        LogEventUtils.uploadStartRealNameAuthentication("1");
        showToast(R.string.fq_submit_suc);
        FileUtils.delAllFile(this.parentImgPath);
        Intent intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
        intent.putExtra(ConstantUtils.AUTH_TYPE, 0);
        startActivity(intent);
        finish();
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onUploadSuc(UploadFileEntity uploadFileEntity, boolean z) {
        if (z) {
            this.idCardFront = uploadFileEntity.getFilename();
            ((AnchorAuthPresenter) this.mPresenter).onUpload(this.upBackFile.getAbsolutePath(), false);
            return;
        }
        String trim = this.etName.getText().toString().trim();
        String trim2 = this.etIdCard.getText().toString().trim();
        String formatPhoneRemoveSpaces = StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim());
        String trim3 = this.etCode.getText().toString().trim();
        ((AnchorAuthPresenter) this.mPresenter).onAnchorAuth(EmojiParser.removeAllEmojis(trim), EmojiParser.removeAllEmojis(trim2), formatPhoneRemoveSpaces, trim3, this.idCardFront, uploadFileEntity.getFilename(), this.countryCode);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onUploadFail(boolean z) {
        showToast(R.string.fq_pic_upload_fail);
        dismissDialog();
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onSendPhoneCodeSuccess() {
        sendPhoneCode();
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 1);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onSendPhoneCodeFail() {
        LogEventUtils.uploadGetCodeResult(StringUtils.formatPhoneRemoveSpaces(this.etPhone.getText().toString().trim()), 0);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAnchorAuthView
    public void onCountryPhoneCodeSuccess(List<CountryCodeEntity> list) {
        if (list != null) {
            this.countryCodeList = list;
            showPhoneCountryCodeDialog(list);
        }
    }

    private void initTvCountryCodeDrawable(boolean z) {
        this.tvCountryCode.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(this.mContext, z ? R.drawable.fq_ic_code_arrow_up : R.drawable.fq_ic_code_arrow_down), (Drawable) null);
    }

    private void showPhoneCountryCodeDialog(List<CountryCodeEntity> list) {
        BottomDialogUtils.showPhoneCountryCodeDialog(this.mContext, list, new BottomDialogUtils.CountryCodeListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$s_yWDc_VvQYJlUmmNCCircoEgA */

            @Override // com.slzhibo.library.ui.view.dialog.BottomDialogUtils.CountryCodeListener
            public final void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i) {
                AnchorAuthActivity.this.lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(countryCodeEntity, i);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$AnchorAuthActivity$usaWWIUBFSiFHaQ35s7_8Wp4xr0 */

            public final void onDismiss(DialogInterface dialogInterface) {
                AnchorAuthActivity.this.lambda$showPhoneCountryCodeDialog$6$AnchorAuthActivity(dialogInterface);
            }
        });
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(CountryCodeEntity countryCodeEntity, int i) {
        this.countryCode = countryCodeEntity.countryCode;
        this.tvCountryCode.setText(String.format(getString(R.string.fq_add), countryCodeEntity.countryCode));
    }

    public /* synthetic */ void lambda$showPhoneCountryCodeDialog$6$AnchorAuthActivity(DialogInterface dialogInterface) {
        initTvCountryCodeDrawable(false);
    }

    /* access modifiers changed from: private */
    public void dismissDialog() {
        LoadingDialog loadingDialog2 = this.loadingDialog;
        if (loadingDialog2 != null && loadingDialog2.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }
}

package com.slzhibo.library.utils.live;

import android.content.Context;
import android.text.TextUtils;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.amazonaws.regions.Region;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class UploadAmazonUtils {
    private final Context mContext;
    private final Map<Integer, TransferObserver> observerMap = new HashMap();
    private TransferUtility transferUtility;
    private UpdateKeyListener updateKeyListener;
    private final Map<Integer, HJProductContentEntity> uploadS3Map = new HashMap();

    public interface UpdateKeyListener {
        void updateFail(HJProductContentEntity hJProductContentEntity);
    }

    public UploadAmazonUtils(Context context) {
        this.mContext = context;
    }

    public void beginUpload(File file, HJProductContentEntity hJProductContentEntity, TransferListener transferListener) {
        if (file == null || !file.exists()) {
            hJProductContentEntity.uploadStatus = 8;
            ToastUtils.showShort(this.mContext.getString(R.string.fq_hj_no_file));
            return;
        }
        String string = SPUtils.getInstance().getString(ConstantUtils.S3_KEY_EXPIRE);
        if (System.currentTimeMillis() - Long.valueOf(SPUtils.getInstance().getLong(ConstantUtils.S3_KEY_START_TIME)).longValue() > NumberUtils.string2long(string)) {
            requestKey(file, hJProductContentEntity, transferListener);
        } else {
            transferUtilityUpload(file, hJProductContentEntity, transferListener);
        }
    }

    public void requestKey(final File file, final HJProductContentEntity hJProductContentEntity, final TransferListener transferListener) {
        ApiRetrofit.getInstance().getApiService().productKeyService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJProductKeyEntity>() {
            /* class com.slzhibo.library.utils.live.UploadAmazonUtils.AnonymousClass2 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductKeyEntity>(this.mContext, false) {
            /* class com.slzhibo.library.utils.live.UploadAmazonUtils.AnonymousClass1 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(HJProductKeyEntity hJProductKeyEntity) {
                UploadAmazonUtils.this.initTransferUtility(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
                SPUtils.getInstance().put(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
                SPUtils.getInstance().put(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
                UploadAmazonUtils.this.transferUtilityUpload(file, hJProductContentEntity, transferListener);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                if (UploadAmazonUtils.this.updateKeyListener != null) {
                    UploadAmazonUtils.this.updateKeyListener.updateFail(hJProductContentEntity);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void transferUtilityUpload(File file, HJProductContentEntity hJProductContentEntity, TransferListener transferListener) {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(getFileContentType(file.getName()));
        TransferObserver upload = this.transferUtility.upload(hJProductContentEntity.bucket, hJProductContentEntity.objectKey, file, objectMetadata, CannedAccessControlList.PublicRead);
        hJProductContentEntity.s3TaskId = upload.getId();
        this.uploadS3Map.put(Integer.valueOf(upload.getId()), hJProductContentEntity);
        this.observerMap.put(Integer.valueOf(upload.getId()), upload);
        upload.setTransferListener(transferListener);
    }

    public void setUpdateKeyListener(UpdateKeyListener updateKeyListener2) {
        this.updateKeyListener = updateKeyListener2;
    }

    public HJProductContentEntity getEntityById(int i) {
        return this.uploadS3Map.get(Integer.valueOf(i));
    }

    public void initTransferUtility(String str, String str2, String str3) {
        BasicAWSCredentials basicAWSCredentials = new BasicAWSCredentials(str, str2);
        Region region = Region.getRegion("us-east-1");
        ClientConfiguration clientConfiguration = new ClientConfiguration();
        clientConfiguration.setMaxErrorRetry(3);
        clientConfiguration.setConnectionTimeout(60000);
        clientConfiguration.setSocketTimeout(60000);
        clientConfiguration.setProtocol(Protocol.HTTP);
        clientConfiguration.setMaxConnections(50);
        AmazonS3Client amazonS3Client = new AmazonS3Client(basicAWSCredentials, region, clientConfiguration);
        S3ClientOptions.Builder builder = S3ClientOptions.builder();
        builder.setPathStyleAccess(true);
        S3ClientOptions build = builder.build();
        amazonS3Client.setEndpoint(str3);
        amazonS3Client.setS3ClientOptions(build);
        TransferUtility.Builder builder2 = TransferUtility.builder();
        builder2.context(this.mContext.getApplicationContext());
        builder2.s3Client(amazonS3Client);
        this.transferUtility = builder2.build();
    }

    public String getFileContentType(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith(".jpg")) {
            return "image/jpeg";
        }
        if (str.endsWith(".png")) {
            return "image/png";
        }
        if (str.endsWith(".mp4")) {
            return "video/mp4";
        }
        if (str.endsWith(".3gp")) {
            return "video/3gp";
        }
        if (str.endsWith(".mpg")) {
            return "video/mpeg";
        }
        if (str.endsWith(".avi")) {
            return "video/avi";
        }
        if (str.endsWith(".mov")) {
            return "video/mov";
        }
        if (str.endsWith(".mkv")) {
            return "video/x-matroska";
        }
        return "image/jpeg";
    }

    public void pauseTask(int i) {
        if (i != -1) {
            this.transferUtility.pause(i);
        }
    }

    public void resumeTask(int i, TransferListener transferListener) {
        if (i != -1) {
            this.transferUtility.resume(i);
            this.observerMap.get(Integer.valueOf(i)).setTransferListener(transferListener);
        }
    }

    public void delTask(int i) {
        if (i != -1) {
            this.transferUtility.deleteTransferRecord(i);
            this.observerMap.remove(Integer.valueOf(i));
            this.uploadS3Map.remove(Integer.valueOf(i));
        }
    }

    public void delAll() {
        for (TransferObserver transferObserver : this.observerMap.values()) {
            this.transferUtility.deleteTransferRecord(transferObserver.getId());
        }
        this.observerMap.clear();
        this.uploadS3Map.clear();
    }
}

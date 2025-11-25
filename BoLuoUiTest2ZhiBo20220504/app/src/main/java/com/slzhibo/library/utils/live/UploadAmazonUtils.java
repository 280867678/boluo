package com.slzhibo.library.utils.live;

import android.content.Context;
import android.text.TextUtils;

import com.amazonaws.Protocol;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import com.amazonaws.services.p010s3.AmazonS3Client;
import com.amazonaws.services.p010s3.model.CannedAccessControlList;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import io1.reactivex.Observer;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.schedulers.Schedulers;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.blankj.utilcode.util.ToastUtils;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.p069j.BasicAWSCredentials;
import p067e.p068a.p084r.p085a.p086a.TransferListener;
import p067e.p068a.p084r.p085a.p086a.TransferObserver;
import p067e.p068a.p084r.p085a.p086a.TransferUtility;
import p067e.p068a.p087s.Region;
import p067e.p068a.p089u.p090a.S3ClientOptions;

/* renamed from: e.t.a.i.k0.o */
/* loaded from: classes2.dex */
public class UploadAmazonUtils {

    /* renamed from: a */
    public Context f20248a;

    /* renamed from: b */
    public TransferUtility f20249b;

    /* renamed from: c */
    public Map<Integer, HJProductContentEntity> f20250c = new HashMap();

    /* renamed from: d */
    public Map<Integer, TransferObserver> f20251d = new HashMap();

    /* renamed from: e */
    public AbstractC6034c f20252e;

    /* compiled from: UploadAmazonUtils.java */
    /* renamed from: e.t.a.i.k0.o$a */
    /* loaded from: classes2.dex */
    public class C6032a extends SimpleRxObserver<HJProductKeyEntity> {

        /* renamed from: b */
        public final /* synthetic */ File f20253b;

        /* renamed from: c */
        public final /* synthetic */ HJProductContentEntity f20254c;

        /* renamed from: d */
        public final /* synthetic */ TransferListener f20255d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6032a(Context context, boolean z, File file, HJProductContentEntity hJProductContentEntity, TransferListener fVar) {
            super(context, z);
            this.f20253b = file;
            this.f20254c = hJProductContentEntity;
            this.f20255d = fVar;
        }

        /* renamed from: a */
        public void accept(HJProductKeyEntity hJProductKeyEntity) {
            UploadAmazonUtils.this.m1223a(hJProductKeyEntity.accessKey, hJProductKeyEntity.secretKey, hJProductKeyEntity.endPoint);
            SPUtils.m10252a().m10239b(ConstantUtils.S3_KEY_EXPIRE, hJProductKeyEntity.expiration);
            SPUtils.m10252a().m10240b(ConstantUtils.S3_KEY_START_TIME, System.currentTimeMillis());
            UploadAmazonUtils.this.m1219c(this.f20253b, this.f20254c, this.f20255d);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            if (UploadAmazonUtils.this.f20252e != null) {
                UploadAmazonUtils.this.f20252e.mo1217a(this.f20254c);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* compiled from: UploadAmazonUtils.java */
    /* renamed from: e.t.a.i.k0.o$b */
    /* loaded from: classes2.dex */
    public class C6033b extends ServerResultFunction<HJProductKeyEntity> {
        public C6033b(UploadAmazonUtils oVar) {
        }
    }

    /* compiled from: UploadAmazonUtils.java */
    /* renamed from: e.t.a.i.k0.o$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6034c {
        /* renamed from: a */
        void mo1217a(HJProductContentEntity hJProductContentEntity);
    }

    public UploadAmazonUtils(Context context) {
        this.f20248a = context;
    }

    /* renamed from: b */
    public void m1221b(File file, HJProductContentEntity hJProductContentEntity, TransferListener fVar) {
        ApiRetrofit.getInstance().getApiService().productKeyService(new RequestParams().getDefaultParams()).m484c(new C6033b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C6032a(this.f20248a, false, file, hJProductContentEntity, fVar));
    }

    /* renamed from: c */
    public final void m1219c(File file, HJProductContentEntity hJProductContentEntity, TransferListener fVar) {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(m1224a(file.getName()));
        TransferObserver b = this.f20249b.m10689b(hJProductContentEntity.bucket, hJProductContentEntity.objectKey, file, objectMetadata, CannedAccessControlList.PublicRead);
        hJProductContentEntity.s3TaskId = b.m10726b();
        this.f20250c.put(Integer.valueOf(b.m10726b()), hJProductContentEntity);
        this.f20251d.put(Integer.valueOf(b.m10726b()), b);
        b.m10729a(fVar);
    }

    /* renamed from: a */
    public void m1225a(File file, HJProductContentEntity hJProductContentEntity, TransferListener fVar) {
        if (file == null || !file.exists()) {
            hJProductContentEntity.uploadStatus = 8;
            ToastUtils.m10208a(this.f20248a.getString(R$string.fq_hj_no_file));
            return;
        }
        String c = SPUtils.m10252a().m10237c(ConstantUtils.S3_KEY_EXPIRE);
        if (System.currentTimeMillis() - Long.valueOf(SPUtils.m10252a().m10242b(ConstantUtils.S3_KEY_START_TIME)).longValue() > NumberUtils.string2long(c)) {
            m1221b(file, hJProductContentEntity, fVar);
        } else {
            m1219c(file, hJProductContentEntity, fVar);
        }
    }

    /* renamed from: b */
    public HJProductContentEntity m1222b(int i) {
        return this.f20250c.get(Integer.valueOf(i));
    }

    /* renamed from: c */
    public void m1220c(int i) {
        if (i != -1) {
            this.f20249b.m10687d(i);
        }
    }

    /* renamed from: a */
    public void m1228a(AbstractC6034c cVar) {
        this.f20252e = cVar;
    }

    /* renamed from: a */
    public void m1223a(String str, String str2, String str3) {
        BasicAWSCredentials iVar = new BasicAWSCredentials(str, str2);
        Region c = Region.m10664c("us-east-1");
        ClientConfiguration dVar = new ClientConfiguration();
        dVar.m10996c(3);
        dVar.m11001a(TransferUtilityOptions.MILLIS_IN_MINUTE);
        dVar.m10994d(TransferUtilityOptions.MILLIS_IN_MINUTE);
        dVar.m11000a(Protocol.HTTP);
        dVar.m10998b(50);
        AmazonS3Client amazonS3Client = new AmazonS3Client(iVar, c, dVar);
        S3ClientOptions.C3941b e = S3ClientOptions.m10624e();
        e.m10622a(true);
        S3ClientOptions a = e.m10623a();
        amazonS3Client.mo10629a(str3);
        amazonS3Client.mo10630a(a);
        TransferUtility.C3929b a2 = TransferUtility.m10701a();
        a2.m10684a(this.f20248a.getApplicationContext());
        a2.m10683a(amazonS3Client);
        this.f20249b = a2.m10685a();
    }

    /* renamed from: a */
    public String m1224a(String str) {
        return (!TextUtils.isEmpty(str) && !str.endsWith(".jpg")) ? str.endsWith(".png") ? "image/png" : str.endsWith(PictureFileUtils.POST_VIDEO) ? "video/mp4" : str.endsWith(".3gp") ? "video/3gp" : str.endsWith(".mpg") ? "video/mpeg" : str.endsWith(".avi") ? "video/avi" : str.endsWith(".mov") ? "video/mov" : str.endsWith(".mkv") ? "video/x-matroska" : "image/jpeg" : "image/jpeg";
    }

    /* renamed from: a */
    public void m1229a(int i, TransferListener fVar) {
        if (i != -1) {
            this.f20249b.m10686e(i);
            this.f20251d.get(Integer.valueOf(i)).m10729a(fVar);
        }
    }

    /* renamed from: a */
    public void m1230a(int i) {
        if (i != -1) {
            this.f20249b.m10692b(i);
            this.f20251d.remove(Integer.valueOf(i));
            this.f20250c.remove(Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public void m1231a() {
        for (TransferObserver gVar : this.f20251d.values()) {
            this.f20249b.m10692b(gVar.m10726b());
        }
        this.f20251d.clear();
        this.f20250c.clear();
    }
}

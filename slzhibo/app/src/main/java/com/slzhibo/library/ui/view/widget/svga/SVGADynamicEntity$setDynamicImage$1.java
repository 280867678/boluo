package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import cn.droidlover.xrichtext.BaseImageLoader;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import org.eclipse.jetty.http.HttpMethods;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes11.dex */
final class SVGADynamicEntity$setDynamicImage$1 implements Runnable {
    final /* synthetic */ String $forKey;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ String $url;
    final /* synthetic */ SVGADynamicEntity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SVGADynamicEntity$setDynamicImage$1(SVGADynamicEntity sVGADynamicEntity, String str, Handler handler, String str2) {
        this.this$0 = sVGADynamicEntity;
        this.$url = str;
        this.$handler = handler;
        this.$forKey = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @Override // java.lang.Runnable
    public final void run() {
        URLConnection openConnection = new URL(this.$url).openConnection();
        th = 0;
        if (!(openConnection instanceof HttpURLConnection)) {
            openConnection = th;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        if (httpURLConnection != null) {
            try {
                try {
                    httpURLConnection.setConnectTimeout(BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT);
                    httpURLConnection.setRequestMethod(HttpMethods.GET);
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        final Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                        if (decodeStream != null) {
                            Boolean.valueOf(this.$handler.post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity$setDynamicImage$1$$special$$inlined$let$lambda$2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SVGADynamicEntity$setDynamicImage$1 sVGADynamicEntity$setDynamicImage$1 = this;
                                    sVGADynamicEntity$setDynamicImage$1.this$0.setDynamicImage(decodeStream, sVGADynamicEntity$setDynamicImage$1.$forKey);
                                }
                            }));
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            CloseableKt.closeFinally(inputStream, th);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused2) {
                }
                throw th2;
            }
        }
    }
}

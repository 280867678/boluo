package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qcloud.core.util.IOUtils;
import g.i.b.d;
import g.i.b.g;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: SVGACache.kt */
/* loaded from: classes2.dex */
public final class SVGACache {

    /* renamed from: c  reason: collision with root package name */
    public static final SVGACache f5579c = new SVGACache();

    /* renamed from: a  reason: collision with root package name */
    public static Type f5577a = Type.DEFAULT;

    /* renamed from: b  reason: collision with root package name */
    public static String f5578b = "/";

    /* compiled from: SVGACache.kt */
    /* loaded from: classes2.dex */
    public enum Type {
        DEFAULT,
        FILE
    }

    public final void a(Context context) {
        a(context, Type.DEFAULT);
    }

    public final boolean b() {
        return !d.a((Object) "/", (Object) f5578b);
    }

    public final String c(String str) {
        byte[] digest;
        d.b(str, "str");
        MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
        Charset forName = Charset.forName("UTF-8");
        d.a((Object) forName, "Charset.forName(charsetName)");
        byte[] bytes = str.getBytes(forName);
        d.a((Object) bytes, "(this as java.lang.String).getBytes(charset)");
        instance.update(bytes);
        String str2 = "";
        for (byte b2 : instance.digest()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            g gVar = g.f14597a;
            Object[] objArr = {Byte.valueOf(b2)};
            String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            d.a((Object) format, "java.lang.String.format(format, *args)");
            sb.append(format);
            str2 = sb.toString();
        }
        return str2;
    }

    public final File d(String str) {
        d.b(str, "cacheKey");
        return new File(f5578b + str + ".svga");
    }

    public final boolean e(String str) {
        d.b(str, "cacheKey");
        return (a() ? b(str) : d(str)).exists();
    }

    public final void a(Context context, Type type) {
        d.b(type, "type");
        if (!b() && context != null) {
            StringBuilder sb = new StringBuilder();
            File cacheDir = context.getCacheDir();
            d.a((Object) cacheDir, "context.cacheDir");
            sb.append(cacheDir.getAbsolutePath());
            sb.append("/svga/");
            f5578b = sb.toString();
            File file = new File(f5578b);
            if (!(!file.exists())) {
                file = null;
            }
            if (file != null) {
                file.mkdir();
            }
            f5577a = type;
        }
    }

    public final File b(String str) {
        d.b(str, "cacheKey");
        return new File(f5578b + str + IOUtils.DIR_SEPARATOR_UNIX);
    }

    public final boolean a() {
        return f5577a == Type.DEFAULT;
    }

    public final String a(URL url) {
        d.b(url, "url");
        String url2 = url.toString();
        d.a((Object) url2, "url.toString()");
        return c(url2);
    }

    public final File a(String str) {
        d.b(str, "audio");
        return new File(f5578b + str + ".mp3");
    }
}

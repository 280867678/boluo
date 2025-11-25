package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
//import kotlin.jvm.internal.StringCompanionObject;
//import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SVGACache.kt */
public final class SVGACache {
    public static final SVGACache INSTANCE = new SVGACache();
    private static String cacheDir = "/";
    private static Type type = Type.DEFAULT;

    /* compiled from: SVGACache.kt */
    public enum Type {
        DEFAULT,
        FILE
    }

    private SVGACache() {
    }

    public final void onCreate(Context context) {
        onCreate(context, Type.DEFAULT);
    }

    public final void onCreate(Context context, Type type2) {
        Intrinsics.checkParameterIsNotNull(type2, "type");
        if (!isInitialized() && context != null) {
            StringBuilder sb = new StringBuilder();
            File cacheDir2 = context.getCacheDir();
            Intrinsics.checkExpressionValueIsNotNull(cacheDir2, "context.cacheDir");
            sb.append(cacheDir2.getAbsolutePath());
            sb.append("/svga/");
            cacheDir = sb.toString();
            File file = new File(cacheDir);
            if (!(!file.exists())) {
                file = null;
            }
            if (file != null) {
                file.mkdir();
            }
            type = type2;
        }
    }

    public final boolean isInitialized() {
        return !Intrinsics.areEqual("/", cacheDir);
    }

    public final boolean isDefaultCache() {
        return type == Type.DEFAULT;
    }

    public final boolean isCached(String str) {
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        return (isDefaultCache() ? buildCacheDir(str) : buildSvgaFile(str)).exists();
    }

    public final String buildCacheKey(String str) throws NoSuchAlgorithmException {
        Intrinsics.checkParameterIsNotNull(str, "str");
        MessageDigest instance = MessageDigest.getInstance("MD5");
        Charset forName = StandardCharsets.UTF_8;
        Intrinsics.checkExpressionValueIsNotNull(forName, "Charset.forName(charsetName)");
        byte[] bytes = str.getBytes(forName);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        instance.update(bytes);
        byte[] digest = instance.digest();
        String str2 = "";
        for (byte b2 : digest) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
//            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = {Byte.valueOf(b2)};
            String format = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
            sb.append(format);
            str2 = sb.toString();
        }
        return str2;
    }

    public final String buildCacheKey(URL url) throws NoSuchAlgorithmException {
        Intrinsics.checkParameterIsNotNull(url, "url");
        String url2 = url.toString();
        Intrinsics.checkExpressionValueIsNotNull(url2, "url.toString()");
        return buildCacheKey(url2);
    }

    public final File buildCacheDir(String str) {
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        return new File(cacheDir + str + '/');
    }

    public final File buildSvgaFile(String str) {
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        return new File(cacheDir + str + ".svga");
    }

    public final File buildAudioFile(String str) {
        Intrinsics.checkParameterIsNotNull(str, "audio");
        return new File(cacheDir + str + ".mp3");
    }
}

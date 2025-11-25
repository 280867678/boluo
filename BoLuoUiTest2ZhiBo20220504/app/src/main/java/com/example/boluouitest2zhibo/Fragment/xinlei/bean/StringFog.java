package com.example.boluouitest2zhibo.Fragment.xinlei.bean;



import com.github.megatronking.stringfog.xor.StringFogImpl;

/* loaded from: classes8.dex */
public final class StringFog {
    private static final StringFogImpl IMPL = new StringFogImpl();

    public static String encrypt(String str) {
        return IMPL.encrypt(str, "Txsdf@#$!234Adfs934Cc.23");
    }

    public static String decrypt(String str) {
        return IMPL.decrypt(str, "Txsdf@#$!234Adfs934Cc.23");
    }

    public static boolean overflow(String str) {
        return IMPL.overflow(str, "Txsdf@#$!234Adfs934Cc.23");
    }
}


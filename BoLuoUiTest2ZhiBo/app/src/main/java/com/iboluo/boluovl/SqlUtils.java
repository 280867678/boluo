package com.iboluo.boluovl;

public class SqlUtils {
    static {
        "0123456789ABCDEF".toCharArray();
    }




    /* renamed from: a */
    public static StringBuilder m190a(StringBuilder sb, String str, Property fVar) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(fVar.f21019e);
        sb.append('\"');
        return sb;
    }


}

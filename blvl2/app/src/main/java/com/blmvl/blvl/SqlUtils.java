package com.blmvl.blvl;



import org.greenrobot.greendao.DaoException;


/* renamed from: h.a.b.j.d */
public class SqlUtils {
    static {
        "0123456789ABCDEF".toCharArray();
    }

    /* renamed from: a */
    public static StringBuilder m26424a(StringBuilder sb, String str, Property fVar) {
        if (str != null) {
            sb.append(str);
            sb.append('.');
        }
        sb.append('\"');
        sb.append(fVar.f21003e);
        sb.append('\"');
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m26429b(StringBuilder sb, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m26423a(sb, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m26423a(StringBuilder sb, String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m26425a(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m26426a(StringBuilder sb, String str, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            m26425a(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: b */
    public static StringBuilder m26428b(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m26425a(sb, str, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m26427a(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static StringBuilder m26422a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static String m26418a(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        m26427a(sb, strArr);
        sb.append(") VALUES (");
        m26422a(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: a */
    public static String m26419a(String str, String str2, String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new DaoException("Table alias required");
        }
        StringBuilder sb = new StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        m26426a(sb, str2, strArr);
        sb.append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }

    /* renamed from: a */
    public static String m26420a(String str, String[] strArr) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            m26428b(sb, str2, strArr);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m26421a(String str, String[] strArr, String[] strArr2) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(str2);
        sb.append(" SET ");
        m26429b(sb, strArr);
        sb.append(" WHERE ");
        m26428b(sb, str2, strArr2);
        return sb.toString();
    }
}

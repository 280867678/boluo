package com.blmvl.blvl;



import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;


/* renamed from: h.a.b.k.h */
public interface WhereCondition {

    /* renamed from: h.a.b.k.h$a */
    /* compiled from: WhereCondition */
    public static abstract class AbstractC6266a implements WhereCondition {

        /* renamed from: a */
        public final boolean f21069a = true;

        /* renamed from: b */
        public final Object f21070b;

        /* renamed from: c */
        public final Object[] f21071c = null;

        public AbstractC6266a(Object obj) {
            this.f21070b = obj;
        }

        @Override // p523h.p524a.p529b.p534k.WhereCondition
        /* renamed from: a */
        public void mo41928a(List<Object> list) {
            if (this.f21069a) {
                list.add(this.f21070b);
                return;
            }
            Object[] objArr = this.f21071c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }
    }

    /* renamed from: a */
    void mo41927a(StringBuilder sb, String str);

    /* renamed from: a */
    void mo41928a(List<Object> list);

    /* renamed from: h.a.b.k.h$b */
    /* compiled from: WhereCondition */
    public static class C6267b extends AbstractC6266a {

        /* renamed from: d */
        public final Property f21072d;

        /* renamed from: e */
        public final String f21073e;

        public C6267b(Property fVar, String str, Object obj) {
            super(m26458a(fVar, obj));
            this.f21072d = fVar;
            this.f21073e = str;
        }

        /* renamed from: a */
        public static Object m26458a(Property fVar, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = fVar.f21000b;
                if (cls != Date.class) {
                    if (cls == Boolean.TYPE || cls == Boolean.class) {
                        if (obj instanceof Boolean) {
                            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                        }
                        if (obj instanceof Number) {
                            int intValue = ((Number) obj).intValue();
                            if (!(intValue == 0 || intValue == 1)) {
                                throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if ("TRUE".equalsIgnoreCase(str)) {
                                return 1;
                            }
                            if ("FALSE".equalsIgnoreCase(str)) {
                                return 0;
                            }
                            throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                        }
                    }
                    return obj;
                } else if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                } else {
                    if (obj instanceof Long) {
                        return obj;
                    }
                    throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
                }
            } else {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
        }

        @Override // p523h.p524a.p529b.p534k.WhereCondition
        /* renamed from: a */
        public void mo41927a(StringBuilder sb, String str) {
            SqlUtils.m26424a(sb, str, this.f21072d);
            sb.append(this.f21073e);
        }
    }
}

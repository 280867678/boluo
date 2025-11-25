package com.iboluo.boluovl;


//import org.greenrobot.greendao.DaoException;

import com.google.android.exoplayer2.util.Log;

import java.util.Date;
import java.util.List;

//import p522h.p523a.p528b.p532j.SqlUtils;

/* renamed from: h.a.b.k.h */
/* loaded from: classes2.dex */
public interface WhereCondition {

    /* compiled from: WhereCondition.java */
    /* renamed from: h.a.b.k.h$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6271a implements WhereCondition {

        /* renamed from: b */
        public final Object f21086b;

        /* renamed from: a */
        public final boolean f21085a = true;

        /* renamed from: c */
        public final Object[] f21087c = null;

        public AbstractC6271a(Object obj) {
            this.f21086b = obj;
        }

        @Override // p522h.p523a.p528b.p533k.WhereCondition
        /* renamed from: a */
        public void mo161a(List<Object> list) {
            if (this.f21085a) {
                list.add(this.f21086b);
                return;
            }
            Object[] objArr = this.f21087c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }
    }

    /* renamed from: a */
    void mo159a(StringBuilder sb, String str);

    /* renamed from: a */
    void mo161a(List<Object> list);

    /* compiled from: WhereCondition.java */
    /* renamed from: h.a.b.k.h$b */
    /* loaded from: classes2.dex */
    public static class C6272b extends AbstractC6271a {

        /* renamed from: d */
        public final Property f21088d;

        /* renamed from: e */
        public final String f21089e;

        public C6272b(Property fVar, String str, Object obj) {
            super(m160a(fVar, obj));
            this.f21088d = fVar;
            this.f21089e = str;
        }

        /* renamed from: a */
        public static Object m160a(Property fVar, Object obj) {
            if (obj == null || !obj.getClass().isArray()) {
                Class<?> cls = fVar.f21016b;
                if (cls != Date.class) {
                    if (cls == Boolean.TYPE || cls == Boolean.class) {
                        if (obj instanceof Boolean) {
                            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                        }
                        if (obj instanceof Number) {
                            int intValue = ((Number) obj).intValue();
                            if (!(intValue == 0 || intValue == 1)) {
//                                throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                                Log.e("throw new DaoException","(Illegal boolean value: numbers must be 0 or 1, but was )"+ obj);
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if ("TRUE".equalsIgnoreCase(str)) {
                                return 1;
                            }
                            if ("FALSE".equalsIgnoreCase(str)) {
                                return 0;
                            }
//                            throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                            Log.e("throw new DaoException","(Illegal boolean value: Strings must be \\\"TRUE\\\" or \\\"FALSE\\\" (case insensitive), but was )"+ obj);
                        }
                    }
                    return obj;
                } else if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                } else {
                    if (obj instanceof Long) {
                        return obj;
                    }
//                    throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
                    Log.e("throw new DaoException","(Illegal date value: expected java.util.Date or Long for value )" + obj);
                }
            } else {
//                throw new DaoException("Illegal value: found array, but simple object required");
                Log.e("throw new DaoException","(Illegal value: found array, but simple object required)");
                return null;
            }
            return null;
        }

        @Override // p522h.p523a.p528b.p533k.WhereCondition
        /* renamed from: a */
        public void mo159a(StringBuilder sb, String str) {
            SqlUtils.m190a(sb, str, this.f21088d);
            sb.append(this.f21089e);
        }
    }
}


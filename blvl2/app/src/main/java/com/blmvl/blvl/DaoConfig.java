package com.blmvl.blvl;


import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.identityscope.IdentityScopeType;



/* renamed from: h.a.b.j.a */
public final class DaoConfig implements Cloneable {

    /* renamed from: b */
    public final Database f21012b;

    /* renamed from: c */
    public final String f21013c;

    /* renamed from: d */
    public final Property[] f21014d;

    /* renamed from: e */
    public final String[] f21015e;

    /* renamed from: f */
    public final String[] f21016f;

    /* renamed from: g */
    public final String[] f21017g;

    /* renamed from: h */
    public final Property f21018h;

    /* renamed from: i */
    public final boolean f21019i;

    /* renamed from: j */
    public final TableStatements f21020j;

    /* renamed from: k */
    public IdentityScope<?, ?> f21021k;

    public DaoConfig(Database aVar, Class<? extends AbstractDao<?, ?>> cls) {
        this.f21012b = aVar;
        try {
            Property fVar = null;
            this.f21013c = (String) cls.getField("TABLENAME").get(null);
            Property[] a = m26410a(cls);
            this.f21014d = a;
            this.f21015e = new String[a.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Property fVar2 = null;
            for (int i = 0; i < a.length; i++) {
                Property fVar3 = a[i];
                String str = fVar3.f21003e;
                this.f21015e[i] = str;
                if (fVar3.f21002d) {
                    arrayList.add(str);
                    fVar2 = fVar3;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f21017g = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            this.f21016f = (String[]) arrayList.toArray(new String[arrayList.size()]);
            boolean z = true;
            this.f21018h = this.f21016f.length == 1 ? fVar2 : fVar;
            this.f21020j = new TableStatements(aVar, this.f21013c, this.f21015e, this.f21016f);
            if (this.f21018h != null) {
                Class<?> cls2 = this.f21018h.f21000b;
                if (!cls2.equals(Long.TYPE) && !cls2.equals(Long.class) && !cls2.equals(Integer.TYPE) && !cls2.equals(Integer.class) && !cls2.equals(Short.TYPE) && !cls2.equals(Short.class) && !cls2.equals(Byte.TYPE)) {
                    if (!cls2.equals(Byte.class)) {
                        z = false;
                    }
                }
                this.f21019i = z;
                return;
            }
            this.f21019i = false;
        } catch (Exception e) {
            throw new DaoException("Could not init DAOConfig", e);
        }
    }

    /* renamed from: a */
    public static Property[] m26410a(Class<? extends AbstractDao<?, ?>> cls) throws ClassNotFoundException, IllegalArgumentException, IllegalAccessException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof Property) {
                    arrayList.add((Property) obj);
                }
            }
        }
        Property[] fVarArr = new Property[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Property fVar = (Property) it.next();
            int i = fVar.f20999a;
            if (fVarArr[i] == null) {
                fVarArr[i] = fVar;
            } else {
                throw new DaoException("Duplicate property ordinals");
            }
        }
        return fVarArr;
    }

    @Override // java.lang.Object
    public DaoConfig clone() {
        return new DaoConfig(this);
    }

    /* renamed from: a */
    public IdentityScope<?, ?> mo41859a() {
        return this.f21021k;
    }

    /* renamed from: a */
    public void mo41860a(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.f21021k = null;
        } else if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        } else if (this.f21019i) {
            this.f21021k = new IdentityScopeLong();
        } else {
            this.f21021k = new IdentityScopeObject();
        }
    }

    public DaoConfig(DaoConfig aVar) {
        this.f21012b = aVar.f21012b;
        this.f21013c = aVar.f21013c;
        this.f21014d = aVar.f21014d;
        this.f21015e = aVar.f21015e;
        this.f21016f = aVar.f21016f;
        this.f21017g = aVar.f21017g;
        this.f21018h = aVar.f21018h;
        this.f21020j = aVar.f21020j;
        this.f21019i = aVar.f21019i;
    }
}

package com.blmvl.blvl;



import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;


/* renamed from: h.a.b.k.g */
public class WhereCollector<T> {

    /* renamed from: a */
    public final AbstractDao<T, ?> f21067a;

    /* renamed from: b */
    public final List<WhereCondition> f21068b = new ArrayList();

    public WhereCollector(AbstractDao<T, ?> aVar, String str) {
        this.f21067a = aVar;
    }

    /* renamed from: a */
    public void mo41924a(WhereCondition hVar, WhereCondition... hVarArr) {
        mo41923a(hVar);
        this.f21068b.add(hVar);
        for (WhereCondition hVar2 : hVarArr) {
            mo41923a(hVar2);
            this.f21068b.add(hVar2);
        }
    }

    /* renamed from: a */
    public void mo41923a(WhereCondition hVar) {
        if (hVar instanceof WhereCondition.C6267b) {
            mo41922a(((WhereCondition.C6267b) hVar).f21072d);
        }
    }

    /* renamed from: a */
    public void mo41922a(Property fVar) {
        AbstractDao<T, ?> aVar = this.f21067a;
        if (aVar != null) {
            Property[] d = aVar.mo41811d();
            int length = d.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (fVar == d[i]) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                throw new DaoException("Property '" + fVar.f21001c + "' is not part of " + this.f21067a);
            }
        }
    }

    /* renamed from: a */
    public void mo41925a(StringBuilder sb, String str, List<Object> list) {
        ListIterator<WhereCondition> listIterator = this.f21068b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            WhereCondition next = listIterator.next();
            next.mo41927a(sb, str);
            next.mo41928a(list);
        }
    }

    /* renamed from: a */
    public boolean mo41926a() {
        return this.f21068b.isEmpty();
    }
}

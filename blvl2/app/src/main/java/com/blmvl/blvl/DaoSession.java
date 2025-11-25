package com.blmvl.blvl;





/* renamed from: e.c.a.d.b */
public class DaoSession extends AbstractDaoSession {

    /* renamed from: b */
    public final DaoConfig f12294b;

    /* renamed from: c */
    public final UploadVideoTaskBeanDao f12295c = new UploadVideoTaskBeanDao(this.f12294b, this);

    public DaoSession(Database aVar, IdentityScopeType identityScopeType, Map<Class<? extends AbstractDao<?, ?>>, DaoConfig> map) {
        super(aVar);
        this.f12294b = map.get(UploadVideoTaskBeanDao.class).clone();
        this.f12294b.mo41860a(identityScopeType);
        mo41819a(UploadVideoTaskBean.class, this.f12295c);
    }

    /* renamed from: a */
    public UploadVideoTaskBeanDao mo34435a() {
        return this.f12295c;
    }
}

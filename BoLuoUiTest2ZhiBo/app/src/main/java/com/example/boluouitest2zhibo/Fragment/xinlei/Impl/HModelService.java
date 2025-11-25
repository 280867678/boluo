package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import android.content.Context;
import androidx.annotation.NonNull;

import com.example.boluouitest2zhibo.Fragment.xinlei.service.ModelService;

import com.example.boluouitest2zhibo.Fragment.xinlei.utils.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.ArmsUtils;


/* loaded from: classes10.dex */
public class HModelService implements ModelService {
    protected Context mContext;
    protected IRepositoryManager mRepositoryManager;

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.mContext = context;
    }

    @Override // com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        this.mRepositoryManager = iRepositoryManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> BaseReq<T> convertBaseReq(T t) {
        BaseReq<T> baseReq = new BaseReq<>();
        baseReq.setData(t);
        return baseReq;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> BaseReq<T> convertBaseReq() {
        return new BaseReq<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseReq convertReq() {
        return new BaseReq();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> BaseReq convertReq(T t) {
        BaseReq baseReq = new BaseReq();
        baseReq.setData(t);
        return baseReq;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> T getApi(@NonNull Class<T> cls) {
        if (this.mRepositoryManager == null) {
            this.mRepositoryManager = ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager();
        }
        return (T) this.mRepositoryManager.obtainRetrofitService(cls);
    }
}


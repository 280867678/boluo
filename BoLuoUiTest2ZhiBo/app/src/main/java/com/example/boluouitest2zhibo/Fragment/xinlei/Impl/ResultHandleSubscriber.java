package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import android.annotation.SuppressLint;
import android.content.Context;

import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ThrowableUtils;

import com.example.boluouitest2zhibo.Fragment.xinlei.utils.CheckDomainUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.FileUtil;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ResultCode;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.SetCacheDataManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ShowToast;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* loaded from: classes10.dex */
public abstract class ResultHandleSubscriber<E> implements Observer<BaseRep<E>> {
    public static final String ERROR_CODE_BAD_NET = "1000";
    public static final String ERROR_CODE_DATA_PARSE = "1001";
    protected BaseRep<E> mBaseResponse;
    private Context mContext;
    private ResponseErrorListener mErrorHandler = new ResponseErrorListenerImpl();

    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    public void onDataHandler(E e) {
    }

    public void onErrorHandlerCodeMsg(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onNextPage(boolean z) {
    }

    protected void onPageHandler(int i) {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
    }

    public abstract void onSuccessHandler(E e) throws Exception;

    public void onSuccessMsg(String str) {
    }

//    @Override // io.reactivex.Observer
//    public /* bridge */ /* synthetic */ void onNext(Object obj) {
//        onNext((BaseRep) ((BaseRep) obj));
//    }

    public ResultHandleSubscriber() {
    }

    public ResultHandleSubscriber(Context context) {
        this.mContext = context;
    }

    @SuppressLint("TimberArgCount")
    public void onNext(BaseRep<E> baseRep) {
        try {
            this.mBaseResponse = baseRep;
            Timber.Tree tag = Timber.tag("TTT");
            tag.i("handler data :" + baseRep, new Object[0]);
            E data = baseRep.getData();
            if (baseRep.isSuccess()) {
                E checkDataIsNull = checkDataIsNull(data);
                onNextPage(baseRep.hasNextPage());
                onSuccessHandler(checkDataIsNull);
                onPageHandler(baseRep.getCurrentPage());
                onSuccessMsg(baseRep.getDescription());
            } else {
                onErrorHandlerCode(baseRep.getCode());
                if (data != null) {
                    onDataHandler(data);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            FileUtil.textToRequestFile(ThrowableUtils.getFullStackTrace(th) + "\n\n");
            onErrorHandlerCode(th.getMessage() + " 错误码：" + ERROR_CODE_DATA_PARSE);
        }
    }

    public Class<E> getGenericClass() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }
        return (Class<E>) new Object().getClass();
    }

    public E checkDataIsNull(E e) {
        if (e != null) {
            return e;
        }
        Class<E> genericClass = getGenericClass();
        if (genericClass == String.class) {
            return null;
        }
        if (genericClass == Integer.class) {
            return (E) new Integer(0);
        }
        if (genericClass == Double.class) {
            return (E) new Double(0.0d);
        }
        if (genericClass == Float.class) {
            return (E) new Float(0.0f);
        }
        if (genericClass == Long.class) {
            return (E) new Long(0L);
        }
        if (genericClass == Boolean.class) {
            return (E) new Boolean(false);
        }
        if (genericClass == List.class || genericClass == ArrayList.class) {
            return (E) new ArrayList();
        }
        return genericClass == Object.class ? (E) new Object() : e;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        th.printStackTrace();
        String message = th.getMessage();
        Timber.tag("onError").w(message, new Object[0]);
        if (!StringUtils.isNotEmpty(message) || (!message.contains("1301") && !message.contains("1302") && !message.contains("1303") && !message.contains("1304"))) {
            onErrorHandlerCode(ERROR_CODE_BAD_NET);
            if (NetworkUtils.isConnected()) {
                CheckDomainUtils.replaceApiDomain();
            }
        } else {
            onErrorHandlerCode(message);
        }
        onComplete();
    }

    public void onErrorHandlerCode(String str) {
        if (str.contains(ResultCode.SET_PAY_PASS_WORD)) {
            SetCacheDataManager.INSTANCE.clearSetPassword();
        }
        if (str.equals("1301") || str.contains("1302") || str.contains("1303") || str.contains("1304")) {
            onErrorHandlerMsg("");
        } else if (str.equals(ERROR_CODE_BAD_NET)) {
            onErrorHandlerMsg("网络连接错误");
        } else if (str.equals(ERROR_CODE_DATA_PARSE)) {
            onErrorHandlerMsg("数据解析错误");
        } else if (!str.equals(ResultCode.CHANNEL_TOKEN_NO_EXIST)) {
            if (this.mBaseResponse == null) {
                onErrorHandlerMsg(str);
            } else {
                onErrorHandlerMsg(this.mBaseResponse.getDescription() + "错误码：" + str);
            }
        }
        BaseRep<E> baseRep = this.mBaseResponse;
        if (baseRep != null && StringUtils.isNotEmpty(baseRep.getDescription())) {
            onErrorHandlerCodeMsg(str, this.mBaseResponse.getDescription());
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        if (!StringUtils.isEmpty(str) && !str.contains("0212") && !str.contains("0207") && !str.contains(ResultCode.TOURIST_LOGIN_TOKEN_SIGNIN) && !str.contains(ResultCode.TOKEN_ERROR) && !str.contains(ResultCode.VOD_VIDEO_NO_WATCH) && !str.contains(ResultCode.CHANNEL_TOKEN_VALID) && !str.contains(ResultCode.SEARCH_GUID_EMPTY)) {
            ShowToast.showShort(str);
        }
    }
}


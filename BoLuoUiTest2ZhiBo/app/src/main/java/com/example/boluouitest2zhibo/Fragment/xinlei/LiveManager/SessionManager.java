package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;



import android.app.Application;
import androidx.annotation.NonNull;

import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ISessionBrand;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ISessionNotice;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ISessionSysConfig;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ISessionToken;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ISessionUser;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class SessionManager implements ISessionUser, ISessionToken, ISessionSysConfig, ISessionBrand, ISessionNotice {
    protected static WeakReference<SessionManager> managerWeakReference;
    protected static SessionConfig sConfig;
    protected final List<SessionStateChangedListener> mSessionStateChangedListeners = new ArrayList();
    private boolean isSystemStartup = false;

    public void clear() {
    }

    /* loaded from: classes10.dex */
    public static class Builder {
        private final SessionConfig mConfig = new SessionConfig();

        public Builder name(String str) {
            this.mConfig.setConfigName(str);
            return this;
        }

        public Builder withContext(Application application) {
            this.mConfig.setApplication(application);
            return this;
        }

        public SessionConfig build() {
            return this.mConfig;
        }
    }

    public static SessionManager getDefault() {
        if (sConfig != null) {
            WeakReference<SessionManager> weakReference = managerWeakReference;
            if (weakReference == null || weakReference.get() == null) {
                synchronized (SessionManager.class) {
                    if (managerWeakReference == null || managerWeakReference.get() == null) {
                        managerWeakReference = new WeakReference<>(new MMKVSessionManager(sConfig));
                    }
                }
            }
            return managerWeakReference.get();
        }
        throw new NullPointerException("请初始化Session配置");
    }

    public static void init(SessionConfig sessionConfig) {
        if (sConfig != null) {
            sConfig = null;
            System.gc();
        }
        sConfig = sessionConfig;
    }

    public void addSessionStateChangedListener(@NonNull SessionStateChangedListener sessionStateChangedListener) {
        this.mSessionStateChangedListeners.add(sessionStateChangedListener);
    }

    public void removeSessionStateChangedListener(@NonNull SessionStateChangedListener sessionStateChangedListener) {
        this.mSessionStateChangedListeners.remove(sessionStateChangedListener);
    }

    protected void notifyUserInfoChanged() {
        for (SessionStateChangedListener sessionStateChangedListener : this.mSessionStateChangedListeners) {
            sessionStateChangedListener.onUserInfoChanged(this);
        }
    }

    protected void notifyTokenChanged() {
        for (SessionStateChangedListener sessionStateChangedListener : this.mSessionStateChangedListeners) {
            sessionStateChangedListener.onTokenInfoChanged(this);
        }
    }

    public boolean isSystemStartup() {
        return this.isSystemStartup;
    }

    public void systemStartupFinish() {
        this.isSystemStartup = true;
    }
}


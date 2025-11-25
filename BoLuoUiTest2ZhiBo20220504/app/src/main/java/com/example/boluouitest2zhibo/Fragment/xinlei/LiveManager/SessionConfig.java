package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;



import android.app.Application;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class SessionConfig {
    private String configName;
    private WeakReference<Application> mApplication;

    public String getConfigName() {
        return this.configName;
    }

    public void setConfigName(String str) {
        this.configName = str;
    }

    @Nullable
    public Application getApplication() {
        WeakReference<Application> weakReference = this.mApplication;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setApplication(Application application) {
        this.mApplication = new WeakReference<>(application);
    }
}


package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import com.blankj.utilcode.util.ReflectUtils;

import timber.log.Timber;

/* loaded from: classes10.dex */
public class RunEnv {
    public static final String RUN_ENV_HLW = "hlw";
    public static final String RUN_ENV_HLW2 = "hlw2";
    public static final String RUN_ENV_KB = "kb";
    public static final String RUN_ENV_MD = "md";
    public static final String RUN_ENV_PAOMINA = "paomian";
    public static final String RUN_ENV_YT = "yt";
    private static RunEnv runEnv;
    private boolean isOpenLog = false;

    public boolean isHlw2() {
        return true;
    }

    public boolean isKb() {
        return false;
    }

    public boolean isMd() {
        return false;
    }

    public boolean isYt() {
        return false;
    }

    public static RunEnv getInstance() {
        if (runEnv == null) {
            runEnv = new RunEnv();
        }
        return runEnv;
    }

    public boolean isHlw() {
        return isHlw2() || isMd() || isYt() || isKb();
    }

    public <T> T fetchMultiBrandCtl(String str) {
        try {
            return (T) ReflectUtils.reflect(str + ".mvp.model.api.HMultiBrandCtl").newInstance().get();
        } catch (Exception unused) {
            return (T) ReflectUtils.reflect(str + ".mvp.model.api.MultiBrandCtl").newInstance().get();
        }
    }

    public boolean isOpenLog() {
        return this.isOpenLog;
    }

    public void setOpenLog(boolean z) {
        this.isOpenLog = z;
    }

    public void openLog() {
        if (!this.isOpenLog) {
            Timber.plant(new Timber.DebugTree());
            this.isOpenLog = true;
        }
    }
}


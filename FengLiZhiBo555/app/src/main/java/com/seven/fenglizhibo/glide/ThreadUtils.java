package com.seven.fenglizhibo.glide;


import android.os.Handler;
import android.os.Looper;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ThreadUtils {

    private static Handler sHandler = new Handler(Looper.getMainLooper());
    private static Executor sExecutor = Executors.newSingleThreadExecutor();
    public static void runOnSubThread(Runnable runnable){
        sExecutor.execute(runnable);
    }
    public static void runOnUIThread(Runnable runnable){
        sHandler.post(runnable);
    }




    public static void runOnUI(Runnable runnable){
        sHandler.post(runnable);
    }


    ///////////////////////////////////////////////////////////////////////////////////////////////////////

    /**
     * 在子线程运行方法
     * @param runnable
     */
    public static void runOnBackThread(Runnable runnable){
        //new Thread(runnable).start();
        //线程池管理子线程
        //ThreadPoolManager.getInstance().createThreadPool().execute(runnable);
    }

    /**
     * 在主线程运行方法
     * @param runnable
     */
    public static void runOnUiThread(Runnable runnable){
        //ThreadManager.getMainHandler().post(runnable);
    }


}


package com.blmvl.blvl.bean.slbean.utils;

import android.app.Application;

import java.lang.reflect.InvocationTargetException;

public class Utils {
    /* renamed from: c */
    public static Application f327c;
    /* renamed from: a */
//    public static final C0585a f325a = new C0585a();
    /* renamed from: c */
    public static Application m21318c() {
        Application application = f327c;
        if (application != null) {
            return application;
        }
        Application d = m21317d();
//        m21324a(d);
        return d;
    }



    /* renamed from: d */
    public static Application m21317d() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke != null) {
                return (Application) invoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }



//    /* renamed from: a */
//    public static void m21324a(Application application) {
//        if (f327c == null) {
//            if (application == null) {
//                f327c = m21317d();
//            } else {
//                f327c = application;
//            }
//            f327c.registerActivityLifecycleCallbacks(f325a);
//        } else if (application != null && application.getClass() != f327c.getClass()) {
//            f327c.unregisterActivityLifecycleCallbacks(f325a);
//            f325a.f328b.clear();
//            f327c = application;
//            f327c.registerActivityLifecycleCallbacks(f325a);
//        }
//    }











}

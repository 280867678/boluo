package com.slzhibo.library.utils;

//package p067e.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
//import android.support.p004v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: e.t.a.i.a0 */
/* loaded from: classes2.dex */
public class SoftKeyboardUtils {

    /* compiled from: SoftKeyboardUtils.java */
    /* renamed from: e.t.a.i.a0$a */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5964a implements View.OnTouchListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f20026b;

        public View$OnTouchListenerC5964a(Activity activity) {
            this.f20026b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SoftKeyboardUtils.this.m1632a(this.f20026b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* renamed from: e.t.a.i.a0$b */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5965b implements View.OnTouchListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f20028b;

        public View$OnTouchListenerC5965b(Activity activity) {
            this.f20028b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SoftKeyboardUtils.this.m1632a(this.f20028b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* renamed from: e.t.a.i.a0$c */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5966c implements View.OnTouchListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f20030b;

        public View$OnTouchListenerC5966c(Activity activity) {
            this.f20030b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SoftKeyboardUtils.this.m1632a(this.f20030b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* renamed from: e.t.a.i.a0$d */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5967d implements View.OnTouchListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f20032b;

        public View$OnTouchListenerC5967d(Activity activity) {
            this.f20032b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SoftKeyboardUtils.this.m1632a(this.f20032b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* renamed from: e.t.a.i.a0$e */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC5968e implements View.OnTouchListener {

        /* renamed from: b */
        public final /* synthetic */ Activity f20034b;

        public View$OnTouchListenerC5968e(Activity activity) {
            this.f20034b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            SoftKeyboardUtils.this.m1632a(this.f20034b, motionEvent);
            return false;
        }
    }

    @SuppressLint("ResourceType")
    public SoftKeyboardUtils(Activity activity, ViewGroup viewGroup) {
        viewGroup = viewGroup == null ? (ViewGroup) activity.findViewById(16908290) : viewGroup;
        m1628a(viewGroup, activity);
        viewGroup.setOnTouchListener(new View$OnTouchListenerC5964a(activity));
    }

    /* renamed from: a */
    public static void m1634a(Activity activity) {
        View currentFocus;
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            ((InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    /* renamed from: b */
    public static void m1627b(Activity activity) {
        new SoftKeyboardUtils(activity, null);
    }

    /* renamed from: a */
    public static void m1630a(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    /* renamed from: a */
    public static void m1631a(Dialog dialog) {
        View currentFocus;
        if (dialog != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            ((InputMethodManager) dialog.getContext().getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    /* renamed from: a */
    public final void m1628a(ViewGroup viewGroup, Activity activity) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ScrollView) {
                    ((ScrollView) childAt).setOnTouchListener(new View$OnTouchListenerC5965b(activity));
                } else if (childAt instanceof AbsListView) {
                    ((AbsListView) childAt).setOnTouchListener(new View$OnTouchListenerC5966c(activity));
                } else if (childAt instanceof RecyclerView) {
                    ((RecyclerView) childAt).setOnTouchListener(new View$OnTouchListenerC5967d(activity));
                } else if (childAt instanceof ViewGroup) {
                    m1628a((ViewGroup) childAt, activity);
                }
                if (childAt.isClickable() && (childAt instanceof TextView) && !(childAt instanceof EditText)) {
                    childAt.setOnTouchListener(new View$OnTouchListenerC5968e(activity));
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m1632a(Activity activity, MotionEvent motionEvent) {
        View currentFocus;
        if (motionEvent.getAction() != 0 || (currentFocus = activity.getCurrentFocus()) == null || !m1629a(currentFocus, motionEvent)) {
            return false;
        }
        m1633a(activity, currentFocus.getWindowToken());
        return false;
    }

    /* renamed from: a */
    public final boolean m1629a(View view, MotionEvent motionEvent) {
        if (!(view instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        view.getHitRect(rect);
        return !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    /* renamed from: a */
    public final void m1633a(Activity activity, IBinder iBinder) {
        if (iBinder != null) {
            ((InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(iBinder, 2);
        }
    }
}


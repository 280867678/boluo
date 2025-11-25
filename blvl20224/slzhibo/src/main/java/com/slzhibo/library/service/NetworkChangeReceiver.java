package com.slzhibo.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import e.t.a.i.s;

/* loaded from: classes2.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public a f3116a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f3117b = 100;

    /* loaded from: classes.dex */
    public interface a {
        void h(int i2);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f3116a = aVar;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int b2;
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") && this.f3117b != (b2 = s.b())) {
            this.f3117b = b2;
            a aVar = this.f3116a;
            if (aVar != null) {
                aVar.h(b2);
            }
        }
    }
}

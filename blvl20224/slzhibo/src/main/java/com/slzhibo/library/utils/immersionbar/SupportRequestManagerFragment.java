package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import e.t.a.i.j0.h;

/* loaded from: classes2.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public h f5860b;

    public ImmersionBar a(Object obj) {
        if (this.f5860b == null) {
            this.f5860b = new h(obj);
        }
        return this.f5860b.a();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        h hVar = this.f5860b;
        if (hVar != null) {
            hVar.b(getResources().getConfiguration());
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h hVar = this.f5860b;
        if (hVar != null) {
            hVar.c(configuration);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h hVar = this.f5860b;
        if (hVar != null) {
            hVar.b();
            this.f5860b = null;
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        h hVar = this.f5860b;
        if (hVar != null) {
            hVar.c();
        }
    }

    public ImmersionBar a(Activity activity, Dialog dialog) {
        if (this.f5860b == null) {
            this.f5860b = new h(activity, dialog);
        }
        return this.f5860b.a();
    }
}

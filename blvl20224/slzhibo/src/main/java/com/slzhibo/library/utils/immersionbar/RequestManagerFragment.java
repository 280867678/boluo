package com.slzhibo.library.utils.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import e.t.a.i.j0.h;

/* loaded from: classes2.dex */
public final class RequestManagerFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public h f5859b;

    public ImmersionBar a(Object obj) {
        if (this.f5859b == null) {
            this.f5859b = new h(obj);
        }
        return this.f5859b.a();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        h hVar = this.f5859b;
        if (hVar != null) {
            hVar.b(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h hVar = this.f5859b;
        if (hVar != null) {
            hVar.c(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h hVar = this.f5859b;
        if (hVar != null) {
            hVar.b();
            this.f5859b = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        h hVar = this.f5859b;
        if (hVar != null) {
            hVar.c();
        }
    }

    public ImmersionBar a(Activity activity, Dialog dialog) {
        if (this.f5859b == null) {
            this.f5859b = new h(activity, dialog);
        }
        return this.f5859b.a();
    }
}

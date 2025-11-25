package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.Log;
import e.t.a.i.l0.d.b;
import e.t.a.i.l0.d.e;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes2.dex */
public class InvisibleFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public e f5863b;

    /* renamed from: c  reason: collision with root package name */
    public b f5864c;

    public void a(e eVar, Set<String> set, b bVar) {
        this.f5863b = eVar;
        this.f5864c = bVar;
        requestPermissions((String[]) set.toArray(new String[0]), 1);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 2 && q()) {
            this.f5864c.a(new ArrayList(this.f5863b.m));
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        if (q() && (dialog = this.f5863b.f14027c) != null && dialog.isShowing()) {
            this.f5863b.f14027c.dismiss();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i2 == 1) {
            a(strArr, iArr);
        } else if (i2 == 2) {
            r();
        }
    }

    public final boolean q() {
        if (this.f5863b != null && this.f5864c != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }

    public final void r() {
        if (!q()) {
            return;
        }
        if (e.t.a.i.l0.b.a(getContext(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            this.f5863b.f14033i.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f5863b.j.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f5863b.k.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f5864c.a();
            return;
        }
        boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
        e eVar = this.f5863b;
        boolean z = false;
        if (!(eVar.o == null && eVar.p == null) && shouldShowRequestPermissionRationale) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            e eVar2 = this.f5863b;
            e.t.a.i.l0.c.b bVar = eVar2.p;
            if (bVar != null) {
                bVar.a(this.f5864c.b(), arrayList, false);
            } else {
                eVar2.o.a(this.f5864c.b(), arrayList);
            }
        } else if (this.f5863b.q == null || shouldShowRequestPermissionRationale) {
            z = true;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            this.f5863b.q.a(this.f5864c.c(), arrayList2);
        }
        if (z || !this.f5863b.f14032h) {
            this.f5864c.a();
        }
    }

    public void a(e eVar, b bVar) {
        this.f5863b = eVar;
        this.f5864c = bVar;
        requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 2);
    }

    public final void a(@NonNull String[] strArr, @NonNull int[] iArr) {
        if (q()) {
            this.f5863b.f14033i.clear();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                String str = strArr[i2];
                if (iArr[i2] == 0) {
                    this.f5863b.f14033i.add(str);
                    this.f5863b.j.remove(str);
                    this.f5863b.k.remove(str);
                } else if (shouldShowRequestPermissionRationale(str)) {
                    arrayList.add(strArr[i2]);
                    this.f5863b.j.add(str);
                } else {
                    arrayList2.add(strArr[i2]);
                    this.f5863b.k.add(str);
                    this.f5863b.j.remove(str);
                }
            }
            ArrayList<String> arrayList3 = new ArrayList();
            arrayList3.addAll(this.f5863b.j);
            arrayList3.addAll(this.f5863b.k);
            for (String str2 : arrayList3) {
                if (e.t.a.i.l0.b.a(getContext(), str2)) {
                    this.f5863b.j.remove(str2);
                    this.f5863b.f14033i.add(str2);
                }
            }
            boolean z = true;
            if (this.f5863b.f14033i.size() == this.f5863b.f14028d.size()) {
                this.f5864c.a();
                return;
            }
            e eVar = this.f5863b;
            if (!(eVar.o == null && eVar.p == null) && !arrayList.isEmpty()) {
                e eVar2 = this.f5863b;
                e.t.a.i.l0.c.b bVar = eVar2.p;
                if (bVar != null) {
                    bVar.a(this.f5864c.b(), new ArrayList(this.f5863b.j), false);
                } else {
                    eVar2.o.a(this.f5864c.b(), new ArrayList(this.f5863b.j));
                }
                this.f5863b.l.addAll(arrayList2);
            } else {
                if (this.f5863b.q != null && (!arrayList2.isEmpty() || !this.f5863b.l.isEmpty())) {
                    this.f5863b.l.clear();
                    this.f5863b.q.a(this.f5864c.c(), new ArrayList(this.f5863b.k));
                }
                if (!z || !this.f5863b.f14032h) {
                    this.f5864c.a();
                }
                this.f5863b.f14032h = false;
            }
            z = false;
            if (!z) {
            }
            this.f5864c.a();
            this.f5863b.f14032h = false;
        }
    }
}

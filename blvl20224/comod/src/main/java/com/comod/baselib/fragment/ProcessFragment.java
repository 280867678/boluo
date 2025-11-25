package com.comod.baselib.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import com.comod.baselib.R$string;
import e.f.a.c.a;
import e.f.a.d.m0;

/* loaded from: classes.dex */
public class ProcessFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public Context f946b;

    /* renamed from: c  reason: collision with root package name */
    public Runnable f947c;

    /* renamed from: d  reason: collision with root package name */
    public a f948d;

    public final boolean a(String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(this.f946b, str) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        try {
            if (this.f948d != null) {
                if (i3 == -1) {
                    this.f948d.a(intent);
                } else {
                    this.f948d.a();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f946b = getActivity();
    }

    @Override // android.support.v4.app.Fragment
    public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            if (a(strArr, iArr) && this.f947c != null) {
                this.f947c.run();
            }
            this.f947c = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final boolean a(String[] strArr, int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] != 0) {
                a(strArr[i2]);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(String str) {
        char c2;
        switch (str.hashCode()) {
            case -406040016:
                if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -63024214:
                if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -5573545:
                if (str.equals("android.permission.READ_PHONE_STATE")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 463403621:
                if (str.equals("android.permission.CAMERA")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1365911975:
                if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1831139720:
                if (str.equals("android.permission.RECORD_AUDIO")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1) {
            m0.a(this.f946b, R$string.permission_storage_refused);
        } else if (c2 == 2) {
            m0.a(this.f946b, R$string.permission_camera_refused);
        } else if (c2 == 3) {
            m0.a(this.f946b, R$string.permission_record_audio_refused);
        } else if (c2 == 4) {
            m0.a(this.f946b, R$string.permission_location_refused);
        } else if (c2 == 5) {
            m0.a(this.f946b, R$string.permission_read_phone_state_refused);
        }
    }

    public void a(String[] strArr, Runnable runnable) {
        if (runnable != null) {
            try {
                if (a(strArr)) {
                    runnable.run();
                } else {
                    this.f947c = runnable;
                    requestPermissions(strArr, 0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}

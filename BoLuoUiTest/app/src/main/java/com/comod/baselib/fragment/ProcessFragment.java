package com.comod.baselib.fragment;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.blmvl.blvl.R;
import com.blmvl.blvl.util.ToastUtil;

//import p068e.p131f.p132a.p136d.ToastUtil;


public class ProcessFragment extends Fragment {

    /* renamed from: b */
    public Context f1522b;

    /* renamed from: c */
    public Runnable f1523c;

    /* renamed from: d */
    public ActivityResultCallback f1524d;

    /* renamed from: a */
    public final boolean mo15013a(String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(this.f1522b, str) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        try {
            if (this.f1524d == null) {
                return;
            }
            if (i2 == -1) {
                this.f1524d.onActivityResult(intent);
            } else {
                this.f1524d.wait();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f1522b = getActivity();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        try {
            if (mo15014a(strArr, iArr) && this.f1523c != null) {
                this.f1523c.run();
            }
            this.f1523c = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final boolean mo15014a(String[] strArr, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] != 0) {
                mo15011a(strArr[i]);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final void mo15011a(String str) {
        char c;
        switch (str.hashCode()) {
            case -406040016:
                if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -63024214:
                if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -5573545:
                if (str.equals("android.permission.READ_PHONE_STATE")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 463403621:
                if (str.equals("android.permission.CAMERA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1365911975:
                if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1831139720:
                if (str.equals("android.permission.RECORD_AUDIO")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1) {
            ToastUtil.m9106a(this.f1522b, R.string.permission_storage_refused);
        } else if (c == 2) {
            ToastUtil.m9106a(this.f1522b, R.string.permission_camera_refused);
        } else if (c == 3) {
            ToastUtil.m9106a(this.f1522b, R.string.permission_record_audio_refused);
        } else if (c == 4) {
            ToastUtil.m9106a(this.f1522b, R.string.permission_location_refused);
        } else if (c == 5) {
            ToastUtil.m9106a(this.f1522b, R.string.permission_read_phone_state_refused);
        }
    }

    /* renamed from: a */
    public void mo15012a(String[] strArr, Runnable runnable) {
        if (runnable != null) {
            try {
                if (mo15013a(strArr)) {
                    runnable.run();
                    return;
                }
                this.f1523c = runnable;
                requestPermissions(strArr, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
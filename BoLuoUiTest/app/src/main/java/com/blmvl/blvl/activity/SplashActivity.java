package com.blmvl.blvl.activity;



import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;

import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.util.CommonCallback;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.util.List;

import pub.devrel.easypermissions.EasyPermissions;

public class SplashActivity extends AbsActivity implements EasyPermissions.PermissionCallbacks {

    @Override
    public void mo11475a(Bundle bundle) {

    }

    @Override
    public int mo11483z() {
        return 0;
    }

    @Override
    public void onPermissionsGranted(int requestCode, @NonNull List<String> perms) {

    }

    @Override
    public void onPermissionsDenied(int requestCode, @NonNull List<String> perms) {

    }




    public class C0674b extends CommonCallback<ConfigBean> {

        @Override
        public void mo9799a(ConfigBean configBean) {

        }
    }



    public final void m20839a0() {
        OkGo.<String>get("https://raw.githubusercontent.com/little-5/backup/master/polo.txt").execute(new C0673a());
    }

    public class C0673a extends StringCallback{

        @Override
        public void onSuccess(Response<String> response) {
            Log.e("%%%%%%%%%%%%%%%%%:",response.body());
        }
    }
}
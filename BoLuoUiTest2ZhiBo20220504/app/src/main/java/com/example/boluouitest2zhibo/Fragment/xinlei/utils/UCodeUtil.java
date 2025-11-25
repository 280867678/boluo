package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.core.content.ContextCompat;

import com.blankj.utilcode.util.EncryptUtils;
import com.blankj.utilcode.util.FileIOUtils;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.PathUtils;
import com.slzhibo.library.analytics.AopConstants;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.UUID;

/* loaded from: classes7.dex */
public class UCodeUtil {
    private static final String FILE_UUID_FILE = ".h/ucode.bat";

    public static String getLocalUUID(Context context) {
        File file = new File(PathUtils.getExternalStoragePath() + File.separator + FILE_UUID_FILE);
        if (!file.exists()) {
            String trim = getUniqueCode(context).trim();
            if (!writeLocalUUID(trim)) {
                return trim;
            }
        }
        String readFile2String = FileIOUtils.readFile2String(file);
        if (StringUtils.isEmpty(readFile2String)) {
            return getUniqueCode(context).trim();
        }
        return StringUtils.replaceBlank(readFile2String);
    }

    private static boolean writeLocalUUID(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        String str2 = PathUtils.getExternalStoragePath() + File.separator + FILE_UUID_FILE;
        if (!FileUtils.createOrExistsFile(str2)) {
            return false;
        }
        FileIOUtils.writeFileFromBytesByChannel(str2, str.getBytes(), true);
        return true;
    }

    public static String getUniqueCode(Context context) {
        StringBuilder sb = new StringBuilder();
        String model = getModel();
        if (StringUtils.isNotEmpty(model)) {
            sb.append(model);
            sb.append(":");
            Log.e("UniqueCode", "model:" + model);
        }
        String imei = getImei(context);
        if (StringUtils.isNotEmpty(imei)) {
            sb.append(imei);
            sb.append(":");
            Log.e("UniqueCode", "imei:" + imei);
        }
        String macAddress = getMacAddress(context);
        if (StringUtils.isNotEmpty(macAddress)) {
            sb.append(macAddress);
            sb.append(":");
            Log.e("UniqueCode", "macAddress:" + macAddress);
        }
        String serialNo = getSerialNo(context);
        if (StringUtils.isNotEmpty(serialNo)) {
            sb.append(serialNo);
            Log.e("UniqueCode", "serialNo:" + serialNo);
        }
        if (StringUtils.isEmpty(imei) && StringUtils.isEmpty(macAddress) && StringUtils.isEmpty(serialNo)) {
            String uuid = UUID.randomUUID().toString();
            Log.e("UniqueCode", "strUUid:" + uuid);
            sb.append(uuid);
        }
        return EncryptUtils.encryptMD5ToString(sb.toString());
    }

    private static String getModel() {
        return Build.MODEL;
    }

    private static String getImei(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return telephonyManager.getImei();
            }
            return telephonyManager.getDeviceId();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @SuppressLint("MissingPermission")
    private static String getMacAddress(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(Context.WIFI_SERVICE)).getConnectionInfo();
        if (!(connectionInfo == null || connectionInfo.getMacAddress().equals("02:00:00:00:00:00"))) {
            return connectionInfo.getMacAddress();
        }
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    private static String getSerialNo(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (ContextCompat.checkSelfPermission(context, Permission.READ_PHONE_STATE) != 0) {
            return Build.SERIAL;
        }
        return Build.getSerial();
    }
}


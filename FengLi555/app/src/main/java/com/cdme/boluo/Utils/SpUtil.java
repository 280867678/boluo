package com.cdme.boluo.Utils;

import android.content.SharedPreferences;
import android.text.TextUtils;

import com.cdme.boluo.AppContext;

import java.util.ArrayList;
import java.util.Arrays;

public class SpUtil {
    public static SpUtil f13005b;
    public SharedPreferences f13006a = AppContext.m21299a().getSharedPreferences("sp_boluo", 0);

    public static SpUtil m9573D() {
        if (f13005b == null) {
            synchronized (SpUtil.class) {
                if (f13005b == null) {
                    f13005b = new SpUtil();
                }
            }
        }
        return f13005b;
    }

    public String m9542f() {
        return m9566a("key_base_url", "");
    }


    public String m9566a(String str, String str2) {
        return this.f13006a.getString(str, str2);
    }


    public void m9536h(String str) {
        try {
            String o = m9525o();
            if (!TextUtils.isEmpty(o)) {
                ArrayList arrayList = new ArrayList(Arrays.asList(o.split(",")));
                arrayList.remove(str);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(",");
                for (int i = 0; i < arrayList.size(); i++) {
                    String str2 = (String) arrayList.get(i);
                    if (i == arrayList.size() - 1) {
                        sb.append(str2);
                    } else {
                        sb.append(str2);
                        sb.append(",");
                    }
                }
                m9557b("search_history", sb.toString());
                return;
            }
            m9557b("search_history", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String m9525o() {
        return m9566a("search_history", "");
    }


    public void m9557b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f13006a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, str2);
            edit.apply();
        }
    }



}

package com.example.boluouitest2zhibo.util;

import android.content.SharedPreferences;
import android.util.Log;

import com.example.boluouitest2zhibo.AppContext;

public class SpUtil {


    /* renamed from: b */
    public static SpUtil f13005b;

    /* renamed from: a */
    public SharedPreferences f13006a = AppContext.m21299a().getSharedPreferences("sp_boluo", 0);

    /* renamed from: D */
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

    /* renamed from: q */
    public String m9523q() {
        return m9566a("key_spare_url", "http://api.myb6api.com:8080/api.php" + "," + "http://api.myb6api.org:8080/api.php" + "," + "http://api.myb6api.xyz:8080/api.php");
    }

    /* renamed from: a */
    public String m9566a(String str, String str2) {
        return this.f13006a.getString(str, str2);
    }

    /* renamed from: f */
    public String m9542f() {
        return m9566a("key_base_url", "");
    }


    /* renamed from: r */
    public String m9522r() {
        return m9566a("key_user_info", "");
    }


    /* renamed from: j */
    public void m9532j(String str) {
        m9557b("key_user_info", str);
    }

    /* renamed from: b */
    public void m9557b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f13006a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(str, str2);
            edit.apply();
        }
    }


    /* renamed from: i */
    public String m9535i() {
        return m9566a("device_id", "");
    }

    /* renamed from: A */
    public boolean m9576A() {
        return m9565a("key_need_login", false);
    }

    /* renamed from: a */
    public boolean m9565a(String str, boolean z) {
        return this.f13006a.getBoolean(str, z);
    }




    /* renamed from: b */
    public void m9555b(boolean z) {
        m9556b("key_is_login", z);
    }

    /* renamed from: b */
    public void m9556b(String str, boolean z) {
        SharedPreferences sharedPreferences = this.f13006a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(str, z);
            edit.apply();
        }
    }


    /* renamed from: f */
    public void m9540f(boolean z) {
        m9556b("key_need_login", z);
    }

    /* renamed from: c */
    public void m9552c(String str) {
        m9557b("key_config", str);
    }

    /* renamed from: a */
    public void m9571a(int i) {
        m9559b("key_fee_count_status", i);
    }
    /* renamed from: d */
    public void m9548d(int i) {
        m9559b("key_watch_count", i);
    }

    /* renamed from: w */
    public long m9517w() {
        return m9567a("key_watch_time", 0L);
    }

    /* renamed from: a */
    public long m9567a(String str, long j) {
        return this.f13006a.getLong(str, j);
    }


    /* renamed from: k */
    public void m9530k(String str) {
        m9557b("key_video_collect_show_tag", str);
    }

    /* renamed from: b */
    public void m9561b(long j) {
        m9558b("key_watch_time", j);
    }

    /* renamed from: b */
    public void m9562b(int i) {
        m9559b("key_is_show_game", i);
    }

    /* renamed from: i */
    public void m9534i(String str) {
        m9557b("key_spare_url", str);
    }



    /* renamed from: a */
    public void m9572a() {
        m9573D().m9549d();
        m9573D().m9545e();
        m9573D().m9554c();
        m9573D().m9553c(0);
        m9573D().m9570a(0L);
        m9573D().m9532j("");
    }

    /* renamed from: d */
    public void m9549d() {
        m9557b("key_watch_history", "");
    }
    /* renamed from: e */
    public void m9545e() {
        m9557b("key_watch_time_history", "");
    }
    /* renamed from: c */
    public void m9554c() {
        m9557b("key_submitted_watch_history", "");
    }

    /* renamed from: c */
    public void m9553c(int i) {
        m9559b("key_left_watch_count", i);
    }

    /* renamed from: b */
    public void m9559b(String str, int i) {
        SharedPreferences sharedPreferences = this.f13006a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt(str, i);
            edit.apply();
        }
    }

    /* renamed from: a */
    public void m9570a(long j) {
        m9558b("key_free_look_time", j);
    }

    /* renamed from: b */
    public void m9558b(String str, long j) {
        SharedPreferences sharedPreferences = this.f13006a;
        if (sharedPreferences != null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putLong(str, j);
            edit.apply();
        }
    }


    /* renamed from: a */
    public void m9564a(boolean z) {
        m9556b("key_is_can_watch_live", z);
    }


    /* renamed from: c */
    public void m9550c(boolean z) {
        m9556b("key_is_real_user", z);
    }


    /* renamed from: b */
    public void m9560b(String str) {
        m9557b("key_base_url", str);
    }
    /* renamed from: e */
    public void m9544e(String str) {
        Log.e("SpUtil:device_id:",str);
        m9557b("device_id", str);
    }
    /* renamed from: n */
    public String m9526n() {
        return m9566a("key_open_screen_ad", "");
    }





    /* renamed from: g */
    public void m9538g(String str) {
        m9557b("key_open_screen_ad", str);
    }

    /* renamed from: h */
    public String m9537h() {
        return m9566a("key_cur_add_video_id", "");
    }


    /* renamed from: x */
    public String m9516x() {
        return m9569a("key_watch_time_history");
    }
    /* renamed from: a */
    public String m9569a(String str) {
        return this.f13006a.getString(str, "");
    }

    /* renamed from: y */
    public boolean m9515y() {
        return m9565a("key_is_can_watch_live", false);
    }

    /* renamed from: C */
    public int m9574C() {
        return m9568a("key_is_show_game", 0);
    }
    /* renamed from: a */
    public int m9568a(String str, int i) {
        return this.f13006a.getInt(str, i);
    }
    /* renamed from: g */
    public String m9539g() {
        return m9566a("key_config", "");
    }
}

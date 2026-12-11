package com.baidu.xclient.gdid;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.analytics.pro.az;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19234a = "sec_gd_config_mshield";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile f f19235b;
    public SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences.Editor f19236d;

    public f() {
        SharedPreferences sharedPreferences = c.f19201b.getSharedPreferences(f19234a, 0);
        this.c = sharedPreferences;
        this.f19236d = sharedPreferences.edit();
    }

    public static f a() {
        if (f19235b == null) {
            synchronized (f.class) {
                try {
                    if (f19235b == null) {
                        f19235b = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19235b;
    }

    public void A() {
        a("k_is_rp_mgc", !z());
    }

    public final int b(String str, int i3) {
        return this.c.getInt(str, i3);
    }

    public long c() {
        return b("k_pull_p_itl", com.baidu.xclient.gdid.d.a.f19213b * 8);
    }

    public long d() {
        return b("k_last_re_fing_t", 0L);
    }

    public long e() {
        return b("k_re_fing_itl", com.baidu.xclient.gdid.d.a.c);
    }

    public String f() {
        return b("k_cu_p_ver_n", "");
    }

    public String g() {
        String strB = b("k_ply_s_n", "");
        if (!TextUtils.isEmpty(strB)) {
            return new String(Base64.decode(strB, 1));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e", 1);
            jSONObject.put("l", 1);
            jSONObject.put("p", ".zqobbx.pa");
            jSONObject.put(az.aC, 1);
            jSONObject.put("m", 0);
            jSONObject.put("w", 1);
            jSONObject.put("s", 1);
            jSONObject.put(az.aF, 0);
            jSONObject.put("y", 20);
            jSONObject.put("z", 20);
            jSONObject.put("x", 0);
            jSONObject.put(az.aG, 0);
            jSONObject.put("g", 20);
            jSONObject.put("n", 0);
            jSONObject.put(az.aH, 0);
            jSONObject.put("q", 0);
            jSONObject.put("9", "");
            jSONObject.put("10", "");
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
        }
        return jSONObject.toString();
    }

    public long h() {
        return b("k_last_alm_t", 0L);
    }

    public long i() {
        return b("k_alm_itl", com.baidu.xclient.gdid.d.a.f19213b);
    }

    public long j() {
        return b("k_last_pi_t", 0L);
    }

    public long k() {
        return b("K_pi_itl", com.baidu.xclient.gdid.d.a.f19213b * 12);
    }

    public String l() {
        return b("k_ext_id4", "");
    }

    public String m() {
        return b("k_gu_all", "");
    }

    public String n() {
        return b("k_rep_al", "");
    }

    public String o() {
        return b("k_rep_f_if", "");
    }

    public String p() {
        return b("k_n_g_d", "");
    }

    public String q() {
        return b("k_ext_j", "");
    }

    public boolean r() {
        return u() == 3;
    }

    public boolean s() {
        int iU = u();
        return iU == 3 || iU == 1;
    }

    public boolean t() {
        int iU = u();
        return iU == 3 || iU == 2;
    }

    public int u() {
        return b("k_mdl_sw", 3);
    }

    public int v() {
        return b("k_app_l_idx", 0);
    }

    public int w() {
        return b("k_b_app_l_idx", 0);
    }

    public int x() {
        return b("k_f_p_idx", 0);
    }

    public int y() {
        return b("k_b_f_p_idx", 0);
    }

    public boolean z() {
        return b("k_is_rp_mgc", false);
    }

    public void a(int i3) {
        a("k_mdl_sw", i3);
    }

    public long b() {
        return b("k_last_pull_pl_t", 0L);
    }

    public void c(int i3) {
        if (i3 <= 0) {
            return;
        }
        a("k_t_a_p", i3);
    }

    public void d(int i3) {
        if (i3 < 0) {
            return;
        }
        a("k_t_ca_p", i3);
    }

    public void e(int i3) {
        if (i3 < 0) {
            return;
        }
        a("l_td_t_s", i3 != 0);
    }

    public void f(int i3) {
        if (i3 < 0) {
            return;
        }
        a("k_t_m_s_s", i3 != 0);
    }

    public void g(int i3) {
        a("k_app_l_idx", i3);
    }

    public void h(int i3) {
        a("k_b_app_l_idx", i3);
    }

    public void i(int i3) {
        a("k_f_p_idx", i3);
    }

    public void j(int i3) {
        a("k_b_f_p_idx", i3);
    }

    public void k(boolean z10) {
        a("k_is_rp_lp", z10);
    }

    public void l(boolean z10) {
        a("k_is_rp_dnp", z10);
    }

    public void a(long j) {
        a("k_last_pull_pl_t", j);
    }

    public final long b(String str, long j) {
        return this.c.getLong(str, j);
    }

    public void c(long j) {
        a("k_last_re_fing_t", j);
    }

    public void d(long j) {
        if (j <= 0) {
            return;
        }
        a("k_re_fing_itl", j);
    }

    public void e(long j) {
        a("k_last_alm_t", j);
    }

    public void f(long j) {
        if (j <= 0) {
            return;
        }
        a("k_alm_itl", j);
    }

    public void g(long j) {
        a("k_last_pi_t", j);
    }

    public void h(long j) {
        if (j <= 0) {
            return;
        }
        a("K_pi_itl", j);
    }

    public void i(boolean z10) {
        a("k_is_rep_wf", z10);
    }

    public void j(boolean z10) {
        a("k_ig_u_a", z10);
    }

    public void a(String str) {
        a("k_cu_p_ver_n", str);
    }

    public final String b(String str, String str2) {
        return this.c.getString(str, str2);
    }

    public void c(String str) {
        a("k_gu_all", str);
    }

    public void d(String str) {
        a("k_rep_al", str);
    }

    public void e(String str) {
        a("k_rep_f_if", str);
    }

    public void f(String str) {
        a("k_last_ds_d", str);
    }

    public void g(String str) {
        a("k_gd_p", str);
    }

    public void h(boolean z10) {
        a("k_is_rep_o_i", z10);
    }

    public final void a(String str, int i3) {
        this.f19236d.putInt(str, i3);
        this.f19236d.commit();
    }

    public void b(int i3) {
        if (i3 <= 0) {
            return;
        }
        a("k_t_c_p", i3);
    }

    public void c(boolean z10) {
        a("k_is_rep_im_e", z10);
    }

    public void d(boolean z10) {
        a("k_is_rp_rg_crc", z10);
    }

    public void e(boolean z10) {
        a("k_is_rep_lc_4_p", z10);
    }

    public void f(boolean z10) {
        a("k_is_rep_ad", z10);
    }

    public void g(boolean z10) {
        a("k_is_rep_im_c", z10);
    }

    public final void a(String str, long j) {
        this.f19236d.putLong(str, j);
        this.f19236d.commit();
    }

    public void b(long j) {
        if (j <= 0) {
            return;
        }
        a("k_pull_p_itl", j);
    }

    public final void a(String str, String str2) {
        this.f19236d.putString(str, str2);
        this.f19236d.commit();
    }

    public void b(String str) {
        a("k_ply_s_n", str);
    }

    public final void a(String str, boolean z10) {
        this.f19236d.putBoolean(str, z10);
        this.f19236d.commit();
    }

    public void b(boolean z10) {
        a("k_is_rep_im_m", z10);
    }

    public void a(boolean z10) {
        a("k_is_rep_m", z10);
    }

    public final boolean b(String str, boolean z10) {
        return this.c.getBoolean(str, z10);
    }
}

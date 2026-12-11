package com.baidu.mshield.x6.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.x6.e.f;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18518a = "kship";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f18519b = "kshinp";
    public static String c = "krti";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f18520d = "ksdci";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f18521e = "kwfi";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f18522f = "kbti";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f18523g = "kssi";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f18524h = "ktpti";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f18525i = "kusbi";
    public static String j = "kdkdi";
    public static String k = "kcpui";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f18526l = "ksci";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f18527m = "kfstl";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f18528n = "kvti";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f18529o = "kvtij";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f18530p = "kopgl";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f18531q = "kpalwp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f18532r = "kstafac";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f18533s = "ksglcid";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String f18534t = "kshwoaid";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f18535u = "kxceck";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SharedPreferences f18536v;
    public SharedPreferences.Editor w;

    @SuppressLint({"InlinedApi"})
    public b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msfffppcfg", 4);
            this.f18536v = sharedPreferences;
            this.w = sharedPreferences.edit();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public String A() {
        return this.f18536v.getString("g_bvr_m", "");
    }

    public String B() {
        return this.f18536v.getString("g_rn_m", "");
    }

    public String C() {
        return this.f18536v.getString("g_rv_m", "");
    }

    public String D() {
        return this.f18536v.getString("s_to_re_d", "");
    }

    public int E() {
        return this.f18536v.getInt("l_to_re_re", 0);
    }

    public String F() {
        return this.f18536v.getString("h_ca_to_in", "");
    }

    public String G() {
        return this.f18536v.getString("s_to_dy_d", "");
    }

    public int H() {
        return this.f18536v.getInt("s_to_dy_op", 0);
    }

    public int I() {
        return this.f18536v.getInt("s_to_re_li", 10);
    }

    public int J() {
        return this.f18536v.getInt("s_to_re_co", 0);
    }

    public long K() {
        return this.f18536v.getLong("s_to_re_ot", 0L);
    }

    public int L() {
        return this.f18536v.getInt("s_c_f_o_ttc", 10);
    }

    public int M() {
        return this.f18536v.getInt("s_c_f_o_qec", 0);
    }

    public String N() {
        try {
            String string = this.f18536v.getString("tk_rm_py", "");
            return TextUtils.isEmpty(string) ? "" : f.c(string);
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public void O() {
        y("tk_rm_py");
    }

    public boolean P() {
        return this.f18536v.getBoolean("kicfr", false);
    }

    public String Q() {
        return this.f18536v.getString("l_to_re_t_re", "");
    }

    public final void a() {
        try {
            this.w.commit();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public String b() {
        return this.f18536v.getString("global_xid", "");
    }

    public String c() {
        return this.f18536v.getString("global_o_xid", "");
    }

    public String d() {
        return this.f18536v.getString("m_s_i_id", "");
    }

    public String e() {
        return this.f18536v.getString("m_s_i_cc_id", "");
    }

    public void f(String str) {
        this.w.putString("g_l_b_x_v", str);
        a();
    }

    public void g(String str) {
        this.w.putString("g_b_z_o_c_t_d", str);
        a();
    }

    public void h(String str) {
        this.w.putString("g_b_o_b_s", str);
        a();
    }

    public int i() {
        return this.f18536v.getInt("g_z_c_f_q", 60);
    }

    public void j(String str) {
        this.w.putString("pu_py_t", str);
        this.w.commit();
    }

    public void k(String str) {
        this.w.putString("re_stc_s_t", str);
        this.w.commit();
    }

    public String l() {
        return this.f18536v.getString("re_stc_s_t", "");
    }

    public boolean m() {
        return this.f18536v.getBoolean("i_ft_tm_z", true);
    }

    public void n(String str) {
        this.w.putString("g_e_s_m", str);
        this.w.commit();
    }

    public boolean o() {
        return this.f18536v.getBoolean("s_ai_n_c_f", false);
    }

    public int p() {
        return this.f18536v.getInt("s_pc_al_i", 360);
    }

    public int q() {
        return this.f18536v.getInt("s_zid_lc_s", 1);
    }

    public long r() {
        return this.f18536v.getLong("s_zid_lc_t", 0L);
    }

    public int s() {
        return this.f18536v.getInt("s_zid_cf", 0);
    }

    public void t(String str) {
        this.w.putString("g_rv_m", str);
        a();
    }

    public void u(String str) {
        this.w.putString("s_to_re_d", str);
        a();
    }

    public void v(String str) {
        this.w.putString("h_ca_to_in", str);
        a();
    }

    public void w(String str) {
        this.w.putString("s_to_dy_d", str);
        a();
    }

    public String x() {
        return this.f18536v.getString("g_mo_m", "");
    }

    public String y() {
        return this.f18536v.getString("g_ma_m", "");
    }

    public String z() {
        return this.f18536v.getString("g_bu_m", "");
    }

    public void b(int i3) {
        this.w.putInt("g_z_c_f_q", i3);
        a();
    }

    public void c(int i3) {
        this.w.putInt("k_em_t_a", i3);
        a();
    }

    public void d(String str) {
        this.w.putString("m_s_i_id", str);
        a();
    }

    public void e(int i3) {
        this.w.putInt("s_sd_al_i", i3);
        a();
    }

    public void i(String str) {
        this.w.putString("g_b_g_b_s", str);
        a();
    }

    public void l(String str) {
        this.w.putString("g_a_i_m", str);
        a();
    }

    public void m(String str) {
        this.w.putString("g_d_d_v", str);
        a();
    }

    public void o(String str) {
        this.w.putString("g_mo_m", str);
        a();
    }

    public void p(String str) {
        this.w.putString("g_ma_m", str);
        a();
    }

    public void q(String str) {
        this.w.putString("g_bu_m", str);
        a();
    }

    public void r(String str) {
        this.w.putString("g_bvr_m", str);
        a();
    }

    public void s(String str) {
        this.w.putString("g_rn_m", str);
        a();
    }

    public void x(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.w.putString("tk_rm_py", f.b(str));
            this.w.commit();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public void y(String str) {
        try {
            if (TextUtils.isEmpty(this.f18536v.getString(str, ""))) {
                return;
            }
            this.w.remove(str);
            a();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public void a(int i3) {
        this.w.putInt("y_z_c_s", i3);
        a();
    }

    public boolean f() {
        return this.f18536v.getBoolean("is_x_r_f_2_1_0", false);
    }

    public boolean g() {
        return this.f18536v.getBoolean("s_s_c_f", false);
    }

    public boolean h() {
        return this.f18536v.getBoolean("s_z_d_c_f", false);
    }

    public String j() {
        return this.f18536v.getString("g_b_g_b_s", "");
    }

    public String k() {
        return this.f18536v.getString("g_b_o_b_s", "");
    }

    public String n() {
        return this.f18536v.getString("g_a_i_m", "");
    }

    public long t() {
        return this.f18536v.getLong("l_bd_r_t", 0L);
    }

    public String u() {
        return this.f18536v.getString("g_d_d_v", "");
    }

    public String v() {
        return this.f18536v.getString("g_l_p_tar", "");
    }

    public String w() {
        return this.f18536v.getString("g_e_s_m", "");
    }

    public void b(String str) {
        this.w.putString("global_xid", str);
        a();
    }

    public void c(String str) {
        this.w.putString("global_o_xid", str);
        a();
    }

    public void d(boolean z10) {
        this.w.putBoolean("s_z_d_c_f", z10);
        a();
    }

    public void e(String str) {
        this.w.putString("m_s_i_cc_id", str);
        a();
    }

    public void f(int i3) {
        this.w.putInt("s_pc_al_i", i3);
        a();
    }

    public void g(int i3) {
        this.w.putInt("s_zid_cf", i3);
        a();
    }

    public void h(int i3) {
        this.w.putInt("l_to_re_re", i3);
        a();
        a(System.currentTimeMillis(), i3 > 0 ? 1 : 0);
    }

    public void i(int i3) {
        this.w.putInt("s_to_dy_op", i3);
        a();
    }

    public void j(int i3) {
        this.w.putInt("s_to_re_li", i3);
        a();
    }

    public void k(int i3) {
        this.w.putInt("s_to_re_co", i3);
        a();
    }

    public void l(int i3) {
        this.w.putInt("s_c_f_o_ttc", i3);
        a();
    }

    public void m(int i3) {
        this.w.putInt("s_c_f_o_qec", i3);
        a();
    }

    public void a(String str, String str2) {
        this.w.putString(str, str2);
        a();
    }

    public void b(boolean z10) {
        this.w.putBoolean("is_x_r_f_2_1_0", z10);
        a();
    }

    public void c(boolean z10) {
        this.w.putBoolean("s_s_c_f", z10);
        a();
    }

    public void d(long j2) {
        this.w.putLong("s_to_re_ot", j2);
        a();
    }

    public void e(boolean z10) {
        this.w.putBoolean("i_ft_tm_z", z10);
        a();
    }

    public void f(boolean z10) {
        this.w.putBoolean("s_ai_n_c_f", z10);
        a();
    }

    public void g(boolean z10) {
        this.w.putBoolean("kicfr", z10);
        a();
    }

    public void a(boolean z10) {
        this.w.putBoolean("is_sim_changed_today", z10);
        a();
    }

    public void b(long j2) {
        this.w.putLong("l_bd_r_t", j2);
        a();
    }

    public void c(long j2) {
        this.w.putLong("g_u_tk_ti", j2);
        this.w.commit();
    }

    public void d(int i3) {
        this.w.putInt("s_nc_al_i", i3);
        a();
    }

    public String a(String str) {
        return this.f18536v.getString(str, "");
    }

    public void a(long j2) {
        this.w.putLong("s_zid_lc_t", j2);
        a();
    }

    public void a(long j2, boolean z10) {
        String str = z10 ? "1" : "0";
        try {
            this.w.putString("g_l_p_tar", j2 + MqttTopic.MULTI_LEVEL_WILDCARD + str);
            a();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public void a(long j2, int i3) {
        try {
            this.w.putString("l_to_re_t_re", j2 + MqttTopic.MULTI_LEVEL_WILDCARD + i3);
            a();
        } catch (Throwable th) {
            f.a(th);
        }
    }
}

package com.baidu.mshield.x0.j;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.asm.Opcodes;
import com.baidu.mshield.x0.b.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f18506b;
    public SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f18507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences.Editor f18508e;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f18505a = sharedPreferences;
            this.f18506b = sharedPreferences.edit();
            this.c = context.getSharedPreferences("msre_po_rt", 4);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("msfffppcfg", 4);
            this.f18507d = sharedPreferences2;
            this.f18508e = sharedPreferences2.edit();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public int a() {
        return this.f18505a.getInt("pl_p_p_itl", Opcodes.GETFIELD);
    }

    public long b() {
        return this.f18505a.getLong("pl_l_p_p_t", 0L);
    }

    public String c(String str) {
        return this.f18505a.getString("re_net_ali4_" + str, "");
    }

    public void d(long j) {
        this.f18508e.putLong("g_u_tk_ti", j);
        this.f18508e.apply();
    }

    public String e() {
        return this.c.getString("re_a_lc", "");
    }

    public String f() {
        return this.c.getString("re_a_cv", "");
    }

    public String g() {
        return this.f18505a.getString("xgz_wl_sha1", "");
    }

    public boolean h() {
        return this.f18505a.getInt("cloud_sw", 0) == 1;
    }

    public long i() {
        return this.f18505a.getLong("s_al_tri_t", 0L);
    }

    public long j() {
        return this.f18507d.getLong("g_u_tk_ti", 0L);
    }

    public int k() {
        return this.f18505a.getInt("apd_inte", 24);
    }

    public long l() {
        return this.f18505a.getLong("l_apd_ti", 0L);
    }

    public int m() {
        return this.f18505a.getInt("ice_inv_int", 60);
    }

    public long n() {
        return this.f18505a.getLong("la_ice_in_t", 0L);
    }

    public int o() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strA = a("plc03");
            if (!TextUtils.isEmpty(strA) && (jSONObjectOptJSONObject = new JSONObject(strA).optJSONObject("5")) != null) {
                return jSONObjectOptJSONObject.optInt("1", 1);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return 1;
    }

    public String a(String str) {
        return this.f18505a.getString(str, "");
    }

    public void b(int i3) {
        this.f18506b.putInt("pl_p_p_itl", i3);
        this.f18506b.commit();
    }

    public List<b> c() {
        String string = this.c.getString("re_con", "");
        com.baidu.mshield.b.c.a.b("re_con==" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : string.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    b bVarA = b.a(str);
                    if (bVarA == null) {
                        com.baidu.mshield.b.c.a.b("re_con==empty");
                    } else {
                        com.baidu.mshield.b.c.a.b("re_con==" + bVarA.toString());
                        arrayList.add(bVarA);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            d.a(th);
            return arrayList;
        }
    }

    public void e(String str) {
        this.f18506b.putString("se-s-v", str);
        this.f18506b.commit();
    }

    public void f(long j) {
        this.f18506b.putLong("la_ice_in_t", j);
        this.f18506b.commit();
    }

    public void g(int i3) {
        this.f18506b.putInt("ice_inv_int", i3);
        this.f18506b.commit();
    }

    public void a(int i3) {
        this.f18506b.putInt("rst", i3);
        this.f18506b.commit();
    }

    public String d() {
        return this.c.getString("li_pk_s", "");
    }

    public void b(String str, String str2) {
        this.f18506b.putString(str, str2);
        this.f18506b.commit();
    }

    public void d(int i3) {
        this.f18506b.putInt("wm_d_c_s", i3);
        this.f18506b.commit();
    }

    public void e(int i3) {
        this.f18506b.putInt("wm_in_ma_cco", i3);
        this.f18506b.commit();
    }

    public void f(int i3) {
        this.f18506b.putInt("apd_inte", i3);
        this.f18506b.commit();
    }

    public void g(String str) {
        this.f18506b.putString("apd_taid", str);
        this.f18506b.commit();
    }

    public void a(String str, String str2) {
        this.f18506b.putString(str, str2);
        this.f18506b.commit();
    }

    public String b(String str) {
        return this.f18505a.getString(str, "");
    }

    public String d(String str) {
        return this.c.getString("al_da" + str, "");
    }

    public void e(long j) {
        this.f18506b.putLong("l_apd_ti", j);
        this.f18506b.commit();
    }

    public void f(String str) {
        this.f18506b.putString("a_de_ti_in_tm", str);
        this.f18506b.commit();
    }

    public void a(long j) {
        this.f18506b.putLong("pl_l_p_p_t", j);
        this.f18506b.commit();
    }

    public void b(long j) {
        this.f18506b.putLong("po_fe_su_la_tm", j);
        this.f18506b.commit();
    }

    public void a(boolean z10) {
        this.f18506b.putBoolean("s_ph_pl", z10);
        this.f18506b.putLong("s_p_p_t", System.currentTimeMillis());
        this.f18506b.commit();
    }

    public void c(int i3) {
        this.f18506b.putInt("cloud_sw", i3);
        this.f18506b.commit();
    }

    public void c(String str, String str2) {
        this.f18506b.putString("re_net_ali4_" + str, str2);
        this.f18506b.commit();
    }

    public void c(long j) {
        this.f18506b.putLong("s_al_tri_t", j);
        this.f18506b.commit();
    }
}

package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mshield.utility.g;
import com.jieli.component.utils.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f18414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f18415b;
    public SharedPreferences.Editor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f18416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences.Editor f18417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f18418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences.Editor f18419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f18420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18421i;
    public String j = null;
    public Map<String, SharedPreferences> k = new HashMap();

    public a(Context context) {
        this.f18420h = context;
        this.f18421i = com.baidu.mshield.utility.a.g(context);
        com.baidu.mshield.b.c.a.b("checking platformName:mshield_SOFIRE");
        a();
        c cVar = new c(this.f18420h, this.f18421i == 1 ? context.getSharedPreferences("leroadmshieldcfg", 0) : null, "leroadmshieldcfg", false, this.f18421i);
        this.f18415b = cVar;
        this.c = cVar.edit();
        c cVar2 = new c(this.f18420h, (this.f18421i == 1 && TextUtils.isEmpty(this.j)) ? context.getSharedPreferences("leroadcfg", 0) : null, "leroadcfg", true, this.f18421i, this.j);
        this.f18416d = cVar2;
        this.f18417e = cVar2.edit();
        c cVar3 = new c(this.f18420h, this.f18421i == 1 ? context.getSharedPreferences("msre_po_rt", 0) : null, "msre_po_rt", false, this.f18421i);
        this.f18418f = cVar3;
        this.f18419g = cVar3.edit();
    }

    public static synchronized a a(Context context) {
        try {
            if (context == null) {
                return f18414a;
            }
            if (f18414a == null) {
                f18414a = new a(context);
            }
            return f18414a;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int A() {
        return this.f18418f.getInt("up_nu_co", 50);
    }

    public int B() {
        return this.f18418f.getInt("re_net_one_lt", 5);
    }

    public int C() {
        return this.f18418f.getInt("re_net_dy_lt", 50);
    }

    public String D() {
        return this.f18418f.getString("re_net_ali2_version", "");
    }

    public long E() {
        return this.f18418f.getLong("re_net_pu_de", 0L);
    }

    public long F() {
        return this.f18418f.getLong("re_day_len", 0L);
    }

    public long G() {
        return this.f18418f.getLong("re_day_b_t", 0L);
    }

    public String H() {
        return this.f18418f.getString("re_a_lc", "");
    }

    public String I() {
        return this.f18418f.getString("re_a_cv", "");
    }

    public int J() {
        return this.f18418f.getInt("g_r_d_d_n", 0);
    }

    public String K() {
        return this.f18416d.getString("xyusec", "");
    }

    public SharedPreferences b() {
        return this.f18415b;
    }

    public SharedPreferences c() {
        return this.f18416d;
    }

    public String d() {
        return this.f18415b.getString("svi_n_wm", "");
    }

    public String e() {
        return this.f18415b.getString("svi_wm", "");
    }

    public long f() {
        long j = this.f18415b.getLong("pu_cl_fd", 0L);
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        g();
        return jCurrentTimeMillis;
    }

    public void g() {
        this.c.putLong("pu_cl_fd", System.currentTimeMillis());
        this.c.commit();
    }

    public long h() {
        long j = this.f18415b.getLong("se_ae_fd", 0L);
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        i();
        return jCurrentTimeMillis;
    }

    public void i() {
        this.c.putLong("se_ae_fd", System.currentTimeMillis());
        this.c.commit();
    }

    public int j() {
        return this.f18415b.getInt("wi_fa_pu_cl", 0);
    }

    public int k() {
        return this.f18415b.getInt("mo_fa_pu_cl", 0);
    }

    public void l(int i3) {
        this.f18419g.putInt("up_nu_co", i3);
        this.f18419g.commit();
    }

    public void m(int i3) {
        this.f18419g.putInt("re_net_one_lt", i3);
        this.f18419g.commit();
    }

    public String n() {
        return this.f18416d.getString("xygls", "");
    }

    public String o() {
        return this.f18416d.getString("rpiiem", "");
    }

    public String p() {
        return this.f18416d.getString("rpandid", "");
    }

    public String q() {
        return this.f18416d.getString("rpmacadd", "");
    }

    public String r() {
        return this.f18416d.getString("sgud", "");
    }

    public String s() {
        return this.f18416d.getString("xytk", "");
    }

    public String t() {
        return this.f18416d.getString("xytk_m", "");
    }

    public List<com.baidu.mshield.rp.a.a> u() {
        com.baidu.mshield.rp.a.a aVarA;
        String string = this.f18418f.getString("re_con", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : string.split("\\|\\|")) {
            if (!TextUtils.isEmpty(str) && (aVarA = com.baidu.mshield.rp.a.a.a(str)) != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    public int v() {
        if ("com.baidu.BaiduMap.meizu".equals(this.f18420h.getPackageName())) {
            return this.f18418f.getInt("re_net_hr", 24);
        }
        int i3 = this.f18418f.getInt("re_net_hr", 3);
        try {
            String[] strArrB = com.baidu.mshield.utility.a.b(this.f18420h);
            if (strArrB.length != 2 || TextUtils.isEmpty(strArrB[0]) || TextUtils.isEmpty(strArrB[1]) || !"200080".equals(strArrB[0]) || !Constants.PACKAGE_NAME_MAP_BAIDU.equals(this.f18420h.getPackageName()) || i3 >= 24) {
                return i3;
            }
            return 24;
        } catch (Throwable unused) {
        }
    }

    public long w() {
        return this.f18418f.getLong("re_last_ofline_time", 0L);
    }

    public int x() {
        return this.f18418f.getInt("re_net_wt", 3);
    }

    public int y() {
        return this.f18418f.getInt("re_net_over", 7);
    }

    public int z() {
        return this.f18418f.getInt("up_nu_li", 100);
    }

    public SharedPreferences b(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.k) {
                try {
                    sharedPreferences = this.k.get(str);
                    if (sharedPreferences == null) {
                        c cVar = new c(this.f18420h, this.f18421i == 1 ? this.f18420h.getSharedPreferences(str, 0) : null, str, false, this.f18421i);
                        this.k.put(str, cVar);
                        sharedPreferences = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return sharedPreferences;
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return null;
        }
    }

    public void c(int i3) {
        this.c.putInt("wi_fa_pu_cl", i3);
        this.c.commit();
    }

    public void d(String str) {
        this.f18417e.putString("xygls", str);
        this.f18417e.commit();
    }

    public void e(String str) {
        this.f18417e.putString("rpiiem", str);
        this.f18417e.commit();
    }

    public void j(int i3) {
        this.f18419g.putInt("re_net_over", i3);
        this.f18419g.commit();
    }

    public void k(int i3) {
        this.f18419g.putInt("up_nu_li", i3);
        this.f18419g.commit();
    }

    public void n(int i3) {
        this.f18419g.putInt("re_net_dy_lt", i3);
        this.f18419g.commit();
    }

    public void o(int i3) {
        this.f18419g.putInt("g_r_d_d_n", i3);
        this.f18419g.commit();
    }

    public void g(String str) {
        this.f18417e.putString("rpmacadd", str);
        this.f18417e.commit();
    }

    public void i(String str) {
        this.f18417e.putString("xytk_m", str);
        this.f18417e.apply();
    }

    public boolean l(String str) {
        return this.f18418f.getBoolean("re_net_ins_" + str, false);
    }

    public String m(String str) {
        return this.f18418f.getString("al_da" + str, "");
    }

    public void c(String str) {
        this.f18417e.putString("xyus", str);
        this.f18417e.commit();
    }

    public void d(int i3) {
        this.c.putInt("mo_fa_pu_cl", i3);
        this.c.commit();
    }

    public void e(int i3) {
        this.c.putInt("mo_ae_fa_ct", i3);
        this.c.commit();
    }

    public void f(int i3) {
        this.f18419g.putInt("re_net_ty", i3);
        this.f18419g.commit();
    }

    public void h(String str) {
        this.f18417e.putString("sgud", str);
        this.f18417e.commit();
    }

    public String j(String str) {
        return this.f18418f.getString("re_net_ali2_" + str, "");
    }

    public void k(String str) {
        this.f18419g.putString("re_net_ali2_version", str);
        this.f18419g.commit();
    }

    public int l() {
        return this.f18415b.getInt("mo_ae_fa_ct", 0);
    }

    public String m() {
        return this.f18416d.getString("xyus", "");
    }

    public void n(String str) {
        this.f18419g.putString("li_pk_s", str);
        this.f18419g.commit();
    }

    public void o(String str) {
        this.f18417e.putString("xyusec", str);
        this.f18417e.commit();
    }

    public void a() {
        Bundle bundle = new Bundle();
        bundle.putString("operation", "querySharedHandler");
        Bundle bundleA = g.a(this.f18420h, "CallPreferences", bundle, false, "3.5.8.0", true);
        if (bundleA != null) {
            this.j = bundleA.getString("handle_platform");
            com.baidu.mshield.b.c.a.b("get can handle shared platform:" + this.j);
        }
    }

    public void g(int i3) {
        this.f18419g.putInt("re_net_hr", i3);
        this.f18419g.commit();
    }

    public void i(int i3) {
        this.f18419g.putInt("re_net_wt", i3);
        this.f18419g.commit();
    }

    public void c(long j) {
        this.f18419g.putLong("re_day_len", j);
        this.f18419g.commit();
    }

    public void d(String str, String str2) {
        this.f18419g.putString("in_da" + str, str2);
        this.f18419g.commit();
    }

    public void f(String str) {
        this.f18417e.putString("rpandid", str);
        this.f18417e.commit();
    }

    public void h(int i3) {
        this.f18419g.putInt("re_net_hr_bc", i3);
        this.f18419g.commit();
    }

    public void c(String str, String str2) {
        this.f18419g.putString("al_da" + str, str2);
        this.f18419g.commit();
    }

    public void d(long j) {
        this.f18419g.putLong("re_day_b_t", j);
        this.f18419g.commit();
    }

    public void a(String str, String str2) {
        this.c.putString("svi_n_wm", str + "-" + str2);
        this.c.commit();
    }

    public void a(long j) {
        this.f18419g.putLong("re_last_ofline_time", j);
        this.f18419g.commit();
    }

    public void b(int i3) {
        this.c.putInt("mo_fa_pu_ap", i3);
        this.c.commit();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Bundle a(Bundle bundle) {
        try {
            String string = bundle.getString("operation");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            if ("querySharedHandler".equals(string)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("handle_platform", "mshield");
                return bundle2;
            }
            String string2 = bundle.getString("pref_name");
            if (TextUtils.isEmpty(string2)) {
                return null;
            }
            String string3 = bundle.getString("key");
            if (TextUtils.isEmpty(string3)) {
                return null;
            }
            com.baidu.mshield.b.c.a.b("handleRemoteCall:" + string + "_" + string2 + "_" + string3);
            SharedPreferences sharedPreferencesA = a(string2);
            if (string.startsWith(TmpConstant.PROPERTY_IDENTIFIER_GET)) {
                String string4 = bundle.getString("defult_value");
                if (!"getString".equals(string) && TextUtils.isEmpty(string4)) {
                    return null;
                }
                com.baidu.mshield.b.c.a.b("handleRemoteCall get:" + string + "_defValue=" + string4);
                if (sharedPreferencesA == null) {
                    return null;
                }
                Bundle bundle3 = new Bundle();
                switch (string) {
                    case "getInt":
                        bundle3.putInt("result", sharedPreferencesA.getInt(string3, Integer.parseInt(string4)));
                    case "getLong":
                        bundle3.putLong("result", sharedPreferencesA.getLong(string3, Long.parseLong(string4)));
                        return bundle3;
                    case "getString":
                        bundle3.putString("result", sharedPreferencesA.getString(string3, string4));
                        return bundle3;
                    case "getBoolean":
                        bundle3.putBoolean("result", sharedPreferencesA.getBoolean(string3, Boolean.parseBoolean(string4)));
                        return bundle3;
                    case "getFloat":
                        bundle3.putFloat("result", sharedPreferencesA.getFloat(string3, Float.parseFloat(string4)));
                        return bundle3;
                    default:
                        if (string.equals("getInt")) {
                            bundle3.putInt("result", sharedPreferencesA.getInt(string3, Integer.parseInt(string4)));
                        }
                        return bundle3;
                }
            }
            if (string.startsWith("put")) {
                SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                com.baidu.mshield.b.c.a.b("handleRemoteCall put:".concat(string));
                switch (string.hashCode()) {
                    case -976920992:
                        if (string.equals("putInt")) {
                            editorEdit.putInt(string3, bundle.getInt(TmpConstant.PROPERTY_VALUE));
                        }
                        break;
                    case -462997504:
                        if (string.equals("putString")) {
                            editorEdit.putString(string3, bundle.getString(TmpConstant.PROPERTY_VALUE));
                        }
                        break;
                    case -219689429:
                        if (string.equals("putLong")) {
                            editorEdit.putLong(string3, bundle.getLong(TmpConstant.PROPERTY_VALUE));
                        }
                        break;
                    case 478450201:
                        if (string.equals("putBoolean")) {
                            editorEdit.putBoolean(string3, bundle.getBoolean(TmpConstant.PROPERTY_VALUE));
                        }
                        break;
                    case 1773932685:
                        if (string.equals("putFloat")) {
                            editorEdit.putFloat(string3, bundle.getFloat(TmpConstant.PROPERTY_VALUE));
                        }
                        break;
                }
                editorEdit.apply();
            }
            return null;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public void b(String str, String str2) {
        this.f18419g.putString("re_net_ali2_" + str, str2);
        this.f18419g.commit();
    }

    public void b(long j) {
        this.f18419g.putLong("re_net_pu_de", j);
        this.f18419g.commit();
    }

    public void a(int i3) {
        this.c.putInt("wi_fa_pu_ap", i3);
        this.c.commit();
    }

    public final SharedPreferences a(String str) {
        if (str.equals("leroadmshieldcfg")) {
            return this.f18415b;
        }
        if (str.equals("leroadcfg")) {
            return this.f18416d;
        }
        if (str.equals("msre_po_rt")) {
            return this.f18418f;
        }
        return b(str);
    }

    public void a(com.baidu.mshield.rp.a.a aVar) {
        if (aVar == null) {
            return;
        }
        String string = this.f18418f.getString("re_con", "");
        SharedPreferences.Editor editor = this.f18419g;
        StringBuilder sbR = D0.c.r(string, "||");
        sbR.append(com.baidu.mshield.rp.a.a.a(aVar));
        editor.putString("re_con", sbR.toString());
        this.f18419g.commit();
    }

    public void a(List<com.baidu.mshield.rp.a.a> list, com.baidu.mshield.rp.a.a aVar) {
        int iIndexOf;
        com.baidu.mshield.rp.a.a aVar2;
        if (aVar == null || list == null || (iIndexOf = list.indexOf(aVar)) == -1 || (aVar2 = list.get(iIndexOf)) == null) {
            return;
        }
        this.f18419g.putString("re_con", this.f18418f.getString("re_con", "").replace(com.baidu.mshield.rp.a.a.a(aVar2), com.baidu.mshield.rp.a.a.a(aVar)));
        this.f18419g.commit();
    }

    public void a(String str, boolean z10) {
        this.f18419g.putBoolean("re_net_ins_" + str, z10);
        this.f18419g.commit();
    }
}

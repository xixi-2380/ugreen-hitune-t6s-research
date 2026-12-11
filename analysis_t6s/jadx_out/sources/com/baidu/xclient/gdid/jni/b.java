package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.xclient.gdid.e.d;
import com.baidu.xclient.gdid.f;
import com.quick.qt.analytics.pro.az;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f19242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f19243b;
    public Context c;

    public b(Context context) {
        this.c = context;
        this.f19243b = c.a(context);
    }

    public static b a(Context context) {
        if (f19242a == null) {
            synchronized (b.class) {
                try {
                    if (f19242a == null) {
                        f19242a = new b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19242a;
    }

    public final void b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (a.a(this.c, jSONObject2, "2", 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f19243b.e(Environment.getDataDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(12), 0);
                } else {
                    jSONObject.put(String.valueOf(12), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(13), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(12), 0);
            }
            jSONObject.put(String.valueOf(13), 0);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (a.a(this.c, jSONObject2, "s", 1, 1, jSONObject2.optInt("4", 0))) {
                String strC = com.baidu.xclient.gdid.c.a().c("sl");
                if (TextUtils.isEmpty(strC)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else if (TextUtils.isEmpty(strC)) {
                    jSONObject.put(String.valueOf(57), 0);
                } else {
                    jSONObject.put(String.valueOf(57), com.baidu.mshield.b.f.c.a(strC));
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public String a() {
        try {
            JSONObject jSONObject = new JSONObject(f.a().g());
            JSONObject jSONObject2 = new JSONObject();
            a(jSONObject2);
            a(jSONObject2, jSONObject);
            b(jSONObject2, jSONObject);
            a(this.c, jSONObject2, jSONObject);
            c(jSONObject2, jSONObject);
            a(this.c, jSONObject2, true);
            a(this.c, jSONObject2, false);
            a(jSONObject2, true);
            a(jSONObject2, false);
            byte[] bArrA = this.f19243b.a(jSONObject2.toString().getBytes());
            return bArrA == null ? "" : Base64.encodeToString(bArrA, 10);
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public final JSONObject a(Context context, JSONObject jSONObject, int i3, int i10) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i11 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i11 < i3) {
                    i11++;
                } else {
                    if (i11 >= i3 + i10) {
                        break;
                    }
                    i11++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        PackageInfo packageInfoA = com.baidu.mshield.b.e.c.a(context, strOptString, 0);
                        JSONObject jSONObject3 = new JSONObject();
                        if (packageInfoA == null) {
                            jSONObject3.put("0", -1);
                            jSONObject3.put("1", "");
                            jSONObject3.put("2", 0);
                            jSONObject3.put("3", 0);
                        } else {
                            jSONObject3.put("0", 0);
                            jSONObject3.put("1", packageInfoA.versionName);
                            jSONObject3.put("2", packageInfoA.firstInstallTime);
                            jSONObject3.put("3", packageInfoA.lastUpdateTime);
                        }
                        jSONObject2.put(next, jSONObject3);
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            d.a(th);
            return jSONObject2;
        }
    }

    public final JSONObject a(JSONObject jSONObject, int i3, int i10) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            int i11 = 1;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (i11 < i3) {
                    i11++;
                } else {
                    if (i11 >= i3 + i10) {
                        break;
                    }
                    i11++;
                    String strOptString = jSONObject.optString(next);
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject2.put(next, new JSONObject(this.f19243b.a(strOptString)));
                    }
                }
            }
            return jSONObject2;
        } catch (Throwable th) {
            d.a(th);
            return jSONObject2;
        }
    }

    public final void a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        PackageInfo packageInfoA;
        try {
            if (!a.a(this.c, jSONObject2, "1", 0, 1, jSONObject2.optInt("4", 0)) || (packageInfoA = com.baidu.mshield.b.e.c.a(context, com.baidu.xclient.gdid.c.a().a(context), 0)) == null) {
                jSONObject.put(String.valueOf(20), 0);
            } else {
                jSONObject.put(String.valueOf(20), packageInfoA.firstInstallTime);
            }
            a(jSONObject, 52, this.f19243b.d());
            jSONObject.put(String.valueOf(54), this.f19243b.c());
            a(jSONObject, 58, this.f19243b.b());
            String[] strArrA = a.a(this.f19243b.b("/proc/cpuinfo"));
            a(jSONObject, 60, strArrA[0]);
            a(jSONObject, 61, strArrA[1]);
            jSONObject.put(String.valueOf(62), d.c());
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(Context context, JSONObject jSONObject, boolean z10) {
        String strN;
        int iOptInt;
        int iV;
        int i3;
        try {
            JSONObject jSONObject2 = new JSONObject(f.a().g());
            int i10 = 20;
            if (z10) {
                strN = jSONObject2.optString("9");
                iOptInt = jSONObject2.optInt("x", 20);
                iV = f.a().w();
                i3 = 22;
            } else {
                strN = f.a().n();
                iOptInt = jSONObject2.optInt("y", 20);
                iV = f.a().v();
                i3 = 21;
            }
            String strD = strN;
            int i11 = iV;
            int i12 = i3;
            if (iOptInt <= 20 && iOptInt != 0) {
                i10 = iOptInt;
            }
            if (a.a(this.c, jSONObject2, "", 0, 1, jSONObject2.optInt("4", 0))) {
                if (!TextUtils.isEmpty(strD)) {
                    strD = this.f19243b.d(strD);
                }
                if (TextUtils.isEmpty(strD)) {
                    jSONObject.put(String.valueOf(i12), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strD);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairA = a.a(i11, length, i10);
                int iIntValue = ((Integer) pairA.first).intValue();
                int iIntValue2 = ((Integer) pairA.second).intValue();
                jSONObject.put(String.valueOf(i12), a(context, jSONObject3, iIntValue, iIntValue2));
                int i13 = iIntValue + iIntValue2;
                if (i13 <= length) {
                    length = i13;
                }
                if (z10) {
                    f.a().h(length);
                } else {
                    f.a().g(length);
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            a(jSONObject, 3, this.f19243b.f());
            a(jSONObject, 4, com.baidu.xclient.gdid.c.a().c("mod"));
            a(jSONObject, 5, this.f19243b.k());
            a(jSONObject, 6, this.f19243b.j());
            a(jSONObject, 7, this.f19243b.i());
            a(jSONObject, 8, this.f19243b.h());
            a(jSONObject, 9, this.f19243b.g());
            a(jSONObject, 50, this.f19243b.c("ro.build.fingerprint"));
            a(jSONObject, 53, com.baidu.xclient.gdid.c.a().c("arv"));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, int i3, String str) {
        try {
            String strValueOf = String.valueOf(i3);
            if (str == null) {
                str = "";
            }
            jSONObject.put(strValueOf, str);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (a.a(this.c, jSONObject2, "2", 0, 1, jSONObject2.optInt("4", 0))) {
                String[] strArrSplit = this.f19243b.e(Environment.getExternalStorageDirectory().getAbsolutePath()).split("\\|");
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    jSONObject.put(String.valueOf(10), 0);
                } else {
                    jSONObject.put(String.valueOf(10), Long.valueOf(strArrSplit[0]));
                }
                if (!TextUtils.isEmpty(strArrSplit[1])) {
                    jSONObject.put(String.valueOf(11), Long.valueOf(strArrSplit[1]));
                    return;
                }
            } else {
                jSONObject.put(String.valueOf(10), 0);
            }
            jSONObject.put(String.valueOf(11), 0);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(JSONObject jSONObject, boolean z10) {
        boolean zA;
        String strO;
        int iOptInt;
        int iX;
        int i3;
        try {
            JSONObject jSONObject2 = new JSONObject(f.a().g());
            int iOptInt2 = jSONObject2.optInt("4", 0);
            int i10 = 20;
            if (z10) {
                zA = a.a(this.c, jSONObject2, "", 0, 1, iOptInt2);
                strO = jSONObject2.optString("10");
                iOptInt = jSONObject2.optInt(az.aG, 20);
                iX = f.a().y();
                i3 = 59;
            } else {
                zA = a.a(this.c, jSONObject2, "", 0, 1, iOptInt2);
                strO = f.a().o();
                iOptInt = jSONObject2.optInt("z", 20);
                iX = f.a().x();
                i3 = 56;
            }
            if (iOptInt <= 20 && iOptInt != 0) {
                i10 = iOptInt;
            }
            if (zA) {
                if (!TextUtils.isEmpty(strO)) {
                    strO = this.f19243b.d(strO);
                }
                if (TextUtils.isEmpty(strO)) {
                    jSONObject.put(String.valueOf(i3), new JSONObject());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(strO);
                int length = jSONObject3.length();
                Pair<Integer, Integer> pairA = a.a(iX, length, i10);
                int iIntValue = ((Integer) pairA.first).intValue();
                int iIntValue2 = ((Integer) pairA.second).intValue();
                jSONObject.put(String.valueOf(i3), a(jSONObject3, iIntValue, iIntValue2));
                int i11 = iIntValue + iIntValue2;
                if (i11 <= length) {
                    length = i11;
                }
                if (z10) {
                    f.a().j(length);
                } else {
                    f.a().i(length);
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }
}

package com.baidu.mshield.rp.a;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18392b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18394e;

    public static String a(a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", aVar.f18391a);
            jSONObject.put("1", aVar.c);
            jSONObject.put("2", aVar.f18393d);
            jSONObject.put("3", aVar.f18394e);
            jSONObject.put("4", aVar.f18392b);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return jSONObject.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
            if (getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f18393d;
            if (str == null) {
                if (aVar.f18393d != null) {
                    return false;
                }
            } else if (!str.equals(aVar.f18393d)) {
                return false;
            }
            String str2 = this.f18394e;
            if (str2 == null) {
                if (aVar.f18394e != null) {
                    return false;
                }
            } else if (!str2.equals(aVar.f18394e)) {
                return false;
            }
            String str3 = this.f18392b;
            if (str3 == null) {
                if (aVar.f18392b != null) {
                    return false;
                }
            } else if (!str3.equals(aVar.f18392b)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public int hashCode() {
        int iHashCode = 0;
        try {
            String str = this.f18393d;
            int iHashCode2 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f18394e;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f18392b;
            if (str3 != null) {
                iHashCode = str3.hashCode();
            }
            return iHashCode3 + iHashCode;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return 0;
        }
    }

    public static a a(String str) {
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.f18391a = jSONObject.optString("0");
            aVar.c = jSONObject.optString("1");
            aVar.f18393d = jSONObject.optString("2");
            aVar.f18394e = jSONObject.optString("3");
            aVar.f18392b = jSONObject.optString("4");
            return aVar;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }
}

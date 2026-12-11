package com.baidu.mshield.x0.j;

import com.baidu.mshield.x0.b.d;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18510b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18512e;

    public static b a(String str) {
        b bVar = new b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            bVar.f18509a = jSONObject.optString("0");
            bVar.c = jSONObject.optString("1");
            bVar.f18511d = jSONObject.optString("2");
            bVar.f18512e = jSONObject.optString("3");
            bVar.f18510b = jSONObject.optString("4");
            return bVar;
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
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
            b bVar = (b) obj;
            String str = this.f18511d;
            if (str == null) {
                if (bVar.f18511d != null) {
                    return false;
                }
            } else if (!str.equals(bVar.f18511d)) {
                return false;
            }
            String str2 = this.f18512e;
            if (str2 == null) {
                if (bVar.f18512e != null) {
                    return false;
                }
            } else if (!str2.equals(bVar.f18512e)) {
                return false;
            }
            String str3 = this.f18510b;
            if (str3 == null) {
                if (bVar.f18510b != null) {
                    return false;
                }
            } else if (!str3.equals(bVar.f18510b)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public int hashCode() {
        int iHashCode = 1;
        try {
            String str = this.f18511d;
            int iHashCode2 = 0;
            int iHashCode3 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f18512e;
            iHashCode = (str2 == null ? 0 : str2.hashCode()) + iHashCode3;
            int i3 = iHashCode * 31;
            String str3 = this.f18510b;
            if (str3 != null) {
                iHashCode2 = str3.hashCode();
            }
            return i3 + iHashCode2;
        } catch (Throwable th) {
            d.a(th);
            return iHashCode;
        }
    }
}

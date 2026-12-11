package com.baidu.mapsdkplatform.comapi.favrite;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comjni.map.favorite.NAFavorite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f18123b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NAFavorite f18124a = null;
    private boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18125d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Vector<String> f18126e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Vector<String> f18127f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18128g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f18129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f18130i;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.favrite.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0100a implements Comparator<String> {
        public C0100a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str2.compareTo(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f18133b;
        private long c;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f18133b = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            this.c = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return this.c - this.f18133b > 1000;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18135b;
        private long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f18136d;

        private c() {
            this.c = 5000L;
            this.f18136d = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            return TextUtils.isEmpty(this.f18135b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str) {
            this.f18135b = str;
            this.f18136d = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a() {
            return this.f18135b;
        }
    }

    private a() {
        this.f18129h = new c();
        this.f18130i = new b();
    }

    public static a a() {
        if (f18123b == null) {
            synchronized (a.class) {
                try {
                    if (f18123b == null) {
                        a aVar = new a();
                        f18123b = aVar;
                        aVar.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18123b;
    }

    public static boolean g() {
        NAFavorite nAFavorite;
        a aVar = f18123b;
        return (aVar == null || (nAFavorite = aVar.f18124a) == null || !nAFavorite.d()) ? false : true;
    }

    private boolean h() {
        if (this.f18124a == null) {
            NAFavorite nAFavorite = new NAFavorite();
            this.f18124a = nAFavorite;
            if (nAFavorite.a() == 0) {
                this.f18124a = null;
                return false;
            }
            j();
            i();
        }
        return true;
    }

    private boolean i() {
        if (this.f18124a == null) {
            return false;
        }
        String str = SysOSUtil.getModuleFileName() + "/";
        this.f18124a.a(1);
        return this.f18124a.a(str, "fav_poi", "fifo", 10, 501, -1);
    }

    private void j() {
        this.c = false;
        this.f18125d = false;
    }

    public void b() {
        a aVar = f18123b;
        if (aVar != null) {
            NAFavorite nAFavorite = aVar.f18124a;
            if (nAFavorite != null) {
                nAFavorite.b();
                f18123b.f18124a = null;
            }
            f18123b = null;
        }
    }

    public synchronized boolean c() {
        if (this.f18124a == null) {
            return false;
        }
        j();
        boolean zC = this.f18124a.c();
        g();
        return zC;
    }

    public ArrayList<String> d() {
        String strB;
        if (this.f18124a == null) {
            return null;
        }
        if (this.f18125d && this.f18127f != null) {
            return new ArrayList<>(this.f18127f);
        }
        try {
            Bundle bundle = new Bundle();
            this.f18124a.a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f18127f;
                if (vector == null) {
                    this.f18127f = new Vector<>();
                } else {
                    vector.clear();
                }
                for (int i3 = 0; i3 < stringArray.length; i3++) {
                    if (!stringArray[i3].equals("data_version") && (strB = this.f18124a.b(stringArray[i3])) != null && !strB.equals("")) {
                        this.f18127f.add(stringArray[i3]);
                    }
                }
                if (this.f18127f.size() > 0) {
                    try {
                        Collections.sort(this.f18127f, new C0100a());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.f18125d = true;
                }
            } else {
                Vector<String> vector2 = this.f18127f;
                if (vector2 != null) {
                    vector2.clear();
                    this.f18127f = null;
                }
            }
            Vector<String> vector3 = this.f18127f;
            if (vector3 != null && !vector3.isEmpty()) {
                return new ArrayList<>(this.f18127f);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public ArrayList<String> e() {
        if (this.f18124a == null) {
            return null;
        }
        if (this.c && this.f18126e != null) {
            return new ArrayList<>(this.f18126e);
        }
        try {
            Bundle bundle = new Bundle();
            this.f18124a.a(bundle);
            String[] stringArray = bundle.getStringArray("rstString");
            if (stringArray != null) {
                Vector<String> vector = this.f18126e;
                if (vector == null) {
                    this.f18126e = new Vector<>();
                } else {
                    vector.clear();
                }
                for (String str : stringArray) {
                    if (!str.equals("data_version")) {
                        this.f18126e.add(str);
                    }
                }
                if (this.f18126e.size() > 0) {
                    try {
                        Collections.sort(this.f18126e, new C0100a());
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    this.c = true;
                }
            } else {
                Vector<String> vector2 = this.f18126e;
                if (vector2 != null) {
                    vector2.clear();
                    this.f18126e = null;
                }
            }
            Vector<String> vector3 = this.f18126e;
            if (vector3 == null || vector3.size() == 0) {
                return null;
            }
            return new ArrayList<>(this.f18126e);
        } catch (Exception unused) {
            return null;
        }
    }

    public String f() {
        String strB;
        if (this.f18130i.c() && !this.f18129h.c() && !this.f18129h.b()) {
            return this.f18129h.a();
        }
        this.f18130i.a();
        if (this.f18124a == null) {
            return null;
        }
        ArrayList<String> arrayListD = d();
        JSONObject jSONObject = new JSONObject();
        if (arrayListD != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                int i3 = 0;
                for (String str : arrayListD) {
                    if (str != null && !str.equals("data_version") && (strB = this.f18124a.b(str)) != null && !strB.equals("")) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strB).optJSONObject("Fav_Sync");
                        jSONObjectOptJSONObject.put("key", str);
                        jSONArray.put(i3, jSONObjectOptJSONObject);
                        i3++;
                    }
                }
                if (i3 > 0) {
                    jSONObject.put("favcontents", jSONArray);
                    jSONObject.put("favpoinum", i3);
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        this.f18130i.b();
        this.f18129h.a(jSONObject.toString());
        return this.f18129h.a();
    }

    public FavSyncPoi b(String str) {
        if (this.f18124a != null && str != null && !str.equals("")) {
            try {
                if (!c(str)) {
                    return null;
                }
                FavSyncPoi favSyncPoi = new FavSyncPoi();
                String strB = this.f18124a.b(str);
                if (strB != null && !strB.equals("")) {
                    JSONObject jSONObject = new JSONObject(strB);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Fav_Sync");
                    String strOptString = jSONObject.optString("Fav_Content");
                    favSyncPoi.f18116b = jSONObjectOptJSONObject.optString("uspoiname");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pt");
                    favSyncPoi.c = new Point(jSONObjectOptJSONObject2.optInt("x"), jSONObjectOptJSONObject2.optInt("y"));
                    favSyncPoi.f18118e = jSONObjectOptJSONObject.optString("ncityid");
                    favSyncPoi.f18119f = jSONObjectOptJSONObject.optString("uspoiuid");
                    favSyncPoi.f18120g = jSONObjectOptJSONObject.optInt("npoitype");
                    favSyncPoi.f18117d = jSONObjectOptJSONObject.optString("addr");
                    favSyncPoi.f18121h = jSONObjectOptJSONObject.optString("addtimesec");
                    favSyncPoi.f18122i = jSONObjectOptJSONObject.optBoolean("bdetail");
                    favSyncPoi.j = strOptString;
                    favSyncPoi.f18115a = str;
                    return favSyncPoi;
                }
                return null;
            } catch (NullPointerException e10) {
                e10.printStackTrace();
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public boolean c(String str) {
        return (this.f18124a == null || str == null || str.equals("") || !this.f18124a.c(str)) ? false : true;
    }

    public synchronized int a(String str, FavSyncPoi favSyncPoi) {
        if (this.f18124a == null) {
            return 0;
        }
        if (str != null && !str.equals("") && favSyncPoi != null) {
            j();
            ArrayList<String> arrayListE = e();
            if ((arrayListE != null ? arrayListE.size() : 0) + 1 > 500) {
                return -2;
            }
            if (arrayListE != null && arrayListE.size() > 0) {
                Iterator<String> it = arrayListE.iterator();
                while (it.hasNext()) {
                    FavSyncPoi favSyncPoiB = b(it.next());
                    if (favSyncPoiB != null && str.equals(favSyncPoiB.f18116b)) {
                        return -1;
                    }
                }
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    favSyncPoi.f18116b = str;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String str2 = strValueOf + "_" + favSyncPoi.hashCode();
                    favSyncPoi.f18121h = strValueOf;
                    favSyncPoi.f18115a = str2;
                    jSONObject.put("bdetail", favSyncPoi.f18122i);
                    jSONObject.put("uspoiname", favSyncPoi.f18116b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", favSyncPoi.c.getDoubleX());
                    jSONObject2.put("y", favSyncPoi.c.getDoubleY());
                    jSONObject.put("pt", jSONObject2);
                    jSONObject.put("ncityid", favSyncPoi.f18118e);
                    jSONObject.put("npoitype", favSyncPoi.f18120g);
                    jSONObject.put("uspoiuid", favSyncPoi.f18119f);
                    jSONObject.put("addr", favSyncPoi.f18117d);
                    jSONObject.put("addtimesec", favSyncPoi.f18121h);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Fav_Sync", jSONObject);
                    jSONObject3.put("Fav_Content", favSyncPoi.j);
                    if (this.f18124a.a(str2, jSONObject3.toString())) {
                        j();
                        g();
                        return 1;
                    }
                    g();
                    return 0;
                } catch (JSONException unused) {
                    g();
                    return 0;
                }
            } catch (Throwable th) {
                g();
                throw th;
            }
        }
        return -1;
    }

    public synchronized boolean b(String str, FavSyncPoi favSyncPoi) {
        boolean z10 = false;
        if (this.f18124a != null && str != null && !str.equals("") && favSyncPoi != null) {
            if (!c(str)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uspoiname", favSyncPoi.f18116b);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x", favSyncPoi.c.getDoubleX());
                jSONObject2.put("y", favSyncPoi.c.getDoubleY());
                jSONObject.put("pt", jSONObject2);
                jSONObject.put("ncityid", favSyncPoi.f18118e);
                jSONObject.put("npoitype", favSyncPoi.f18120g);
                jSONObject.put("uspoiuid", favSyncPoi.f18119f);
                jSONObject.put("addr", favSyncPoi.f18117d);
                String strValueOf = String.valueOf(System.currentTimeMillis());
                favSyncPoi.f18121h = strValueOf;
                jSONObject.put("addtimesec", strValueOf);
                jSONObject.put("bdetail", false);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Fav_Sync", jSONObject);
                jSONObject3.put("Fav_Content", favSyncPoi.j);
                j();
                NAFavorite nAFavorite = this.f18124a;
                if (nAFavorite != null && nAFavorite.b(str, jSONObject3.toString())) {
                    z10 = true;
                }
                return z10;
            } catch (JSONException unused) {
                return false;
            }
        }
        return false;
    }

    public synchronized boolean a(String str) {
        if (this.f18124a == null) {
            return false;
        }
        if (str != null && !str.equals("")) {
            if (!c(str)) {
                return false;
            }
            j();
            return this.f18124a.a(str);
        }
        return false;
    }
}

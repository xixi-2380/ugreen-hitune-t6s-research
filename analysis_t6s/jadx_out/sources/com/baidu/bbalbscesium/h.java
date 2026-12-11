package com.baidu.bbalbscesium;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15892b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f15893a;
    private Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.baidu.bbalbscesium.f.a.C0082a f15894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.baidu.bbalbscesium.b.c f15895e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String[] f15896a = {"V", "O", "0"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f15897b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f15898d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f15899e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f15900f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f15901g = 1;

        public String b() {
            String str = this.c;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            StringBuilder sb2 = new StringBuilder();
            o.B(sb2, this.f15897b, "|", str);
            if ("V".equals(str)) {
                sb2.append(this.f15898d);
            }
            if (!TextUtils.isEmpty(this.f15900f)) {
                sb2.append(this.f15900f);
            }
            return sb2.toString().trim();
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f15901g == aVar.f15901g && this.f15897b.equals(aVar.f15897b) && this.c.equals(aVar.c) && this.f15898d.equals(aVar.f15898d) && ((str = this.f15900f) == (str2 = aVar.f15900f) || (str != null && str.equals(str2)))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f15897b, this.c, this.f15898d, this.f15900f, Integer.valueOf(this.f15901g)});
        }

        public String a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dik", this.f15897b);
                jSONObject.put("v270fk", this.c);
                jSONObject.put("cck", this.f15898d);
                jSONObject.put("vsk", this.f15901g);
                jSONObject.put("ctk", this.f15899e);
                jSONObject.put("ek", this.f15900f);
                return jSONObject.toString();
            } catch (JSONException e10) {
                com.baidu.bbalbscesium.g.c.a(e10);
                return null;
            }
        }
    }

    public h(Context context, com.baidu.bbalbscesium.f.a aVar, c cVar) {
        if (context == null) {
            throw new NullPointerException("context should not be null!!!");
        }
        this.c = context.getApplicationContext();
        com.baidu.bbalbscesium.f.a.C0082a c0082aA = aVar.b().a("bohrium");
        this.f15894d = c0082aA;
        c0082aA.a();
        this.f15893a = cVar;
        a(aVar);
    }

    private static String c(String str) {
        try {
            return new com.baidu.bbalbscesium.g.a("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567=", false, false).a(new com.baidu.bbalbscesium.a.a().a(str.getBytes("UTF-8")));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public a a() {
        a aVar;
        com.baidu.bbalbscesium.b.a.d dVar = new com.baidu.bbalbscesium.b.a.d();
        dVar.f15772a = true;
        List<com.baidu.bbalbscesium.b.a> listA = this.f15895e.a();
        Collections.sort(listA, com.baidu.bbalbscesium.b.a.c);
        List<b> listB = this.f15893a.b(this.c);
        if (listB == null) {
            return null;
        }
        for (b bVar : listB) {
            if (!bVar.f15762d && bVar.c) {
                Iterator<com.baidu.bbalbscesium.b.a> it = listA.iterator();
                while (it.hasNext()) {
                    com.baidu.bbalbscesium.b.a.e eVarA = it.next().a(bVar.f15760a.packageName, dVar);
                    if (eVarA != null && eVarA.a() && (aVar = eVarA.f15773a) != null) {
                        return aVar;
                    }
                }
            }
        }
        return null;
    }

    public a b(String str) {
        String strA = com.baidu.bbalbscesium.e.b.a(("com.baidu" + a(this.c)).getBytes(), true);
        a aVar = new a();
        aVar.f15899e = System.currentTimeMillis();
        aVar.f15901g = 1;
        aVar.f15897b = strA;
        aVar.c = "E";
        aVar.f15898d = c(strA);
        aVar.f15900f = "RO";
        return aVar;
    }

    public a a(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("arg non-nullable is expected");
        }
        a aVar = new a();
        aVar.f15899e = System.currentTimeMillis();
        aVar.f15901g = 1;
        try {
            aVar.c = fVar.f15879b.substring(0, 1);
            aVar.f15897b = fVar.f15878a;
            aVar.f15898d = c(fVar.f15878a);
            for (String str : a.f15896a) {
                if (str.equals(aVar.c)) {
                    return aVar;
                }
            }
            String str2 = fVar.f15879b;
            if (str2 != null && str2.length() >= 2) {
                aVar.f15900f = fVar.f15879b.substring(1);
            }
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("dik", "");
            String strOptString2 = jSONObject.optString("cck", "");
            long jOptLong = jSONObject.optLong("ctk", 0L);
            int iOptInt = jSONObject.optInt("vsk", 1);
            String strOptString3 = jSONObject.optString("ek", "");
            String strOptString4 = jSONObject.optString("v270fk", "V");
            if (!TextUtils.isEmpty(strOptString)) {
                a aVar = new a();
                aVar.f15897b = strOptString;
                aVar.f15898d = strOptString2;
                aVar.f15899e = jOptLong;
                aVar.f15901g = iOptInt;
                aVar.f15900f = strOptString3;
                aVar.c = strOptString4;
                return aVar;
            }
        } catch (Exception e10) {
            com.baidu.bbalbscesium.g.c.a(e10);
        }
        return null;
    }

    public static a a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strC = c(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVar = new a();
                aVar.f15897b = str;
                aVar.f15898d = strC;
                aVar.f15899e = jCurrentTimeMillis;
                aVar.f15901g = 1;
                aVar.f15900f = str3;
                aVar.c = str2;
                return aVar;
            } catch (Exception e10) {
                com.baidu.bbalbscesium.g.c.a(e10);
            }
        }
        return null;
    }

    private String a(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    private void a(com.baidu.bbalbscesium.f.a aVar) {
        com.baidu.bbalbscesium.b.c cVar = new com.baidu.bbalbscesium.b.c(new com.baidu.bbalbscesium.a());
        com.baidu.bbalbscesium.b.a.C0080a c0080a = new com.baidu.bbalbscesium.b.a.C0080a();
        c0080a.f15767a = this.c;
        c0080a.f15768b = aVar;
        com.baidu.bbalbscesium.b.a.c cVar2 = new com.baidu.bbalbscesium.b.a.c();
        for (com.baidu.bbalbscesium.b.a aVar2 : cVar.a()) {
            aVar2.a(c0080a);
            aVar2.a(cVar2);
        }
        this.f15895e = cVar;
    }
}

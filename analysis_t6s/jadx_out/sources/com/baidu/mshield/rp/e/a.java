package com.baidu.mshield.rp.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.utility.b;
import com.baidu.mshield.utility.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f18409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerC0103a f18410b = new HandlerC0103a(e.a());
    public com.baidu.mshield.sharedpreferences.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f18411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.baidu.mshield.rp.d.a.a f18412e;

    /* JADX INFO: renamed from: com.baidu.mshield.rp.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class HandlerC0103a extends Handler {
        public HandlerC0103a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        a.this.f();
                        break;
                    case 1:
                        com.baidu.mshield.rp.b.a.a(a.this.f18411d).a((com.baidu.mshield.rp.c.a) message.obj);
                        com.baidu.mshield.b.c.a.b("sj-trigger report f ACTION_REPORT_RECORD");
                        Message message2 = new Message();
                        message2.what = 10;
                        sendMessage(message2);
                        break;
                    case 2:
                        com.baidu.mshield.b.c.a.b("sj-trigger reportACTION_REPORT_DATA");
                        a.this.c();
                        a.this.f();
                        a.this.a(0, com.baidu.mshield.utility.a.f(a.this.f18411d));
                        break;
                    case 3:
                        com.baidu.mshield.rp.a.a aVar = (com.baidu.mshield.rp.a.a) message.obj;
                        if (aVar != null) {
                            a.this.b(aVar);
                            break;
                        }
                        break;
                    case 4:
                        String strValueOf = String.valueOf(message.obj);
                        if (!TextUtils.isEmpty(strValueOf)) {
                            com.baidu.mshield.rp.b.a.a(a.this.f18411d).a(com.baidu.mshield.b.f.e.a(strValueOf));
                        }
                        break;
                    case 5:
                        a.this.c();
                        a.this.d();
                        Message message3 = new Message();
                        message3.what = 10;
                        sendMessage(message3);
                        break;
                    case 6:
                        a aVar2 = a.this;
                        aVar2.a(1, com.baidu.mshield.utility.a.f(aVar2.f18411d));
                        break;
                    case 7:
                        a.this.f();
                        a aVar3 = a.this;
                        aVar3.a(1, com.baidu.mshield.utility.a.f(aVar3.f18411d));
                        break;
                    case 8:
                        a aVar4 = a.this;
                        aVar4.a(3, com.baidu.mshield.utility.a.f(aVar4.f18411d));
                        break;
                    case 9:
                        a.this.a(0, 2);
                        break;
                    case 10:
                        int iF = com.baidu.mshield.utility.a.f(a.this.f18411d);
                        if (2 == iF) {
                            com.baidu.mshield.b.c.a.b("sj-trigger report wifi ");
                            if (com.baidu.mshield.rp.b.a.a(a.this.f18411d).b() < com.baidu.mshield.sharedpreferences.a.a(a.this.f18411d).A()) {
                                List<com.baidu.mshield.rp.c.a> listA = com.baidu.mshield.rp.b.a.a(a.this.f18411d).a(true, iF);
                                com.baidu.mshield.b.c.a.b("sj-trigger report Dela " + listA.size());
                                if (listA.size() > 0) {
                                    com.baidu.mshield.b.c.a.b("sj-trigger reportde condi");
                                    a.this.a(0, iF);
                                }
                            } else {
                                com.baidu.mshield.b.c.a.b("sj-trigger reportrc condi");
                                a.this.a(0, iF);
                            }
                        } else if (1 == iF) {
                            com.baidu.mshield.b.c.a.b("sj-trigger reportde re");
                            a.this.a(4, iF);
                        }
                        break;
                    case 11:
                        String strValueOf2 = String.valueOf(message.obj);
                        if (!a.this.f18412e.a(new JSONArray().put(com.baidu.mshield.utility.a.a(a.this.f18411d, new JSONObject(strValueOf2))).toString(), a.this.a(new JSONObject(strValueOf2)), "3")) {
                            com.baidu.mshield.utility.a.a(a.this.f18411d, strValueOf2);
                        }
                        break;
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        }
    }

    public a(Context context) {
        this.f18411d = context.getApplicationContext();
        this.c = com.baidu.mshield.sharedpreferences.a.a(context);
        this.f18412e = new com.baidu.mshield.rp.d.a.a(this.f18411d);
    }

    public final void f() {
        try {
            List<com.baidu.mshield.rp.a.a> listU = this.c.u();
            if (listU == null) {
                return;
            }
            Iterator<com.baidu.mshield.rp.a.a> it = listU.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public void a() {
        Message message = new Message();
        message.what = 7;
        a(message);
    }

    public final void b() {
        this.f18412e.a();
        this.c.b(System.currentTimeMillis());
    }

    public final void c() {
        if (System.currentTimeMillis() - this.c.E() < 86400000) {
            return;
        }
        b();
    }

    public final void d() {
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.f18411d);
            int iV = aVarA.v();
            com.baidu.mshield.b.c.a.b(" 2" + Integer.toString(iV));
            long jCurrentTimeMillis = System.currentTimeMillis() - aVarA.w();
            long j = (long) (iV * 3600000);
            if (jCurrentTimeMillis < j) {
                com.baidu.mshield.utility.a.a(this.f18411d, j - jCurrentTimeMillis);
                return;
            }
            b.a(this.f18411d).b();
            com.baidu.mshield.utility.a.a(this.f18411d, j);
            aVarA.a(System.currentTimeMillis());
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public final boolean e() {
        com.baidu.mshield.b.c.a.b("checkReportFail,sFailTime=" + f18409a);
        if (f18409a > 0) {
            if (System.currentTimeMillis() - f18409a < 300000) {
                com.baidu.mshield.b.c.a.b("checkReportFail:false");
                return false;
            }
            f18409a = 0L;
        }
        com.baidu.mshield.b.c.a.b("checkReportFail:true");
        return true;
    }

    public final List<com.baidu.mshield.rp.c.a> b(int i3, int i10) {
        if (i3 == 0 && i10 == 2) {
            return com.baidu.mshield.rp.b.a.a(this.f18411d).b(i10);
        }
        return null;
    }

    public final void a(int i3, int i10) {
        List<com.baidu.mshield.rp.c.a> listB;
        try {
            if (i10 == 0) {
                com.baidu.mshield.b.c.a.b("sj-trigger EVENT_NETWORK_NONE ");
                return;
            }
            if (i3 == 1) {
                listB = com.baidu.mshield.rp.b.a.a(this.f18411d).a();
                if (1 == i10) {
                    com.baidu.mshield.b.c.a.b("sj-trigger report 3g " + listB.size());
                }
            } else if (i3 == 3) {
                listB = com.baidu.mshield.rp.b.a.a(this.f18411d).a(false, i10);
            } else if (i3 == 4) {
                List<com.baidu.mshield.rp.c.a> listA = com.baidu.mshield.rp.b.a.a(this.f18411d).a(true, i10);
                com.baidu.mshield.b.c.a.b("sj-trigger report 3g to report " + listA.size());
                listB = listA;
            } else {
                listB = com.baidu.mshield.rp.b.a.a(this.f18411d).b(i10);
            }
            if (listB != null && listB.size() > 0) {
                long jF = this.c.F();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jG = this.c.G();
                int iC = this.c.C();
                if (jG == 0) {
                    this.c.d(jCurrentTimeMillis);
                    jG = jCurrentTimeMillis;
                }
                com.baidu.mshield.b.c.a.b("begintime : " + jCurrentTimeMillis);
                com.baidu.mshield.b.c.a.b("last rp len : " + jF);
                if (jCurrentTimeMillis - jG < 86400000) {
                    if (i3 == 3) {
                        int iJ = this.c.J();
                        if (iJ >= 5) {
                            return;
                        } else {
                            this.c.o(iJ + 1);
                        }
                    }
                    if (jF > iC * 1048576) {
                        com.baidu.mshield.b.c.a.b("rp over limit : maxday :  : " + jF);
                        return;
                    }
                } else {
                    this.c.c(0L);
                    this.c.d(jCurrentTimeMillis);
                    if (i3 == 3) {
                        this.c.o(0);
                    }
                }
                a(listB, i10, jF);
                List<com.baidu.mshield.rp.c.a> listB2 = b(i3, i10);
                while (listB2 != null && listB2.size() != 0) {
                    a(listB2, i10, jF);
                    if (!e()) {
                        com.baidu.mshield.b.c.a.b("324 checkReportFail");
                        return;
                    }
                    listB2 = b(i3, i10);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(com.baidu.mshield.rp.a.a aVar) {
        try {
            String strM = this.c.m(aVar.f18394e);
            com.baidu.mshield.rp.c.a aVar2 = new com.baidu.mshield.rp.c.a();
            aVar2.f18399b = aVar.f18394e;
            aVar2.f18403g = 0;
            aVar2.c = 1;
            aVar2.f18401e = System.currentTimeMillis();
            aVar2.f18402f = 1;
            aVar2.f18400d = com.baidu.mshield.utility.a.a(this.f18411d, aVar, strM, false).toString();
            com.baidu.mshield.rp.b.a.a(this.f18411d).a(aVar2);
            this.c.a(aVar.f18394e, true);
            String strA = com.baidu.mshield.b.f.e.a(com.baidu.mshield.utility.a.e(this.f18411d).toString());
            if (com.baidu.mshield.rp.b.a.a(this.f18411d).b(strA)) {
                aVar2.f18399b = "1067001";
                Context context = this.f18411d;
                aVar2.f18400d = com.baidu.mshield.utility.a.a(context, aVar.f18391a, aVar.c, "1067001", com.baidu.mshield.utility.a.e(context).toString()).toString();
                com.baidu.mshield.rp.b.a.a(this.f18411d).a(aVar2);
                com.baidu.mshield.rp.b.a.a(this.f18411d).a(strA);
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public void a(boolean z10) {
        Message message = new Message();
        message.what = 5;
        a(message);
    }

    public void a(Message message) {
        this.f18410b.sendMessage(message);
    }

    public final String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Common_section");
            if (jSONObject2 != null && jSONObject2.has("12")) {
                return jSONObject2.optString("12", "");
            }
            return null;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }

    public final void a(List<com.baidu.mshield.rp.c.a> list, int i3, long j) {
        try {
            int iB = this.c.B();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            for (com.baidu.mshield.rp.c.a aVar : list) {
                try {
                    String string = com.baidu.mshield.utility.a.a(this.f18411d, new JSONObject(aVar.f18400d)).toString();
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        int length = string.length() + i10;
                        if (length >= 1048576 * iB) {
                            com.baidu.mshield.b.c.a.b("rp once over limit : maxOnece : " + iB + " : " + length);
                            break;
                        }
                        arrayList.add(Integer.valueOf(aVar.f18398a));
                        arrayList2.add(new com.baidu.mshield.rp.c.b(jSONObject, aVar.j, aVar.f18398a));
                        i10 = length;
                    } catch (Throwable th) {
                        com.baidu.mshield.utility.a.a(th);
                    }
                } catch (Throwable th2) {
                    com.baidu.mshield.utility.a.a(th2);
                }
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                com.baidu.mshield.rp.c.b bVar = (com.baidu.mshield.rp.c.b) arrayList2.get(i11);
                if (bVar != null) {
                    String strB = bVar.b();
                    if (TextUtils.isEmpty(strB)) {
                        jSONArray.put(bVar.a());
                        arrayList3.add(Integer.valueOf(bVar.c()));
                    } else {
                        if (map.containsKey(strB)) {
                            JSONArray jSONArray2 = (JSONArray) map.get(strB);
                            if (jSONArray2 == null) {
                                jSONArray2 = new JSONArray();
                            }
                            jSONArray2.put(bVar.a());
                            map.put(strB, jSONArray2);
                        } else {
                            JSONArray jSONArray3 = new JSONArray();
                            jSONArray3.put(bVar.a());
                            map.put(strB, jSONArray3);
                        }
                        ArrayList arrayList4 = (ArrayList) map2.get(strB);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(Integer.valueOf(bVar.c()));
                        map2.put(strB, arrayList4);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                if (this.f18412e.a(jSONArray.toString(), null, "1")) {
                    com.baidu.mshield.rp.b.a.a(this.f18411d).a(arrayList3);
                } else {
                    f18409a = System.currentTimeMillis();
                    com.baidu.mshield.b.c.a.b("427 report fail,sFailTime = " + f18409a);
                }
            }
            if (map.size() > 0) {
                for (String str : map.keySet()) {
                    JSONArray jSONArray4 = (JSONArray) map.get(str);
                    if (jSONArray4 != null && jSONArray4.length() > 0) {
                        if (this.f18412e.a(jSONArray4.toString(), str, "2")) {
                            com.baidu.mshield.rp.b.a.a(this.f18411d).a((List<Integer>) map2.get(str));
                        } else {
                            f18409a = System.currentTimeMillis();
                            com.baidu.mshield.b.c.a.b("441 report fail,sFailTime = " + f18409a);
                        }
                    }
                }
            }
            com.baidu.mshield.rp.b.a.a(this.f18411d).c();
            if (2 != i3) {
                this.c.c(((long) i10) + j);
            }
        } catch (Throwable th3) {
            com.baidu.mshield.utility.a.a(th3);
        }
    }

    public final void a(com.baidu.mshield.rp.a.a aVar) {
        try {
            String strA = com.baidu.mshield.utility.a.a();
            if ("4.1.4".equals(this.c.D())) {
                com.baidu.mshield.b.c.a.b("same version=4.1.4");
                if (this.c.j(aVar.f18393d).equals(strA)) {
                    com.baidu.mshield.b.c.a.b("same version has reported!");
                    return;
                }
                com.baidu.mshield.b.c.a.b("same version new report");
            } else {
                com.baidu.mshield.b.c.a.b("new version set=4.1.4");
                this.c.k("4.1.4");
            }
            String strM = this.c.m(aVar.f18393d);
            com.baidu.mshield.rp.c.a aVar2 = new com.baidu.mshield.rp.c.a();
            aVar2.f18399b = aVar.f18393d;
            aVar2.f18403g = 0;
            aVar2.c = 2;
            aVar2.f18401e = System.currentTimeMillis();
            aVar2.f18402f = 1;
            aVar2.f18405i = 5;
            aVar2.f18400d = com.baidu.mshield.utility.a.a(this.f18411d, aVar, strM, true).toString();
            com.baidu.mshield.rp.b.a.a(this.f18411d).a(aVar2);
            String strA2 = com.baidu.mshield.b.f.e.a(com.baidu.mshield.utility.a.e(this.f18411d).toString());
            if (com.baidu.mshield.rp.b.a.a(this.f18411d).b(strA2)) {
                aVar2.f18399b = "1067001";
                aVar2.f18405i = 0;
                Context context = this.f18411d;
                aVar2.f18400d = com.baidu.mshield.utility.a.a(context, aVar.f18391a, aVar.c, "1067001", com.baidu.mshield.utility.a.e(context).toString()).toString();
                com.baidu.mshield.rp.b.a.a(this.f18411d).a(aVar2);
                com.baidu.mshield.rp.b.a.a(this.f18411d).a(strA2);
            }
            this.c.b(aVar.f18393d, strA);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }
}

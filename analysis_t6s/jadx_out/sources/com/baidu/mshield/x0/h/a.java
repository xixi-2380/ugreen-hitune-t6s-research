package com.baidu.mshield.x0.h;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.asm.Opcodes;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.b.d;
import com.baidu.mshield.x6.e.f;
import com.baidu.mshield.x6.e.l;
import com.quick.qt.analytics.pro.az;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f18501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18502b;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0105a {
        void a(int i3);
    }

    public a(Context context) {
        this.f18502b = context;
    }

    public final void b(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                l.f18582e = "";
                return;
            }
            boolean zA = f.a(this.f18502b, false);
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18502b);
            if (zA) {
                bVar.x(jSONObject.toString());
                l.f18582e = "";
            } else {
                l.f18582e = jSONObject.toString();
                bVar.O();
            }
            com.baidu.mshield.b.c.a.b("handleRmfPolicy ungz:".concat(new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8")));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static synchronized a a(Context context) {
        try {
            if (f18501a == null) {
                f18501a = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18501a;
    }

    public final int a(InterfaceC0105a interfaceC0105a) {
        boolean zA;
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(this.f18502b);
            long jB = aVar.b();
            long jA = ((long) aVar.a()) * 60000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jA <= 0) {
                if (interfaceC0105a != null) {
                    interfaceC0105a.a(1);
                }
                return 1;
            }
            if (jCurrentTimeMillis - jB >= jA) {
                zA = d.b(this.f18502b) ? a() : false;
                aVar.a(jCurrentTimeMillis);
            } else {
                zA = false;
            }
            if (zA) {
                if (interfaceC0105a != null) {
                    interfaceC0105a.a(0);
                }
                return 0;
            }
            if (interfaceC0105a != null) {
                interfaceC0105a.a(1);
            }
            return 1;
        } catch (Throwable th) {
            d.a(th);
            if (interfaceC0105a != null) {
                interfaceC0105a.a(2);
            }
            return 2;
        }
    }

    public final void b(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleFgPolicy:" + str);
            l.b(this.f18502b, str);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public int a(InterfaceC0105a interfaceC0105a, boolean z10) {
        if (z10) {
            com.baidu.mshield.x0.b.a.d.a().a(new b(this, interfaceC0105a));
            return 0;
        }
        return a(interfaceC0105a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[Catch: all -> 0x0168, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0168, blocks: (B:6:0x0010, B:23:0x0052, B:27:0x0061, B:83:0x0162, B:79:0x0140, B:71:0x0126, B:63:0x010c, B:55:0x00db, B:51:0x00b7, B:43:0x00a0, B:35:0x0089, B:22:0x004d, B:80:0x0143, B:28:0x0075, B:30:0x007d, B:33:0x0083, B:56:0x00de, B:58:0x00e6, B:61:0x0106, B:44:0x00a3, B:46:0x00ab, B:49:0x00b1, B:72:0x0129, B:74:0x0131, B:77:0x0137, B:36:0x008c, B:38:0x0094, B:41:0x009a, B:52:0x00ba, B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:104:0x0010, inners: #0, #1, #3, #8, #9, #10, #11, #12 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:28:0x0075, B:30:0x007d, B:33:0x0083), top: B:97:0x0075, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #1 {all -> 0x0081, blocks: (B:28:0x0075, B:30:0x007d, B:33:0x0083), top: B:97:0x0075, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[Catch: all -> 0x0098, TryCatch #10 {all -> 0x0098, blocks: (B:36:0x008c, B:38:0x0094, B:41:0x009a), top: B:112:0x008c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009a A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #10 {all -> 0x0098, blocks: (B:36:0x008c, B:38:0x0094, B:41:0x009a), top: B:112:0x008c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[Catch: all -> 0x00af, TryCatch #8 {all -> 0x00af, blocks: (B:44:0x00a3, B:46:0x00ab, B:49:0x00b1), top: B:110:0x00a3, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #8 {all -> 0x00af, blocks: (B:44:0x00a3, B:46:0x00ab, B:49:0x00b1), top: B:110:0x00a3, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[Catch: all -> 0x0104, TryCatch #3 {all -> 0x0104, blocks: (B:56:0x00de, B:58:0x00e6, B:61:0x0106), top: B:101:0x00de, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106 A[Catch: all -> 0x0104, TRY_LEAVE, TryCatch #3 {all -> 0x0104, blocks: (B:56:0x00de, B:58:0x00e6, B:61:0x0106), top: B:101:0x00de, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117 A[Catch: all -> 0x011b, TryCatch #12 {all -> 0x011b, blocks: (B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:115:0x010f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #12 {all -> 0x011b, blocks: (B:64:0x010f, B:66:0x0117, B:69:0x011d), top: B:115:0x010f, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0131 A[Catch: all -> 0x0135, TryCatch #9 {all -> 0x0135, blocks: (B:72:0x0129, B:74:0x0131, B:77:0x0137), top: B:111:0x0129, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0137 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #9 {all -> 0x0135, blocks: (B:72:0x0129, B:74:0x0131, B:77:0x0137), top: B:111:0x0129, outer: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x005f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0061, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x00e6, please report this as an issue */
    public final synchronized boolean a() {
        String str;
        Throwable th;
        String str2;
        String str3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        String str4 = "";
        String str5 = "";
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(this.f18502b);
            try {
                HashMap<String, String> mapB = new com.baidu.mshield.x0.g.a(this.f18502b, null).b();
                if (mapB == null) {
                    return false;
                }
                str2 = mapB.get("decrpt");
                try {
                    str3 = mapB.get("url");
                    try {
                        str5 = mapB.get("source");
                    } catch (Throwable th2) {
                        th = th2;
                        str = str3;
                        str4 = str2;
                        d.a(th);
                        str2 = str4;
                        str3 = str;
                    }
                } catch (Throwable th3) {
                    str = "";
                    th = th3;
                }
                aVar.b(System.currentTimeMillis());
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                com.baidu.mshield.b.c.a.b("policy sdata====" + str2);
                JSONObject jSONObject2 = new JSONObject(str2);
                try {
                    jSONObject = jSONObject2.getJSONObject("sec");
                    if (jSONObject != null) {
                        a(jSONObject, str2, str3, str5);
                    } else {
                        com.baidu.mshield.b.c.a.b("sec sdata is empty ");
                    }
                } catch (Throwable th4) {
                    d.a(th4);
                }
                try {
                    strOptString2 = jSONObject2.optString("fig");
                    if (strOptString2 != null) {
                        b(strOptString2);
                    } else {
                        com.baidu.mshield.b.c.a.b("finger sdata is empty ");
                    }
                } catch (Throwable th5) {
                    d.a(th5);
                }
                try {
                    strOptString = jSONObject2.optString("sig");
                    if (strOptString != null) {
                        a(strOptString);
                    } else {
                        com.baidu.mshield.b.c.a.b("sig sdata is empty ");
                    }
                } catch (Throwable th6) {
                    d.a(th6);
                }
                try {
                    String strOptString3 = jSONObject2.optString("prv");
                    com.baidu.mshield.b.c.a.b("privacyPolicy===" + strOptString3);
                    new com.baidu.mshield.x0.j.c(this.f18502b).f(strOptString3);
                } catch (Throwable th7) {
                    d.a(th7);
                }
                try {
                    jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("sgs");
                    if (jSONObjectOptJSONObject3 != null) {
                        com.baidu.mshield.b.c.a.b("sgs data ：" + jSONObjectOptJSONObject3.toString());
                        l.f18580b = jSONObjectOptJSONObject3.optString("3", "");
                    } else {
                        com.baidu.mshield.b.c.a.b("sgs sdata is empty ");
                    }
                } catch (Throwable th8) {
                    d.a(th8);
                }
                try {
                    jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("drf");
                    if (jSONObjectOptJSONObject2 != null) {
                        a(jSONObjectOptJSONObject2);
                    } else {
                        com.baidu.mshield.b.c.a.b("drf sdata is empty ");
                        a((JSONObject) null);
                    }
                } catch (Throwable th9) {
                    d.a(th9);
                }
                try {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("rmf");
                    if (jSONObjectOptJSONObject != null) {
                        b(jSONObjectOptJSONObject);
                    } else {
                        com.baidu.mshield.b.c.a.b("rmf sdata is empty ");
                        b((JSONObject) null);
                    }
                } catch (Throwable th10) {
                    d.a(th10);
                }
                try {
                    String strOptString4 = jSONObject2.optString("ids");
                    com.baidu.mshield.b.c.a.b("ids===" + strOptString4);
                    EngineImpl.getInstance(this.f18502b).ids = strOptString4;
                } catch (Throwable th11) {
                    d.a(th11);
                }
                return true;
            } catch (Throwable th12) {
                str = "";
                th = th12;
            }
            d.a(th);
            str2 = str4;
            str3 = str;
            aVar.b(System.currentTimeMillis());
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            com.baidu.mshield.b.c.a.b("policy sdata====" + str2);
            JSONObject jSONObject3 = new JSONObject(str2);
            jSONObject = jSONObject3.getJSONObject("sec");
            if (jSONObject != null) {
                a(jSONObject, str2, str3, str5);
            } else {
                com.baidu.mshield.b.c.a.b("sec sdata is empty ");
            }
            strOptString2 = jSONObject3.optString("fig");
            if (strOptString2 != null) {
                b(strOptString2);
            } else {
                com.baidu.mshield.b.c.a.b("finger sdata is empty ");
            }
            strOptString = jSONObject3.optString("sig");
            if (strOptString != null) {
                a(strOptString);
            } else {
                com.baidu.mshield.b.c.a.b("sig sdata is empty ");
            }
            String strOptString5 = jSONObject3.optString("prv");
            com.baidu.mshield.b.c.a.b("privacyPolicy===" + strOptString5);
            new com.baidu.mshield.x0.j.c(this.f18502b).f(strOptString5);
            jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("sgs");
            if (jSONObjectOptJSONObject3 != null) {
                com.baidu.mshield.b.c.a.b("sgs data ：" + jSONObjectOptJSONObject3.toString());
                l.f18580b = jSONObjectOptJSONObject3.optString("3", "");
            } else {
                com.baidu.mshield.b.c.a.b("sgs sdata is empty ");
            }
            jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("drf");
            if (jSONObjectOptJSONObject2 != null) {
                a(jSONObjectOptJSONObject2);
            } else {
                com.baidu.mshield.b.c.a.b("drf sdata is empty ");
                a((JSONObject) null);
            }
            jSONObjectOptJSONObject = jSONObject3.optJSONObject("rmf");
            if (jSONObjectOptJSONObject != null) {
                b(jSONObjectOptJSONObject);
            } else {
                com.baidu.mshield.b.c.a.b("rmf sdata is empty ");
                b((JSONObject) null);
            }
            String strOptString6 = jSONObject3.optString("ids");
            com.baidu.mshield.b.c.a.b("ids===" + strOptString6);
            EngineImpl.getInstance(this.f18502b).ids = strOptString6;
            return true;
        } catch (Throwable th13) {
            d.a(th13);
            return false;
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleDrfPolicy:" + jSONObject);
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18502b);
            if (jSONObject == null) {
                l.f18581d = "";
                return;
            }
            l.f18581d = jSONObject.toString();
            com.baidu.mshield.b.c.a.b("handleDrfPolicy ungz:".concat(new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8")));
            bVar.m(jSONObject.optString("2"));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(com.baidu.mshield.x0.j.a aVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5");
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("1", 0);
            if (iOptInt == 0 && aVar.h()) {
                EngineImpl.getInstance(this.f18502b).unload();
            }
            aVar.c(iOptInt);
            aVar.d(jSONObjectOptJSONObject.optInt("9", 0));
            aVar.e(jSONObjectOptJSONObject.optInt("15", 3));
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2, String str3) {
        String strOptString;
        String strOptString2;
        int iOptInt;
        try {
            com.baidu.mshield.b.c.a.b("handleSecPolicy:" + jSONObject.toString());
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(this.f18502b);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject != null) {
                try {
                    aVar.a("plc03", jSONObjectOptJSONObject.toString());
                    com.baidu.mshield.b.c.a.b("3" + jSONObjectOptJSONObject);
                } catch (Throwable th) {
                    th = th;
                    d.a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject2 != null) {
                aVar.a("plc15", jSONObjectOptJSONObject2.toString());
                com.baidu.mshield.b.c.a.b("15" + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("16");
            if (jSONObjectOptJSONObject3 != null) {
                aVar.a("plc16", jSONObjectOptJSONObject3.toString());
                com.baidu.mshield.b.c.a.b("16" + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("18");
            if (jSONObjectOptJSONObject4 != null) {
                aVar.a("plc18", jSONObjectOptJSONObject4.toString());
                com.baidu.mshield.b.c.a.b("18" + jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject5 != null) {
                aVar.a("plc20", jSONObjectOptJSONObject5.toString());
                com.baidu.mshield.b.c.a.b("20" + jSONObjectOptJSONObject5);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("36");
            if (jSONObjectOptJSONObject6 != null) {
                aVar.a("plc36", jSONObjectOptJSONObject6.toString());
                com.baidu.mshield.b.c.a.b("36" + jSONObjectOptJSONObject6);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("62");
            if (jSONObjectOptJSONObject7 != null) {
                aVar.a("plc62", jSONObjectOptJSONObject7.toString());
                com.baidu.mshield.b.c.a.b("62" + jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("71");
            if (jSONObjectOptJSONObject8 != null) {
                aVar.a("plc71", jSONObjectOptJSONObject8.toString());
                com.baidu.mshield.b.c.a.b("71" + jSONObjectOptJSONObject8);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("83");
            if (jSONObjectOptJSONObject9 != null) {
                aVar.a("plc83", jSONObjectOptJSONObject9.toString());
                com.baidu.mshield.b.c.a.b("83" + jSONObjectOptJSONObject9);
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("84");
            if (jSONObjectOptJSONObject10 != null) {
                aVar.a("plc84", jSONObjectOptJSONObject10.toString());
                com.baidu.mshield.b.c.a.b("84" + jSONObjectOptJSONObject10);
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("94");
            if (jSONObjectOptJSONObject11 != null) {
                aVar.a("plc94", jSONObjectOptJSONObject11.toString());
                com.baidu.mshield.b.c.a.b("94" + jSONObjectOptJSONObject11);
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("95");
            if (jSONObjectOptJSONObject12 != null) {
                aVar.a("plc95", jSONObjectOptJSONObject12.toString());
                com.baidu.mshield.b.c.a.b("95" + jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("107");
            if (jSONObjectOptJSONObject13 != null) {
                aVar.a("plc107", jSONObjectOptJSONObject13.toString());
                com.baidu.mshield.b.c.a.b("107" + jSONObjectOptJSONObject13.toString());
                if (jSONObjectOptJSONObject13.has("5")) {
                    JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject13.optJSONObject("5");
                    if (jSONObjectOptJSONObject14.has(az.aH)) {
                        aVar.b(jSONObjectOptJSONObject14.optInt(az.aH, Opcodes.GETFIELD));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("51");
            if (jSONObjectOptJSONObject15 != null) {
                aVar.a("plc51", jSONObjectOptJSONObject15.toString());
                try {
                    a(aVar, jSONObjectOptJSONObject15);
                    com.baidu.mshield.b.c.a.b("51" + jSONObjectOptJSONObject15.toString());
                } catch (Throwable th2) {
                    th = th2;
                    d.a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("102");
            if (jSONObjectOptJSONObject16 != null) {
                aVar.a("plc102", jSONObjectOptJSONObject16.toString());
                int iOptInt2 = jSONObjectOptJSONObject16.optJSONObject("5").optInt("1", 60);
                aVar.g(iOptInt2);
                com.baidu.mshield.x0.e.a.f18491d = iOptInt2;
                com.baidu.mshield.b.c.a.b("102" + jSONObjectOptJSONObject16.toString());
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("104");
            if (jSONObjectOptJSONObject17 != null) {
                aVar.a("plc104", jSONObjectOptJSONObject17.toString());
                com.baidu.mshield.b.c.a.b("104" + jSONObjectOptJSONObject17.toString());
            }
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("114");
            if (jSONObjectOptJSONObject18 != null) {
                com.baidu.mshield.b.c.a.b("114" + jSONObjectOptJSONObject18.toString());
                JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject18.optJSONObject("5");
                if (jSONObjectOptJSONObject19.has("uv6") && jSONObjectOptJSONObject19.optJSONObject("uv6").has("2")) {
                    com.baidu.mshield.x0.a.a.f18446a = jSONObjectOptJSONObject19.optJSONObject("uv6").optString("2");
                    com.baidu.mshield.b.c.a.b("policy detect app encrypt===" + com.baidu.mshield.x0.a.a.f18446a);
                    jSONObjectOptJSONObject19.optJSONObject("uv6").remove("2");
                    com.baidu.mshield.b.c.a.b("policy detect encryptStr====" + com.baidu.mshield.x0.a.a.f18446a);
                    aVar.a("plc114", jSONObjectOptJSONObject18.toString());
                } else {
                    aVar.a("plc114", jSONObjectOptJSONObject18.toString());
                }
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("115");
            if (jSONObjectOptJSONObject20 != null) {
                String strA = aVar.a("plc115");
                String strOptString3 = "";
                if (TextUtils.isEmpty(strA)) {
                    strOptString = "";
                    strOptString2 = strOptString;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strA);
                    aVar.f(jSONObject2.optInt("3"));
                    JSONObject jSONObjectOptJSONObject21 = jSONObject2.optJSONObject("5");
                    strOptString2 = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("2")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("2") : "";
                    strOptString = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("4")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("4") : "";
                }
                com.baidu.mshield.b.c.a.b("115" + jSONObjectOptJSONObject20.toString());
                JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject20.optJSONObject("5");
                if (jSONObjectOptJSONObject22.has("uv4")) {
                    JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject22.optJSONObject("uv4");
                    if (jSONObjectOptJSONObject23.has("4")) {
                        strOptString3 = jSONObjectOptJSONObject23.optString("4");
                        aVar.g(strOptString3);
                    }
                    int i3 = 0;
                    if (jSONObjectOptJSONObject23.has("7")) {
                        int iOptInt3 = jSONObjectOptJSONObject23.optJSONObject("7").optInt("2", 0);
                        iOptInt = jSONObjectOptJSONObject23.optJSONObject("7").optInt("3", 0);
                        i3 = iOptInt3;
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObjectOptJSONObject23.has("2")) {
                        String strOptString4 = jSONObjectOptJSONObject23.optString("2");
                        if (i3 != 0 && !TextUtils.isEmpty(strOptString3)) {
                            if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3) && strOptString3.equals(strOptString)) {
                                jSONObjectOptJSONObject23.put("2", strOptString2);
                            }
                        } else {
                            com.baidu.mshield.x0.a.d.f18449a = strOptString4;
                            jSONObjectOptJSONObject23.remove("2");
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.equals(strOptString) && iOptInt == 1) {
                        aVar.e(0L);
                    }
                    aVar.a("plc115", jSONObjectOptJSONObject20.toString());
                } else {
                    aVar.a("plc115", jSONObjectOptJSONObject20.toString());
                }
            }
            aVar.a(true);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void a(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String strA = e.a(str);
                l.c = strA;
                new com.baidu.mshield.x6.a.b(this.f18502b).n(strA);
                String str2 = new String(c.b(Base64.decode(str.getBytes(), 0)), "utf-8");
                com.baidu.mshield.b.c.a.b("handleEmulatorSig ungz:".concat(str2));
                l.f18579a = str2;
                return;
            }
            f.j(this.f18502b);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}

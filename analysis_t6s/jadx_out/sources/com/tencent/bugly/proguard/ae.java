package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ae {
    public static bu a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        bu buVar = new bu();
        buVar.f26680a = userInfoBean.f26247e;
        buVar.f26683e = userInfoBean.j;
        buVar.f26682d = userInfoBean.c;
        buVar.c = userInfoBean.f26246d;
        buVar.f26686h = userInfoBean.f26255o == 1;
        int i3 = userInfoBean.f26245b;
        if (i3 == 1) {
            buVar.f26681b = (byte) 1;
        } else if (i3 == 2) {
            buVar.f26681b = (byte) 4;
        } else if (i3 == 3) {
            buVar.f26681b = (byte) 2;
        } else if (i3 == 4) {
            buVar.f26681b = (byte) 3;
        } else if (i3 == 8) {
            buVar.f26681b = (byte) 8;
        } else {
            if (i3 < 10 || i3 >= 20) {
                al.e("unknown uinfo type %d ", Integer.valueOf(i3));
                return null;
            }
            buVar.f26681b = (byte) i3;
        }
        HashMap map = new HashMap();
        buVar.f26684f = map;
        if (userInfoBean.f26256p >= 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(userInfoBean.f26256p);
            map.put("C01", sb2.toString());
        }
        if (userInfoBean.f26257q >= 0) {
            Map<String, String> map2 = buVar.f26684f;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(userInfoBean.f26257q);
            map2.put("C02", sb3.toString());
        }
        Map<String, String> map3 = userInfoBean.f26258r;
        if (map3 != null && map3.size() > 0) {
            for (Map.Entry<String, String> entry : userInfoBean.f26258r.entrySet()) {
                buVar.f26684f.put("C03_" + entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map4 = userInfoBean.f26259s;
        if (map4 != null && map4.size() > 0) {
            for (Map.Entry<String, String> entry2 : userInfoBean.f26259s.entrySet()) {
                buVar.f26684f.put("C04_" + entry2.getKey(), entry2.getValue());
            }
        }
        Map<String, String> map5 = buVar.f26684f;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(true ^ userInfoBean.f26252l);
        map5.put("A36", sb4.toString());
        Map<String, String> map6 = buVar.f26684f;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(userInfoBean.f26249g);
        map6.put("F02", sb5.toString());
        Map<String, String> map7 = buVar.f26684f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(userInfoBean.f26250h);
        map7.put("F03", sb6.toString());
        buVar.f26684f.put("F04", userInfoBean.j);
        Map<String, String> map8 = buVar.f26684f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(userInfoBean.f26251i);
        map8.put("F05", sb7.toString());
        buVar.f26684f.put("F06", userInfoBean.f26253m);
        Map<String, String> map9 = buVar.f26684f;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(userInfoBean.k);
        map9.put("F10", sb8.toString());
        al.c("summary type %d vm:%d", Byte.valueOf(buVar.f26681b), Integer.valueOf(buVar.f26684f.size()));
        return buVar;
    }

    public static <T extends AbstractC1419m> T a(byte[] bArr, Class<T> cls) {
        if (bArr != null && bArr.length > 0) {
            try {
                T tNewInstance = cls.newInstance();
                C1417k c1417k = new C1417k(bArr);
                c1417k.a("utf-8");
                tNewInstance.a(c1417k);
                return tNewInstance;
            } catch (Throwable th) {
                if (!al.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static bq a(Context context, int i3, byte[] bArr) {
        String str;
        aa aaVarB = aa.b();
        StrategyBean strategyBeanC = ac.a().c();
        if (aaVarB != null && strategyBeanC != null) {
            try {
                bq bqVar = new bq();
                synchronized (aaVarB) {
                    try {
                        bqVar.f26638a = aaVarB.f26394b;
                        bqVar.f26639b = aaVarB.e();
                        bqVar.c = aaVarB.c;
                        bqVar.f26640d = aaVarB.f26404o;
                        bqVar.f26641e = aaVarB.f26408s;
                        bqVar.f26642f = aaVarB.f26399h;
                        bqVar.f26643g = i3;
                        if (bArr == null) {
                            bArr = "".getBytes();
                        }
                        bqVar.f26644h = bArr;
                        bqVar.f26645i = aaVarB.h();
                        bqVar.j = aaVarB.k;
                        bqVar.k = new HashMap();
                        bqVar.f26646l = aaVarB.d();
                        bqVar.f26647m = strategyBeanC.f26273o;
                        bqVar.f26649o = aaVarB.g();
                        bqVar.f26650p = ab.c(context);
                        bqVar.f26651q = System.currentTimeMillis();
                        bqVar.f26653s = aaVarB.i();
                        bqVar.f26656v = aaVarB.g();
                        bqVar.w = bqVar.f26650p;
                        bqVar.f26648n = "com.tencent.bugly";
                        bqVar.k.put("A26", aaVarB.s());
                        Map<String, String> map = bqVar.k;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(aa.C());
                        map.put("A62", sb2.toString());
                        Map<String, String> map2 = bqVar.k;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(aa.D());
                        map2.put("A63", sb3.toString());
                        Map<String, String> map3 = bqVar.k;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(aaVarB.f26375J);
                        map3.put("F11", sb4.toString());
                        Map<String, String> map4 = bqVar.k;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(aaVarB.f26374I);
                        map4.put("F12", sb5.toString());
                        bqVar.k.put("D3", aaVarB.f26406q);
                        List<AbstractC1421o> list = C1422p.f26737b;
                        if (list != null) {
                            for (AbstractC1421o abstractC1421o : list) {
                                String str2 = abstractC1421o.versionKey;
                                if (str2 != null && (str = abstractC1421o.version) != null) {
                                    bqVar.k.put(str2, str);
                                }
                            }
                        }
                        bqVar.k.put("G15", ap.d("G15", ""));
                        bqVar.k.put("G10", ap.d("G10", ""));
                        bqVar.k.put("D4", ap.d("D4", "0"));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Map<String, String> mapX = aaVarB.x();
                if (mapX != null) {
                    for (Map.Entry<String, String> entry : mapX.entrySet()) {
                        if (!TextUtils.isEmpty(entry.getValue())) {
                            bqVar.k.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                return bqVar;
            } catch (Throwable th2) {
                if (!al.b(th2)) {
                    th2.printStackTrace();
                }
                return null;
            }
        }
        al.e("Can not create request pkg for parameters is invalid.", new Object[0]);
        return null;
    }

    public static byte[] a(Object obj) {
        try {
            C1411e c1411e = new C1411e();
            c1411e.b();
            c1411e.a("utf-8");
            c1411e.c();
            c1411e.b("RqdServer");
            c1411e.c("sync");
            c1411e.a("detail", obj);
            return c1411e.a();
        } catch (Throwable th) {
            if (al.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static br a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            C1411e c1411e = new C1411e();
            c1411e.b();
            c1411e.a("utf-8");
            c1411e.a(bArr);
            Object objB = c1411e.b("detail", new br());
            if (br.class.isInstance(objB)) {
                return (br) br.class.cast(objB);
            }
            return null;
        } catch (Throwable th) {
            if (al.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static byte[] a(AbstractC1419m abstractC1419m) {
        try {
            C1418l c1418l = new C1418l();
            c1418l.a("utf-8");
            abstractC1419m.a(c1418l);
            byte[] bArr = new byte[c1418l.f26731a.position()];
            System.arraycopy(c1418l.f26731a.array(), 0, bArr, 0, c1418l.f26731a.position());
            return bArr;
        } catch (Throwable th) {
            if (al.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}

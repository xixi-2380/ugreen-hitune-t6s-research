package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f26416a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f26417b = 259200000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ac f26418d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f26419i;
    public final ak c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<AbstractC1421o> f26420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final StrategyBean f26421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StrategyBean f26422g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f26423h;

    private ac(Context context, List<AbstractC1421o> list) {
        this.f26423h = context;
        if (aa.a(context) != null) {
            String str = aa.a(context).f26373H;
            if ("oversea".equals(str)) {
                StrategyBean.f26262a = "https://astat.bugly.qcloud.com/rqd/async";
                StrategyBean.f26263b = "https://astat.bugly.qcloud.com/rqd/async";
            } else if ("na_https".equals(str)) {
                StrategyBean.f26262a = "https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async";
                StrategyBean.f26263b = "https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async";
            }
        }
        this.f26421f = new StrategyBean();
        this.f26420e = list;
        this.c = ak.a();
    }

    public static StrategyBean d() {
        byte[] bArr;
        List<C1430y> listA = C1428w.a().a(2);
        if (listA == null || listA.size() <= 0 || (bArr = listA.get(0).f26775g) == null) {
            return null;
        }
        return (StrategyBean) ap.a(bArr, StrategyBean.CREATOR);
    }

    public final StrategyBean c() {
        StrategyBean strategyBean = this.f26422g;
        if (strategyBean != null) {
            if (!ap.d(strategyBean.f26275q)) {
                this.f26422g.f26275q = StrategyBean.f26262a;
            }
            if (!ap.d(this.f26422g.f26276r)) {
                this.f26422g.f26276r = StrategyBean.f26263b;
            }
            return this.f26422g;
        }
        if (!ap.b(f26419i) && ap.d(f26419i)) {
            StrategyBean strategyBean2 = this.f26421f;
            String str = f26419i;
            strategyBean2.f26275q = str;
            strategyBean2.f26276r = str;
        }
        return this.f26421f;
    }

    public final synchronized boolean b() {
        return this.f26422g != null;
    }

    public static synchronized ac a(Context context, List<AbstractC1421o> list) {
        try {
            if (f26418d == null) {
                f26418d = new ac(context, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26418d;
    }

    public static synchronized ac a() {
        return f26418d;
    }

    public final void a(StrategyBean strategyBean, boolean z10) {
        al.c("[Strategy] Notify %s", C1424s.class.getName());
        C1424s.a(strategyBean, z10);
        for (AbstractC1421o abstractC1421o : this.f26420e) {
            try {
                al.c("[Strategy] Notify %s", abstractC1421o.getClass().getName());
                abstractC1421o.onServerStrategyChanged(strategyBean);
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    public static void a(String str) {
        if (!ap.b(str) && ap.d(str)) {
            f26419i = str;
        } else {
            al.d("URL user set is invalid.", new Object[0]);
        }
    }

    public final void a(bt btVar) {
        int i3;
        if (btVar == null) {
            return;
        }
        StrategyBean strategyBean = this.f26422g;
        if (strategyBean == null || btVar.f26676h != strategyBean.f26273o) {
            StrategyBean strategyBean2 = new StrategyBean();
            strategyBean2.f26266f = btVar.f26670a;
            strategyBean2.f26268h = btVar.c;
            strategyBean2.f26267g = btVar.f26671b;
            if (ap.b(f26419i) || !ap.d(f26419i)) {
                if (ap.d(btVar.f26672d)) {
                    al.c("[Strategy] Upload url changes to %s", btVar.f26672d);
                    strategyBean2.f26275q = btVar.f26672d;
                }
                if (ap.d(btVar.f26673e)) {
                    al.c("[Strategy] Exception upload url changes to %s", btVar.f26673e);
                    strategyBean2.f26276r = btVar.f26673e;
                }
            }
            bs bsVar = btVar.f26674f;
            if (bsVar != null && !ap.b(bsVar.f26665a)) {
                strategyBean2.f26277s = btVar.f26674f.f26665a;
            }
            long j = btVar.f26676h;
            if (j != 0) {
                strategyBean2.f26273o = j;
            }
            Map<String, String> map = btVar.f26675g;
            if (map != null && map.size() > 0) {
                Map<String, String> map2 = btVar.f26675g;
                strategyBean2.f26278t = map2;
                String str = map2.get("B11");
                strategyBean2.f26269i = str != null && str.equals("1");
                String str2 = btVar.f26675g.get("B3");
                if (str2 != null) {
                    strategyBean2.w = Long.parseLong(str2);
                }
                int i10 = btVar.f26678l;
                strategyBean2.f26274p = i10;
                strategyBean2.f26280v = i10;
                String str3 = btVar.f26675g.get("B27");
                if (str3 != null && str3.length() > 0) {
                    try {
                        int i11 = Integer.parseInt(str3);
                        if (i11 > 0) {
                            strategyBean2.f26279u = i11;
                        }
                    } catch (Exception e10) {
                        if (!al.a(e10)) {
                            e10.printStackTrace();
                        }
                    }
                }
                String str4 = btVar.f26675g.get("B25");
                strategyBean2.k = str4 != null && str4.equals("1");
            }
            al.a("[Strategy] enableCrashReport:%b, enableQuery:%b, enableUserInfo:%b, enableAnr:%b, enableBlock:%b, enableSession:%b, enableSessionTimer:%b, sessionOverTime:%d, enableCocos:%b, strategyLastUpdateTime:%d", Boolean.valueOf(strategyBean2.f26266f), Boolean.valueOf(strategyBean2.f26268h), Boolean.valueOf(strategyBean2.f26267g), Boolean.valueOf(strategyBean2.f26269i), Boolean.valueOf(strategyBean2.j), Boolean.valueOf(strategyBean2.f26271m), Boolean.valueOf(strategyBean2.f26272n), Long.valueOf(strategyBean2.f26274p), Boolean.valueOf(strategyBean2.k), Long.valueOf(strategyBean2.f26273o));
            this.f26422g = strategyBean2;
            if (ap.d(btVar.f26672d)) {
                i3 = 0;
            } else {
                i3 = 0;
                al.c("[Strategy] download url is null", new Object[0]);
                this.f26422g.f26275q = "";
            }
            if (!ap.d(btVar.f26673e)) {
                al.c("[Strategy] download crashurl is null", new Object[i3]);
                this.f26422g.f26276r = "";
            }
            C1428w.a().b(2);
            C1430y c1430y = new C1430y();
            c1430y.f26771b = 2;
            c1430y.f26770a = strategyBean2.f26264d;
            c1430y.f26773e = strategyBean2.f26265e;
            c1430y.f26775g = ap.a(strategyBean2);
            C1428w.a().a(c1430y);
            a(strategyBean2, true);
        }
    }
}

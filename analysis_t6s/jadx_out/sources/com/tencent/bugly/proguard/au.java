package com.tencent.bugly.proguard;

import android.content.Context;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static au f26537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ac f26538b;
    private aa c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private as f26539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f26540e;

    private au(Context context) {
        at atVarA = at.a();
        if (atVarA == null) {
            return;
        }
        this.f26538b = ac.a();
        this.c = aa.a(context);
        this.f26539d = atVarA.f26524s;
        this.f26540e = context;
        ak.a().a(new B4.z(this, 27));
    }

    public static au a(Context context) {
        if (f26537a == null) {
            f26537a = new au(context);
        }
        return f26537a;
    }

    public static void a(Thread thread, int i3, String str, String str2, String str3, Map<String, String> map) {
        ak.a().a(new Z(thread, i3, str, str2, str3, map));
    }

    public static /* synthetic */ void a(au auVar) {
        al.c("[ExtraCrashManager] Trying to notify Bugly agents.", new Object[0]);
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.agent.GameAgent");
            auVar.c.getClass();
            ap.a(cls, "sdkPackageName", "com.tencent.bugly");
            al.c("[ExtraCrashManager] Bugly game agent has been notified.", new Object[0]);
        } catch (Throwable unused) {
            al.a("[ExtraCrashManager] no game agent", new Object[0]);
        }
    }

    public static /* synthetic */ void a(au auVar, Thread thread, int i3, String str, String str2, String str3, Map map) {
        String str4;
        String str5;
        Thread threadCurrentThread = thread == null ? Thread.currentThread() : thread;
        if (i3 == 4) {
            str4 = "Unity";
        } else if (i3 == 5 || i3 == 6) {
            str4 = "Cocos";
        } else {
            if (i3 != 8) {
                al.d("[ExtraCrashManager] Unknown extra crash type: %d", Integer.valueOf(i3));
                return;
            }
            str4 = "H5";
        }
        al.e("[ExtraCrashManager] %s Crash Happen", str4);
        try {
            if (!auVar.f26538b.b()) {
                al.d("[ExtraCrashManager] There is no remote strategy, but still store it.", new Object[0]);
            }
            StrategyBean strategyBeanC = auVar.f26538b.c();
            if (!strategyBeanC.f26266f && auVar.f26538b.b()) {
                al.e("[ExtraCrashManager] Crash report was closed by remote. Will not upload to Bugly , print local for helpful!", new Object[0]);
                as.a(str4, ap.a(), auVar.c.f26395d, threadCurrentThread.getName(), str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str3, null);
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                return;
            }
            if (i3 != 5 && i3 != 6) {
                if (i3 == 8 && !strategyBeanC.f26270l) {
                    al.e("[ExtraCrashManager] %s report is disabled.", str4);
                    al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                    return;
                }
            } else if (!strategyBeanC.k) {
                al.e("[ExtraCrashManager] %s report is disabled.", str4);
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                return;
            }
            int i10 = i3 != 8 ? i3 : 5;
            CrashDetailBean crashDetailBean = new CrashDetailBean();
            crashDetailBean.f26283C = ab.j();
            crashDetailBean.f26284D = ab.f();
            crashDetailBean.f26285E = ab.l();
            crashDetailBean.f26286F = auVar.c.k();
            crashDetailBean.f26287G = auVar.c.j();
            crashDetailBean.f26288H = auVar.c.l();
            crashDetailBean.f26289I = ab.b(auVar.f26540e);
            crashDetailBean.f26290J = ab.g();
            crashDetailBean.f26291K = ab.h();
            crashDetailBean.f26307b = i10;
            crashDetailBean.f26309e = auVar.c.g();
            aa aaVar = auVar.c;
            crashDetailBean.f26310f = aaVar.f26404o;
            crashDetailBean.f26311g = aaVar.q();
            crashDetailBean.f26315m = auVar.c.f();
            crashDetailBean.f26316n = String.valueOf(str);
            crashDetailBean.f26317o = String.valueOf(str2);
            String str6 = "";
            if (str3 == null) {
                str5 = "";
            } else {
                String[] strArrSplit = str3.split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                if (strArrSplit.length > 0) {
                    str6 = strArrSplit[0];
                }
                str5 = str3;
            }
            crashDetailBean.f26318p = str6;
            crashDetailBean.f26319q = str5;
            crashDetailBean.f26320r = System.currentTimeMillis();
            crashDetailBean.f26323u = ap.c(crashDetailBean.f26319q.getBytes());
            crashDetailBean.f26326z = ap.a(auVar.c.f26382Q, at.f26512h);
            crashDetailBean.f26281A = auVar.c.f26395d;
            crashDetailBean.f26282B = threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
            crashDetailBean.f26292L = auVar.c.s();
            crashDetailBean.f26312h = auVar.c.p();
            aa aaVar2 = auVar.c;
            crashDetailBean.f26297Q = aaVar2.f26390a;
            crashDetailBean.f26298R = aaVar2.a();
            crashDetailBean.f26301U = auVar.c.z();
            aa aaVar3 = auVar.c;
            crashDetailBean.V = aaVar3.x;
            crashDetailBean.f26302W = aaVar3.t();
            crashDetailBean.f26303X = auVar.c.y();
            crashDetailBean.f26325y = ao.a();
            if (crashDetailBean.f26299S == null) {
                crashDetailBean.f26299S = new LinkedHashMap();
            }
            if (map != null) {
                crashDetailBean.f26299S.putAll(map);
            }
            as.a(str4, ap.a(), auVar.c.f26395d, threadCurrentThread.getName(), str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str2 + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + str3, crashDetailBean);
            if (!auVar.f26539d.a(crashDetailBean, !at.a().f26523C)) {
                auVar.f26539d.b(crashDetailBean, false);
            }
            al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            } catch (Throwable th2) {
                al.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                throw th2;
            }
        }
    }
}

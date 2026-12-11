package io.mimi.sdk.core.internal.analytics;

import T5.n;
import T5.q;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.model.MimiUser;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.m;
import kotlin.reflect.y;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b {
    public static final /* synthetic */ y[] c = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(d.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p095h3.c f31351b;

    public d(a aVar, p095h3.c analyticsMsdkPropertiesMapper) {
        kotlin.jvm.internal.h.g(analyticsMsdkPropertiesMapper, "analyticsMsdkPropertiesMapper");
        this.f31350a = aVar;
        this.f31351b = analyticsMsdkPropertiesMapper;
        p031c5.e eVar = Qa.b.f4319b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    public final void a(final k kVar, final String str) {
        String str2;
        boolean z10;
        n nVar;
        boolean z11;
        Function2 function2 = new Function2() { // from class: io.mimi.sdk.core.internal.analytics.AnalyticsServiceImpl$track$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((n) obj, (e) obj2);
                return m.f33901a;
            }

            public final void invoke(n analytics, e it) {
                kotlin.jvm.internal.h.g(analytics, "$this$analytics");
                kotlin.jvm.internal.h.g(it, "it");
                if (!it.f31353b) {
                    d dVar = this;
                    y[] yVarArr = d.c;
                    dVar.getClass();
                    p031c5.e eVar = Qa.b.f4319b;
                    p031c5.e.t(p031c5.e.y(dVar, d.c[0]).f4320a, 3, "Analytics is disabled, not tracking event -> \"" + kVar.getEventName() + "\" - " + kVar.getProperties() + " with environment: " + it, null);
                    return;
                }
                String eventName = kVar.getEventName();
                p095h3.c cVar = this.f31351b;
                k event = kVar;
                cVar.getClass();
                kotlin.jvm.internal.h.g(event, "event");
                Map properties = event.getProperties();
                MimiUser mimiUser = (MimiUser) ((Oa.a) ((io.mimi.sdk.core.internal.user.b) cVar.f30783b).a().f31322a.getValue()).f3916a;
                Map mapP0 = com.facebook.imagepipeline.nativecode.b.p0(properties, new Pair("user_authenticated", Boolean.valueOf(mimiUser != null)), new Pair("user_anonymous", Boolean.valueOf(mimiUser != null ? mimiUser.getAnonymous() : false)));
                f fVar = (f) cVar.c;
                Map mapP1 = com.facebook.imagepipeline.nativecode.b.p0(mapP0, new Pair("app_name", fVar.f31354a), new Pair("app_id", fVar.f31355b));
                if (!analytics.e()) {
                    try {
                        JSONObject jSONObject = new JSONObject(mapP1);
                        if (!analytics.e()) {
                            analytics.h(eventName, jSONObject, false);
                        }
                    } catch (NullPointerException unused) {
                        com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.API", "Can't have null keys in the properties of trackMap!");
                    }
                }
                d dVar2 = this;
                dVar2.getClass();
                p031c5.e eVar2 = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(dVar2, d.c[0]).f4320a, 3, "Tracked event -> \"" + kVar.getEventName() + "\" - " + kVar.getProperties() + " with environment: " + it, null);
                String str3 = str;
                if (str3 != null && !analytics.e()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (analytics.f4886i) {
                        analytics.f4886i.put(str3, Long.valueOf(jCurrentTimeMillis));
                        q qVar = analytics.f4884g;
                        qVar.getClass();
                        try {
                            SharedPreferences.Editor editorEdit = ((SharedPreferences) qVar.c.get()).edit();
                            editorEdit.putLong(str3, jCurrentTimeMillis);
                            editorEdit.apply();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        } catch (ExecutionException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                this.getClass();
            }
        };
        a aVar = this.f31350a;
        long jNanoTime = System.nanoTime();
        boolean zBooleanValue = ((Boolean) aVar.f31346b.invoke()).booleanValue();
        i iVar = aVar.c;
        AnalyticsEnvironment analyticsEnvironment = aVar.f31345a;
        boolean z12 = !zBooleanValue;
        kotlin.jvm.internal.h.g(analyticsEnvironment, "analyticsEnvironment");
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(iVar, i.f31359d[0]).f4320a, 3, "Requesting MixpanelAPI instance with: optOutTrackingDefault: " + z12 + " and trackAutomaticEvents: false ", null);
        Context context = iVar.f31360a;
        int i3 = h.f31358a[analyticsEnvironment.ordinal()];
        if (i3 == 1) {
            str2 = iVar.f31361b;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = iVar.c;
        }
        HashMap map = n.k;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (n.f4878m == null) {
                    n.f4878m = n.f4877l.N(context, "com.mixpanel.android.mpmetrics.ReferralInfo", null);
                }
                Map map2 = (Map) map.get(str2);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(str2, map2);
                }
                n nVar2 = (n) map2.get(applicationContext);
                if (nVar2 == null) {
                    z11 = false;
                    PackageManager packageManager = applicationContext.getPackageManager();
                    String packageName = applicationContext.getPackageName();
                    if (packageManager == null || packageName == null) {
                        com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.ConfigurationChecker", "Can't check configuration when using a Context with null packageManager or packageName");
                        nVar = nVar2;
                        z10 = z11;
                    } else if (packageManager.checkPermission("android.permission.INTERNET", packageName) != 0) {
                        com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.ConfigurationChecker", "Package does not have permission android.permission.INTERNET - Mixpanel will not work at all!");
                        if (com.th3rdwave.safeareacontext.g.T(4)) {
                            nVar = nVar2;
                            z10 = z11;
                            Log.i("MixpanelAPI.ConfigurationChecker", "You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"android.permission.INTERNET\" />");
                            nVar = nVar2;
                            z10 = z11;
                        }
                    } else {
                        n nVar3 = new n(applicationContext, n.f4878m, str2, z12);
                        n.g(context, nVar3);
                        map2.put(applicationContext, nVar3);
                        nVar = nVar3;
                        z10 = z11;
                    }
                } else {
                    z10 = 0;
                    nVar = nVar2;
                }
                nVar = nVar2;
                z10 = z11;
                n.b(context);
            } catch (Throwable th) {
                throw th;
            }
        }
        nVar.c.getClass();
        T5.j.f4851r = z10;
        com.th3rdwave.safeareacontext.g.f26801h = Integer.MAX_VALUE;
        synchronized (nVar) {
            if (zBooleanValue != (!nVar.e())) {
                p031c5.e.t(p031c5.e.y(aVar, a.f31344d[z10]).f4320a, 3, "AnalyticsRunner changing Mixpanel opt-in configuration to " + zBooleanValue, null);
                if (zBooleanValue) {
                    q qVar = nVar.f4884g;
                    String str3 = nVar.f4882e;
                    synchronized (qVar) {
                        qVar.f4909o = Boolean.FALSE;
                        qVar.h(str3);
                    }
                    if (!nVar.e()) {
                        nVar.h("$opt_in", null, z10);
                    }
                } else {
                    nVar.f();
                }
            }
            function2.invoke(nVar, new e(aVar.f31345a, zBooleanValue));
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        p031c5.e.t(p031c5.e.y(aVar, a.f31344d[0]).f4320a, 3, o.j(jNanoTime2, "AnalyticsRunner took ", " nanos)"), null);
    }
}

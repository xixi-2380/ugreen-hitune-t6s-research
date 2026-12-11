package T5;

import B4.C0165e;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final HashMap k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0165e f4877l = new C0165e(14);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static FutureTask f4878m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f4880b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f4881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final org.bouncycastle.jcajce.util.a f4883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f4884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f4885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f4886i;
    public final N3.k j;

    /* JADX WARN: Code duplicated, block: B:53:0x0167  */
    public n(Context context, Future future, String str, boolean z10) {
        boolean zBooleanValue;
        boolean zContains;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        try {
            Bundle bundle = applicationContext.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            j jVar = new j(bundle == null ? new Bundle() : bundle);
            this.f4879a = context;
            this.f4882e = str;
            this.f4883f = new org.bouncycastle.jcajce.util.a(this, 14);
            new HashMap();
            this.c = jVar;
            this.f4881d = Boolean.FALSE;
            HashMap mapR = androidx.media3.common.d.r("$android_lib_version", "7.5.2", "$android_os", AnalyticsConstants.SDK_TYPE);
            String str2 = Build.VERSION.RELEASE;
            mapR.put("$android_os_version", str2 == null ? "UNKNOWN" : str2);
            String str3 = Build.MANUFACTURER;
            mapR.put("$android_manufacturer", str3 == null ? "UNKNOWN" : str3);
            String str4 = Build.BRAND;
            mapR.put("$android_brand", str4 == null ? "UNKNOWN" : str4);
            String str5 = Build.MODEL;
            mapR.put("$android_model", str5 == null ? "UNKNOWN" : str5);
            boolean z11 = false;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                mapR.put("$android_app_version", packageInfo.versionName);
                mapR.put("$android_app_version_code", Integer.toString(packageInfo.versionCode));
            } catch (PackageManager.NameNotFoundException e10) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.API", "Exception getting app version name", e10);
            }
            this.f4885h = Collections.unmodifiableMap(mapR);
            this.j = new N3.k();
            this.f4880b = d();
            p056e1.h hVar = new p056e1.h(this, 11);
            String strK = D0.c.k("com.mixpanel.android.mpmetrics.MixpanelAPI_", str);
            C0165e c0165e = f4877l;
            FutureTask futureTaskN = c0165e.N(context, strK, hVar);
            FutureTask futureTaskN2 = c0165e.N(context, "com.mixpanel.android.mpmetrics.MixpanelAPI.TimeEvents_" + str, null);
            this.f4884g = new q(future, futureTaskN, futureTaskN2, c0165e.N(context, "com.mixpanel.android.mpmetrics.Mixpanel", null));
            HashMap map = new HashMap();
            try {
                for (Map.Entry<String, ?> entry : ((SharedPreferences) futureTaskN2.get()).getAll().entrySet()) {
                    map.put(entry.getKey(), Long.valueOf(entry.getValue().toString()));
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            this.f4886i = map;
            if (z10) {
                if (e()) {
                    f();
                } else {
                    q qVar = this.f4884g;
                    qVar.getClass();
                    try {
                        zContains = ((SharedPreferences) qVar.f4900d.get()).contains("opt_out_" + str);
                    } catch (InterruptedException e13) {
                        com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't read opt-out shared preferences.", e13);
                        zContains = false;
                    } catch (ExecutionException e14) {
                        com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't read opt-out shared preferences.", e14.getCause());
                        zContains = false;
                    }
                    if (!zContains) {
                        f();
                    }
                }
            }
            boolean zExists = m.f(this.f4879a, this.c).f4876a.f4867a.exists();
            Context context2 = this.f4879a;
            if (context2.getApplicationContext() instanceof Application) {
                ((Application) context2.getApplicationContext()).registerActivityLifecycleCallbacks(new o(this, this.c));
            } else if (com.th3rdwave.safeareacontext.g.T(4)) {
                Log.i("MixpanelAPI.API", "Context is not an Application, Mixpanel won't be able to automatically flush on an app background.");
            }
            q qVar2 = this.f4884g;
            String str6 = this.f4882e;
            synchronized (qVar2) {
                try {
                    if (q.f4895q == null) {
                        try {
                            try {
                                if (((SharedPreferences) qVar2.f4900d.get()).getBoolean("has_launched_" + str6, false)) {
                                    q.f4895q = Boolean.FALSE;
                                } else {
                                    q.f4895q = Boolean.valueOf(!zExists);
                                    if (zExists) {
                                        qVar2.f(str6);
                                    }
                                }
                            } catch (ExecutionException unused) {
                                q.f4895q = Boolean.FALSE;
                            }
                        } catch (InterruptedException unused2) {
                            q.f4895q = Boolean.FALSE;
                        }
                    }
                    zBooleanValue = q.f4895q.booleanValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zBooleanValue && this.f4881d.booleanValue()) {
                h("$ae_first_open", null, true);
                this.f4884g.f(this.f4882e);
            }
            if (!this.c.f4857g && this.f4881d.booleanValue() && !e()) {
                h("$app_open", null, false);
            }
            q qVar3 = this.f4884g;
            String str7 = (String) mapR.get("$android_app_version_code");
            synchronized (qVar3) {
                if (str7 != null) {
                    try {
                        Integer numValueOf = Integer.valueOf(str7);
                        try {
                            try {
                                if (q.f4894p == null) {
                                    int i3 = ((SharedPreferences) qVar3.f4900d.get()).getInt("latest_version_code", -1);
                                    q.f4894p = Integer.valueOf(i3);
                                    if (i3 == -1) {
                                        q.f4894p = numValueOf;
                                        SharedPreferences.Editor editorEdit = ((SharedPreferences) qVar3.f4900d.get()).edit();
                                        editorEdit.putInt("latest_version_code", numValueOf.intValue());
                                        editorEdit.apply();
                                    }
                                }
                                if (q.f4894p.intValue() < numValueOf.intValue()) {
                                    SharedPreferences.Editor editorEdit2 = ((SharedPreferences) qVar3.f4900d.get()).edit();
                                    editorEdit2.putInt("latest_version_code", numValueOf.intValue());
                                    editorEdit2.apply();
                                    z11 = true;
                                }
                            } catch (InterruptedException e15) {
                                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e15);
                            }
                        } catch (ExecutionException e16) {
                            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e16.getCause());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z11 && this.f4881d.booleanValue()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("$ae_updated_version", mapR.get("$android_app_version"));
                    h("$ae_updated", jSONObject, true);
                } catch (JSONException unused3) {
                }
            }
            if (!this.c.f4858h && i.f4849b == null) {
                synchronized (i.class) {
                    try {
                        if (i.f4849b == null) {
                            i.f4849b = new i();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            if (this.c.f4864p) {
                h hVar2 = this.f4880b;
                File file = new File(this.f4879a.getApplicationInfo().dataDir);
                hVar2.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.what = 9;
                messageObtain.obj = file;
                hVar2.f4847a.b(messageObtain);
            }
        } catch (PackageManager.NameNotFoundException e17) {
            throw new RuntimeException(D0.c.k("Can't configure Mixpanel with package name ", packageName), e17);
        }
    }

    public static void a(n nVar, JSONObject jSONObject) {
        if (nVar.e()) {
            return;
        }
        h hVar = nVar.f4880b;
        d dVar = new d(nVar.f4882e, jSONObject);
        hVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = dVar;
        hVar.f4847a.b(messageObtain);
    }

    public static void b(Context context) {
        if (!(context instanceof Activity)) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "Context is not an instance of Activity. To detect inbound App Links, pass an instance of an Activity to getInstance.");
            return;
        }
        try {
            Class.forName("bolts.AppLinks").getMethod("getTargetUrlFromInboundIntent", Context.class, Intent.class).invoke(null, context, ((Activity) context).getIntent());
        } catch (ClassNotFoundException e10) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e10.getMessage());
        } catch (IllegalAccessException e11) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "Unable to detect inbound App Links: " + e11.getMessage());
        } catch (NoSuchMethodException e12) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e12.getMessage());
        } catch (InvocationTargetException e13) {
            if (com.th3rdwave.safeareacontext.g.T(3)) {
                Log.d("MixpanelAPI.AL", "Failed to invoke bolts.AppLinks.getTargetUrlFromInboundIntent() -- Unable to detect inbound App Links", e13);
            }
        }
    }

    public static void g(Context context, n nVar) {
        try {
            F0.a.class.getMethod("registerReceiver", BroadcastReceiver.class, IntentFilter.class).invoke(F0.a.class.getMethod("getInstance", Context.class).invoke(null, context), new B6.a(nVar, 10), new IntentFilter("com.parse.bolts.measurement_event"));
        } catch (ClassNotFoundException e10) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e10.getMessage());
        } catch (IllegalAccessException e11) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "App Links tracking will not be enabled due to this exception: " + e11.getMessage());
        } catch (NoSuchMethodException e12) {
            com.th3rdwave.safeareacontext.g.t("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e12.getMessage());
        } catch (InvocationTargetException e13) {
            if (com.th3rdwave.safeareacontext.g.T(3)) {
                Log.d("MixpanelAPI.AL", "Failed to invoke LocalBroadcastManager.registerReceiver() -- App Links tracking will not be enabled due to this exception", e13);
            }
        }
    }

    public final void c() {
        if (e()) {
            return;
        }
        h hVar = this.f4880b;
        hVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this.f4882e;
        messageObtain.arg1 = 0;
        hVar.f4847a.b(messageObtain);
    }

    public final h d() {
        h hVar;
        Context context = this.f4879a;
        j jVar = this.c;
        HashMap map = h.f4846d;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                jVar.getClass();
                if (map.containsKey(null)) {
                    hVar = (h) map.get(null);
                } else {
                    hVar = new h(applicationContext, jVar);
                    map.put(null, hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public final boolean e() {
        boolean zBooleanValue;
        q qVar = this.f4884g;
        String str = this.f4882e;
        synchronized (qVar) {
            try {
                if (qVar.f4909o == null) {
                    qVar.c(str);
                    if (qVar.f4909o == null) {
                        qVar.f4909o = Boolean.FALSE;
                    }
                }
                zBooleanValue = qVar.f4909o.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final void f() {
        String str;
        h hVarD = d();
        b bVar = new b(this.f4882e);
        hVarD.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        messageObtain.obj = bVar;
        hVarD.f4847a.b(messageObtain);
        q qVar = ((n) this.f4883f.f36565b).f4884g;
        synchronized (qVar) {
            try {
                if (!qVar.f4905i) {
                    qVar.b();
                }
                str = qVar.f4906l;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str != null) {
            org.bouncycastle.jcajce.util.a aVar = this.f4883f;
            aVar.getClass();
            try {
                a((n) aVar.f36565b, aVar.P(JSONObject.NULL, "$delete"));
            } catch (JSONException unused) {
                com.th3rdwave.safeareacontext.g.w("MixpanelAPI.API", "Exception deleting a user");
            }
            org.bouncycastle.jcajce.util.a aVar2 = this.f4883f;
            n nVar = (n) aVar2.f36565b;
            if (!nVar.e()) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put("$transactions");
                    a(nVar, aVar2.P(jSONArray, "$unset"));
                } catch (JSONException e10) {
                    com.th3rdwave.safeareacontext.g.x("MixpanelAPI.API", "Exception unsetting a property", e10);
                }
            }
        }
        q qVar2 = this.f4884g;
        synchronized (qVar2) {
            try {
                try {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) qVar2.f4898a.get()).edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    qVar2.e();
                    qVar2.b();
                } catch (InterruptedException e11) {
                    throw new RuntimeException(e11.getCause());
                }
            } catch (ExecutionException e12) {
                throw new RuntimeException(e12.getCause());
            }
        }
        synchronized (this.f4886i) {
            this.f4886i.clear();
            q qVar3 = this.f4884g;
            qVar3.getClass();
            try {
                try {
                    SharedPreferences.Editor editorEdit2 = ((SharedPreferences) qVar3.c.get()).edit();
                    editorEdit2.clear();
                    editorEdit2.apply();
                } catch (ExecutionException e13) {
                    e13.printStackTrace();
                }
            } catch (InterruptedException e14) {
                e14.printStackTrace();
            }
        }
        q qVar4 = this.f4884g;
        qVar4.getClass();
        synchronized (q.f4897s) {
            try {
                SharedPreferences.Editor editorEdit3 = ((SharedPreferences) qVar4.f4899b.get()).edit();
                editorEdit3.clear();
                editorEdit3.apply();
            } catch (InterruptedException e15) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e15);
            } catch (ExecutionException e16) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e16.getCause());
            }
        }
        q qVar5 = this.f4884g;
        String str2 = this.f4882e;
        synchronized (qVar5) {
            qVar5.f4909o = Boolean.TRUE;
            qVar5.h(str2);
        }
    }

    public final void h(String str, JSONObject jSONObject, boolean z10) {
        Long l3;
        String str2;
        String str3;
        String str4;
        boolean z11;
        if (e()) {
            return;
        }
        if (!z10 || this.f4881d.booleanValue()) {
            synchronized (this.f4886i) {
                l3 = (Long) this.f4886i.get(str);
                this.f4886i.remove(str);
                q qVar = this.f4884g;
                qVar.getClass();
                try {
                    try {
                        SharedPreferences.Editor editorEdit = ((SharedPreferences) qVar.c.get()).edit();
                        editorEdit.remove(str);
                        editorEdit.apply();
                    } catch (ExecutionException e10) {
                        e10.printStackTrace();
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                q qVar2 = this.f4884g;
                qVar2.getClass();
                synchronized (q.f4897s) {
                    try {
                        if (q.f4896r || qVar2.f4904h == null) {
                            qVar2.d();
                            q.f4896r = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (Map.Entry entry : qVar2.f4904h.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                }
                this.f4884g.a(jSONObject2);
                double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
                q qVar3 = this.f4884g;
                synchronized (qVar3) {
                    try {
                        if (!qVar3.f4905i) {
                            qVar3.b();
                        }
                        str2 = qVar3.j;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                q qVar4 = this.f4884g;
                synchronized (qVar4) {
                    try {
                        if (!qVar4.f4905i) {
                            qVar4.b();
                        }
                        str3 = qVar4.f4907m;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                q qVar5 = this.f4884g;
                synchronized (qVar5) {
                    try {
                        if (!qVar5.f4905i) {
                            qVar5.b();
                        }
                        str4 = qVar5.k ? qVar5.j : null;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                jSONObject2.put("time", System.currentTimeMillis());
                jSONObject2.put("distinct_id", str2);
                q qVar6 = this.f4884g;
                synchronized (qVar6) {
                    try {
                        if (!qVar6.f4905i) {
                            qVar6.b();
                        }
                        z11 = qVar6.f4908n;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                jSONObject2.put("$had_persisted_distinct_id", z11);
                if (str3 != null) {
                    jSONObject2.put("$device_id", str3);
                }
                if (str4 != null) {
                    jSONObject2.put("$user_id", str4);
                }
                if (l3 != null) {
                    jSONObject2.put("$duration", dCurrentTimeMillis - (l3.longValue() / 1000.0d));
                }
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                }
                a aVar = new a(str, jSONObject2, this.f4882e, this.j.a(true));
                h hVar = this.f4880b;
                hVar.getClass();
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = aVar;
                hVar.f4847a.b(messageObtain);
            } catch (JSONException e12) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.API", "Exception tracking event " + str, e12);
            }
        }
    }
}

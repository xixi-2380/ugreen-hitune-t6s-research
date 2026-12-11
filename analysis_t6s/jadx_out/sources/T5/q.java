package T5;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Integer f4894p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Boolean f4895q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f4896r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f4897s = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FutureTask f4898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Future f4899b;
    public final FutureTask c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FutureTask f4900d;
    public String j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Boolean f4909o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4903g = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f4902f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f4904h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4905i = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f4901e = new p(this);

    public q(Future future, FutureTask futureTask, FutureTask futureTask2, FutureTask futureTask3) {
        this.f4899b = future;
        this.f4898a = futureTask;
        this.c = futureTask2;
        this.f4900d = futureTask3;
    }

    public final void a(JSONObject jSONObject) {
        synchronized (this.f4903g) {
            if (this.f4902f == null) {
                e();
            }
            JSONObject jSONObject2 = this.f4902f;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, jSONObject2.get(next));
                } catch (JSONException e10) {
                    com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Object read from one JSON Object cannot be written to another", e10);
                }
            }
        }
    }

    public final void b() {
        SharedPreferences sharedPreferences;
        FutureTask futureTask = this.f4898a;
        try {
            sharedPreferences = (SharedPreferences) futureTask.get();
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e10);
            sharedPreferences = null;
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e11.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.j = sharedPreferences.getString("events_distinct_id", null);
        this.k = sharedPreferences.getBoolean("events_user_id_present", false);
        this.f4906l = sharedPreferences.getString("people_distinct_id", null);
        this.f4907m = sharedPreferences.getString("anonymous_id", null);
        this.f4908n = sharedPreferences.getBoolean("had_persisted_distinct_id", false);
        if (this.j == null) {
            this.f4907m = UUID.randomUUID().toString();
            this.j = "$device:" + this.f4907m;
            this.k = false;
            try {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) futureTask.get()).edit();
                editorEdit.putString("events_distinct_id", this.j);
                editorEdit.putBoolean("events_user_id_present", this.k);
                editorEdit.putString("people_distinct_id", this.f4906l);
                editorEdit.putString("anonymous_id", this.f4907m);
                editorEdit.putBoolean("had_persisted_distinct_id", this.f4908n);
                editorEdit.apply();
            } catch (InterruptedException e12) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e12);
            } catch (ExecutionException e13) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e13.getCause());
            }
        }
        this.f4905i = true;
    }

    public final void c(String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = (SharedPreferences) this.f4900d.get();
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e10);
            sharedPreferences = null;
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e11.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.f4909o = Boolean.valueOf(sharedPreferences.getBoolean("opt_out_" + str, false));
    }

    public final void d() {
        p pVar = this.f4901e;
        this.f4904h = new HashMap();
        try {
            SharedPreferences sharedPreferences = (SharedPreferences) this.f4899b.get();
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(pVar);
            sharedPreferences.registerOnSharedPreferenceChangeListener(pVar);
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                this.f4904h.put(entry.getKey(), entry.getValue().toString());
            }
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e10);
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e11.getCause());
        }
    }

    public final void e() {
        JSONObject jSONObject;
        try {
            try {
                String string = ((SharedPreferences) this.f4898a.get()).getString("super_properties", "{}");
                com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.PIdentity", "Loading Super Properties " + string);
                this.f4902f = new JSONObject(string);
            } catch (InterruptedException e10) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e10);
                if (this.f4902f == null) {
                    jSONObject = new JSONObject();
                    this.f4902f = jSONObject;
                }
            } catch (ExecutionException e11) {
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e11.getCause());
                if (this.f4902f == null) {
                    jSONObject = new JSONObject();
                    this.f4902f = jSONObject;
                }
            } catch (JSONException unused) {
                com.th3rdwave.safeareacontext.g.w("MixpanelAPI.PIdentity", "Cannot parse stored superProperties");
                g();
                if (this.f4902f == null) {
                    jSONObject = new JSONObject();
                    this.f4902f = jSONObject;
                }
            }
        } catch (Throwable th) {
            if (this.f4902f == null) {
                this.f4902f = new JSONObject();
            }
            throw th;
        }
    }

    public final synchronized void f(String str) {
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f4900d.get()).edit();
            editorEdit.putBoolean("has_launched_" + str, true);
            editorEdit.apply();
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e10);
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e11.getCause());
        }
    }

    public final void g() {
        JSONObject jSONObject = this.f4902f;
        if (jSONObject == null) {
            com.th3rdwave.safeareacontext.g.w("MixpanelAPI.PIdentity", "storeSuperProperties should not be called with uninitialized superPropertiesCache.");
            return;
        }
        String string = jSONObject.toString();
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.PIdentity", "Storing Super Properties " + string);
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f4898a.get()).edit();
            editorEdit.putString("super_properties", string);
            editorEdit.apply();
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e10);
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e11.getCause());
        }
    }

    public final void h(String str) {
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f4900d.get()).edit();
            editorEdit.putBoolean("opt_out_" + str, this.f4909o.booleanValue());
            editorEdit.apply();
        } catch (InterruptedException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't write opt-out shared preferences.", e10);
        } catch (ExecutionException e11) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.PIdentity", "Can't write opt-out shared preferences.", e11.getCause());
        }
    }
}

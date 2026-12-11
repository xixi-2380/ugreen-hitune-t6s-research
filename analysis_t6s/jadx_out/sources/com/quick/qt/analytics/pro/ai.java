package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.statistics.common.MLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23958a = "TimerEventManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23959b = "video_timer_prefs";
    private static final String c = "timer_map_data";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23960d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ai f23961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f23962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConcurrentHashMap<String, aj> f23963g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ScheduledExecutorService f23964h;

    private ai() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            JSONObject jSONObject = new JSONObject();
            MLog.d(f23958a, "Saving " + this.f23963g.size() + " tasks to storage");
            for (Map.Entry<String, aj> entry : this.f23963g.entrySet()) {
                if (!entry.getValue().f23972f) {
                    entry.getValue().b();
                    entry.getValue().c();
                }
                try {
                    JSONObject jSONObjectA = entry.getValue().a();
                    jSONObject.put(entry.getKey(), entry.getValue().a());
                    MLog.d(f23958a, "Saved task: " + jSONObjectA.toString());
                } catch (JSONException e10) {
                    MLog.e(f23958a, "Error serializing task: " + entry.getKey(), e10);
                }
            }
            this.f23962f.getSharedPreferences(f23959b, 0).edit().putString(c, jSONObject.toString()).apply();
        } catch (Exception e11) {
            MLog.e(f23958a, "Save to storage failed", e11);
        }
    }

    private void e() {
        ScheduledExecutorService scheduledExecutorService = this.f23964h;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        this.f23964h.execute(new Runnable() { // from class: com.quick.qt.analytics.pro.ai.3
            @Override // java.lang.Runnable
            public void run() {
                ai.this.d();
            }
        });
    }

    private void f() {
        int i3 = 0;
        SharedPreferences sharedPreferences = this.f23962f.getSharedPreferences(f23959b, 0);
        String string = sharedPreferences.getString(c, null);
        if (string == null || string.isEmpty()) {
            return;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    a(aj.a(jSONObject.getJSONObject(itKeys.next())), 0L);
                    i3++;
                }
                MLog.d(f23958a, "Reported " + i3 + " leftover tasks from storage");
            } catch (JSONException e10) {
                MLog.e(f23958a, "Failed to parse stored data", e10);
            }
        } finally {
            sharedPreferences.edit().remove(c).apply();
        }
    }

    public void c(String str) {
        aj ajVar = this.f23963g.get(str);
        if (ajVar == null) {
            MLog.w(f23958a, D0.c.k("Task not found for end: ", str));
            return;
        }
        ajVar.d();
        a(ajVar, System.currentTimeMillis());
        e();
    }

    public static synchronized ai a() {
        try {
            if (f23961e == null) {
                f23961e = new ai();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23961e;
    }

    public void b(String str) {
        aj ajVar = this.f23963g.get(str);
        if (ajVar == null) {
            return;
        }
        ajVar.c();
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.f23964h;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
        e();
    }

    public void a(Context context) {
        this.f23962f = context.getApplicationContext();
        f();
        c();
    }

    public String a(Context context, String str) {
        if (str == null || str.isEmpty()) {
            MLog.e(f23958a, "Event name cannot be empty");
            return null;
        }
        if (this.f23963g.size() >= 10) {
            MLog.e(f23958a, "Cache is full, cannot start new task");
            return "";
        }
        aj ajVar = new aj(str);
        ajVar.f23974h = com.quick.qt.analytics.b.b(context);
        this.f23963g.put(ajVar.f23968a, ajVar);
        MLog.d(f23958a, "Timer Start: " + ajVar.f23968a);
        return ajVar.f23968a;
    }

    private void c() {
        ScheduledExecutorService scheduledExecutorService = this.f23964h;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.quick.qt.analytics.pro.ai.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "EventTimer-Saver");
                    thread.setDaemon(true);
                    return thread;
                }
            });
            this.f23964h = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(new Runnable() { // from class: com.quick.qt.analytics.pro.ai.2
                @Override // java.lang.Runnable
                public void run() {
                    if (ai.this.f23963g.isEmpty()) {
                        return;
                    }
                    ai.this.d();
                }
            }, UMConfigure.getEventTimeInterval(), UMConfigure.getEventTimeInterval(), TimeUnit.MILLISECONDS);
        }
    }

    public void a(String str, Map<String, Object> map) {
        if (str == null || !this.f23963g.containsKey(str)) {
            return;
        }
        aj ajVar = this.f23963g.get(str);
        if (map != null) {
            ajVar.f23973g.putAll(map);
        }
    }

    public void a(String str) {
        aj ajVar = this.f23963g.get(str);
        if (ajVar == null) {
            return;
        }
        ajVar.b();
    }

    private void a(aj ajVar, long j) {
        if (j == 0 && ajVar.j <= 500) {
            this.f23963g.remove(ajVar.f23968a);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(j.f24328p, Long.valueOf(ajVar.c));
            map.put(j.f24298N, Integer.valueOf(j == 0 ? 1 : 0));
            Map<String, Object> map2 = ajVar.f23974h;
            if (map2 != null) {
                map.putAll(map2);
            }
            ajVar.f23973g.put("$$_ignore", ajVar.f23968a);
            com.quick.qt.analytics.b.b().a(this.f23962f, ajVar.f23969b, ajVar.f23973g, ajVar.j, map, null, null);
            this.f23963g.remove(ajVar.f23968a);
        } catch (Exception e10) {
            MLog.e(f23958a, "reportTask Build Error", e10);
        }
    }
}

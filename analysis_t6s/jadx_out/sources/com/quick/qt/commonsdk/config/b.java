package com.quick.qt.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f24655a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f24656b = new Object();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f24657a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f24657a;
    }

    public void a() {
        synchronized (f24656b) {
            f24655a.clear();
        }
    }

    private b() {
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (f24656b) {
            try {
                if (!f24655a.containsKey(str)) {
                    return true;
                }
                return f24655a.get(str).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.quick.qt.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (f24656b) {
                try {
                    Map<String, Boolean> map = f24655a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}

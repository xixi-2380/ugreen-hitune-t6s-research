package com.quick.qt.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f24603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f24604b = new ConcurrentHashMap<>();
    private Context c;

    private d() {
    }

    public static d a(Context context) {
        if (f24603a == null) {
            synchronized (d.class) {
                try {
                    if (f24603a == null) {
                        f24603a = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d dVar = f24603a;
        dVar.c = context;
        return dVar;
    }

    private a c(String str) {
        if (this.f24604b.get(str) != null) {
            return this.f24604b.get(str);
        }
        a aVarA = a.a(this.c, str);
        this.f24604b.put(str, aVarA);
        return aVarA;
    }

    public synchronized void b(String str) {
        c(str).b();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f24605a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteOpenHelper f24606b;
        private SQLiteDatabase c;

        private a() {
        }

        public static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f24606b = c.a(appContext, str);
            return aVar;
        }

        public synchronized void b() {
            try {
                if (this.f24605a.decrementAndGet() == 0) {
                    this.c.close();
                }
            } catch (Throwable unused) {
            }
        }

        public synchronized SQLiteDatabase a() {
            try {
                if (this.f24605a.incrementAndGet() == 1) {
                    this.c = this.f24606b.getWritableDatabase();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.c;
        }
    }

    public synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }
}

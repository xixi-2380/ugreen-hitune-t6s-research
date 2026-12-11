package com.quick.qt.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteOpenHelper f24394b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f24395d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f24396a;
    private SQLiteDatabase c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final m f24397a = new m();

        private a() {
        }
    }

    public static m a(Context context) {
        if (f24395d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f24395d = applicationContext;
            f24394b = l.a(applicationContext);
        }
        return a.f24397a;
    }

    public synchronized void b() {
        try {
            if (this.f24396a.decrementAndGet() == 0) {
                this.c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private m() {
        this.f24396a = new AtomicInteger();
    }

    public synchronized SQLiteDatabase a() {
        try {
            if (this.f24396a.incrementAndGet() == 1) {
                this.c = f24394b.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }
}

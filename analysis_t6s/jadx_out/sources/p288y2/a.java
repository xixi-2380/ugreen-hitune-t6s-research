package p288y2;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f39297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f39298i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile File f39300b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile File f39301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f39302e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile StatFs f39299a = null;
    public volatile StatFs c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f39304g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f39303f = new ReentrantLock();

    public static StatFs b(StatFs statFs, File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return new StatFs(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                g.h(th);
                throw null;
            }
        }
        return null;
    }

    public final void a() {
        if (this.f39304g) {
            return;
        }
        this.f39303f.lock();
        try {
            if (!this.f39304g) {
                this.f39300b = Environment.getDataDirectory();
                this.f39301d = Environment.getExternalStorageDirectory();
                this.f39299a = b(this.f39299a, this.f39300b);
                this.c = b(this.c, this.f39301d);
                this.f39302e = SystemClock.uptimeMillis();
                this.f39304g = true;
            }
        } finally {
            this.f39303f.unlock();
        }
    }
}

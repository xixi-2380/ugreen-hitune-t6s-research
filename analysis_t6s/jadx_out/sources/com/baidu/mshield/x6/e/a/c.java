package com.baidu.mshield.x6.e.a;

import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.e.f;
import java.io.File;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c f18570a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f18571b = Integer.MAX_VALUE;
    public static long c = 120;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ThreadPoolExecutor f18572d;

    public c() {
        int iC = (c() / 2) + 2;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iC > 5 ? 5 : iC, f18571b, c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f18572d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new b());
    }

    public static c a() {
        synchronized (c.class) {
            try {
                if (f18570a == null) {
                    f18570a = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f18570a;
    }

    public void b() {
        try {
            this.f18572d.shutdownNow();
            f18570a = null;
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public int c() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new d(this)).length;
        } catch (Throwable th) {
            f.a(th);
            return 2;
        }
    }

    public void a(e eVar) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f18572d.execute(eVar);
        } catch (Throwable th) {
            f.a(th);
        }
    }
}

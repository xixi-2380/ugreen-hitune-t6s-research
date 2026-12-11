package com.baidu.mshield.x0.b.a;

import com.baidu.mshield.x0.EngineImpl;
import java.io.File;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f18460a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f18461b = Integer.MAX_VALUE;
    public static long c = 120;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ThreadPoolExecutor f18462d;

    public d() {
        int iC = (c() / 2) + 2;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iC > 5 ? 5 : iC, f18461b, c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f18462d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new c());
    }

    public static d a() {
        synchronized (d.class) {
            try {
                if (f18460a == null) {
                    f18460a = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f18460a;
    }

    public void b() {
        try {
            this.f18462d.shutdownNow();
            f18460a = null;
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public int c() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new e(this)).length;
        } catch (Throwable unused) {
            return 2;
        }
    }

    public void a(a aVar) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f18462d.execute(aVar);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}

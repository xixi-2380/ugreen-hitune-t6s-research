package Q1;

import Ba.m;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4153b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f4155e = new AtomicInteger();
    public final d c = d.f4156a;

    public c(b bVar, String str, boolean z10) {
        this.f4152a = bVar;
        this.f4153b = str;
        this.f4154d = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        m mVar = new m(2, this, runnable);
        this.f4152a.getClass();
        a aVar = new a(mVar);
        aVar.setName("glide-" + this.f4153b + "-thread-" + this.f4155e.getAndIncrement());
        return aVar;
    }
}

package b3;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p276x2.b f13825b;

    public q(p276x2.c cVar, int i3) {
        cVar.getClass();
        if (!(i3 >= 0 && i3 <= ((o) cVar.n()).a())) {
            throw new IllegalArgumentException();
        }
        this.f13825b = cVar.clone();
        this.f13824a = i3;
    }

    public final synchronized void a() {
        synchronized (this) {
        }
        if (!p276x2.b.v(this.f13825b)) {
            throw new RuntimeException() { // from class: com.facebook.common.memory.PooledByteBuffer$ClosedException
            };
        }
    }

    public final synchronized byte c(int i3) {
        a();
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 < this.f13824a)) {
            throw new IllegalArgumentException();
        }
        this.f13825b.getClass();
        return ((o) this.f13825b.n()).n(i3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        p276x2.b.m(this.f13825b);
        this.f13825b = null;
    }

    public final synchronized void d(int i3, int i10, int i11, byte[] bArr) {
        a();
        if (!(i3 + i11 <= this.f13824a)) {
            throw new IllegalArgumentException();
        }
        this.f13825b.getClass();
        ((o) this.f13825b.n()).l(i3, i10, i11, bArr);
    }

    public final synchronized int l() {
        a();
        return this.f13824a;
    }
}

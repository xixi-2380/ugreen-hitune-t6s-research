package Zc;

import kotlinx.coroutines.AbstractC2133w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f6821d;

    static {
        int i3 = k.c;
        int i10 = k.f6827d;
        long j = k.f6828e;
        String str = k.f6825a;
        e eVar = new e();
        eVar.c = new c(i3, i10, str, j);
        f6821d = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        kotlinx.coroutines.internal.a.b(1);
        return 1 >= k.c ? this : super.f0(1);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final String toString() {
        return "Dispatchers.Default";
    }
}

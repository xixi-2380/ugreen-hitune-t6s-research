package androidx.compose.material3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.compose.material3.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0637u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f10510a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f10511b = new kotlinx.coroutines.sync.d();

    public static final void a(C0637u1 c0637u1, C0632t1 c0632t1) {
        AtomicReference atomicReference = c0637u1.f10510a;
        while (true) {
            C0632t1 c0632t2 = (C0632t1) atomicReference.get();
            if (c0632t2 != null && c0632t1.f10500a.compareTo(c0632t2.f10500a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(c0632t2, c0632t1)) {
                    if (c0632t2 != null) {
                        c0632t2.f10501b.a(null);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == c0632t2);
        }
    }
}

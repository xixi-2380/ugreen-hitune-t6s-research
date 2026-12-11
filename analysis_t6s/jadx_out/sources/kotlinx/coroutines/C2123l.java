package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: kotlinx.coroutines.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2123l extends C2130t {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(C2123l.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C2123l(C2122k c2122k, Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + c2122k + " was cancelled normally");
        }
        super(th, z10);
        this._resumed$volatile = 0;
    }
}

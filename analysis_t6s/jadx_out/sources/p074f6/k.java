package p074f6;

import Nb.p;
import android.os.DeadObjectException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import p019b6.c;
import p019b6.g;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30376a;

    public k(s sVar) {
        this.f30376a = sVar;
    }

    @Override // p019b6.c
    public final void a(p pVar, com.ugreen.aiaudio.vendor.joygem.s sVar) {
        Object objC = c(pVar);
        try {
            pVar.setCancellable(new Z5.k(1, this, objC));
            g.c("Scan operation is requested to start.", new Object[0]);
            if (!d(this.f30376a, objC)) {
                pVar.tryOnError(new BleScanException(0));
            }
            sVar.b();
        } catch (Throwable th) {
            try {
                g.e(5, th, "Error while calling the start scan function", new Object[0]);
                pVar.tryOnError(new BleScanException(0, th));
            } finally {
                sVar.b();
            }
        }
    }

    @Override // p019b6.c
    public final BleException b(DeadObjectException deadObjectException) {
        return new BleScanException(1, deadObjectException);
    }

    public abstract Object c(p pVar);

    public abstract boolean d(s sVar, Object obj);

    public abstract void e(s sVar, Object obj);
}

package o0;

import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Ob.i {
    @Override // Ob.i
    public boolean test(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.h.g(it, "it");
        return !(it instanceof BleDisconnectedException);
    }
}

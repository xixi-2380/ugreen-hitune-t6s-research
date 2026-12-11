package p074f6;

import Nb.x;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f30386b;

    public o(long j, x xVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f30385a = j;
        this.f30386b = xVar;
    }

    public final String toString() {
        return "{value=" + this.f30385a + ", timeUnit=" + TimeUnit.SECONDS + '}';
    }
}

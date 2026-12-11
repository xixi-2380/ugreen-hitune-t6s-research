package p098h6;

import H4.j;
import Nb.p;
import Nb.x;
import com.ugreen.aiaudio.vendor.joygem.s;
import e6.b;
import java.util.concurrent.atomic.AtomicLong;
import p019b6.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLong f30808d = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30809a = f30808d.getAndIncrement();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f30810b;
    public final p c;

    public g(c cVar, p pVar) {
        this.f30810b = cVar;
        this.c = pVar;
    }

    public final void a(s sVar, x xVar) {
        if (!this.c.isDisposed()) {
            xVar.c(new j(7, this, sVar, xVar));
            return;
        }
        char[] cArr = b.f30248a;
        if (p019b6.g.d(2)) {
            c cVar = this.f30810b;
            p019b6.g.f("SKIPPED  %s(%d) just before running — is disposed", cVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar)));
        }
        sVar.b();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        c cVar = gVar.f30810b;
        c cVar2 = this.f30810b;
        int iCompareTo = cVar2.compareTo(cVar);
        if (iCompareTo != 0 || gVar.f30810b == cVar2) {
            return iCompareTo;
        }
        return this.f30809a < gVar.f30809a ? -1 : 1;
    }
}

package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M0 extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2122k f35182b;

    @Override // kotlinx.coroutines.flow.internal.c
    public final boolean a(kotlinx.coroutines.flow.internal.a aVar) {
        L0 l3 = (L0) aVar;
        if (this.f35181a >= 0) {
            return false;
        }
        long j = l3.f35177i;
        if (j < l3.j) {
            l3.j = j;
        }
        this.f35181a = j;
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public final Continuation[] b(kotlinx.coroutines.flow.internal.a aVar) {
        long j = this.f35181a;
        this.f35181a = -1L;
        this.f35182b = null;
        return ((L0) aVar).v(j);
    }
}

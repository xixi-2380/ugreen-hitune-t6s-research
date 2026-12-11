package kotlinx.coroutines.flow;

import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class J0 implements kotlinx.coroutines.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f35169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35170b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2122k f35171d;

    public J0(L0 l3, long j, Object obj, C2122k c2122k) {
        this.f35169a = l3;
        this.f35170b = j;
        this.c = obj;
        this.f35171d = c2122k;
    }

    @Override // kotlinx.coroutines.N
    public final void dispose() {
        L0 l3 = this.f35169a;
        synchronized (l3) {
            if (this.f35170b < l3.p()) {
                return;
            }
            Object[] objArr = l3.f35176h;
            kotlin.jvm.internal.h.d(objArr);
            long j = this.f35170b;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC2086k.e(objArr, j, AbstractC2086k.f35256a);
            l3.k();
        }
    }
}

package O8;

import F8.m;
import Nb.g;
import Nb.o;
import Ob.h;
import Ob.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3908b;
    public final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3909d;

    public /* synthetic */ b(long j, i iVar, int i3) {
        this.f3907a = i3;
        this.f3908b = j;
        this.c = iVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f3907a) {
            case 0:
                g attempts = (g) obj;
                kotlin.jvm.internal.h.g(attempts, "attempts");
                return attempts.a(new m(this, 1));
            default:
                o attempts2 = (o) obj;
                kotlin.jvm.internal.h.g(attempts2, "attempts");
                return attempts2.g(new m(this, 2), Integer.MAX_VALUE);
        }
    }
}

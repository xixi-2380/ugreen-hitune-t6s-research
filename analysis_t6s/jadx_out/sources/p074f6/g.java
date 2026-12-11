package p074f6;

import B4.z;
import F8.m;
import Nb.A;
import Nb.x;
import Nb.y;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;
import p095h3.c;
import p206q2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30362b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f30363d;

    public /* synthetic */ g(int i3, Object obj, Object obj2, Object obj3) {
        this.f30361a = i3;
        this.f30362b = obj;
        this.c = obj2;
        this.f30363d = obj3;
    }

    @Override // Nb.y
    public final void f(A a2) {
        switch (this.f30361a) {
            case 0:
                p045d6.A a10 = (p045d6.A) this.c;
                new C1876j(new C1891z(a10.f30022e.c(0L, TimeUnit.SECONDS, a10.f30019a), new a(19), 0), 1).d(new m(this, 9)).e(a2);
                ((x) this.f30363d).b().a(new z(this, 28));
                break;
            default:
                ((y) this.f30362b).e(new c(22, this, a2));
                break;
        }
    }
}

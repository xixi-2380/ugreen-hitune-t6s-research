package M8;

import com.polidea.rxandroidble3.exceptions.BleAdapterDisabledException;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import kotlin.jvm.internal.Ref$ObjectRef;
import p045d6.A;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f3424b;
    public final /* synthetic */ p019b6.d c;

    public /* synthetic */ e(j jVar, p019b6.d dVar, int i3) {
        this.f3423a = i3;
        this.f3424b = jVar;
        this.c = dVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) throws Throwable {
        switch (this.f3423a) {
            case 0:
                x it = (x) obj;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                j jVar = this.f3424b;
                bVar.o(jVar.f3443i);
                bVar.e("rxPrepare (Thread:%s)", Thread.currentThread().getName());
                p019b6.d dVar = this.c;
                String address = dVar.f13884a.getAddress();
                kotlin.jvm.internal.h.f(address, "rxBleDevice.macAddress");
                L8.d dVar2 = new L8.d(it, address);
                p098h6.e eVar = it.f30088a;
                p074f6.j jVar2 = it.f30089b;
                A a2 = jVar2.f30371a;
                Object obj2 = null;
                int i3 = 1;
                p074f6.g gVar = new p074f6.g(i3, new C1876j(eVar.b(new p074f6.i(jVar2.f30372b, a2, p005a6.a.j, jVar2.f30373d, 0)), 1).d(i.f3433b), obj2, 20);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                int i10 = 0;
                return new C1882p(new io.reactivex.rxjava3.internal.operators.mixed.a(3, new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.d(gVar, new g(dVar2, jVar, it), i10), new f(jVar, 2), i10), new g(jVar, dVar2, it)).k(new h(jVar, dVar2, ref$ObjectRef, dVar)), new a(0, jVar, ref$ObjectRef, dVar), 0);
            default:
                Throwable it2 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o(this.f3424b.f3443i);
                bVar2.n(it2, "rxFoundConnect error", new Object[0]);
                if (it2 instanceof BleScanException) {
                }
                if (it2.getCause() instanceof BleAdapterDisabledException) {
                    throw it2;
                }
                return this.c;
        }
    }
}

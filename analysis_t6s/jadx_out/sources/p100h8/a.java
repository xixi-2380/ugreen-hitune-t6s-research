package p100h8;

import Nb.o;
import Nb.p;
import Nb.s;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p161m8.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends b {
    @Override // p100h8.b
    public final void c(p pVar, z zVar, d fcProtocolQueue) {
        h.g(fcProtocolQueue, "fcProtocolQueue");
        p149l8.a aVarF = f();
        p149l8.a aVarD = d();
        if (aVarD == null) {
            try {
                fcProtocolQueue.e(aVarF, zVar);
                zVar.l0();
                pVar.onComplete();
                return;
            } catch (Exception e10) {
                zVar.l0();
                pVar.tryOnError(e10);
                return;
            }
        }
        c cVar = new c(pVar, zVar);
        o oVarI = new C1876j(new C1891z(fcProtocolQueue.d(), new E8.d(aVarD, 1), 0), 1).g(15L, TimeUnit.SECONDS).i();
        s sVarE = e();
        if (sVarE == null) {
            oVarI.subscribe(cVar);
        } else {
            oVarI.a(sVarE).subscribe(cVar);
        }
        try {
            fcProtocolQueue.e(aVarF, zVar);
        } catch (Exception e11) {
            cVar.onError(e11);
        }
    }

    public abstract p149l8.a d();

    public s e() {
        return null;
    }

    public abstract p149l8.a f();
}

package p047d8;

import M8.j;
import Nb.o;
import Ob.h;
import com.topstep.wearkit.base.connector.ConnectorState;
import com.ugreen.unisdk.h6magic.utlis.g;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.a0;
import io.reactivex.rxjava3.subjects.f;
import java.util.concurrent.TimeUnit;
import p034c8.e;
import p235s8.d;
import p292y8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f30106b;

    public /* synthetic */ b(g gVar, int i3) {
        this.f30105a = i3;
        this.f30106b = gVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30105a) {
            case 0:
                a it = (a) obj;
                final g gVar = this.f30106b;
                e eVar = (e) gVar.f29948b;
                kotlin.jvm.internal.h.g(it, "it");
                if (!it.c(537)) {
                    j jVar = eVar.f14163f;
                    return new C1891z(jVar.f3446n.m(jVar.h()), c.c, 0).q(new b(gVar, 2));
                }
                o oVarQ = new C1891z(new C1869c(new Ob.j() { // from class: d8.a
                    @Override // Ob.j
                    public final Object get() {
                        j jVar2 = ((e) gVar.f29948b).f14163f;
                        return jVar2.f3446n.m(jVar2.h());
                    }
                }, 2), c.f30108d, 0).q(new b(gVar, 3));
                f fVar = eVar.e().f37675a.c;
                d dVar = d.f37643h;
                fVar.getClass();
                return o.l(oVarQ, new C1891z(new C1891z(fVar, dVar, 0), c.f30107b, 0).k(d.f30110b));
            case 1:
                ((Number) obj).longValue();
                return this.f30106b.e();
            case 2:
                kotlin.jvm.internal.h.g((ConnectorState) obj, "it");
                return new C1875i(new a0(new io.reactivex.rxjava3.internal.operators.mixed.a(2, o.i(1000L, 7500L, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b), new b(this.f30106b, 1)), d.f30111d), 3);
            default:
                kotlin.jvm.internal.h.g((ConnectorState) obj, "it");
                return new a0(this.f30106b.e().i(), d.f30114g);
        }
    }
}

package p201pc;

import Gc.o;
import Lc.n;
import Oc.g;
import Oc.i;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p051dc.a;

/* JADX INFO: renamed from: pc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2168a implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2169b f37225b;

    public /* synthetic */ C2168a(AbstractC2169b abstractC2169b, int i3) {
        this.f37224a = i3;
        this.f37225b = abstractC2169b;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f37224a;
        AbstractC2169b abstractC2169b = this.f37225b;
        switch (i3) {
            case 0:
                n nVarB0 = abstractC2169b.b0();
                o oVar = new o(this, 18);
                g gVar = U.f34845a;
                if (i.f(abstractC2169b)) {
                    return i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, abstractC2169b.toString());
                }
                K kX = abstractC2169b.x();
                if (kX == null) {
                    U.a(12);
                    throw null;
                }
                if (nVarB0 == null) {
                    U.a(13);
                    throw null;
                }
                List listD = U.d(kX.getParameters());
                H.f34826b.getClass();
                return AbstractC2018c.v(H.c, kX, listD, false, nVarB0, oVar);
            case 1:
                return new Lc.i(abstractC2169b.b0());
            default:
                return new u(abstractC2169b);
        }
    }
}

package C0;

import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.k0;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g[] f523a;

    public d(g... initializers) {
        h.g(initializers, "initializers");
        this.f523a = initializers;
    }

    @Override // androidx.p011lifecycle.k0
    public final i0 c(Class cls, f fVar) {
        i0 i0Var;
        g gVar;
        Function1 function1;
        InterfaceC1944d interfaceC1944dF = ve.a.F(cls);
        g[] gVarArr = this.f523a;
        g[] initializers = (g[]) Arrays.copyOf(gVarArr, gVarArr.length);
        h.g(initializers, "initializers");
        int length = initializers.length;
        int i3 = 0;
        while (true) {
            i0Var = null;
            if (i3 >= length) {
                gVar = null;
                break;
            }
            gVar = initializers[i3];
            if (h.b(gVar.f525a, interfaceC1944dF)) {
                break;
            }
            i3++;
        }
        if (gVar != null && (function1 = gVar.f526b) != null) {
            i0Var = (i0) function1.invoke(fVar);
        }
        if (i0Var != null) {
            return i0Var;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + interfaceC1944dF.v()).toString());
    }
}

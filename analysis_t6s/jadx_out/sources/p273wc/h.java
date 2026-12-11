package p273wc;

import Lc.n;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.checker.d;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC2032q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(A lowerBound, A upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
        d.f34851a.b(lowerBound, upperBound);
    }

    public static final ArrayList J(i iVar, AbstractC2037w abstractC2037w) throws IOException {
        List<N> listP = abstractC2037w.p();
        ArrayList arrayList = new ArrayList(u.h0(listP));
        for (N typeProjection : listP) {
            kotlin.jvm.internal.h.g(typeProjection, "typeProjection");
            StringBuilder sb2 = new StringBuilder();
            s.H0(a.H(typeProjection), sb2, ", ", null, null, new f(iVar, 0), 60);
            String string = sb2.toString();
            kotlin.jvm.internal.h.f(string, "toString(...)");
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final String T(String str, String str2) {
        if (!q.A0(str, '<')) {
            return str;
        }
        return q.g1(str, '<') + '<' + str2 + '>' + q.e1('>', str, str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34890b;
        kotlin.jvm.internal.h.g(type, "type");
        A type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new h(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return new h(this.f34890b.B(newAttributes), this.c.B(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final A C() {
        return this.f34890b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q
    public final String G(i iVar, i iVar2) throws IOException {
        A a2 = this.f34890b;
        String strX = iVar.X(a2);
        A a10 = this.c;
        String strX2 = iVar.X(a10);
        if (iVar2.f34575a.n()) {
            return "raw (" + strX + ".." + strX2 + ')';
        }
        if (a10.p().isEmpty()) {
            return iVar.E(strX, strX2, a.u(this));
        }
        ArrayList arrayListJ = J(iVar, a2);
        ArrayList arrayListJ2 = J(iVar, a10);
        String strI0 = s.I0(arrayListJ, ", ", null, null, g.f38267a, 30);
        ArrayList arrayListL1 = s.l1(arrayListJ, arrayListJ2);
        if (!arrayListL1.isEmpty()) {
            Iterator it = arrayListL1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strX2 = T(strX2, strI0);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!kotlin.jvm.internal.h.b(str, q.T0(str2, "out ")) && !str2.equals(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)) {
                    break;
                }
            }
        } else {
            strX2 = T(strX2, strI0);
            break;
        }
        String strT = T(strX, strI0);
        return kotlin.jvm.internal.h.b(strT, strX2) ? strT : iVar.E(strT, strX2, a.u(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2032q, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final n M() {
        InterfaceC1966g interfaceC1966gA = s().a();
        InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
        if (interfaceC1964e != null) {
            n nVarX0 = interfaceC1964e.x0(new f());
            kotlin.jvm.internal.h.f(nVarX0, "getMemberScope(...)");
            return nVarX0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + s().a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = this.f34890b;
        kotlin.jvm.internal.h.g(type, "type");
        A type2 = this.c;
        kotlin.jvm.internal.h.g(type2, "type");
        return new h(type, type2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W y(boolean z10) {
        return new h(this.f34890b.y(z10), this.c.y(z10));
    }
}

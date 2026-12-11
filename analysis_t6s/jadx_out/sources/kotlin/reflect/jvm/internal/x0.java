package kotlin.reflect.jvm.internal;

import java.io.IOException;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.renderer.i f34970a = kotlin.reflect.jvm.internal.impl.renderer.i.c;

    public static void a(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        p201pc.u uVarG = A0.g(interfaceC1962c);
        p201pc.u uVarV = interfaceC1962c.V();
        if (uVarG != null) {
            sb2.append(d(uVarG.getType()));
            sb2.append(".");
        }
        boolean z10 = (uVarG == null || uVarV == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        if (uVarV != null) {
            sb2.append(d(uVarV.getType()));
            sb2.append(".");
        }
        if (z10) {
            sb2.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(InterfaceC1977s interfaceC1977s) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        a(sb2, interfaceC1977s);
        kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) interfaceC1977s).getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        sb2.append(f34970a.N(name, true));
        List listN = interfaceC1977s.N();
        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
        kotlin.collections.s.H0(listN, sb2, ", ", "(", ")", C1951b.f33970h, 48);
        sb2.append(": ");
        AbstractC2037w returnType = interfaceC1977s.getReturnType();
        kotlin.jvm.internal.h.d(returnType);
        sb2.append(d(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static String c(kotlin.reflect.jvm.internal.impl.descriptors.J j) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(j.U() ? "var " : "val ");
        a(sb2, j);
        kotlin.reflect.jvm.internal.impl.name.h name = j.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        sb2.append(f34970a.N(name, true));
        sb2.append(": ");
        AbstractC2037w type = j.getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        sb2.append(d(type));
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public static String d(AbstractC2037w type) {
        kotlin.jvm.internal.h.g(type, "type");
        return f34970a.X(type);
    }
}

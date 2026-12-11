package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1457m0;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P0;
import com.ugreen.aiaudio.contract.V0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.ugreen.aiaudio.core.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f27423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27424b;
    public final com.ugreen.aiaudio.core.y c;

    public k(E backend) {
        kotlin.jvm.internal.h.g(backend, "backend");
        this.f27423a = backend;
        this.f27424b = O.f27015b;
        com.th3rdwave.safeareacontext.g.n("sparkchain_runtime");
        this.c = new com.ugreen.aiaudio.core.y(AiOperationResourceOwner.RUNTIME, "sparkchain_runtime", new SparkChainAdapter$runtimeLease$1(backend));
    }

    @Override // com.ugreen.aiaudio.core.d
    public final String a() {
        return this.f27424b;
    }

    @Override // com.ugreen.aiaudio.core.d
    public final void b(com.ugreen.aiaudio.core.s sVar) {
        sVar.b(this.c);
    }

    @Override // com.ugreen.aiaudio.core.d
    public final Object c(Continuation continuation) {
        return this.c.a(continuation);
    }

    @Override // com.ugreen.aiaudio.core.d
    public final Object d(C1434b c1434b, ContinuationImpl continuationImpl) {
        return this.f27423a.b(c1434b, continuationImpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    @Override // com.ugreen.aiaudio.core.d
    public final com.ugreen.aiaudio.contract.G e(com.ugreen.aiaudio.contract.D request, com.ugreen.aiaudio.core.u uVar) {
        ?? H2;
        com.ugreen.aiaudio.contract.G f10;
        kotlin.jvm.internal.h.g(request, "request");
        boolean z10 = request instanceof B0;
        String str = "unknown";
        if (!z10 && !(request instanceof V0) && !(request instanceof J0) && !(request instanceof P0)) {
            if (request instanceof C1445g0) {
                str = "chat";
            } else if (request instanceof C1457m0) {
                str = "fileTranscription";
            } else {
                String strW = kotlin.jvm.internal.k.f33897a.b(request.getClass()).w();
                if (strW != null) {
                    str = strW;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new C1469t(str));
        }
        E e10 = this.f27423a;
        e10.getClass();
        if (e10.f27383m.get()) {
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain runtime is released"));
        }
        if (!e10.f27384n.get()) {
            return new com.ugreen.aiaudio.contract.E(new C1458n("SparkChain is not authenticated"));
        }
        if (z10) {
            ListBuilder listBuilderP = kotlin.reflect.full.a.p();
            B0 b10 = (B0) request;
            listBuilderP.add(b10.f26967d);
            int i3 = b10.f26965a;
            Set set = t.f27439a;
            if (i3 == 2 || i3 == 4) {
                listBuilderP.add(b10.f26968e);
            }
            List listBuild = listBuilderP.build();
            H2 = new ArrayList(kotlin.collections.u.h0(listBuild));
            Iterator it = listBuild.iterator();
            while (it.hasNext()) {
                H2.add(o.b((String) it.next()));
            }
        } else if (request instanceof V0) {
            Object obj = o.f27433a;
            V0 v1 = (V0) request;
            H2 = kotlin.collections.t.b0(o.b(v1.f27032b), o.b(v1.c));
        } else if (request instanceof P0) {
            Object obj2 = o.f27433a;
            H2 = kotlin.reflect.full.a.H(o.a(((P0) request).f27020b));
        } else {
            H2 = request instanceof J0 ? kotlin.reflect.full.a.H(E.j(((J0) request).c)) : EmptyList.INSTANCE;
        }
        Iterator it2 = H2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                f10 = new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
                break;
            }
            f10 = (com.ugreen.aiaudio.contract.G) it2.next();
            if (f10 instanceof com.ugreen.aiaudio.contract.E) {
                E.d(e10, AiDiagnosticLevel.WARN, "AI_LANGUAGE_REJECTED", "canonicalPresent=true,reason=unsupported", null, 56);
                break;
            }
            if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
                throw new NoWhenBranchMatchedException();
            }
            E.d(e10, AiDiagnosticLevel.INFO, "AI_LANGUAGE_MAPPED", androidx.media3.common.d.f(((com.ugreen.aiaudio.contract.F) f10).f26982a, "canonicalPresent=true,vendor="), null, 56);
        }
        if (f10 instanceof com.ugreen.aiaudio.contract.E) {
            return f10;
        }
        if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
            throw new NoWhenBranchMatchedException();
        }
        if (z10) {
            return new com.ugreen.aiaudio.contract.F(new y(e10, (B0) request, uVar));
        }
        if (request instanceof V0) {
            return new com.ugreen.aiaudio.contract.F(new J(e10, (V0) request, uVar));
        }
        if (request instanceof J0) {
            return new com.ugreen.aiaudio.contract.F(new F(e10.f27381i, e10, (J0) request, uVar));
        }
        if (request instanceof P0) {
            return new com.ugreen.aiaudio.contract.F(new H(e10, (P0) request, uVar));
        }
        String strW2 = kotlin.jvm.internal.k.f33897a.b(request.getClass()).w();
        return new com.ugreen.aiaudio.contract.E(new C1469t(strW2 != null ? strW2 : "unknown"));
    }
}

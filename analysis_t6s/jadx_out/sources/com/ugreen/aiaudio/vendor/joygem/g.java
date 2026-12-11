package com.ugreen.aiaudio.vendor.joygem;

import com.startburst.sdk.req.LanguageType;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiOperationResourceOwner;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1457m0;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P0;
import com.ugreen.aiaudio.contract.V0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.ugreen.aiaudio.core.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f27300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27301b;
    public final com.ugreen.aiaudio.core.y c;

    public g(r backend) {
        kotlin.jvm.internal.h.g(backend, "backend");
        this.f27300a = backend;
        this.f27301b = O.f27014a;
        com.th3rdwave.safeareacontext.g.n("joygem_runtime");
        this.c = new com.ugreen.aiaudio.core.y(AiOperationResourceOwner.RUNTIME, "joygem_runtime", new JoyGemAdapter$runtimeLease$1(backend));
    }

    @Override // com.ugreen.aiaudio.core.d
    public final String a() {
        return this.f27301b;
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
        w wVar = (w) this.f27300a;
        if (wVar.f27357p.get()) {
            return new E(new com.ugreen.aiaudio.contract.r("JoyGem runtime has been released"));
        }
        if (!kotlin.jvm.internal.h.b(c1434b.f27044a, O.f27014a)) {
            return new E(new C1464q("JoyGem runtime received a different AI type"));
        }
        wVar.f27353l.set(c1434b);
        return wVar.b();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:103:0x0204  */
    /* JADX WARN: Code duplicated, block: B:105:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x020c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x020d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0213  */
    /* JADX WARN: Code duplicated, block: B:112:0x0228  */
    /* JADX WARN: Code duplicated, block: B:115:0x0230  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc  */
    @Override // com.ugreen.aiaudio.core.d
    public final G e(D request, com.ugreen.aiaudio.core.u uVar) {
        w wVar;
        List listB0;
        G f10;
        long jIncrementAndGet;
        f jVar;
        G gH;
        boolean z10;
        String str;
        String str2;
        kotlin.jvm.internal.h.g(request, "request");
        boolean z11 = request instanceof B0;
        String str3 = "unknown";
        if (!z11 && !(request instanceof C1445g0) && !(request instanceof V0) && !(request instanceof J0)) {
            if (request instanceof P0) {
                str3 = "tts";
            } else if (request instanceof C1457m0) {
                str3 = "fileTranscription";
            } else {
                String strW = kotlin.jvm.internal.k.f33897a.b(request.getClass()).w();
                if (strW != null) {
                    str3 = strW;
                }
            }
            return new E(new C1469t(str3));
        }
        w wVar2 = (w) this.f27300a;
        wVar2.getClass();
        ConcurrentHashMap concurrentHashMap = wVar2.f27360s;
        AtomicLong atomicLong = wVar2.f27359r;
        if (wVar2.f27357p.get()) {
            return new E(new com.ugreen.aiaudio.contract.r("JoyGem runtime has been released"));
        }
        if (!wVar2.j.get()) {
            return new E(new com.ugreen.aiaudio.contract.r("JoyGem runtime is not initialized"));
        }
        if (z11) {
            B0 b10 = (B0) request;
            AiAudioSource aiAudioSource = b10.f26966b;
            if (aiAudioSource != AiAudioSource.PHONE_MIC && aiAudioSource != AiAudioSource.DEVICE_TRANSPORT) {
                return new E(new C1469t("joygemAudioSource:" + aiAudioSource));
            }
            if (aiAudioSource == AiAudioSource.DEVICE_TRANSPORT && ((str2 = b10.c) == null || kotlin.text.q.N0(str2))) {
                return new E(new C1464q("JoyGem device recording requires deviceId"));
            }
        }
        boolean z12 = request instanceof C1445g0;
        if (z12 && ((str = ((C1445g0) request).f27059b) == null || kotlin.text.q.N0(str))) {
            return new E(new C1464q("JoyGem Chat requires deviceId"));
        }
        if (z11) {
            B0 b11 = (B0) request;
            G gO = p095h3.d.O(b11, p095h3.d.N(b11));
            if (gO instanceof F) {
                q qVar = (q) ((F) gO).f26982a;
                listB0 = kotlin.collections.t.b0(qVar.f27335b, qVar.c);
                wVar = wVar2;
            } else {
                if (!(gO instanceof E)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1473v interfaceC1473v = ((E) gO).f26980a;
                wVar = wVar2;
                w.e(wVar, AiDiagnosticLevel.WARN, "AI_LANGUAGE_REJECTED", "canonicalPresent=true,reason=unsupported", null, 24);
                f10 = new E(interfaceC1473v);
            }
            if (f10 instanceof E) {
                return f10;
            }
            if (f10 instanceof F) {
                throw new NoWhenBranchMatchedException();
            }
            jIncrementAndGet = wVar.f27358q.incrementAndGet();
            atomicLong.set(jIncrementAndGet);
            if (z11) {
                jVar = new p(wVar, jIncrementAndGet, (B0) request, uVar);
            } else if (request instanceof V0) {
                jVar = new z(wVar, jIncrementAndGet, (V0) request, uVar);
            } else if (request instanceof J0) {
                jVar = new y(wVar, jIncrementAndGet, (J0) request, uVar);
            } else {
                if (z12) {
                    String strW2 = kotlin.jvm.internal.k.f33897a.b(request.getClass()).w();
                    return new E(new C1469t(strW2 != null ? strW2 : "unknown"));
                }
                jVar = new j(wVar, jIncrementAndGet, (C1445g0) request, uVar);
            }
            concurrentHashMap.put(Long.valueOf(jIncrementAndGet), jVar);
            gH = jVar.h();
            z10 = gH instanceof E;
            if (z10) {
                concurrentHashMap.remove(Long.valueOf(jIncrementAndGet), jVar);
                atomicLong.compareAndSet(jIncrementAndGet, -1L);
            }
            if (gH instanceof F) {
                return new F(jVar);
            }
            if (z10) {
                return gH;
            }
            throw new NoWhenBranchMatchedException();
        }
        wVar = wVar2;
        if (request instanceof V0) {
            V0 v1 = (V0) request;
            listB0 = kotlin.collections.t.b0(v1.f27032b, v1.c);
        } else {
            listB0 = request instanceof J0 ? EmptyList.INSTANCE : EmptyList.INSTANCE;
        }
        Iterator it = listB0.iterator();
        while (true) {
            if (!it.hasNext()) {
                f10 = new F(kotlin.m.f33901a);
                break;
            }
            String str4 = (String) it.next();
            G gA = m.a(str4);
            if (!(gA instanceof F)) {
                if (!(gA instanceof E)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1473v interfaceC1473v2 = ((E) gA).f26980a;
                w.e(wVar, AiDiagnosticLevel.WARN, "AI_LANGUAGE_REJECTED", "canonicalPresent=true,reason=unsupported", null, 24);
                f10 = new E(interfaceC1473v2);
                break;
            }
            w.e(wVar, AiDiagnosticLevel.INFO, "AI_LANGUAGE_MAPPED", androidx.media3.common.d.h("canonical=", str4, ",vendor=", ((LanguageType) ((F) gA).f26982a).name()), null, 24);
        }
        if (f10 instanceof E) {
            return f10;
        }
        if (f10 instanceof F) {
            throw new NoWhenBranchMatchedException();
        }
        jIncrementAndGet = wVar.f27358q.incrementAndGet();
        atomicLong.set(jIncrementAndGet);
        if (z11) {
            jVar = new p(wVar, jIncrementAndGet, (B0) request, uVar);
        } else if (request instanceof V0) {
            jVar = new z(wVar, jIncrementAndGet, (V0) request, uVar);
        } else if (request instanceof J0) {
            jVar = new y(wVar, jIncrementAndGet, (J0) request, uVar);
        } else {
            if (z12) {
                String strW3 = kotlin.jvm.internal.k.f33897a.b(request.getClass()).w();
                return new E(new C1469t(strW3 != null ? strW3 : "unknown"));
            }
            jVar = new j(wVar, jIncrementAndGet, (C1445g0) request, uVar);
        }
        concurrentHashMap.put(Long.valueOf(jIncrementAndGet), jVar);
        gH = jVar.h();
        z10 = gH instanceof E;
        if (z10) {
            concurrentHashMap.remove(Long.valueOf(jIncrementAndGet), jVar);
            atomicLong.compareAndSet(jIncrementAndGet, -1L);
        }
        if (gH instanceof F) {
            return new F(jVar);
        }
        if (z10) {
            return gH;
        }
        throw new NoWhenBranchMatchedException();
    }
}

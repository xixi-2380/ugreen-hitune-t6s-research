package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiVendorRuntimeExclusivity;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1452k;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.C1477x;
import com.ugreen.aiaudio.contract.C1478y;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.I;
import com.ugreen.aiaudio.contract.InterfaceC1438d;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.ugreen.aiaudio.core.b, InterfaceC1438d, S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.aiisolate.a f27303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile r f27304b;
    public final String c = O.f27014a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.reactnativecommunity.webview.i f27305d = new com.reactnativecommunity.webview.i(2);

    public i(com.ugreen.aiisolate.a aVar) {
        this.f27303a = aVar;
    }

    @Override // com.ugreen.aiaudio.core.b
    public final String a() {
        return this.c;
    }

    @Override // com.ugreen.aiaudio.contract.S
    public final E b(I i3, Continuation continuation) {
        return new E(new C1469t("querySummaryTemplatesList"));
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.util.Map] */
    @Override // com.ugreen.aiaudio.contract.S
    public final G c(C1478y c1478y) {
        if (!kotlin.jvm.internal.h.b(c1478y.f27109a, this.c)) {
            return new E(new C1464q("JoyGem catalog received another AI type"));
        }
        List listD0 = kotlin.sequences.m.d0(new kotlin.io.i(kotlin.sequences.m.a0(kotlin.sequences.m.T(kotlin.collections.s.u0(m.f27313a.entrySet()), new F7.c(15)), new F7.c(16)), new P0.a(15)));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listD0));
        int i3 = 0;
        for (Object obj : listD0) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            String strU = com.facebook.imagepipeline.nativecode.b.U(str);
            arrayList.add(new C1477x(str2, str, strU, strU, new Integer(i3)));
            i3 = i10;
        }
        return new F(arrayList);
    }

    @Override // com.ugreen.aiaudio.core.b
    public final com.ugreen.aiaudio.core.d create() {
        r rVar = (r) this.f27303a.invoke();
        this.f27304b = rVar;
        return new g(rVar);
    }

    @Override // com.ugreen.aiaudio.contract.S
    public final E d(C1452k c1452k, Continuation continuation) {
        return new E(new C1469t("getDeviceAiUsageMonthly"));
    }

    @Override // com.ugreen.aiaudio.core.b
    public final AiVendorRuntimeExclusivity e(AiCapability capability) {
        kotlin.jvm.internal.h.g(capability, "capability");
        return AiVendorRuntimeExclusivity.EXCLUSIVE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.aiaudio.contract.InterfaceC1438d
    public final Object f(C1440e c1440e, ContinuationImpl continuationImpl) {
        JoyGemAdapterFactory$authenticate$1 joyGemAdapterFactory$authenticate$1;
        if (continuationImpl instanceof JoyGemAdapterFactory$authenticate$1) {
            joyGemAdapterFactory$authenticate$1 = (JoyGemAdapterFactory$authenticate$1) continuationImpl;
            int i3 = joyGemAdapterFactory$authenticate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemAdapterFactory$authenticate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemAdapterFactory$authenticate$1 = new JoyGemAdapterFactory$authenticate$1(this, continuationImpl);
            }
        } else {
            joyGemAdapterFactory$authenticate$1 = new JoyGemAdapterFactory$authenticate$1(this, continuationImpl);
        }
        Object objA = joyGemAdapterFactory$authenticate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemAdapterFactory$authenticate$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            r rVar = this.f27304b;
            if (rVar != null) {
                joyGemAdapterFactory$authenticate$1.label = 1;
                objA = ((w) rVar).a(c1440e, joyGemAdapterFactory$authenticate$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new E(new com.ugreen.aiaudio.contract.r("JoyGem adapter has not been configured"));
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objA);
        G g3 = (G) objA;
        if (g3 != null) {
            return g3;
        }
        return new E(new com.ugreen.aiaudio.contract.r("JoyGem adapter has not been configured"));
    }

    @Override // com.ugreen.aiaudio.core.b
    public final com.reactnativecommunity.webview.i g() {
        return this.f27305d;
    }

    public final G h(String str) {
        String str2;
        G g3;
        r rVar = this.f27304b;
        if (rVar == null) {
            return new F(kotlin.m.f33901a);
        }
        w wVar = (w) rVar;
        InterfaceC2127p interfaceC2127p = (InterfaceC2127p) wVar.f27362u.getAndSet(null);
        if (interfaceC2127p != null) {
            ((C2128q) interfaceC2127p).Y(Boolean.FALSE);
        }
        synchronized (wVar.f27355n) {
            wVar.f27354m.incrementAndGet();
            str2 = (String) wVar.k.getAndSet(null);
        }
        Set<Map.Entry> setEntrySet = wVar.f27363v.entrySet();
        kotlin.jvm.internal.h.f(setEntrySet, "<get-entries>(...)");
        ArrayList<k> arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            k kVar = wVar.f27363v.remove(entry.getKey(), entry.getValue()) ? (k) entry.getValue() : null;
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        for (k kVar2 : arrayList) {
            Iterator it = kVar2.c.iterator();
            while (it.hasNext()) {
                ((InterfaceC2117g0) it.next()).a(null);
            }
            D.A(wVar.f27352i, null, CoroutineStart.UNDISPATCHED, new JoyGemSdkRuntime$invalidateDeviceAuthentication$1$2(kVar2, null), 1);
        }
        synchronized (wVar.f27356o) {
            try {
                if (wVar.f27357p.get()) {
                    g3 = new F(kotlin.m.f33901a);
                } else if (!wVar.j.getAndSet(false) && str2 == null && arrayList.isEmpty()) {
                    g3 = new F(kotlin.m.f33901a);
                } else {
                    w.e(wVar, AiDiagnosticLevel.INFO, "JOYGEM_SESSION_LIFECYCLE", "device_disconnected,devicePresent=" + (!kotlin.text.q.N0(str)) + ",runtime_reusable=true", null, 24);
                    g3 = wVar.f27345a.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g3;
    }
}

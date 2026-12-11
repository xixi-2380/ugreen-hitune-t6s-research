package com.ugreen.aiaudio.vendor.sparkchain;

import com.ugreen.aiaudio.contract.AiCapability;
import com.ugreen.aiaudio.contract.AiVendorRuntimeExclusivity;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1452k;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.C1477x;
import com.ugreen.aiaudio.contract.C1478y;
import com.ugreen.aiaudio.contract.InterfaceC1438d;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.S;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.ugreen.aiaudio.core.b, InterfaceC1438d, S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S8.a f27426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile E f27427b;
    public final String c = O.f27015b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.reactnativecommunity.webview.i f27428d = new com.reactnativecommunity.webview.i(3);

    public m(S8.a aVar) {
        this.f27426a = aVar;
    }

    @Override // com.ugreen.aiaudio.core.b
    public final String a() {
        return this.c;
    }

    @Override // com.ugreen.aiaudio.contract.S
    public final com.ugreen.aiaudio.contract.E b(com.ugreen.aiaudio.contract.I i3, Continuation continuation) {
        return new com.ugreen.aiaudio.contract.E(new C1469t("querySummaryTemplatesList"));
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.util.Map] */
    @Override // com.ugreen.aiaudio.contract.S
    public final com.ugreen.aiaudio.contract.G c(C1478y c1478y) {
        if (!kotlin.jvm.internal.h.b(c1478y.f27109a, this.c)) {
            return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain catalog received another AI type"));
        }
        Set<Map.Entry> setEntrySet = o.f27433a.entrySet();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(setEntrySet));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        List listY0 = kotlin.collections.s.Y0(arrayList, new P0.a(16));
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(listY0));
        int i3 = 0;
        for (Object obj : listY0) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            String strU = com.facebook.imagepipeline.nativecode.b.U(str);
            arrayList2.add(new C1477x(str2, str, strU, strU, new Integer(i3)));
            i3 = i10;
        }
        return new com.ugreen.aiaudio.contract.F(arrayList2);
    }

    @Override // com.ugreen.aiaudio.core.b
    public final com.ugreen.aiaudio.core.d create() {
        E e10 = (E) this.f27426a.invoke();
        this.f27427b = e10;
        return new k(e10);
    }

    @Override // com.ugreen.aiaudio.contract.S
    public final com.ugreen.aiaudio.contract.E d(C1452k c1452k, Continuation continuation) {
        return new com.ugreen.aiaudio.contract.E(new C1469t("getDeviceAiUsageMonthly"));
    }

    @Override // com.ugreen.aiaudio.core.b
    public final AiVendorRuntimeExclusivity e(AiCapability capability) {
        kotlin.jvm.internal.h.g(capability, "capability");
        return AiVendorRuntimeExclusivity.EXCLUSIVE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.aiaudio.contract.InterfaceC1438d
    public final Object f(C1440e c1440e, ContinuationImpl continuationImpl) throws Throwable {
        SparkChainAdapterFactory$authenticate$1 sparkChainAdapterFactory$authenticate$1;
        if (continuationImpl instanceof SparkChainAdapterFactory$authenticate$1) {
            sparkChainAdapterFactory$authenticate$1 = (SparkChainAdapterFactory$authenticate$1) continuationImpl;
            int i3 = sparkChainAdapterFactory$authenticate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainAdapterFactory$authenticate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainAdapterFactory$authenticate$1 = new SparkChainAdapterFactory$authenticate$1(this, continuationImpl);
            }
        } else {
            sparkChainAdapterFactory$authenticate$1 = new SparkChainAdapterFactory$authenticate$1(this, continuationImpl);
        }
        Object objA = sparkChainAdapterFactory$authenticate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainAdapterFactory$authenticate$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            E e10 = this.f27427b;
            if (e10 != null) {
                sparkChainAdapterFactory$authenticate$1.label = 1;
                objA = e10.a(c1440e, sparkChainAdapterFactory$authenticate$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain adapter has not been configured"));
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objA);
        com.ugreen.aiaudio.contract.G g3 = (com.ugreen.aiaudio.contract.G) objA;
        if (g3 != null) {
            return g3;
        }
        return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain adapter has not been configured"));
    }

    @Override // com.ugreen.aiaudio.core.b
    public final com.reactnativecommunity.webview.i g() {
        return this.f27428d;
    }
}

package com.ugreen.aiaudio.vendor.sparkchain;

import com.iflytek.sparkchain.core.LLM;
import com.iflytek.sparkchain.core.LLMConfig;
import com.iflytek.sparkchain.core.LLMFactory;
import com.iflytek.sparkchain.core.Memory;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E0;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.J0;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends AbstractC1484b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.u f27389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.B f27390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f27391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(kotlinx.coroutines.B parentScope, E runtime, J0 request, com.ugreen.aiaudio.core.u uVar) {
        Object objM708constructorimpl;
        Object objM708constructorimpl2;
        super(uVar);
        kotlin.jvm.internal.h.g(parentScope, "parentScope");
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27389d = uVar;
        this.f27390e = parentScope;
        this.f27391f = new AtomicReference();
        h("sparkchain_summary_call");
        q qVar = new q(this);
        com.ugreen.aiaudio.contract.G gJ = E.j(request.c);
        if (gJ instanceof com.ugreen.aiaudio.contract.F) {
            String language = (String) ((com.ugreen.aiaudio.contract.F) gJ).f26982a;
            C1492j c1492j = runtime.f27374a;
            String text = request.f26995b;
            c1492j.getClass();
            kotlin.jvm.internal.h.g(text, "text");
            kotlin.jvm.internal.h.g(language, "language");
            if (c1492j.f27422b.get()) {
                try {
                    InputStream inputStreamOpen = c1492j.f27421a.getAssets().open("aiprompt.json");
                    kotlin.jvm.internal.h.f(inputStreamOpen, "open(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, kotlin.text.c.f35000a), 8192);
                    try {
                        String strOptString = new JSONObject(p000a.b.P(bufferedReader)).optString(language);
                        kotlin.jvm.internal.h.d(strOptString);
                        strOptString = kotlin.text.q.N0(strOptString) ? null : strOptString;
                        bufferedReader.close();
                        objM708constructorimpl = Result.m708constructorimpl(strOptString);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th3));
                }
                String str = (String) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
                if (str == null) {
                    gJ = new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain summary language is unsupported"));
                } else {
                    try {
                        LLM llmTextGeneration = LLMFactory.textGeneration(LLMConfig.builder().domain("pro-128k"), Memory.tokenMemory(1024));
                        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                        int iIncrementAndGet = C1492j.f27420d.incrementAndGet();
                        llmTextGeneration.registerLLMCallbacks(new C1489g(iIncrementAndGet, atomicBoolean, qVar));
                        int iArun = llmTextGeneration.arun(str + ":" + text, Integer.valueOf(iIncrementAndGet));
                        if (iArun != 0) {
                            throw new IllegalStateException(("SparkChain summary start failed: " + iArun).toString());
                        }
                        objM708constructorimpl2 = Result.m708constructorimpl(new C1485c(atomicBoolean, c1492j, llmTextGeneration));
                        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl2);
                        gJ = thM711exceptionOrNullimpl == null ? new com.ugreen.aiaudio.contract.F((p) objM708constructorimpl2) : kotlin.reflect.full.a.e(kotlin.reflect.full.a.d(thM711exceptionOrNullimpl.getMessage()), "SparkChain summary start failed");
                    } catch (Throwable th4) {
                        objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th4));
                    }
                }
            } else {
                gJ = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain SDK is not authenticated"));
            }
        } else if (!(gJ instanceof com.ugreen.aiaudio.contract.E)) {
            throw new NoWhenBranchMatchedException();
        }
        if (gJ instanceof com.ugreen.aiaudio.contract.E) {
            kotlinx.coroutines.D.A(this.f27390e, null, null, new SparkChainSummarySession$1(this, gJ, null), 3);
            return;
        }
        if (!(gJ instanceof com.ugreen.aiaudio.contract.F)) {
            throw new NoWhenBranchMatchedException();
        }
        AtomicReference atomicReference = this.f27391f;
        Object obj = ((com.ugreen.aiaudio.contract.F) gJ).f26982a;
        atomicReference.set(obj);
        if (d()) {
            return;
        }
        ((p) obj).cancel();
    }

    @Override // com.ugreen.aiaudio.vendor.sparkchain.AbstractC1484b
    public final Object g(SparkChainTerminalOwner sparkChainTerminalOwner, InterfaceC1473v interfaceC1473v, Continuation continuation) {
        p pVar;
        SparkChainTerminalOwner sparkChainTerminalOwner2 = SparkChainTerminalOwner.SDK_END;
        kotlin.m mVar = kotlin.m.f33901a;
        com.ugreen.aiaudio.contract.G f10 = (sparkChainTerminalOwner == sparkChainTerminalOwner2 || (pVar = (p) this.f27391f.getAndSet(null)) == null) ? new com.ugreen.aiaudio.contract.F(mVar) : pVar.cancel();
        com.ugreen.aiaudio.core.u uVar = this.f27389d;
        if (interfaceC1473v != null) {
            uVar.k(interfaceC1473v);
        } else if (sparkChainTerminalOwner == sparkChainTerminalOwner2 || sparkChainTerminalOwner == SparkChainTerminalOwner.STOP) {
            uVar.i(E0.f26981a);
            uVar.f();
        }
        return interfaceC1473v != null ? new com.ugreen.aiaudio.contract.E(interfaceC1473v) : f10;
    }
}

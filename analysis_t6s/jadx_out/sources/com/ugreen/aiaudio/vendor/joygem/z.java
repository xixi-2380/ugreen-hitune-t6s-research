package com.ugreen.aiaudio.vendor.joygem;

import com.joygem.ai.JoyGemContentOperate;
import com.startburst.sdk.req.LanguageType;
import com.swmansion.rnscreens.Y;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.Q0;
import com.ugreen.aiaudio.contract.S0;
import com.ugreen.aiaudio.contract.T0;
import com.ugreen.aiaudio.contract.V0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends f implements x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final V0 f27366i;
    public final com.ugreen.aiaudio.core.u j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(w runtime, long j, V0 request, com.ugreen.aiaudio.core.u uVar) {
        super(runtime, j, "textTranslation", uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27366i = request;
        this.j = uVar;
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object a(ContinuationImpl continuationImpl) {
        return l(JoyGemTerminalOwner.RELEASE, continuationImpl);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object b(Continuation continuation) {
        return l(JoyGemTerminalOwner.FORCE_STOP, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object c(Continuation continuation) {
        return l(JoyGemTerminalOwner.CANCEL, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.x
    public final void d(String str, boolean z10) {
        if (g()) {
            T0 t3 = new T0(str, z10);
            com.ugreen.aiaudio.core.u uVar = this.j;
            uVar.i(t3);
            if (z10 && this.f27297f.u(JoyGemTerminalOwner.SDK_END)) {
                uVar.i(new S0(str));
                uVar.i(Q0.f27021a);
                uVar.f();
                j();
            }
        }
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final G h() {
        d dVar = this.f27293a.f27345a;
        V0 v1 = this.f27366i;
        String text = v1.f27031a;
        String from = v1.f27032b;
        String to = v1.c;
        dVar.getClass();
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(to, "to");
        G gA = m.a(from);
        if (!(gA instanceof F)) {
            if (gA instanceof E) {
                return gA;
            }
            throw new NoWhenBranchMatchedException();
        }
        LanguageType languageType = (LanguageType) ((F) gA).f26982a;
        G gA2 = m.a(to);
        if (!(gA2 instanceof F)) {
            if (gA2 instanceof E) {
                return gA2;
            }
            throw new NoWhenBranchMatchedException();
        }
        try {
            JoyGemContentOperate.INSTANCE.translateByTextWithSplit(text, languageType, (LanguageType) ((F) gA2).f26982a, new Y(this));
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(d.f(th), "JoyGem SDK call failed"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final Object k(ContinuationImpl continuationImpl) {
        JoyGemTranslationSession$stopNormally$1 joyGemTranslationSession$stopNormally$1;
        kotlinx.coroutines.sync.a aVar;
        G f10;
        com.ugreen.aiaudio.core.u uVar = this.j;
        if (continuationImpl instanceof JoyGemTranslationSession$stopNormally$1) {
            joyGemTranslationSession$stopNormally$1 = (JoyGemTranslationSession$stopNormally$1) continuationImpl;
            int i3 = joyGemTranslationSession$stopNormally$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemTranslationSession$stopNormally$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemTranslationSession$stopNormally$1 = new JoyGemTranslationSession$stopNormally$1(this, continuationImpl);
            }
        } else {
            joyGemTranslationSession$stopNormally$1 = new JoyGemTranslationSession$stopNormally$1(this, continuationImpl);
        }
        Object obj = joyGemTranslationSession$stopNormally$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemTranslationSession$stopNormally$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.sync.d dVar = this.f27298g;
            joyGemTranslationSession$stopNormally$1.L$0 = dVar;
            joyGemTranslationSession$stopNormally$1.label = 1;
            if (dVar.c(joyGemTranslationSession$stopNormally$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = dVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kotlinx.coroutines.sync.a) joyGemTranslationSession$stopNormally$1.L$0;
            kotlin.f.b(obj);
        }
        try {
            if (this.f27297f.u(JoyGemTerminalOwner.STOP)) {
                G gC = this.f27293a.f27345a.c();
                uVar.i(Q0.f27021a);
                uVar.f();
                j();
                f10 = gC;
            } else {
                f10 = new F(kotlin.m.f33901a);
            }
            return f10;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(JoyGemTerminalOwner joyGemTerminalOwner, ContinuationImpl continuationImpl) {
        JoyGemTranslationSession$cancelAs$1 joyGemTranslationSession$cancelAs$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        G gC;
        if (continuationImpl instanceof JoyGemTranslationSession$cancelAs$1) {
            joyGemTranslationSession$cancelAs$1 = (JoyGemTranslationSession$cancelAs$1) continuationImpl;
            int i3 = joyGemTranslationSession$cancelAs$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemTranslationSession$cancelAs$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemTranslationSession$cancelAs$1 = new JoyGemTranslationSession$cancelAs$1(this, continuationImpl);
            }
        } else {
            joyGemTranslationSession$cancelAs$1 = new JoyGemTranslationSession$cancelAs$1(this, continuationImpl);
        }
        Object obj = joyGemTranslationSession$cancelAs$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemTranslationSession$cancelAs$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            joyGemTranslationSession$cancelAs$1.L$0 = joyGemTerminalOwner;
            dVar = this.f27298g;
            joyGemTranslationSession$cancelAs$1.L$1 = dVar;
            joyGemTranslationSession$cancelAs$1.label = 1;
            if (dVar.c(joyGemTranslationSession$cancelAs$1) == coroutineSingletons) {
                aVar = dVar;
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) joyGemTranslationSession$cancelAs$1.L$1;
            JoyGemTerminalOwner joyGemTerminalOwner2 = (JoyGemTerminalOwner) joyGemTranslationSession$cancelAs$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar2;
            joyGemTerminalOwner = joyGemTerminalOwner2;
        }
        aVar = dVar;
        try {
            if (this.f27297f.u(joyGemTerminalOwner)) {
                this.f27299h.set(true);
                gC = this.f27293a.f27345a.c();
                j();
            } else {
                gC = new F(kotlin.m.f33901a);
            }
            return gC;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.x
    public final void onError(int i3, String str) {
        if (g() && this.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            String strValueOf = String.valueOf(i3);
            if (kotlin.text.q.N0(str)) {
                str = "JoyGem translation failed";
            }
            this.j.k(new C1471u(strValueOf, str));
            j();
        }
    }
}

package com.ugreen.aiaudio.vendor.joygem;

import com.joygem.ai.JoyGemContentOperate;
import com.swmansion.rnscreens.Y;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.E0;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.G0;
import com.ugreen.aiaudio.contract.H0;
import com.ugreen.aiaudio.contract.J0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends f implements x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J0 f27364i;
    public final com.ugreen.aiaudio.core.u j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final StringBuilder f27365l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(w runtime, long j, J0 request, com.ugreen.aiaudio.core.u uVar) {
        super(runtime, j, "summary", uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27364i = request;
        this.j = uVar;
        this.k = new Object();
        this.f27365l = new StringBuilder();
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

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    @Override // com.ugreen.aiaudio.vendor.joygem.x
    public final void d(String str, boolean z10) {
        boolean zU;
        String string;
        if (g()) {
            synchronized (this.k) {
                if (g() && ((JoyGemTerminalOwner) ((AtomicReference) this.f27297f.f30184b).get()) == null) {
                    if (str.length() > 0) {
                        StringBuilder sb2 = this.f27365l;
                        String string2 = sb2.toString();
                        kotlin.jvm.internal.h.f(string2, "toString(...)");
                        if (string2.length() != 0 && kotlin.text.x.v0(str, string2, false)) {
                            sb2.setLength(0);
                            sb2.append(str);
                        } else {
                            sb2.append(str);
                        }
                        if (z10) {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    if (z10) {
                        zU = this.f27297f.u(JoyGemTerminalOwner.SDK_END);
                        if (zU) {
                            string = this.f27365l.toString();
                        }
                        if (!z10) {
                            if (str != null) {
                                this.j.i(new H0(24, str, null, false));
                                return;
                            } else {
                                i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(this.f27294b, "summary_empty_increment_dropped,generation="), null);
                                return;
                            }
                        }
                        if (zU) {
                            if (string == null) {
                                string = "";
                            }
                            if (string.length() == 0) {
                                i(AiDiagnosticLevel.ERROR, androidx.compose.foundation.text.o.i(this.f27294b, "summary_complete_without_content,generation="), "JOYGEM_EMPTY_SUMMARY");
                                this.j.k(new C1471u("JOYGEM_EMPTY_SUMMARY", "JoyGem summary completed without content"));
                                j();
                            } else {
                                i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(this.f27294b, "summary_complete_with_content,generation="), null);
                                this.j.i(new H0(24, string, null, true));
                                this.j.i(new G0(string));
                                this.j.i(E0.f26981a);
                                this.j.f();
                                j();
                            }
                        }
                        return;
                    }
                    zU = false;
                    string = null;
                    if (!z10) {
                        if (str != null) {
                            this.j.i(new H0(24, str, null, false));
                            return;
                        } else {
                            i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(this.f27294b, "summary_empty_increment_dropped,generation="), null);
                            return;
                        }
                    }
                    if (zU) {
                        return;
                    }
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() == 0) {
                        i(AiDiagnosticLevel.ERROR, androidx.compose.foundation.text.o.i(this.f27294b, "summary_complete_without_content,generation="), "JOYGEM_EMPTY_SUMMARY");
                        this.j.k(new C1471u("JOYGEM_EMPTY_SUMMARY", "JoyGem summary completed without content"));
                        j();
                    } else {
                        i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(this.f27294b, "summary_complete_with_content,generation="), null);
                        this.j.i(new H0(24, string, null, true));
                        this.j.i(new G0(string));
                        this.j.i(E0.f26981a);
                        this.j.f();
                        j();
                    }
                }
            }
        }
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final G h() {
        d dVar = this.f27293a.f27345a;
        String text = this.f27364i.f26995b;
        dVar.getClass();
        kotlin.jvm.internal.h.g(text, "text");
        try {
            JoyGemContentOperate.INSTANCE.summaryByTextWithSplit(text, new Y(this));
            return new F(kotlin.m.f33901a);
        } catch (Throwable th) {
            return new E(new C1471u(d.f(th), "JoyGem SDK call failed"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final Object k(ContinuationImpl continuationImpl) {
        JoyGemSummarySession$stopNormally$1 joyGemSummarySession$stopNormally$1;
        kotlinx.coroutines.sync.a aVar;
        G f10;
        com.ugreen.aiaudio.core.u uVar = this.j;
        if (continuationImpl instanceof JoyGemSummarySession$stopNormally$1) {
            joyGemSummarySession$stopNormally$1 = (JoyGemSummarySession$stopNormally$1) continuationImpl;
            int i3 = joyGemSummarySession$stopNormally$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemSummarySession$stopNormally$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemSummarySession$stopNormally$1 = new JoyGemSummarySession$stopNormally$1(this, continuationImpl);
            }
        } else {
            joyGemSummarySession$stopNormally$1 = new JoyGemSummarySession$stopNormally$1(this, continuationImpl);
        }
        Object obj = joyGemSummarySession$stopNormally$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemSummarySession$stopNormally$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.sync.d dVar = this.f27298g;
            joyGemSummarySession$stopNormally$1.L$0 = dVar;
            joyGemSummarySession$stopNormally$1.label = 1;
            if (dVar.c(joyGemSummarySession$stopNormally$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = dVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kotlinx.coroutines.sync.a) joyGemSummarySession$stopNormally$1.L$0;
            kotlin.f.b(obj);
        }
        try {
            if (this.f27297f.u(JoyGemTerminalOwner.STOP)) {
                G gB = this.f27293a.f27345a.b();
                uVar.i(E0.f26981a);
                uVar.f();
                j();
                f10 = gB;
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
        JoyGemSummarySession$cancelAs$1 joyGemSummarySession$cancelAs$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        G gB;
        if (continuationImpl instanceof JoyGemSummarySession$cancelAs$1) {
            joyGemSummarySession$cancelAs$1 = (JoyGemSummarySession$cancelAs$1) continuationImpl;
            int i3 = joyGemSummarySession$cancelAs$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemSummarySession$cancelAs$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemSummarySession$cancelAs$1 = new JoyGemSummarySession$cancelAs$1(this, continuationImpl);
            }
        } else {
            joyGemSummarySession$cancelAs$1 = new JoyGemSummarySession$cancelAs$1(this, continuationImpl);
        }
        Object obj = joyGemSummarySession$cancelAs$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemSummarySession$cancelAs$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            joyGemSummarySession$cancelAs$1.L$0 = joyGemTerminalOwner;
            dVar = this.f27298g;
            joyGemSummarySession$cancelAs$1.L$1 = dVar;
            joyGemSummarySession$cancelAs$1.label = 1;
            if (dVar.c(joyGemSummarySession$cancelAs$1) == coroutineSingletons) {
                aVar = dVar;
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) joyGemSummarySession$cancelAs$1.L$1;
            JoyGemTerminalOwner joyGemTerminalOwner2 = (JoyGemTerminalOwner) joyGemSummarySession$cancelAs$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar2;
            joyGemTerminalOwner = joyGemTerminalOwner2;
        }
        aVar = dVar;
        try {
            if (this.f27297f.u(joyGemTerminalOwner)) {
                this.f27299h.set(true);
                gB = this.f27293a.f27345a.b();
                j();
            } else {
                gB = new F(kotlin.m.f33901a);
            }
            return gB;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.x
    public final void onError(int i3, String str) {
        if (g() && this.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            i(AiDiagnosticLevel.ERROR, "sdk_error", String.valueOf(i3));
            String strValueOf = String.valueOf(i3);
            if (kotlin.text.q.N0(str)) {
                str = "JoyGem summary failed";
            }
            this.j.k(new C1471u(strValueOf, str));
            j();
        }
    }
}

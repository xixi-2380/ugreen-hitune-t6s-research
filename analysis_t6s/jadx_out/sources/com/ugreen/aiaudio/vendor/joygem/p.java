package com.ugreen.aiaudio.vendor.joygem;

import android.content.Context;
import com.joygem.ai.JoyGemDeviceOperate;
import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1442f;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1468s0;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.C1474v0;
import com.ugreen.aiaudio.contract.C1476w0;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1465q0;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.y0;
import java.io.File;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B0 f27323i;
    public final com.ugreen.aiaudio.core.u j;
    public final AtomicBoolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f27324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f27325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f27326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f27327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f27328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f27329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final JoyGemRecordingMode f27330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f27331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC1465q0 f27332t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile P f27333u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(w runtime, long j, B0 request, com.ugreen.aiaudio.core.u uVar) {
        super(runtime, j, "recording", uVar);
        kotlin.jvm.internal.h.g(runtime, "runtime");
        kotlin.jvm.internal.h.g(request, "request");
        this.f27323i = request;
        this.j = uVar;
        this.k = new AtomicBoolean(false);
        this.f27324l = new AtomicBoolean(false);
        this.f27325m = new AtomicBoolean(false);
        this.f27326n = new AtomicBoolean(false);
        this.f27327o = new AtomicBoolean(false);
        this.f27328p = new AtomicBoolean(false);
        this.f27329q = new AtomicBoolean(false);
        JoyGemRecordingMode mode = p095h3.d.N(request);
        this.f27330r = mode;
        D1.e eVar = runtime.f27350g;
        int i3 = request.f26965a;
        kotlin.jvm.internal.h.g(mode, "mode");
        this.f27331s = new n(eVar, (mode == JoyGemRecordingMode.PHONE || i3 == 6) ? AiAudioRoute.BLUETOOTH_OUTPUT_ONLY : AiAudioRoute.PHONE, new K5.d(this, 9), false, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r20.o(null, r4) == r5) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r20.o(r2, r4) == r5) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(com.ugreen.aiaudio.vendor.joygem.p r20, java.lang.String r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.joygem.p.l(com.ugreen.aiaudio.vendor.joygem.p, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0224 A[Catch: all -> 0x0222, TRY_ENTER, TryCatch #2 {, blocks: (B:91:0x01f5, B:93:0x01ff, B:101:0x0224, B:102:0x022b), top: B:172:0x01f5, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x023c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0244  */
    /* JADX WARN: Code duplicated, block: B:111:0x024e  */
    /* JADX WARN: Code duplicated, block: B:115:0x025c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0273  */
    /* JADX WARN: Code duplicated, block: B:118:0x0277  */
    /* JADX WARN: Code duplicated, block: B:122:0x028b  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a9 A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02b4 A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c1 A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02cb A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02d2 A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02dd A[Catch: all -> 0x02b1, TryCatch #1 {all -> 0x02b1, blocks: (B:127:0x02a3, B:129:0x02a9, B:132:0x02b4, B:135:0x02c1, B:137:0x02cb, B:139:0x02d9, B:141:0x02dd, B:143:0x02e1, B:138:0x02d2), top: B:171:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x0305  */
    /* JADX WARN: Code duplicated, block: B:152:0x0337  */
    /* JADX WARN: Code duplicated, block: B:154:0x033c  */
    /* JADX WARN: Code duplicated, block: B:157:0x034f  */
    /* JADX WARN: Code duplicated, block: B:161:0x035c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0360  */
    /* JADX WARN: Code duplicated, block: B:168:0x0372  */
    /* JADX WARN: Code duplicated, block: B:172:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:66:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0154  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ff A[Catch: all -> 0x0222, TRY_LEAVE, TryCatch #2 {, blocks: (B:91:0x01f5, B:93:0x01ff, B:101:0x0224, B:102:0x022b), top: B:172:0x01f5, outer: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0178, please report this as an issue */
    public static final Object m(p pVar, ContinuationImpl continuationImpl) {
        JoyGemRecordingSession$prepareAndStart$1 joyGemRecordingSession$prepareAndStart$1;
        G g3;
        B0 b10;
        String str;
        InterfaceC1473v c1464q;
        InterfaceC1473v interfaceC1473v;
        G g10;
        InterfaceC1473v interfaceC1473v2;
        G gO;
        InterfaceC1473v interfaceC1473v3;
        q qVar;
        Object objC;
        D1.e eVar;
        Object objM708constructorimpl;
        Throwable thM711exceptionOrNullimpl;
        String message;
        G e10;
        InterfaceC1473v interfaceC1473v4;
        Set resources;
        G g11;
        InterfaceC1473v interfaceC1473v5;
        kotlinx.coroutines.sync.a aVar;
        G gI;
        InterfaceC1465q0 interfaceC1465q0;
        InterfaceC1473v interfaceC1473v6;
        pVar.getClass();
        if (continuationImpl instanceof JoyGemRecordingSession$prepareAndStart$1) {
            joyGemRecordingSession$prepareAndStart$1 = (JoyGemRecordingSession$prepareAndStart$1) continuationImpl;
            int i3 = joyGemRecordingSession$prepareAndStart$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemRecordingSession$prepareAndStart$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemRecordingSession$prepareAndStart$1 = new JoyGemRecordingSession$prepareAndStart$1(pVar, continuationImpl);
            }
        } else {
            joyGemRecordingSession$prepareAndStart$1 = new JoyGemRecordingSession$prepareAndStart$1(pVar, continuationImpl);
        }
        Object objA = joyGemRecordingSession$prepareAndStart$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (joyGemRecordingSession$prepareAndStart$1.label) {
            case 0:
                kotlin.f.b(objA);
                com.ugreen.iot.utils.o oVar = pVar.f27293a.f27346b;
                joyGemRecordingSession$prepareAndStart$1.label = 1;
                objA = oVar.a();
                if (objA == obj) {
                    return obj;
                }
                g3 = (G) objA;
                if (g3 instanceof E) {
                    interfaceC1473v = ((E) g3).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 2;
                    if (pVar.p(interfaceC1473v, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    return kotlin.m.f33901a;
                }
                kotlin.jvm.internal.h.e(g3, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiUserContext>");
                pVar.f27333u = (P) ((F) g3).f26982a;
                b10 = pVar.f27323i;
                if (b10.f26966b == AiAudioSource.DEVICE_TRANSPORT) {
                    str = b10.c;
                    if (str == null) {
                        c1464q = new C1464q("JoyGem external recording requires deviceId");
                        joyGemRecordingSession$prepareAndStart$1.label = 3;
                        if (pVar.p(c1464q, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    com.ugreen.iot.utils.o oVar2 = pVar.f27293a.c;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = g3;
                    joyGemRecordingSession$prepareAndStart$1.label = 4;
                    objA = oVar2.b(str);
                    if (objA == obj) {
                        return obj;
                    }
                    g10 = (G) objA;
                    if (g10 instanceof E) {
                        interfaceC1473v2 = ((E) g10).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                        joyGemRecordingSession$prepareAndStart$1.label = 5;
                        if (pVar.p(interfaceC1473v2, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    if (!pVar.n()) {
                        return kotlin.m.f33901a;
                    }
                    w wVar = pVar.f27293a;
                    String str2 = O.f27014a;
                    P p3 = (P) ((F) g3).f26982a;
                    kotlin.jvm.internal.h.e(g10, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiDeviceContext>");
                    C1440e c1440e = new C1440e(str2, p3, (C1442f) ((F) g10).f26982a);
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 6;
                    objA = wVar.a(c1440e, joyGemRecordingSession$prepareAndStart$1);
                    if (objA == obj) {
                        return obj;
                    }
                    g11 = (G) objA;
                    if (g11 instanceof E) {
                        interfaceC1473v5 = ((E) g11).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.label = 7;
                        if (pVar.p(interfaceC1473v5, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    if (!pVar.n()) {
                        return kotlin.m.f33901a;
                    }
                }
                if (!pVar.n()) {
                    joyGemRecordingSession$prepareAndStart$1.label = 8;
                    if (pVar.o(null, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                gO = p095h3.d.O(pVar.f27323i, pVar.f27330r);
                if (gO instanceof F) {
                    if (gO instanceof E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v3 = ((E) gO).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 9;
                    if (pVar.p(interfaceC1473v3, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                qVar = (q) ((F) gO).f26982a;
                pVar.f27328p.set(qVar.f27337e);
                AiDiagnosticLevel aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                B0 b11 = pVar.f27323i;
                pVar.i(aiDiagnosticLevel, "recording_spec,type=" + b11.f26965a + ",mode=" + qVar.f27334a + ",source=" + b11.f26966b + ",translate=" + qVar.f27336d + ",tts=" + qVar.f27337e + ",auto=" + qVar.f27338f + ",generation=" + pVar.f27294b, null);
                if (pVar.f27330r == JoyGemRecordingMode.PHONE && !qVar.f27336d) {
                    eVar = pVar.f27293a.f27350g;
                    eVar.getClass();
                    try {
                        resources = (Set) eVar.f802d;
                        kotlin.jvm.internal.h.f(resources, "resources");
                        synchronized (resources) {
                            if (!((AtomicBoolean) eVar.f803e).get()) {
                                throw new IllegalStateException("AndroidAudioRuntime is released");
                            }
                            Context appContext = (Context) eVar.c;
                            kotlin.jvm.internal.h.f(appContext, "appContext");
                            com.ugreen.aiaudio.platform.android.s sVar = new com.ugreen.aiaudio.platform.android.s(appContext, new com.ugreen.aiaudio.platform.android.w(eVar, 0));
                            ((Set) eVar.f802d).add(sVar);
                        }
                        objM708constructorimpl = Result.m708constructorimpl(sVar);
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl == null) {
                        e10 = new F((com.ugreen.aiaudio.platform.android.s) objM708constructorimpl);
                    } else {
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Unable to open phone input route";
                        }
                        e10 = new E(new C1456m(message));
                    }
                    if (e10 instanceof F) {
                        if (e10 instanceof E) {
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC1473v4 = ((E) e10).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.label = 10;
                        if (pVar.p(interfaceC1473v4, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    pVar.f27332t = (InterfaceC1465q0) ((F) e10).f26982a;
                    pVar.i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(pVar.f27294b, "phone_input_route_prepared,generation="), null);
                }
                kotlinx.coroutines.sync.d dVar = pVar.f27298g;
                joyGemRecordingSession$prepareAndStart$1.L$0 = qVar;
                joyGemRecordingSession$prepareAndStart$1.L$1 = dVar;
                joyGemRecordingSession$prepareAndStart$1.label = 11;
                objC = dVar.c(joyGemRecordingSession$prepareAndStart$1);
                aVar = dVar;
                if (objC == obj) {
                    return obj;
                }
                try {
                    if (pVar.n()) {
                        gI = pVar.f27293a.f27345a.i(qVar, pVar);
                        if (!(gI instanceof E)) {
                            pVar.f27327o.set(true);
                            interfaceC1465q0 = pVar.f27332t;
                            if (interfaceC1465q0 != null) {
                                gI = ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).b();
                            } else {
                                gI = new F(kotlin.m.f33901a);
                            }
                            if ((gI instanceof F) && pVar.f27332t != null) {
                                pVar.i(AiDiagnosticLevel.INFO, "phone_input_route_activated,generation=" + pVar.f27294b, null);
                            }
                        }
                    } else {
                        gI = new F(kotlin.m.f33901a);
                    }
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    if (gI instanceof F) {
                        if (pVar.n() && pVar.f27327o.get()) {
                            pVar.j.i(C1476w0.f27104a);
                            pVar.i(AiDiagnosticLevel.INFO, "recording_started,mode=" + pVar.f27330r + ",generation=" + pVar.f27294b, null);
                        }
                    } else {
                        if (!(gI instanceof E)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC1473v6 = ((E) gI).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                        joyGemRecordingSession$prepareAndStart$1.L$1 = null;
                        joyGemRecordingSession$prepareAndStart$1.label = 12;
                        if (pVar.p(interfaceC1473v6, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                    }
                    return kotlin.m.f33901a;
                } catch (Throwable th2) {
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    throw th2;
                }
            case 1:
                kotlin.f.b(objA);
                g3 = (G) objA;
                if (g3 instanceof E) {
                    interfaceC1473v = ((E) g3).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 2;
                    if (pVar.p(interfaceC1473v, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    return kotlin.m.f33901a;
                }
                kotlin.jvm.internal.h.e(g3, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiUserContext>");
                pVar.f27333u = (P) ((F) g3).f26982a;
                b10 = pVar.f27323i;
                if (b10.f26966b == AiAudioSource.DEVICE_TRANSPORT) {
                    str = b10.c;
                    if (str == null) {
                        c1464q = new C1464q("JoyGem external recording requires deviceId");
                        joyGemRecordingSession$prepareAndStart$1.label = 3;
                        if (pVar.p(c1464q, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    com.ugreen.iot.utils.o oVar3 = pVar.f27293a.c;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = g3;
                    joyGemRecordingSession$prepareAndStart$1.label = 4;
                    objA = oVar3.b(str);
                    if (objA == obj) {
                        return obj;
                    }
                    g10 = (G) objA;
                    if (g10 instanceof E) {
                        interfaceC1473v2 = ((E) g10).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                        joyGemRecordingSession$prepareAndStart$1.label = 5;
                        if (pVar.p(interfaceC1473v2, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    if (!pVar.n()) {
                        return kotlin.m.f33901a;
                    }
                    w wVar2 = pVar.f27293a;
                    String str3 = O.f27014a;
                    P p10 = (P) ((F) g3).f26982a;
                    kotlin.jvm.internal.h.e(g10, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiDeviceContext>");
                    C1440e c1440e2 = new C1440e(str3, p10, (C1442f) ((F) g10).f26982a);
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 6;
                    objA = wVar2.a(c1440e2, joyGemRecordingSession$prepareAndStart$1);
                    if (objA == obj) {
                        return obj;
                    }
                    g11 = (G) objA;
                    if (g11 instanceof E) {
                        interfaceC1473v5 = ((E) g11).f26980a;
                        joyGemRecordingSession$prepareAndStart$1.label = 7;
                        if (pVar.p(interfaceC1473v5, joyGemRecordingSession$prepareAndStart$1) == obj) {
                            return obj;
                        }
                        return kotlin.m.f33901a;
                    }
                    if (!pVar.n()) {
                        return kotlin.m.f33901a;
                    }
                }
                if (!pVar.n()) {
                    joyGemRecordingSession$prepareAndStart$1.label = 8;
                    if (pVar.o(null, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                gO = p095h3.d.O(pVar.f27323i, pVar.f27330r);
                if (gO instanceof F) {
                    if (gO instanceof E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v3 = ((E) gO).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 9;
                    if (pVar.p(interfaceC1473v3, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                qVar = (q) ((F) gO).f26982a;
                pVar.f27328p.set(qVar.f27337e);
                AiDiagnosticLevel aiDiagnosticLevel2 = AiDiagnosticLevel.INFO;
                B0 b12 = pVar.f27323i;
                pVar.i(aiDiagnosticLevel2, "recording_spec,type=" + b12.f26965a + ",mode=" + qVar.f27334a + ",source=" + b12.f26966b + ",translate=" + qVar.f27336d + ",tts=" + qVar.f27337e + ",auto=" + qVar.f27338f + ",generation=" + pVar.f27294b, null);
                if (pVar.f27330r == JoyGemRecordingMode.PHONE) {
                    eVar = pVar.f27293a.f27350g;
                    eVar.getClass();
                    resources = (Set) eVar.f802d;
                    kotlin.jvm.internal.h.f(resources, "resources");
                    synchronized (resources) {
                        if (!((AtomicBoolean) eVar.f803e).get()) {
                            throw new IllegalStateException("AndroidAudioRuntime is released");
                        }
                        Context appContext2 = (Context) eVar.c;
                        kotlin.jvm.internal.h.f(appContext2, "appContext");
                        com.ugreen.aiaudio.platform.android.s sVar2 = new com.ugreen.aiaudio.platform.android.s(appContext2, new com.ugreen.aiaudio.platform.android.w(eVar, 0));
                        ((Set) eVar.f802d).add(sVar2);
                        objM708constructorimpl = Result.m708constructorimpl(sVar2);
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                        if (thM711exceptionOrNullimpl == null) {
                            e10 = new F((com.ugreen.aiaudio.platform.android.s) objM708constructorimpl);
                        } else {
                            message = thM711exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Unable to open phone input route";
                            }
                            e10 = new E(new C1456m(message));
                        }
                        if (e10 instanceof F) {
                            if (e10 instanceof E) {
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC1473v4 = ((E) e10).f26980a;
                            joyGemRecordingSession$prepareAndStart$1.label = 10;
                            if (pVar.p(interfaceC1473v4, joyGemRecordingSession$prepareAndStart$1) == obj) {
                                return obj;
                            }
                            return kotlin.m.f33901a;
                        }
                        pVar.f27332t = (InterfaceC1465q0) ((F) e10).f26982a;
                        pVar.i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(pVar.f27294b, "phone_input_route_prepared,generation="), null);
                    }
                }
                kotlinx.coroutines.sync.d dVar2 = pVar.f27298g;
                joyGemRecordingSession$prepareAndStart$1.L$0 = qVar;
                joyGemRecordingSession$prepareAndStart$1.L$1 = dVar2;
                joyGemRecordingSession$prepareAndStart$1.label = 11;
                objC = dVar2.c(joyGemRecordingSession$prepareAndStart$1);
                aVar = dVar2;
                if (objC == obj) {
                    return obj;
                }
                if (pVar.n()) {
                    gI = new F(kotlin.m.f33901a);
                } else {
                    gI = pVar.f27293a.f27345a.i(qVar, pVar);
                    if (!(gI instanceof E)) {
                        pVar.f27327o.set(true);
                        interfaceC1465q0 = pVar.f27332t;
                        if (interfaceC1465q0 != null) {
                            gI = ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).b();
                        } else {
                            gI = new F(kotlin.m.f33901a);
                        }
                        if (gI instanceof F) {
                            pVar.i(AiDiagnosticLevel.INFO, "phone_input_route_activated,generation=" + pVar.f27294b, null);
                        }
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                if (gI instanceof F) {
                    if (pVar.n()) {
                        pVar.j.i(C1476w0.f27104a);
                        pVar.i(AiDiagnosticLevel.INFO, "recording_started,mode=" + pVar.f27330r + ",generation=" + pVar.f27294b, null);
                    }
                } else {
                    if (!(gI instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v6 = ((E) gI).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.L$1 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 12;
                    if (pVar.p(interfaceC1473v6, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                }
                return kotlin.m.f33901a;
            case 2:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 3:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 4:
                g3 = (G) joyGemRecordingSession$prepareAndStart$1.L$0;
                kotlin.f.b(objA);
                g10 = (G) objA;
                if (g10 instanceof E) {
                    interfaceC1473v2 = ((E) g10).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 5;
                    if (pVar.p(interfaceC1473v2, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    return kotlin.m.f33901a;
                }
                w wVar3 = pVar.f27293a;
                String str4 = O.f27014a;
                P p11 = (P) ((F) g3).f26982a;
                kotlin.jvm.internal.h.e(g10, "null cannot be cast to non-null type com.ugreen.aiaudio.contract.AiResult.Success<com.ugreen.aiaudio.contract.AiDeviceContext>");
                C1440e c1440e3 = new C1440e(str4, p11, (C1442f) ((F) g10).f26982a);
                joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                joyGemRecordingSession$prepareAndStart$1.label = 6;
                objA = wVar3.a(c1440e3, joyGemRecordingSession$prepareAndStart$1);
                if (objA == obj) {
                    return obj;
                }
                g11 = (G) objA;
                if (g11 instanceof E) {
                    interfaceC1473v5 = ((E) g11).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 7;
                    if (pVar.p(interfaceC1473v5, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    joyGemRecordingSession$prepareAndStart$1.label = 8;
                    if (pVar.o(null, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                gO = p095h3.d.O(pVar.f27323i, pVar.f27330r);
                if (gO instanceof F) {
                    if (gO instanceof E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v3 = ((E) gO).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 9;
                    if (pVar.p(interfaceC1473v3, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                qVar = (q) ((F) gO).f26982a;
                pVar.f27328p.set(qVar.f27337e);
                AiDiagnosticLevel aiDiagnosticLevel3 = AiDiagnosticLevel.INFO;
                B0 b13 = pVar.f27323i;
                pVar.i(aiDiagnosticLevel3, "recording_spec,type=" + b13.f26965a + ",mode=" + qVar.f27334a + ",source=" + b13.f26966b + ",translate=" + qVar.f27336d + ",tts=" + qVar.f27337e + ",auto=" + qVar.f27338f + ",generation=" + pVar.f27294b, null);
                if (pVar.f27330r == JoyGemRecordingMode.PHONE) {
                    eVar = pVar.f27293a.f27350g;
                    eVar.getClass();
                    resources = (Set) eVar.f802d;
                    kotlin.jvm.internal.h.f(resources, "resources");
                    synchronized (resources) {
                        if (!((AtomicBoolean) eVar.f803e).get()) {
                            throw new IllegalStateException("AndroidAudioRuntime is released");
                        }
                        Context appContext3 = (Context) eVar.c;
                        kotlin.jvm.internal.h.f(appContext3, "appContext");
                        com.ugreen.aiaudio.platform.android.s sVar3 = new com.ugreen.aiaudio.platform.android.s(appContext3, new com.ugreen.aiaudio.platform.android.w(eVar, 0));
                        ((Set) eVar.f802d).add(sVar3);
                        objM708constructorimpl = Result.m708constructorimpl(sVar3);
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                        if (thM711exceptionOrNullimpl == null) {
                            e10 = new F((com.ugreen.aiaudio.platform.android.s) objM708constructorimpl);
                        } else {
                            message = thM711exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Unable to open phone input route";
                            }
                            e10 = new E(new C1456m(message));
                        }
                        if (e10 instanceof F) {
                            if (e10 instanceof E) {
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC1473v4 = ((E) e10).f26980a;
                            joyGemRecordingSession$prepareAndStart$1.label = 10;
                            if (pVar.p(interfaceC1473v4, joyGemRecordingSession$prepareAndStart$1) == obj) {
                                return obj;
                            }
                            return kotlin.m.f33901a;
                        }
                        pVar.f27332t = (InterfaceC1465q0) ((F) e10).f26982a;
                        pVar.i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(pVar.f27294b, "phone_input_route_prepared,generation="), null);
                    }
                }
                kotlinx.coroutines.sync.d dVar3 = pVar.f27298g;
                joyGemRecordingSession$prepareAndStart$1.L$0 = qVar;
                joyGemRecordingSession$prepareAndStart$1.L$1 = dVar3;
                joyGemRecordingSession$prepareAndStart$1.label = 11;
                objC = dVar3.c(joyGemRecordingSession$prepareAndStart$1);
                aVar = dVar3;
                if (objC == obj) {
                    return obj;
                }
                if (pVar.n()) {
                    gI = new F(kotlin.m.f33901a);
                } else {
                    gI = pVar.f27293a.f27345a.i(qVar, pVar);
                    if (!(gI instanceof E)) {
                        pVar.f27327o.set(true);
                        interfaceC1465q0 = pVar.f27332t;
                        if (interfaceC1465q0 != null) {
                            gI = ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).b();
                        } else {
                            gI = new F(kotlin.m.f33901a);
                        }
                        if (gI instanceof F) {
                            pVar.i(AiDiagnosticLevel.INFO, "phone_input_route_activated,generation=" + pVar.f27294b, null);
                        }
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                if (gI instanceof F) {
                    if (pVar.n()) {
                        pVar.j.i(C1476w0.f27104a);
                        pVar.i(AiDiagnosticLevel.INFO, "recording_started,mode=" + pVar.f27330r + ",generation=" + pVar.f27294b, null);
                    }
                } else {
                    if (!(gI instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v6 = ((E) gI).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.L$1 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 12;
                    if (pVar.p(interfaceC1473v6, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                }
                return kotlin.m.f33901a;
            case 5:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 6:
                kotlin.f.b(objA);
                g11 = (G) objA;
                if (g11 instanceof E) {
                    interfaceC1473v5 = ((E) g11).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 7;
                    if (pVar.p(interfaceC1473v5, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    return kotlin.m.f33901a;
                }
                if (!pVar.n()) {
                    joyGemRecordingSession$prepareAndStart$1.label = 8;
                    if (pVar.o(null, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                gO = p095h3.d.O(pVar.f27323i, pVar.f27330r);
                if (gO instanceof F) {
                    if (gO instanceof E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v3 = ((E) gO).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.label = 9;
                    if (pVar.p(interfaceC1473v3, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                    return kotlin.m.f33901a;
                }
                qVar = (q) ((F) gO).f26982a;
                pVar.f27328p.set(qVar.f27337e);
                AiDiagnosticLevel aiDiagnosticLevel4 = AiDiagnosticLevel.INFO;
                B0 b14 = pVar.f27323i;
                pVar.i(aiDiagnosticLevel4, "recording_spec,type=" + b14.f26965a + ",mode=" + qVar.f27334a + ",source=" + b14.f26966b + ",translate=" + qVar.f27336d + ",tts=" + qVar.f27337e + ",auto=" + qVar.f27338f + ",generation=" + pVar.f27294b, null);
                if (pVar.f27330r == JoyGemRecordingMode.PHONE) {
                    eVar = pVar.f27293a.f27350g;
                    eVar.getClass();
                    resources = (Set) eVar.f802d;
                    kotlin.jvm.internal.h.f(resources, "resources");
                    synchronized (resources) {
                        if (!((AtomicBoolean) eVar.f803e).get()) {
                            throw new IllegalStateException("AndroidAudioRuntime is released");
                        }
                        Context appContext4 = (Context) eVar.c;
                        kotlin.jvm.internal.h.f(appContext4, "appContext");
                        com.ugreen.aiaudio.platform.android.s sVar4 = new com.ugreen.aiaudio.platform.android.s(appContext4, new com.ugreen.aiaudio.platform.android.w(eVar, 0));
                        ((Set) eVar.f802d).add(sVar4);
                        objM708constructorimpl = Result.m708constructorimpl(sVar4);
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                        if (thM711exceptionOrNullimpl == null) {
                            e10 = new F((com.ugreen.aiaudio.platform.android.s) objM708constructorimpl);
                        } else {
                            message = thM711exceptionOrNullimpl.getMessage();
                            if (message == null) {
                                message = "Unable to open phone input route";
                            }
                            e10 = new E(new C1456m(message));
                        }
                        if (e10 instanceof F) {
                            if (e10 instanceof E) {
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC1473v4 = ((E) e10).f26980a;
                            joyGemRecordingSession$prepareAndStart$1.label = 10;
                            if (pVar.p(interfaceC1473v4, joyGemRecordingSession$prepareAndStart$1) == obj) {
                                return obj;
                            }
                            return kotlin.m.f33901a;
                        }
                        pVar.f27332t = (InterfaceC1465q0) ((F) e10).f26982a;
                        pVar.i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(pVar.f27294b, "phone_input_route_prepared,generation="), null);
                    }
                }
                kotlinx.coroutines.sync.d dVar4 = pVar.f27298g;
                joyGemRecordingSession$prepareAndStart$1.L$0 = qVar;
                joyGemRecordingSession$prepareAndStart$1.L$1 = dVar4;
                joyGemRecordingSession$prepareAndStart$1.label = 11;
                objC = dVar4.c(joyGemRecordingSession$prepareAndStart$1);
                aVar = dVar4;
                if (objC == obj) {
                    return obj;
                }
                if (pVar.n()) {
                    gI = new F(kotlin.m.f33901a);
                } else {
                    gI = pVar.f27293a.f27345a.i(qVar, pVar);
                    if (!(gI instanceof E)) {
                        pVar.f27327o.set(true);
                        interfaceC1465q0 = pVar.f27332t;
                        if (interfaceC1465q0 != null) {
                            gI = ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).b();
                        } else {
                            gI = new F(kotlin.m.f33901a);
                        }
                        if (gI instanceof F) {
                            pVar.i(AiDiagnosticLevel.INFO, "phone_input_route_activated,generation=" + pVar.f27294b, null);
                        }
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                if (gI instanceof F) {
                    if (pVar.n()) {
                        pVar.j.i(C1476w0.f27104a);
                        pVar.i(AiDiagnosticLevel.INFO, "recording_started,mode=" + pVar.f27330r + ",generation=" + pVar.f27294b, null);
                    }
                } else {
                    if (!(gI instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v6 = ((E) gI).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.L$1 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 12;
                    if (pVar.p(interfaceC1473v6, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                }
                return kotlin.m.f33901a;
            case 7:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 8:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 9:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 10:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            case 11:
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) joyGemRecordingSession$prepareAndStart$1.L$1;
                qVar = (q) joyGemRecordingSession$prepareAndStart$1.L$0;
                kotlin.f.b(objA);
                aVar = aVar2;
                if (pVar.n()) {
                    gI = new F(kotlin.m.f33901a);
                } else {
                    gI = pVar.f27293a.f27345a.i(qVar, pVar);
                    if (!(gI instanceof E)) {
                        pVar.f27327o.set(true);
                        interfaceC1465q0 = pVar.f27332t;
                        if (interfaceC1465q0 != null) {
                            gI = ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).b();
                        } else {
                            gI = new F(kotlin.m.f33901a);
                        }
                        if (gI instanceof F) {
                            pVar.i(AiDiagnosticLevel.INFO, "phone_input_route_activated,generation=" + pVar.f27294b, null);
                        }
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                if (gI instanceof F) {
                    if (pVar.n()) {
                        pVar.j.i(C1476w0.f27104a);
                        pVar.i(AiDiagnosticLevel.INFO, "recording_started,mode=" + pVar.f27330r + ",generation=" + pVar.f27294b, null);
                    }
                } else {
                    if (!(gI instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC1473v6 = ((E) gI).f26980a;
                    joyGemRecordingSession$prepareAndStart$1.L$0 = null;
                    joyGemRecordingSession$prepareAndStart$1.L$1 = null;
                    joyGemRecordingSession$prepareAndStart$1.label = 12;
                    if (pVar.p(interfaceC1473v6, joyGemRecordingSession$prepareAndStart$1) == obj) {
                        return obj;
                    }
                }
                return kotlin.m.f33901a;
            case 12:
                kotlin.f.b(objA);
                return kotlin.m.f33901a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.aiaudio.core.e
    public final Object a(ContinuationImpl continuationImpl) {
        JoyGemRecordingSession$release$1 joyGemRecordingSession$release$1;
        if (continuationImpl instanceof JoyGemRecordingSession$release$1) {
            joyGemRecordingSession$release$1 = (JoyGemRecordingSession$release$1) continuationImpl;
            int i3 = joyGemRecordingSession$release$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemRecordingSession$release$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemRecordingSession$release$1 = new JoyGemRecordingSession$release$1(this, continuationImpl);
            }
        } else {
            joyGemRecordingSession$release$1 = new JoyGemRecordingSession$release$1(this, continuationImpl);
        }
        Object obj = joyGemRecordingSession$release$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemRecordingSession$release$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!this.f27299h.compareAndSet(false, true)) {
                return new F(mVar);
            }
            if (this.f27297f.u(JoyGemTerminalOwner.RELEASE) && this.f27327o.get()) {
                this.f27293a.f27345a.k(this.f27330r);
            }
            joyGemRecordingSession$release$1.label = 1;
            if (o(null, joyGemRecordingSession$release$1) == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return new F(mVar);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object b(Continuation continuation) {
        return v(JoyGemTerminalOwner.FORCE_STOP, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.aiaudio.core.e
    public final Object c(Continuation continuation) {
        return v(JoyGemTerminalOwner.CANCEL, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: all -> 0x008b, TryCatch #2 {all -> 0x008b, blocks: (B:33:0x007f, B:35:0x0085, B:38:0x008d, B:42:0x009e, B:39:0x0092), top: B:69:0x007f, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #2 {all -> 0x008b, blocks: (B:33:0x007f, B:35:0x0085, B:38:0x008d, B:42:0x009e, B:39:0x0092), top: B:69:0x007f, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:51:0x00c5, B:53:0x00cb, B:56:0x00d3, B:60:0x00e4, B:57:0x00d8), top: B:66:0x00c5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:51:0x00c5, B:53:0x00cb, B:56:0x00d3, B:60:0x00e4, B:57:0x00d8), top: B:66:0x00c5, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.aiaudio.vendor.joygem.f, com.ugreen.aiaudio.core.e
    public final Object e(AiOperationCommand aiOperationCommand, Continuation continuation) throws Throwable {
        JoyGemRecordingSession$control$1 joyGemRecordingSession$control$1;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Object e10;
        if (continuation instanceof JoyGemRecordingSession$control$1) {
            joyGemRecordingSession$control$1 = (JoyGemRecordingSession$control$1) continuation;
            int i3 = joyGemRecordingSession$control$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemRecordingSession$control$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemRecordingSession$control$1 = new JoyGemRecordingSession$control$1(this, continuation);
            }
        } else {
            joyGemRecordingSession$control$1 = new JoyGemRecordingSession$control$1(this, continuation);
        }
        Object obj = joyGemRecordingSession$control$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemRecordingSession$control$1.label;
        w wVar = this.f27293a;
        AtomicBoolean atomicBoolean = this.k;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            int i11 = o.f27322a[aiOperationCommand.ordinal()];
            kotlinx.coroutines.sync.d dVar = this.f27298g;
            if (i11 == 1) {
                joyGemRecordingSession$control$1.L$0 = dVar;
                joyGemRecordingSession$control$1.label = 1;
                if (dVar.c(joyGemRecordingSession$control$1) != obj2) {
                    aVar = dVar;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        wVar.f27345a.getClass();
                        JoyGemDeviceOperate.INSTANCE.pauseDeviceRecord();
                        e10 = new F(mVar);
                    } else {
                        e10 = new F(mVar);
                    }
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                }
            } else if (i11 == 2) {
                joyGemRecordingSession$control$1.L$0 = dVar;
                joyGemRecordingSession$control$1.label = 2;
                if (dVar.c(joyGemRecordingSession$control$1) != obj2) {
                    aVar2 = dVar;
                    if (atomicBoolean.compareAndSet(true, false)) {
                        wVar.f27345a.getClass();
                        JoyGemDeviceOperate.INSTANCE.resumeDeviceRecord();
                        e10 = new F(mVar);
                    } else {
                        e10 = new F(mVar);
                    }
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                }
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                joyGemRecordingSession$control$1.label = 3;
                Object objK = k(joyGemRecordingSession$control$1);
                if (objK != obj2) {
                    return objK;
                }
            }
            return obj2;
        }
        if (i10 == 1) {
            aVar = (kotlinx.coroutines.sync.a) joyGemRecordingSession$control$1.L$0;
            kotlin.f.b(obj);
            try {
                if (atomicBoolean.compareAndSet(false, true)) {
                    e10 = new F(mVar);
                } else {
                    wVar.f27345a.getClass();
                    try {
                        JoyGemDeviceOperate.INSTANCE.pauseDeviceRecord();
                        e10 = new F(mVar);
                    } catch (Throwable th) {
                        e10 = new E(new C1471u(d.f(th), "JoyGem SDK call failed"));
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
            } catch (Throwable th2) {
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                throw th2;
            }
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return obj;
            }
            aVar2 = (kotlinx.coroutines.sync.a) joyGemRecordingSession$control$1.L$0;
            kotlin.f.b(obj);
            try {
                if (atomicBoolean.compareAndSet(true, false)) {
                    e10 = new F(mVar);
                } else {
                    wVar.f27345a.getClass();
                    try {
                        JoyGemDeviceOperate.INSTANCE.resumeDeviceRecord();
                        e10 = new F(mVar);
                    } catch (Throwable th3) {
                        e10 = new E(new C1471u(d.f(th3), "JoyGem SDK call failed"));
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar2).e(null);
            } catch (Throwable th4) {
                ((kotlinx.coroutines.sync.d) aVar2).e(null);
                throw th4;
            }
        }
        return e10;
    }

    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final G h() {
        D.A(this.f27293a.f27352i, null, null, new JoyGemRecordingSession$begin$1(this, null), 3);
        return new F(kotlin.m.f33901a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$stopNormally$1, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.ugreen.aiaudio.vendor.joygem.f, com.ugreen.aiaudio.vendor.joygem.p] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ugreen.aiaudio.vendor.joygem.f
    public final Object k(ContinuationImpl continuationImpl) throws Throwable {
        ?? joyGemRecordingSession$stopNormally$1;
        ?? r10;
        ?? r11;
        G f10;
        ?? r3;
        G g3;
        ?? r5;
        ?? r12;
        if (continuationImpl instanceof JoyGemRecordingSession$stopNormally$1) {
            JoyGemRecordingSession$stopNormally$1 joyGemRecordingSession$stopNormally$2 = (JoyGemRecordingSession$stopNormally$1) continuationImpl;
            int i3 = joyGemRecordingSession$stopNormally$2.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemRecordingSession$stopNormally$2.label = i3 - Integer.MIN_VALUE;
                joyGemRecordingSession$stopNormally$1 = joyGemRecordingSession$stopNormally$2;
            } else {
                joyGemRecordingSession$stopNormally$1 = new JoyGemRecordingSession$stopNormally$1(this, continuationImpl);
            }
        } else {
            joyGemRecordingSession$stopNormally$1 = new JoyGemRecordingSession$stopNormally$1(this, continuationImpl);
        }
        Object obj = joyGemRecordingSession$stopNormally$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemRecordingSession$stopNormally$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(obj);
                    r10 = this.f27298g;
                    joyGemRecordingSession$stopNormally$1.L$0 = r10;
                    joyGemRecordingSession$stopNormally$1.label = 1;
                    if (r10.c(joyGemRecordingSession$stopNormally$1) != coroutineSingletons) {
                    }
                    r11 = r10;
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        kotlinx.coroutines.sync.a aVar = (kotlinx.coroutines.sync.a) joyGemRecordingSession$stopNormally$1.L$0;
                        kotlin.f.b(obj);
                        r5 = aVar;
                        ?? r8 = r5;
                        f10 = new F(mVar);
                        r12 = r8;
                        ((kotlinx.coroutines.sync.d) r12).e(null);
                        return f10;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g3 = (G) joyGemRecordingSession$stopNormally$1.L$1;
                    kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) joyGemRecordingSession$stopNormally$1.L$0;
                    kotlin.f.b(obj);
                    r3 = aVar2;
                    r12 = r3;
                    f10 = g3;
                    ((kotlinx.coroutines.sync.d) r12).e(null);
                    return f10;
                }
                kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) joyGemRecordingSession$stopNormally$1.L$0;
                kotlin.f.b(obj);
                r11 = aVar3;
                r11 = r10;
                if (this.f27297f.u(JoyGemTerminalOwner.STOP)) {
                    boolean z10 = this.f27327o.get();
                    com.ugreen.aiaudio.core.u uVar = this.j;
                    if (z10) {
                        G gK = this.f27293a.f27345a.k(this.f27330r);
                        if (gK instanceof E) {
                            uVar.k(((E) gK).f26980a);
                            joyGemRecordingSession$stopNormally$1.L$0 = r11;
                            joyGemRecordingSession$stopNormally$1.L$1 = gK;
                            joyGemRecordingSession$stopNormally$1.label = 3;
                            if (o(null, joyGemRecordingSession$stopNormally$1) != coroutineSingletons) {
                                r3 = r11;
                                g3 = gK;
                                r12 = r3;
                                f10 = g3;
                            }
                        } else {
                            f10 = gK;
                            r12 = r11;
                        }
                    } else {
                        uVar.i(C1468s0.f27094a);
                        uVar.f();
                        joyGemRecordingSession$stopNormally$1.L$0 = r11;
                        joyGemRecordingSession$stopNormally$1.label = 2;
                        if (o(null, joyGemRecordingSession$stopNormally$1) != coroutineSingletons) {
                            r5 = r11;
                            ?? r13 = r5;
                            f10 = new F(mVar);
                            r12 = r13;
                        }
                    }
                    r11 = r10;
                    return coroutineSingletons;
                }
                f10 = new F(mVar);
                r12 = r11;
                ((kotlinx.coroutines.sync.d) r12).e(null);
                return f10;
            } catch (Throwable th) {
                joyGemRecordingSession$stopNormally$1 = r11;
                th = th;
                ((kotlinx.coroutines.sync.d) joyGemRecordingSession$stopNormally$1).e(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean n() {
        return g() && ((JoyGemTerminalOwner) ((AtomicReference) this.f27297f.f30184b).get()) == null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, ContinuationImpl continuationImpl) {
        JoyGemRecordingSession$cleanup$1 joyGemRecordingSession$cleanup$1;
        Object objM708constructorimpl;
        G f10;
        if (continuationImpl instanceof JoyGemRecordingSession$cleanup$1) {
            joyGemRecordingSession$cleanup$1 = (JoyGemRecordingSession$cleanup$1) continuationImpl;
            int i3 = joyGemRecordingSession$cleanup$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                joyGemRecordingSession$cleanup$1.label = i3 - Integer.MIN_VALUE;
            } else {
                joyGemRecordingSession$cleanup$1 = new JoyGemRecordingSession$cleanup$1(this, continuationImpl);
            }
        } else {
            joyGemRecordingSession$cleanup$1 = new JoyGemRecordingSession$cleanup$1(this, continuationImpl);
        }
        Object obj = joyGemRecordingSession$cleanup$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = joyGemRecordingSession$cleanup$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        boolean z10 = true;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (!this.f27326n.compareAndSet(false, true)) {
                return mVar;
            }
            this.f27331s.a();
            InterfaceC1465q0 interfaceC1465q0 = this.f27332t;
            if (interfaceC1465q0 != null) {
                ((com.ugreen.aiaudio.platform.android.s) interfaceC1465q0).c();
            }
            this.f27332t = null;
            if (str != null && !kotlin.text.q.N0(str)) {
                com.ugreen.aiisolate.bridge.f fVar = this.f27293a.f27349f;
                joyGemRecordingSession$cleanup$1.label = 1;
                fVar.getClass();
                if (kotlin.text.q.N0(str)) {
                    f10 = new F(mVar);
                } else {
                    try {
                        if (new File(str).exists() && !new File(str).delete()) {
                            z10 = false;
                        }
                        objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    Boolean bool = Boolean.FALSE;
                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                        objM708constructorimpl = bool;
                    }
                    boolean zBooleanValue = ((Boolean) objM708constructorimpl).booleanValue();
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.i("DomesticJoyGemPorts", "temporary file discarded=" + zBooleanValue);
                    f10 = zBooleanValue ? new F(mVar) : new E(new C1456m("JoyGem temporary recording cleanup failed"));
                }
                if (f10 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        j();
        return mVar;
    }

    public final void onError(int i3, String str) {
        if (g() && this.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            String strValueOf = String.valueOf(i3);
            if (kotlin.text.q.N0(str)) {
                str = "JoyGem recording failed";
            }
            this.j.k(new C1471u(strValueOf, str));
            i(AiDiagnosticLevel.ERROR, androidx.compose.foundation.text.o.i(this.f27294b, "recording_failed,generation="), String.valueOf(i3));
            D.A(this.f27293a.f27352i, null, null, new JoyGemRecordingSession$onError$1(this, null), 3);
        }
    }

    public final Object p(InterfaceC1473v interfaceC1473v, Continuation continuation) {
        if (this.f27297f.u(JoyGemTerminalOwner.SDK_ERROR)) {
            this.j.k(interfaceC1473v);
            Object objO = o(null, (ContinuationImpl) continuation);
            if (objO == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objO;
            }
        }
        return kotlin.m.f33901a;
    }

    public final void q(String str) {
        if (g()) {
            p056e1.h hVar = this.f27297f;
            if (((JoyGemTerminalOwner) ((AtomicReference) hVar.f30184b).get()) == null) {
                hVar.u(JoyGemTerminalOwner.SDK_END);
            }
            if (hVar.r() && this.f27324l.compareAndSet(false, true)) {
                D.A(this.f27293a.f27352i, null, null, new JoyGemRecordingSession$onFileSaved$1(this, str, null), 3);
            }
        }
    }

    public final void r(int i3, String text) {
        kotlin.jvm.internal.h.g(text, "text");
        if (!g() || text.length() <= 0) {
            return;
        }
        this.j.i(new C1474v0(i3, text, "", false));
    }

    public final void s() {
        if (g()) {
            JoyGemTerminalOwner joyGemTerminalOwner = JoyGemTerminalOwner.SDK_END;
            p056e1.h hVar = this.f27297f;
            if (hVar.u(joyGemTerminalOwner) || hVar.r()) {
                if (g() && this.f27325m.compareAndSet(false, true)) {
                    this.j.i(C1468s0.f27094a);
                }
                i(AiDiagnosticLevel.INFO, androidx.compose.foundation.text.o.i(this.f27294b, "sdk_end,generation="), null);
            }
        }
    }

    public final void t(int i3, String text) {
        kotlin.jvm.internal.h.g(text, "text");
        if (!g() || text.length() <= 0) {
            return;
        }
        this.j.i(new y0(i3, text, ""));
    }

    public final void u(int i3, byte[] bArr) {
        if (g()) {
            if (this.f27328p.get()) {
                this.f27331s.b(i3, bArr);
                return;
            }
            if (this.f27329q.compareAndSet(false, true)) {
                i(AiDiagnosticLevel.INFO, "tts_pcm_ignored,mode=" + this.f27330r + ",reason=playback_disabled,generation=" + this.f27294b, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (o(null, r0) == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.ugreen.aiaudio.vendor.joygem.f, com.ugreen.aiaudio.vendor.joygem.p] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1
            if (r0 == 0) goto L13
            r0 = r10
            com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1 r0 = (com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1 r0 = new com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingSession$terminateExplicitly$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L5b
            if (r2 == r6) goto L4d
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r9 = r0.L$1
            com.ugreen.aiaudio.contract.G r9 = (com.ugreen.aiaudio.contract.G) r9
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.a) r0
            kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L39
            goto Lb6
        L39:
            r9 = move-exception
            goto Lc1
        L3c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L44:
            java.lang.Object r9 = r0.L$0
            r0 = r9
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.a) r0
            kotlin.f.b(r10)     // Catch: java.lang.Throwable -> L39
            goto L8a
        L4d:
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.a) r9
            java.lang.Object r2 = r0.L$0
            com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner r2 = (com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner) r2
            kotlin.f.b(r10)
            r10 = r9
            r9 = r2
            goto L6d
        L5b:
            kotlin.f.b(r10)
            r0.L$0 = r9
            kotlinx.coroutines.sync.d r10 = r8.f27298g
            r0.L$1 = r10
            r0.label = r6
            java.lang.Object r2 = r10.c(r0)
            if (r2 != r1) goto L6d
            goto Lb4
        L6d:
            e1.h r2 = r8.f27297f     // Catch: java.lang.Throwable -> L86
            boolean r2 = r2.u(r9)     // Catch: java.lang.Throwable -> L86
            if (r2 != 0) goto L90
            com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner r2 = com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner.FORCE_STOP     // Catch: java.lang.Throwable -> L86
            if (r9 != r2) goto L89
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L86
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L86
            r0.label = r5     // Catch: java.lang.Throwable -> L86
            java.lang.Object r9 = r8.o(r7, r0)     // Catch: java.lang.Throwable -> L86
            if (r9 != r1) goto L89
            goto Lb4
        L86:
            r9 = move-exception
            r0 = r10
            goto Lc1
        L89:
            r0 = r10
        L8a:
            com.ugreen.aiaudio.contract.F r9 = new com.ugreen.aiaudio.contract.F     // Catch: java.lang.Throwable -> L39
            r9.<init>(r3)     // Catch: java.lang.Throwable -> L39
            goto Lbb
        L90:
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.f27327o     // Catch: java.lang.Throwable -> L86
            boolean r9 = r9.get()     // Catch: java.lang.Throwable -> L86
            if (r9 == 0) goto La3
            com.ugreen.aiaudio.vendor.joygem.w r9 = r8.f27293a     // Catch: java.lang.Throwable -> L86
            com.ugreen.aiaudio.vendor.joygem.d r9 = r9.f27345a     // Catch: java.lang.Throwable -> L86
            com.ugreen.aiaudio.vendor.joygem.JoyGemRecordingMode r2 = r8.f27330r     // Catch: java.lang.Throwable -> L86
            com.ugreen.aiaudio.contract.G r9 = r9.k(r2)     // Catch: java.lang.Throwable -> L86
            goto La8
        La3:
            com.ugreen.aiaudio.contract.F r9 = new com.ugreen.aiaudio.contract.F     // Catch: java.lang.Throwable -> L86
            r9.<init>(r3)     // Catch: java.lang.Throwable -> L86
        La8:
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L86
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L86
            r0.label = r4     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r8.o(r7, r0)     // Catch: java.lang.Throwable -> L86
            if (r0 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            r0 = r10
        Lb6:
            java.util.concurrent.atomic.AtomicBoolean r10 = r8.f27299h     // Catch: java.lang.Throwable -> L39
            r10.set(r6)     // Catch: java.lang.Throwable -> L39
        Lbb:
            kotlinx.coroutines.sync.d r0 = (kotlinx.coroutines.sync.d) r0
            r0.e(r7)
            return r9
        Lc1:
            kotlinx.coroutines.sync.d r0 = (kotlinx.coroutines.sync.d) r0
            r0.e(r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.joygem.p.v(com.ugreen.aiaudio.vendor.joygem.JoyGemTerminalOwner, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

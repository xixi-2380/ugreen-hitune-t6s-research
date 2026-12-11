package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.OperationCloseReason;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.core.ManagedAiOperation$launchOwnedResourceCleanup$1", f = "ManagedAiOperation.kt", l = {488, 489, 492, 495}, m = "invokeSuspend")
final class ManagedAiOperation$launchOwnedResourceCleanup$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedAiOperation$launchOwnedResourceCleanup$1(u uVar, Continuation<? super ManagedAiOperation$launchOwnedResourceCleanup$1> continuation) {
        super(2, continuation);
        this.this$0 = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ManagedAiOperation$launchOwnedResourceCleanup$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0187 A[PHI: r0 r4 r5 r10 r11 r12 r24 r25 r26
  0x0187: PHI (r0v27 com.ugreen.aiaudio.contract.OperationCloseReason) = (r0v23 com.ugreen.aiaudio.contract.OperationCloseReason), (r0v33 com.ugreen.aiaudio.contract.OperationCloseReason) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r4v5 java.lang.Object) = (r4v4 java.lang.Object), (r4v10 java.lang.Object) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r5v3 char) = (r5v2 char), (r5v7 char) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r10v12 com.ugreen.aiaudio.contract.G) = (r10v10 com.ugreen.aiaudio.contract.G), (r10v15 com.ugreen.aiaudio.contract.G) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r11v5 com.ugreen.aiaudio.contract.G) = (r11v4 com.ugreen.aiaudio.contract.G), (r11v7 com.ugreen.aiaudio.contract.G) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r12v1 com.ugreen.aiaudio.contract.G) = (r12v0 com.ugreen.aiaudio.contract.G), (r12v3 com.ugreen.aiaudio.contract.G) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r24v3 char) = (r4v0 char), (r24v4 char) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r25v3 char) = (r7v0 char), (r25v4 char) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r26v3 char) = (r8v0 char), (r26v4 char) binds: [B:74:0x0184, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object f10;
        G g3;
        Object objA;
        G g10;
        G g11;
        u uVar;
        D1.e eVar;
        Object objM708constructorimpl;
        Throwable thM711exceptionOrNullimpl;
        G g12;
        AiDiagnosticLevel aiDiagnosticLevel;
        E e10;
        String simpleName;
        Integer num;
        int iIntValue;
        Object obj2;
        Object obj3;
        G g13;
        InterfaceC1473v interfaceC1473v;
        String message;
        F f11;
        OperationCloseReason operationCloseReason;
        char c;
        Object objA2;
        Function2 function2;
        kotlin.m mVar = kotlin.m.f33901a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        char c10 = 0;
        char c11 = 2;
        char c12 = 1;
        if (i3 == 0) {
            kotlin.f.b(obj);
            u uVar2 = this.this$0;
            e eVar2 = uVar2.f27181u;
            this.label = 1;
            f10 = (eVar2 == null || !uVar2.f27172l.compareAndSet(false, true)) ? new F(mVar) : uVar2.r("release", new ManagedAiOperation$releaseSessionOnce$2(eVar2, null), this);
            if (f10 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.f.b(obj);
            f10 = obj;
        } else {
            if (i3 == 2) {
                g3 = (G) this.L$0;
                kotlin.f.b(obj);
                objA = obj;
                g10 = g3;
                g11 = (G) objA;
                uVar = this.this$0;
                eVar = uVar.f27184z;
                if (eVar == null && uVar.f27174n.compareAndSet(false, true)) {
                    uVar.f27184z = null;
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(eVar.R(uVar.f27164a));
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Recording keep-alive release failed";
                        }
                        objM708constructorimpl = new E(new C1456m(message));
                    }
                    g12 = (G) objM708constructorimpl;
                    com.ugreen.rnmodule.ear.ai.isolate.p pVar = uVar.f27167e;
                    if (g12 instanceof F) {
                        aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                    } else {
                        aiDiagnosticLevel = AiDiagnosticLevel.ERROR;
                    }
                    AiDiagnosticLevel aiDiagnosticLevel2 = aiDiagnosticLevel;
                    String str = uVar.f27157A;
                    String str2 = uVar.f27166d;
                    String str3 = uVar.f27164a;
                    if (g12 instanceof E) {
                        e10 = (E) g12;
                    } else {
                        e10 = null;
                    }
                    if (e10 != null || (interfaceC1473v = e10.f26980a) == null) {
                        simpleName = null;
                    } else {
                        simpleName = interfaceC1473v.getClass().getSimpleName();
                    }
                    num = uVar.f27158B;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    obj2 = uVar.f27159C;
                    if (obj2 == null) {
                        obj2 = "unknown";
                    }
                    obj3 = uVar.f27160D;
                    if (obj3 == null) {
                        obj3 = "unknown";
                    }
                    pVar.a(new C1454l("recording_keep_alive_released", aiDiagnosticLevel2, str, str2, str3, simpleName, null, "recordingType=" + iIntValue + ",source=" + obj2 + ",keepAliveType=" + obj3, 64));
                    g13 = g12;
                } else {
                    f11 = new F(mVar);
                    g13 = f11;
                }
                operationCloseReason = (OperationCloseReason) this.this$0.f27180t.get();
                if (operationCloseReason == null) {
                    operationCloseReason = OperationCloseReason.FAILED;
                }
                o oVar = this.this$0.f27165b;
                this.L$0 = g10;
                this.L$1 = g11;
                this.L$2 = g13;
                this.L$3 = operationCloseReason;
                c = 3;
                this.label = 3;
                objA2 = oVar.a(operationCloseReason, this);
                if (objA2 != coroutineSingletons) {
                    u uVar3 = this.this$0;
                    G[] gArr = new G[4];
                    gArr[c10] = g10;
                    gArr[c12] = g11;
                    gArr[c11] = g13;
                    gArr[c] = (G) objA2;
                    uVar3.getClass();
                    this.this$0.f27178r.Y(u.n(gArr));
                    function2 = this.this$0.f27162F;
                    if (function2 != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        if (function2.invoke(operationCloseReason, this) == coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                operationCloseReason = (OperationCloseReason) this.L$3;
                g13 = (G) this.L$2;
                g11 = (G) this.L$1;
                g10 = (G) this.L$0;
                kotlin.f.b(obj);
                c10 = 0;
                c = 3;
                c11 = 2;
                c12 = 1;
                objA2 = obj;
                u uVar4 = this.this$0;
                G[] gArr2 = new G[4];
                gArr2[c10] = g10;
                gArr2[c12] = g11;
                gArr2[c11] = g13;
                gArr2[c] = (G) objA2;
                uVar4.getClass();
                this.this$0.f27178r.Y(u.n(gArr2));
                function2 = this.this$0.f27162F;
                if (function2 != null) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                    if (function2.invoke(operationCloseReason, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
        }
        return mVar;
        g3 = (G) f10;
        u uVar5 = this.this$0;
        this.L$0 = g3;
        this.label = 2;
        objA = u.a(uVar5, this);
        if (objA != coroutineSingletons) {
            g10 = g3;
            g11 = (G) objA;
            uVar = this.this$0;
            eVar = uVar.f27184z;
            if (eVar == null) {
                f11 = new F(mVar);
            } else {
                uVar.f27184z = null;
                objM708constructorimpl = Result.m708constructorimpl(eVar.R(uVar.f27164a));
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    message = thM711exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "Recording keep-alive release failed";
                    }
                    objM708constructorimpl = new E(new C1456m(message));
                }
                g12 = (G) objM708constructorimpl;
                com.ugreen.rnmodule.ear.ai.isolate.p pVar2 = uVar.f27167e;
                if (g12 instanceof F) {
                    aiDiagnosticLevel = AiDiagnosticLevel.INFO;
                } else {
                    aiDiagnosticLevel = AiDiagnosticLevel.ERROR;
                }
                AiDiagnosticLevel aiDiagnosticLevel3 = aiDiagnosticLevel;
                String str4 = uVar.f27157A;
                String str5 = uVar.f27166d;
                String str6 = uVar.f27164a;
                if (g12 instanceof E) {
                    e10 = (E) g12;
                } else {
                    e10 = null;
                }
                if (e10 != null) {
                    simpleName = null;
                } else {
                    simpleName = null;
                }
                num = uVar.f27158B;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                obj2 = uVar.f27159C;
                if (obj2 == null) {
                    obj2 = "unknown";
                }
                obj3 = uVar.f27160D;
                if (obj3 == null) {
                    obj3 = "unknown";
                }
                pVar2.a(new C1454l("recording_keep_alive_released", aiDiagnosticLevel3, str4, str5, str6, simpleName, null, "recordingType=" + iIntValue + ",source=" + obj2 + ",keepAliveType=" + obj3, 64));
                g13 = g12;
                operationCloseReason = (OperationCloseReason) this.this$0.f27180t.get();
                if (operationCloseReason == null) {
                    operationCloseReason = OperationCloseReason.FAILED;
                }
                o oVar2 = this.this$0.f27165b;
                this.L$0 = g10;
                this.L$1 = g11;
                this.L$2 = g13;
                this.L$3 = operationCloseReason;
                c = 3;
                this.label = 3;
                objA2 = oVar2.a(operationCloseReason, this);
                if (objA2 != coroutineSingletons) {
                    u uVar6 = this.this$0;
                    G[] gArr3 = new G[4];
                    gArr3[c10] = g10;
                    gArr3[c12] = g11;
                    gArr3[c11] = g13;
                    gArr3[c] = (G) objA2;
                    uVar6.getClass();
                    this.this$0.f27178r.Y(u.n(gArr3));
                    function2 = this.this$0.f27162F;
                    if (function2 != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        if (function2.invoke(operationCloseReason, this) == coroutineSingletons) {
                        }
                    }
                    return mVar;
                }
            }
            g13 = f11;
            operationCloseReason = (OperationCloseReason) this.this$0.f27180t.get();
            if (operationCloseReason == null) {
                operationCloseReason = OperationCloseReason.FAILED;
            }
            o oVar3 = this.this$0.f27165b;
            this.L$0 = g10;
            this.L$1 = g11;
            this.L$2 = g13;
            this.L$3 = operationCloseReason;
            c = 3;
            this.label = 3;
            objA2 = oVar3.a(operationCloseReason, this);
            if (objA2 != coroutineSingletons) {
                u uVar7 = this.this$0;
                G[] gArr4 = new G[4];
                gArr4[c10] = g10;
                gArr4[c12] = g11;
                gArr4[c11] = g13;
                gArr4[c] = (G) objA2;
                uVar7.getClass();
                this.this$0.f27178r.Y(u.n(gArr4));
                function2 = this.this$0.f27162F;
                if (function2 != null) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 4;
                    if (function2.invoke(operationCloseReason, this) == coroutineSingletons) {
                    }
                }
                return mVar;
            }
        }
        return coroutineSingletons;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((ManagedAiOperation$launchOwnedResourceCleanup$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

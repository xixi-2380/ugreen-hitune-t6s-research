package kotlinx.coroutines.flow;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2086k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35257b;
    public static final com.ugreen.unisdk.h6magic.custom.ota.e c;

    static {
        int i3 = 17;
        f35256a = new com.ugreen.unisdk.h6magic.custom.ota.e("NO_VALUE", i3);
        f35257b = new com.ugreen.unisdk.h6magic.custom.ota.e("NONE", i3);
        c = new com.ugreen.unisdk.h6magic.custom.ota.e("PENDING", i3);
    }

    public static final L0 a(int i3, int i10, BufferOverflow bufferOverflow) {
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "replay cannot be negative, but was ").toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i10, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i3 <= 0 && i10 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
        }
        int i11 = i10 + i3;
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
        }
        return new L0(i3, i11, bufferOverflow);
    }

    public static /* synthetic */ L0 b(int i3, int i10, BufferOverflow bufferOverflow, int i11) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return a(i3, i10, bufferOverflow);
    }

    public static final U0 c(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.b.f35227b;
        }
        return new U0(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Y0 y6, p051dc.o oVar, Throwable th, ContinuationImpl continuationImpl) {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (continuationImpl instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) continuationImpl;
            int i3 = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
            }
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (oVar.invoke(y6, th, flowKt__EmittersKt$invokeSafely$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kotlin.d.a(th2, th);
            }
            throw th2;
        }
    }

    public static final void e(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static InterfaceC2082i f(InterfaceC2082i interfaceC2082i) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        return interfaceC2082i instanceof kotlinx.coroutines.flow.internal.p ? ((kotlinx.coroutines.flow.internal.p) interfaceC2082i).b(EmptyCoroutineContext.INSTANCE, 0, bufferOverflow) : new kotlinx.coroutines.flow.internal.g(interfaceC2082i, 0, bufferOverflow, 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Serializable g(InterfaceC2082i interfaceC2082i, InterfaceC2084j interfaceC2084j, ContinuationImpl continuationImpl) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref$ObjectRef ref$ObjectRef;
        InterfaceC2117g0 interfaceC2117g0;
        CancellationException cancellationExceptionN;
        if (continuationImpl instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) continuationImpl;
            int i3 = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                InterfaceC2084j j = new J(interfaceC2084j, ref$ObjectRef2);
                flowKt__ErrorsKt$catchImpl$1.L$0 = ref$ObjectRef2;
                flowKt__ErrorsKt$catchImpl$1.label = 1;
                if (interfaceC2082i.c(j, flowKt__ErrorsKt$catchImpl$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ref$ObjectRef = ref$ObjectRef2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                kotlin.f.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ref$ObjectRef.element;
        if ((th3 != null && th3.equals(th)) || ((interfaceC2117g0 = (InterfaceC2117g0) flowKt__ErrorsKt$catchImpl$1.getContext().get(C2134x.f35418b)) != null && interfaceC2117g0.isCancelled() && (cancellationExceptionN = interfaceC2117g0.n()) != null && cancellationExceptionN.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            kotlin.d.a(th3, th);
            throw th3;
        }
        kotlin.d.a(th, th3);
        throw th;
    }

    public static final Object h(InterfaceC2082i interfaceC2082i, Function2 function2, ContinuationImpl continuationImpl) {
        int i3 = X.f35200a;
        Object objC = f(new kotlinx.coroutines.flow.internal.i(new FlowKt__MergeKt$mapLatest$1(function2, null), interfaceC2082i, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND)).c(kotlinx.coroutines.flow.internal.r.f35249a, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objC != coroutineSingletons) {
            objC = mVar;
        }
        return objC == coroutineSingletons ? objC : mVar;
    }

    public static final C2078g i(InterfaceC2082i interfaceC2082i, Function2 function2) {
        Function1 function1 = A.f35154a;
        kotlin.jvm.internal.h.e(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        kotlin.jvm.internal.n.e(2, function2);
        if (interfaceC2082i instanceof C2078g) {
            C2078g c2078g = (C2078g) interfaceC2082i;
            if (c2078g.f35219b == function1 && c2078g.c == function2) {
                return c2078g;
            }
        }
        return new C2078g(interfaceC2082i, function1, function2);
    }

    public static final InterfaceC2082i j(InterfaceC2082i interfaceC2082i) {
        if (interfaceC2082i instanceof T0) {
            Function1 function1 = A.f35154a;
            return interfaceC2082i;
        }
        Function1 function2 = A.f35154a;
        Function2 function3 = A.f35155b;
        if (interfaceC2082i instanceof C2078g) {
            C2078g c2078g = (C2078g) interfaceC2082i;
            if (c2078g.f35219b == function2 && c2078g.c == function3) {
                return c2078g;
            }
        }
        return new C2078g(interfaceC2082i, function2, function3);
    }

    public static final Object k(InterfaceC2084j interfaceC2084j, InterfaceC2082i interfaceC2082i, SuspendLambda suspendLambda) throws Throwable {
        if (interfaceC2084j instanceof Y0) {
            throw ((Y0) interfaceC2084j).f35204a;
        }
        Object objC = interfaceC2082i.c(interfaceC2084j, suspendLambda);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0034, B:25:0x0061, B:29:0x0076, B:31:0x007e, B:20:0x0052, B:24:0x005d), top: B:45:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0090 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(kotlinx.coroutines.flow.InterfaceC2084j r6, kotlinx.coroutines.channels.r r7, boolean r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.channels.r r7 = (kotlinx.coroutines.channels.r) r7
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.j r2 = (kotlinx.coroutines.flow.InterfaceC2084j) r2
            kotlin.f.b(r9)     // Catch: java.lang.Throwable -> L3a
        L37:
            r9 = r6
            r6 = r2
            goto L61
        L3a:
            r6 = move-exception
            goto L9c
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.channels.r r7 = (kotlinx.coroutines.channels.r) r7
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.j r2 = (kotlinx.coroutines.flow.InterfaceC2084j) r2
            kotlin.f.b(r9)     // Catch: java.lang.Throwable -> L3a
            goto L76
        L56:
            kotlin.f.b(r9)
            boolean r9 = r6 instanceof kotlinx.coroutines.flow.Y0
            if (r9 != 0) goto La4
            kotlinx.coroutines.channels.b r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3a
        L61:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3a
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L3a
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L3a
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L3a
            r0.label = r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3a
            if (r2 != r1) goto L72
            goto L92
        L72:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L76:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3a
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3a
            if (r9 == 0) goto L93
            java.lang.Object r9 = r6.c()     // Catch: java.lang.Throwable -> L3a
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L3a
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L3a
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L3a
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L3a
            r0.label = r3     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3a
            if (r9 != r1) goto L37
        L92:
            return r1
        L93:
            if (r8 == 0) goto L99
            r6 = 0
            r7.a(r6)
        L99:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        L9c:
            throw r6     // Catch: java.lang.Throwable -> L9d
        L9d:
            r9 = move-exception
            if (r8 == 0) goto La3
            kotlinx.coroutines.channels.l.e(r7, r6)
        La3:
            throw r9
        La4:
            kotlinx.coroutines.flow.Y0 r6 = (kotlinx.coroutines.flow.Y0) r6
            java.lang.Throwable r6 = r6.f35204a
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.AbstractC2086k.l(kotlinx.coroutines.flow.j, kotlinx.coroutines.channels.r, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ugreen.unisdk.h6magic.custom.ota.e] */
    public static final Object m(InterfaceC2082i interfaceC2082i, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e10;
        InterfaceC2084j interfaceC2084j;
        ?? r3 = kotlinx.coroutines.flow.internal.b.f35227b;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuationImpl;
            int i3 = flowKt__ReduceKt$first$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r3;
            InterfaceC2084j y6 = new Y(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$first$1.L$1 = y6;
                flowKt__ReduceKt$first$1.label = 1;
                if (interfaceC2082i.c(y6, flowKt__ReduceKt$first$1) == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e11) {
                ref$ObjectRef = ref$ObjectRef2;
                e10 = e11;
                interfaceC2084j = y6;
                if (e10.owner != interfaceC2084j) {
                    throw e10;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2084j = (Y) flowKt__ReduceKt$first$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                kotlin.f.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.owner != interfaceC2084j) {
                    throw e10;
                }
            }
        }
        T t3 = ref$ObjectRef.element;
        if (t3 != r3) {
            return t3;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ugreen.unisdk.h6magic.custom.ota.e] */
    public static final Object n(InterfaceC2082i interfaceC2082i, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Function2 function3;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e10;
        InterfaceC2084j interfaceC2084j;
        ?? r3 = kotlinx.coroutines.flow.internal.b.f35227b;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i3 = flowKt__ReduceKt$first$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$3.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r3;
            InterfaceC2084j z10 = new Z(function2, ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = function2;
                flowKt__ReduceKt$first$3.L$1 = ref$ObjectRef2;
                flowKt__ReduceKt$first$3.L$2 = z10;
                flowKt__ReduceKt$first$3.label = 1;
                if (interfaceC2082i.c(z10, flowKt__ReduceKt$first$3) == obj2) {
                    return obj2;
                }
                function3 = function2;
                ref$ObjectRef = ref$ObjectRef2;
            } catch (AbortFlowException e11) {
                function3 = function2;
                ref$ObjectRef = ref$ObjectRef2;
                e10 = e11;
                interfaceC2084j = z10;
                if (e10.owner != interfaceC2084j) {
                    throw e10;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2084j = (Z) flowKt__ReduceKt$first$3.L$2;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$3.L$1;
            function3 = (Function2) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.f.b(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.owner != interfaceC2084j) {
                    throw e10;
                }
            }
        }
        T t3 = ref$ObjectRef.element;
        if (t3 != r3) {
            return t3;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }

    public static final InterfaceC2082i o(I0 i3, kotlin.coroutines.h hVar, int i10, BufferOverflow bufferOverflow) {
        return ((i10 == 0 || i10 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? i3 : new kotlinx.coroutines.flow.internal.g(i3, hVar, i10, bufferOverflow);
    }

    public static final void p(C2114y0 c2114y0, D0.a aVar) {
        kotlinx.coroutines.D.A(aVar, null, null, new FlowKt__CollectKt$launchIn$1(c2114y0, null), 3);
    }

    public static final C2072d q(kotlinx.coroutines.channels.f fVar) {
        return new C2072d(fVar, false);
    }

    public static final G0 r(InterfaceC2082i interfaceC2082i, kotlinx.coroutines.B b10, S0 s10, Object obj) {
        N0 n6;
        kotlinx.coroutines.flow.internal.d dVar;
        InterfaceC2082i interfaceC2082iH;
        kotlinx.coroutines.channels.f.f35112s1.getClass();
        kotlinx.coroutines.channels.e eVar = kotlinx.coroutines.channels.e.f35110a;
        if (!(interfaceC2082i instanceof kotlinx.coroutines.flow.internal.d) || (interfaceC2082iH = (dVar = (kotlinx.coroutines.flow.internal.d) interfaceC2082i).h()) == null) {
            BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
            n6 = new N0(interfaceC2082i, EmptyCoroutineContext.INSTANCE);
        } else {
            int i3 = dVar.f35230b;
            if (i3 == -3 || i3 == -2 || i3 == 0) {
                BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
            }
            n6 = new N0(interfaceC2082iH, dVar.f35229a);
        }
        U0 u0C = c(obj);
        kotlinx.coroutines.D.z(b10, n6.f35186b, s10.equals(O0.f35187a) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(s10, n6.f35185a, u0C, obj, null));
        return new G0(u0C);
    }

    public static final H0 s(InterfaceC2082i interfaceC2082i, p051dc.o oVar) {
        return new H0(new FlowKt__LimitKt$transformWhile$1(interfaceC2082i, oVar, null));
    }
}

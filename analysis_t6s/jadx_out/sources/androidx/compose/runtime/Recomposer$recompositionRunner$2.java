package androidx.compose.runtime;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.InterfaceC2121j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", l = {1054}, m = "invokeSuspend")
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.o $block;
    final /* synthetic */ U $parentFrameClock;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ C0701s0 this$0;

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", l = {1055}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ p051dc.o $block;
        final /* synthetic */ U $parentFrameClock;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(p051dc.o oVar, U u3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = oVar;
            this.$parentFrameClock = u3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
                p051dc.o oVar = this.$block;
                U u3 = this.$parentFrameClock;
                this.label = 1;
                if (oVar.invoke(b10, u3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(C0701s0 c0701s0, p051dc.o oVar, U u3, Continuation<? super Recomposer$recompositionRunner$2> continuation) {
        super(2, continuation);
        this.this$0 = c0701s0;
        this.$block = oVar;
        this.$parentFrameClock = u3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.this$0, this.$block, this.$parentFrameClock, continuation);
        recomposer$recompositionRunner$2.L$0 = obj;
        return recomposer$recompositionRunner$2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0118 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:53:0x0114, B:55:0x0118, B:58:0x011d), top: B:100:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x013e A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:69:0x013a, B:71:0x013e, B:74:0x0143), top: B:92:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC2117g0 interfaceC2117g0S;
        kotlinx.coroutines.flow.U0 u3;
        p296z.e eVar;
        C.b bVar;
        androidx.compose.runtime.snapshots.f fVar;
        List listA;
        C0701s0 c0701s0;
        C0701s0 c0701s1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (androidx.compose.runtime.snapshots.f) this.L$1;
            interfaceC2117g0S = (InterfaceC2117g0) this.L$0;
            try {
                kotlin.f.b(obj);
                fVar.a();
                c0701s1 = this.this$0;
                synchronized (c0701s1.f10861b) {
                    try {
                        if (c0701s1.c == interfaceC2117g0S) {
                            c0701s1.c = null;
                        }
                        c0701s1.x();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                kotlinx.coroutines.flow.U0 u5 = C0701s0.x;
                T.b(this.this$0.w);
                return kotlin.m.f33901a;
            } catch (Throwable th2) {
                th = th2;
                fVar.a();
                c0701s0 = this.this$0;
                synchronized (c0701s0.f10861b) {
                    try {
                        if (c0701s0.c == interfaceC2117g0S) {
                            c0701s0.c = null;
                        }
                        c0701s0.x();
                        kotlinx.coroutines.flow.U0 u9 = C0701s0.x;
                        T.b(this.this$0.w);
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        kotlin.f.b(obj);
        interfaceC2117g0S = kotlinx.coroutines.D.s(((kotlinx.coroutines.B) this.L$0).J());
        C0701s0 c0701s2 = this.this$0;
        synchronized (c0701s2.f10861b) {
            Throwable th4 = c0701s2.f10862d;
            if (th4 != null) {
                throw th4;
            }
            if (((Recomposer$State) c0701s2.f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (c0701s2.c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            c0701s2.c = interfaceC2117g0S;
            c0701s2.x();
        }
        final C0701s0 c0701s3 = this.this$0;
        Function2 function2 = new Function2() { // from class: androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Set<? extends Object>) obj2, (androidx.compose.runtime.snapshots.g) obj3);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0071 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:28:0x0073 A[Catch: all -> 0x0066, LOOP:0: B:11:0x002e->B:28:0x0073, LOOP_END, TryCatch #0 {all -> 0x0066, blocks: (B:4:0x0009, B:6:0x0019, B:8:0x0020, B:11:0x002e, B:13:0x003e, B:15:0x004a, B:17:0x0053, B:19:0x005c, B:24:0x0068, B:25:0x006b, B:28:0x0073, B:38:0x0098, B:29:0x0076, B:30:0x007c, B:32:0x0082, B:34:0x008a, B:37:0x0094), top: B:47:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:50:0x0098 A[EDGE_INSN: B:50:0x0098->B:38:0x0098 BREAK  A[LOOP:0: B:11:0x002e->B:28:0x0073], SYNTHETIC] */
            public final void invoke(Set<? extends Object> set, androidx.compose.runtime.snapshots.g gVar) {
                InterfaceC2121j interfaceC2121jX;
                C0701s0 c0701s4 = c0701s3;
                synchronized (c0701s4.f10861b) {
                    try {
                        if (((Recomposer$State) c0701s4.f10876t.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                            androidx.collection.w wVar = c0701s4.f10865g;
                            if (set instanceof androidx.compose.runtime.collection.e) {
                                androidx.collection.B b10 = ((androidx.compose.runtime.collection.e) set).f10721a;
                                Object[] objArr = b10.f8028b;
                                long[] jArr = b10.f8027a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j = jArr[i10];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i10 != length) {
                                                break;
                                                break;
                                            }
                                            i10++;
                                        } else {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((255 & j) < 128) {
                                                    Object obj2 = objArr[(i10 << 3) + i12];
                                                    if (!(obj2 instanceof androidx.compose.runtime.snapshots.z) || ((androidx.compose.runtime.snapshots.z) obj2).i(1)) {
                                                        wVar.d(obj2);
                                                    }
                                                }
                                                j >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            } else if (i10 != length) {
                                                break;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj3 : set) {
                                    if (!(obj3 instanceof androidx.compose.runtime.snapshots.z) || ((androidx.compose.runtime.snapshots.z) obj3).i(1)) {
                                        wVar.d(obj3);
                                    }
                                }
                            }
                            interfaceC2121jX = c0701s4.x();
                        } else {
                            interfaceC2121jX = null;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (interfaceC2121jX != null) {
                    ((C2122k) interfaceC2121jX).resumeWith(Result.m708constructorimpl(kotlin.m.f33901a));
                }
            }
        };
        androidx.compose.runtime.snapshots.l.f(androidx.compose.runtime.snapshots.l.f10936a);
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            androidx.compose.runtime.snapshots.l.f10942h = kotlin.collections.s.R0(androidx.compose.runtime.snapshots.l.f10942h, function2);
        }
        androidx.compose.runtime.snapshots.f fVar2 = new androidx.compose.runtime.snapshots.f(function2);
        kotlinx.coroutines.flow.U0 u10 = C0701s0.x;
        T t3 = this.this$0.w;
        do {
            u3 = C0701s0.x;
            eVar = (p296z.e) u3.getValue();
            bVar = (C.b) eVar;
            D.b bVar2 = D.b.f789a;
            A.c cVar = bVar.c;
            if (!cVar.containsKey(t3)) {
                if (bVar.isEmpty()) {
                    bVar = new C.b(t3, t3, cVar.g(t3, new C.a(bVar2, bVar2)));
                } else {
                    Object obj2 = bVar.f517b;
                    Object obj3 = cVar.get(obj2);
                    kotlin.jvm.internal.h.d(obj3);
                    bVar = new C.b(bVar.f516a, t3, cVar.g(obj2, new C.a(((C.a) obj3).f513a, t3)).g(t3, new C.a(obj2, bVar2)));
                }
            }
            if (eVar == bVar) {
                break;
            }
        } while (!u3.j(eVar, bVar));
        try {
            C0701s0 c0701s4 = this.this$0;
            synchronized (c0701s4.f10861b) {
                listA = c0701s4.A();
            }
            int size = listA.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((C0700s) ((InterfaceC0715z) listA.get(i10))).q();
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, null);
            this.L$0 = interfaceC2117g0S;
            this.L$1 = fVar2;
            this.label = 1;
            if (kotlinx.coroutines.D.l(anonymousClass3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            fVar = fVar2;
            fVar.a();
            c0701s1 = this.this$0;
            synchronized (c0701s1.f10861b) {
                if (c0701s1.c == interfaceC2117g0S) {
                    c0701s1.c = null;
                }
                c0701s1.x();
                kotlinx.coroutines.flow.U0 u11 = C0701s0.x;
                T.b(this.this$0.w);
                return kotlin.m.f33901a;
            }
        } catch (Throwable th5) {
            th = th5;
            fVar = fVar2;
            fVar.a();
            c0701s0 = this.this$0;
            synchronized (c0701s0.f10861b) {
                if (c0701s0.c == interfaceC2117g0S) {
                    c0701s0.c = null;
                }
                c0701s0.x();
            }
            kotlinx.coroutines.flow.U0 u12 = C0701s0.x;
            T.b(this.this$0.w);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((Recomposer$recompositionRunner$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

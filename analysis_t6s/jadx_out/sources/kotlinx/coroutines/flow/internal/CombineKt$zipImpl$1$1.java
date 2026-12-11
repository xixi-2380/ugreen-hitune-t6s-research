package kotlinx.coroutines.flow.internal;

import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.p0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ InterfaceC2082i $flow;
    final /* synthetic */ InterfaceC2082i $flow2;
    final /* synthetic */ InterfaceC2084j $this_unsafeFlow;
    final /* synthetic */ p051dc.o $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlin/m;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 9, 0})
    @Wb.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", l = {124}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ kotlinx.coroutines.r $collectJob;
        final /* synthetic */ InterfaceC2082i $flow;
        final /* synthetic */ kotlin.coroutines.h $scopeContext;
        final /* synthetic */ kotlinx.coroutines.channels.r $second;
        final /* synthetic */ InterfaceC2084j $this_unsafeFlow;
        final /* synthetic */ p051dc.o $transform;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC2082i interfaceC2082i, kotlin.coroutines.h hVar, Object obj, kotlinx.coroutines.channels.r rVar, InterfaceC2084j interfaceC2084j, p051dc.o oVar, kotlinx.coroutines.r rVar2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$flow = interfaceC2082i;
            this.$scopeContext = hVar;
            this.$cnt = obj;
            this.$second = rVar;
            this.$this_unsafeFlow = interfaceC2084j;
            this.$transform = oVar;
            this.$collectJob = rVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                InterfaceC2082i interfaceC2082i = this.$flow;
                l lVar = new l(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob);
                this.label = 1;
                if (interfaceC2082i.c(lVar, this) == coroutineSingletons) {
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
        public final Object invoke(kotlin.m mVar, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(mVar, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1(InterfaceC2082i interfaceC2082i, InterfaceC2082i interfaceC2082i2, InterfaceC2084j interfaceC2084j, p051dc.o oVar, Continuation<? super CombineKt$zipImpl$1$1> continuation) {
        super(2, continuation);
        this.$flow2 = interfaceC2082i;
        this.$flow = interfaceC2082i2;
        this.$this_unsafeFlow = interfaceC2084j;
        this.$transform = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$flow2, this.$flow, this.$this_unsafeFlow, this.$transform, continuation);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x001c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x001c, blocks: (B:6:0x0018, B:32:0x008c, B:36:0x0094), top: B:39:0x0018 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.channels.r rVar;
        kotlinx.coroutines.r rVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar2 = (kotlinx.coroutines.r) this.L$1;
            rVar = (kotlinx.coroutines.channels.r) this.L$0;
            try {
                try {
                    kotlin.f.b(obj);
                    rVar.a(null);
                    return mVar;
                } catch (AbortFlowException e10) {
                    e = e10;
                    if (e.owner == rVar2) {
                        throw e;
                    }
                    rVar.a(null);
                    return mVar;
                }
            } catch (Throwable th) {
                th = th;
                rVar.a(null);
                throw th;
            }
        }
        kotlin.f.b(obj);
        B b10 = (B) this.L$0;
        kotlinx.coroutines.channels.o oVarF = kotlinx.coroutines.channels.l.f(b10, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3);
        final i0 i0VarD = D.d();
        oVarF.f(new Function1() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(Throwable th2) {
                if (((p0) i0VarD).isActive()) {
                    ((p0) i0VarD).E(new AbortFlowException(i0VarD));
                }
            }
        });
        try {
            try {
                kotlin.coroutines.h hVarJ = b10.J();
                Object objB = kotlinx.coroutines.internal.u.b(hVarJ);
                kotlin.coroutines.h hVarPlus = b10.J().plus(i0VarD);
                try {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$flow, hVarJ, objB, oVarF, this.$this_unsafeFlow, this.$transform, i0VarD, null);
                    this.L$0 = oVarF;
                    this.L$1 = i0VarD;
                    this.label = 1;
                    if (b.b(hVarPlus, mVar, kotlinx.coroutines.internal.u.b(hVarPlus), anonymousClass2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    rVar = oVarF;
                    rVar.a(null);
                    return mVar;
                } catch (AbortFlowException e11) {
                    e = e11;
                    i0VarD = i0VarD;
                    rVar2 = i0VarD;
                    rVar = oVarF;
                    if (e.owner == rVar2) {
                        throw e;
                    }
                    rVar.a(null);
                    return mVar;
                }
            } catch (Throwable th2) {
                th = th2;
                rVar = oVarF;
                rVar.a(null);
                throw th;
            }
        } catch (AbortFlowException e12) {
            e = e12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((CombineKt$zipImpl$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

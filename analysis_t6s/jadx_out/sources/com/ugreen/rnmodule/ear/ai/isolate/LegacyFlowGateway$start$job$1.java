package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.core.u;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.B;
import kotlinx.coroutines.flow.I;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway$start$job$1", f = "LegacyFlowGateway.kt", l = {130}, m = "invokeSuspend")
final class LegacyFlowGateway$start$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ com.ugreen.aiaudio.core.c $context;
    final /* synthetic */ InterfaceC2082i $flow;
    final /* synthetic */ D $request;
    final /* synthetic */ AtomicBoolean $terminal;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway$start$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/rnmodule/ear/ai/r;", "", "throwable", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway$start$job$1$1", f = "LegacyFlowGateway.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p051dc.o {
        final /* synthetic */ com.ugreen.aiaudio.core.c $context;
        final /* synthetic */ AtomicBoolean $terminal;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AtomicBoolean atomicBoolean, com.ugreen.aiaudio.core.c cVar, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$terminal = atomicBoolean;
            this.$context = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            Throwable th = (Throwable) this.L$0;
            this.$terminal.set(true);
            com.ugreen.aiaudio.core.c cVar = this.$context;
            String message = th.getMessage();
            if (message == null) {
                message = "Vendor stream failed";
            }
            ((u) cVar).k(new C1471u(null, message));
            return kotlin.m.f33901a;
        }

        @Override // p051dc.o
        public final Object invoke(InterfaceC2084j interfaceC2084j, Throwable th, Continuation<? super kotlin.m> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$terminal, this.$context, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway$start$job$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lcom/ugreen/rnmodule/ear/ai/r;", "", "it", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway$start$job$1$2", f = "LegacyFlowGateway.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p051dc.o {
        final /* synthetic */ com.ugreen.aiaudio.core.c $context;
        final /* synthetic */ D $request;
        final /* synthetic */ AtomicBoolean $terminal;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(D d10, h hVar, com.ugreen.aiaudio.core.c cVar, AtomicBoolean atomicBoolean, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$request = d10;
            this.$context = cVar;
            this.$terminal = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            if ((this.$request instanceof B0) || this.$terminal.compareAndSet(false, true)) {
                throw null;
            }
            return kotlin.m.f33901a;
        }

        @Override // p051dc.o
        public final Object invoke(InterfaceC2084j interfaceC2084j, Throwable th, Continuation<? super kotlin.m> continuation) {
            return new AnonymousClass2(this.$request, null, this.$context, this.$terminal, continuation).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyFlowGateway$start$job$1(InterfaceC2082i interfaceC2082i, AtomicBoolean atomicBoolean, com.ugreen.aiaudio.core.c cVar, D d10, h hVar, Continuation<? super LegacyFlowGateway$start$job$1> continuation) {
        super(2, continuation);
        this.$flow = interfaceC2082i;
        this.$terminal = atomicBoolean;
        this.$context = cVar;
        this.$request = d10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LegacyFlowGateway$start$job$1(this.$flow, this.$terminal, this.$context, this.$request, null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            B b10 = new B(new I(this.$flow, new AnonymousClass1(this.$terminal, this.$context, null)), new AnonymousClass2(this.$request, null, this.$context, this.$terminal, null));
            g gVar = new g();
            this.label = 1;
            if (b10.c(gVar, this) == coroutineSingletons) {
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
        return ((LegacyFlowGateway$start$job$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

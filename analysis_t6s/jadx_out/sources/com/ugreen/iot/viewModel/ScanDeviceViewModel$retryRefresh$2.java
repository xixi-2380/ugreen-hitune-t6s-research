package com.ugreen.iot.viewModel;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.ScanDeviceViewModel$retryRefresh$2", f = "ScanDeviceViewModel.kt", l = {68}, m = "invokeSuspend")
final class ScanDeviceViewModel$retryRefresh$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ E0 this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.viewModel.ScanDeviceViewModel$retryRefresh$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "()Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.viewModel.ScanDeviceViewModel$retryRefresh$2$1", f = "ScanDeviceViewModel.kt", l = {68}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        int label;
        final /* synthetic */ E0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(E0 e10, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = e10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objG;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.care.domain.repo.k kVar = this.this$0.j;
                this.label = 1;
                objG = kVar.g(false, this);
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objG = ((Result) obj).getValue();
            }
            return Result.m707boximpl(objG);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Result<kotlin.m>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDeviceViewModel$retryRefresh$2(E0 e10, Continuation<? super ScanDeviceViewModel$retryRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = e10;
    }

    private static final C0 invokeSuspend$lambda$1$lambda$0(C0 c10) {
        return C0.a(c10, false, false, false, false, false, false, false, null, null, null, 1007);
    }

    private static final C0 invokeSuspend$lambda$3$lambda$2(C0 c10) {
        return C0.a(c10, false, false, false, false, false, false, false, null, null, null, 1007);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanDeviceViewModel$retryRefresh$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        Object value;
        Object value2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            E0 e10 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(e10, null);
            this.label = 1;
            objJ = e10.j(anonymousClass1, this);
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objJ = ((Result) obj).getValue();
        }
        E0 e11 = this.this$0;
        if (Result.m715isSuccessimpl(objJ)) {
            E0.n(e11, (List) e11.j.e().getValue());
            if (!e11.f29205i) {
                U0 u3 = e11.f29201e;
                do {
                    value2 = u3.getValue();
                } while (!u3.j(value2, invokeSuspend$lambda$1$lambda$0((C0) ((InterfaceC1618g) value2))));
            }
        }
        E0 e12 = this.this$0;
        if (Result.m711exceptionOrNullimpl(objJ) != null) {
            if (!e12.f29205i) {
                U0 u5 = e12.f29201e;
                do {
                    value = u5.getValue();
                } while (!u5.j(value, invokeSuspend$lambda$3$lambda$2((C0) ((InterfaceC1618g) value))));
            }
            e12.s();
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanDeviceViewModel$retryRefresh$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

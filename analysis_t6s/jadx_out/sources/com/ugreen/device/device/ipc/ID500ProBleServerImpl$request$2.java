package com.ugreen.device.device.ipc;

import com.jieli.lib.gif.GifError;
import com.ugreen.care.domain.exception.SetupException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lcom/ugreen/device/device/ipc/b;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2", f = "ID500ProBleServer.kt", l = {GifError.ERR_D_NOT_ENOUGH_MEM}, m = "invokeSuspend")
final class ID500ProBleServerImpl$request$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ a $cmd;
    final /* synthetic */ Function1 $filter;
    final /* synthetic */ long $timeout;
    int label;
    final /* synthetic */ f this$0;

    /* JADX INFO: renamed from: com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lcom/ugreen/device/device/ipc/b;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1", f = "ID500ProBleServer.kt", l = {143, 152}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ a $cmd;
        final /* synthetic */ Function1 $filter;
        final /* synthetic */ long $timeout;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, a aVar, long j, Function1 function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fVar;
            this.$cmd = aVar;
            this.$timeout = j;
            this.$filter = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$cmd, this.$timeout, this.$filter, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
        
            if (r15 == r0) goto L22;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                r14 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.f.b(r15)
                goto L89
            L12:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L1a:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.G r1 = (kotlinx.coroutines.G) r1
                kotlin.f.b(r15)
                goto L57
            L22:
                kotlin.f.b(r15)
                java.lang.Object r15 = r14.L$0
                kotlinx.coroutines.B r15 = (kotlinx.coroutines.B) r15
                com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$sendJob$1 r1 = new com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$sendJob$1
                com.ugreen.device.device.ipc.f r5 = r14.this$0
                com.ugreen.device.device.ipc.a r6 = r14.$cmd
                r1.<init>(r5, r6, r4)
                r5 = 3
                kotlinx.coroutines.H r1 = kotlinx.coroutines.D.f(r15, r4, r1, r5)
                com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$responseJob$1 r6 = new com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2$1$responseJob$1
                com.ugreen.device.device.ipc.f r7 = r14.this$0
                long r8 = r14.$timeout
                com.ugreen.device.device.ipc.a r10 = r14.$cmd
                kotlin.jvm.functions.Function1 r11 = r14.$filter
                r12 = 0
                r6.<init>(r7, r8, r10, r11, r12)
                kotlinx.coroutines.H r15 = kotlinx.coroutines.D.f(r15, r4, r6, r5)
                r14.L$0 = r15
                r14.label = r3
                java.lang.Object r1 = r1.A(r14)
                if (r1 != r0) goto L54
                goto L88
            L54:
                r13 = r1
                r1 = r15
                r15 = r13
            L57:
                kotlin.Result r15 = (kotlin.Result) r15
                java.lang.Object r15 = r15.getValue()
                boolean r3 = kotlin.Result.m714isFailureimpl(r15)
                if (r3 == 0) goto L7e
                kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
                r1.a(r4)
                java.lang.Throwable r15 = kotlin.Result.m711exceptionOrNullimpl(r15)
                if (r15 != 0) goto L75
                java.lang.Exception r15 = new java.lang.Exception
                java.lang.String r0 = "Failed to send request"
                r15.<init>(r0)
            L75:
                kotlin.Result$Failure r15 = kotlin.f.a(r15)
                java.lang.Object r15 = kotlin.Result.m708constructorimpl(r15)
                goto L8f
            L7e:
                r14.L$0 = r4
                r14.label = r2
                java.lang.Object r15 = r1.d(r14)
                if (r15 != r0) goto L89
            L88:
                return r0
            L89:
                kotlin.Result r15 = (kotlin.Result) r15
                java.lang.Object r15 = r15.getValue()
            L8f:
                kotlin.Result r15 = kotlin.Result.m707boximpl(r15)
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.device.device.ipc.ID500ProBleServerImpl$request$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Result<b>> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$request$2(f fVar, a aVar, long j, Function1 function1, Continuation<? super ID500ProBleServerImpl$request$2> continuation) {
        super(2, continuation);
        this.this$0 = fVar;
        this.$cmd = aVar;
        this.$timeout = j;
        this.$filter = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ID500ProBleServerImpl$request$2(this.this$0, this.$cmd, this.$timeout, this.$filter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        boolean z10 = true;
        if (i3 == 0) {
            kotlin.f.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$cmd, this.$timeout, this.$filter, null);
            this.label = 1;
            obj = D.l(anonymousClass1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        Object value = ((Result) obj).getValue();
        if (Result.m715isSuccessimpl(value)) {
            try {
                b bVar = (b) value;
                if (bVar.c != 0) {
                    z10 = false;
                }
                if (!z10) {
                    throw new SetupException.ErrorCode(bVar.c);
                }
                objM708constructorimpl = Result.m708constructorimpl(bVar);
            } catch (Throwable th) {
                value = kotlin.f.a(th);
                objM708constructorimpl = Result.m708constructorimpl(value);
            }
        } else {
            objM708constructorimpl = Result.m708constructorimpl(value);
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<b>> continuation) {
        return ((ID500ProBleServerImpl$request$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

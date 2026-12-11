package com.ugreen.mimi.sdk;

import io.mimi.sdk.processing.i;
import io.mimi.sdk.processing.o;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.sdk.MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1", f = "MimiProcessingSessionManager.kt", l = {337, 261}, m = "invokeSuspend")
final class MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $token;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1(b bVar, long j, Continuation<? super MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$token = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1 mimiProcessingSessionManager$synchronizeIntensityAfterPreset$1 = new MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1(this.this$0, this.$token, continuation);
        mimiProcessingSessionManager$synchronizeIntensityAfterPreset$1.L$0 = obj;
        return mimiProcessingSessionManager$synchronizeIntensityAfterPreset$1;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a6 A[Catch: all -> 0x00af, TryCatch #3 {all -> 0x00af, blocks: (B:37:0x00a0, B:39:0x00a6, B:42:0x00b1, B:44:0x00b7, B:18:0x005e, B:20:0x0064, B:22:0x0068, B:24:0x0070), top: B:58:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:37:0x00a0, B:39:0x00a6, B:42:0x00b1, B:44:0x00b7, B:18:0x005e, B:20:0x0064, B:22:0x0068, B:24:0x0070), top: B:58:0x005e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00b7, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar;
        kotlinx.coroutines.sync.a aVar;
        long j;
        o oVar;
        p118ib.a aVar2;
        io.mimi.sdk.processing.internal.b bVar2;
        kotlinx.coroutines.sync.a aVar3;
        b bVar3;
        Object objM708constructorimpl;
        Throwable thM711exceptionOrNullimpl;
        m mVar = m.f33901a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                f.b(obj);
                B b10 = (B) this.L$0;
                bVar = this.this$0;
                kotlinx.coroutines.sync.d dVar = bVar.f29362f;
                long j2 = this.$token;
                this.L$0 = b10;
                this.L$1 = dVar;
                this.L$2 = bVar;
                this.J$0 = j2;
                this.label = 1;
                if (dVar.c(this) != coroutineSingletons) {
                    aVar = dVar;
                    j = j2;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar3 = (b) this.L$2;
                bVar = (b) this.L$1;
                aVar3 = (kotlinx.coroutines.sync.a) this.L$0;
                try {
                    f.b(obj);
                    bVar3.getClass();
                    b.l((i) obj);
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                } catch (Throwable th) {
                    th = th;
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(f.a(th));
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar3;
                        ((kotlinx.coroutines.sync.d) aVar).e(null);
                        throw th;
                    }
                }
                aVar = aVar3;
                if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                    b.c(bVar, "intensity Applicator synchronized after preset");
                }
                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    String simpleName = thM711exceptionOrNullimpl.getClass().getSimpleName();
                    bVar.getClass();
                    b.b(bVar, "intensity Applicator synchronization after preset failed: " + simpleName + ": " + b.j(thM711exceptionOrNullimpl));
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                return mVar;
            }
            j = this.J$0;
            bVar = (b) this.L$2;
            aVar = (kotlinx.coroutines.sync.a) this.L$1;
            f.b(obj);
            if (bVar.g(j) && (oVar = bVar.c) != null && (aVar2 = (p118ib.a) oVar.f31688a.f30783b) != null && (bVar2 = aVar2.c) != null) {
                try {
                    this.L$0 = aVar;
                    this.L$1 = bVar;
                    this.L$2 = bVar;
                    this.label = 2;
                    obj = bVar2.a(this);
                    if (obj != coroutineSingletons) {
                        bVar3 = bVar;
                        aVar3 = aVar;
                        bVar3.getClass();
                        b.l((i) obj);
                        objM708constructorimpl = Result.m708constructorimpl(mVar);
                        aVar = aVar3;
                        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                            b.c(bVar, "intensity Applicator synchronized after preset");
                        }
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                        if (thM711exceptionOrNullimpl != null) {
                            String simpleName2 = thM711exceptionOrNullimpl.getClass().getSimpleName();
                            bVar.getClass();
                            b.b(bVar, "intensity Applicator synchronization after preset failed: " + simpleName2 + ": " + b.j(thM711exceptionOrNullimpl));
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    aVar3 = aVar;
                    objM708constructorimpl = Result.m708constructorimpl(f.a(th));
                }
            }
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            return mVar;
        } catch (Throwable th4) {
            th = th4;
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((MimiProcessingSessionManager$synchronizeIntensityAfterPreset$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

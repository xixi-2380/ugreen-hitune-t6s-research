package com.ugreen.mimi.api;

import com.ugreen.iot.mimi.data.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$schedulePendingBindingCommit$1", f = "MimiFeatureFacade.kt", l = {717, 574}, m = "invokeSuspend")
final class DefaultMimiFeatureFacade$schedulePendingBindingCommit$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ c $scheduled;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$schedulePendingBindingCommit$1(d dVar, c cVar, Continuation<? super DefaultMimiFeatureFacade$schedulePendingBindingCommit$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$scheduled = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        DefaultMimiFeatureFacade$schedulePendingBindingCommit$1 defaultMimiFeatureFacade$schedulePendingBindingCommit$1 = new DefaultMimiFeatureFacade$schedulePendingBindingCommit$1(this.this$0, this.$scheduled, continuation);
        defaultMimiFeatureFacade$schedulePendingBindingCommit$1.L$0 = obj;
        return defaultMimiFeatureFacade$schedulePendingBindingCommit$1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d8 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:44:0x00d2, B:46:0x00d8, B:48:0x00e2, B:18:0x0066, B:20:0x006e, B:22:0x007a, B:24:0x007e, B:28:0x0087, B:31:0x0092), top: B:56:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:44:0x00d2, B:46:0x00d8, B:48:0x00e2, B:18:0x0066, B:20:0x006e, B:22:0x007a, B:24:0x007e, B:28:0x0087, B:31:0x0092), top: B:56:0x0066 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        d dVar;
        kotlinx.coroutines.sync.a aVar;
        c cVar;
        String strE;
        c cVar2;
        d dVar2;
        kotlinx.coroutines.sync.a aVar2;
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                B b10 = (B) this.L$0;
                d dVar3 = this.this$0;
                kotlinx.coroutines.sync.d dVar4 = dVar3.c;
                c cVar3 = this.$scheduled;
                this.L$0 = b10;
                this.L$1 = dVar4;
                this.L$2 = dVar3;
                this.L$3 = cVar3;
                this.label = 1;
                if (dVar4.c(this) != coroutineSingletons) {
                    dVar = dVar3;
                    aVar = dVar4;
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar2 = (c) this.L$2;
                dVar2 = (d) this.L$1;
                aVar2 = (kotlinx.coroutines.sync.a) this.L$0;
                try {
                    kotlin.f.b(obj);
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                } catch (Throwable th) {
                    th = th;
                    try {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    } catch (Throwable th2) {
                        th = th2;
                        aVar = aVar2;
                        ((kotlinx.coroutines.sync.d) aVar).e(null);
                        throw th;
                    }
                }
                aVar = aVar2;
                if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                    if (kotlin.jvm.internal.h.b(dVar2.f29323q, cVar2)) {
                        dVar2.f29323q = null;
                    }
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                return mVar;
            }
            c cVar4 = (c) this.L$3;
            d dVar5 = (d) this.L$2;
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) this.L$1;
            kotlin.f.b(obj);
            cVar = cVar4;
            dVar = dVar5;
            aVar = aVar3;
            if (kotlin.jvm.internal.h.b(dVar.f29323q, cVar)) {
                b bVar = dVar.j;
                b bVar2 = cVar.f29308a;
                K9.b bVar3 = cVar.f29309b;
                if (kotlin.jvm.internal.h.b(bVar, bVar2)) {
                    K9.b bVar4 = dVar.f29321o;
                    if (kotlin.jvm.internal.h.b(bVar4 != null ? d.q(bVar4) : null, d.q(bVar3)) && (strE = dVar.f29313e.e()) != null) {
                        try {
                            i iVar = dVar.f29310a;
                            b bVar5 = cVar.f29308a;
                            String str = bVar5.f29306a;
                            String str2 = bVar5.f29307b;
                            String str3 = bVar3.f3087h;
                            String str4 = bVar3.f3082b;
                            this.L$0 = aVar;
                            this.L$1 = dVar;
                            this.L$2 = cVar;
                            this.L$3 = null;
                            this.label = 2;
                            if (iVar.k(str, str2, str3, str4, strE, this) != coroutineSingletons) {
                                cVar2 = cVar;
                                dVar2 = dVar;
                                aVar2 = aVar;
                                objM708constructorimpl = Result.m708constructorimpl(mVar);
                                aVar = aVar2;
                                if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                                    if (kotlin.jvm.internal.h.b(dVar2.f29323q, cVar2)) {
                                        dVar2.f29323q = null;
                                    }
                                }
                            }
                            return coroutineSingletons;
                        } catch (Throwable th3) {
                            th = th3;
                            cVar2 = cVar;
                            dVar2 = dVar;
                            aVar2 = aVar;
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                        }
                    }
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
        return ((DefaultMimiFeatureFacade$schedulePendingBindingCommit$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

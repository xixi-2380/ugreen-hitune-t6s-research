package com.ugreen.mimi.api;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$1", f = "MimiFeatureFacade.kt", l = {439}, m = "invokeSuspend")
final class DefaultMimiFeatureFacade$startIdentityObservation$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $account;
    final /* synthetic */ long $generation;
    final /* synthetic */ String $initialAnonymousId;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "anonymousId", "Lkotlin/m;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$1$1", f = "MimiFeatureFacade.kt", l = {717, 454, 727}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ b $account;
        final /* synthetic */ long $generation;
        final /* synthetic */ Ref$ObjectRef<String> $observedAnonymousId;
        long J$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, b bVar, long j, Ref$ObjectRef<String> ref$ObjectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dVar;
            this.$account = bVar;
            this.$generation = j;
            this.$observedAnonymousId = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$account, this.$generation, this.$observedAnonymousId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x009d A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #2 {all -> 0x00af, blocks: (B:28:0x0097, B:30:0x009d), top: B:76:0x0097 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e3 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:45:0x00dd, B:47:0x00e3, B:49:0x00e7, B:51:0x00f1, B:53:0x00f7, B:57:0x00ff, B:59:0x0105, B:64:0x0113, B:66:0x0119), top: B:74:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:45:0x00dd, B:47:0x00e3, B:49:0x00e7, B:51:0x00f1, B:53:0x00f7, B:57:0x00ff, B:59:0x0105, B:64:0x0113, B:66:0x0119), top: B:74:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00f1 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:45:0x00dd, B:47:0x00e3, B:49:0x00e7, B:51:0x00f1, B:53:0x00f7, B:57:0x00ff, B:59:0x0105, B:64:0x0113, B:66:0x0119), top: B:74:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:53:0x00f7 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:45:0x00dd, B:47:0x00e3, B:49:0x00e7, B:51:0x00f1, B:53:0x00f7, B:57:0x00ff, B:59:0x0105, B:64:0x0113, B:66:0x0119), top: B:74:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:62:0x0110  */
        /* JADX WARN: Code duplicated, block: B:64:0x0113 A[Catch: all -> 0x00fc, TryCatch #1 {all -> 0x00fc, blocks: (B:45:0x00dd, B:47:0x00e3, B:49:0x00e7, B:51:0x00f1, B:53:0x00f7, B:57:0x00ff, B:59:0x0105, B:64:0x0113, B:66:0x0119), top: B:74:0x00dd }] */
        /* JADX WARN: Code duplicated, block: B:65:0x0118  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.Object, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            b bVar;
            long j;
            d dVar2;
            b bVar2;
            long j2;
            kotlinx.coroutines.sync.a aVar;
            kotlinx.coroutines.sync.a aVar2;
            Throwable th;
            kotlinx.coroutines.sync.a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            String str;
            kotlinx.coroutines.sync.a aVar5;
            a aVar6;
            a aVarA;
            String str2;
            K9.b bVar3;
            String strQ;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            if (i3 == 0) {
                kotlin.f.b(obj);
                ?? r8 = (String) this.L$0;
                if (d.c(this.this$0, this.$account, this.$generation) && !kotlin.jvm.internal.h.b(r8, this.$observedAnonymousId.element)) {
                    Ref$ObjectRef<String> ref$ObjectRef = this.$observedAnonymousId;
                    String str3 = ref$ObjectRef.element;
                    ref$ObjectRef.element = r8;
                    if (r8 != 0) {
                        dVar = this.this$0;
                        kotlinx.coroutines.sync.d dVar3 = dVar.c;
                        b bVar4 = this.$account;
                        long j3 = this.$generation;
                        this.L$0 = r8;
                        this.L$1 = dVar3;
                        this.L$2 = dVar;
                        this.L$3 = bVar4;
                        this.J$0 = j3;
                        this.label = 3;
                        if (dVar3.c(this) != coroutineSingletons) {
                            bVar = bVar4;
                            j = j3;
                            aVar5 = dVar3;
                            str = r8;
                            if (d.c(dVar, bVar, j)) {
                                aVar6 = dVar.f29325s;
                                if (aVar6 == null) {
                                    aVarA = null;
                                } else {
                                    if (aVar6.f29303a.equals(bVar.c)) {
                                        str2 = aVar6.f29304b;
                                        bVar3 = dVar.f29321o;
                                        if (bVar3 != null) {
                                            strQ = d.q(bVar3);
                                        } else {
                                            strQ = null;
                                        }
                                        if (kotlin.jvm.internal.h.b(str2, strQ)) {
                                            aVar6 = null;
                                        } else {
                                            aVar6 = null;
                                        }
                                    } else {
                                        aVar6 = null;
                                    }
                                    if (aVar6 != null) {
                                        aVarA = a.a(aVar6, str);
                                    } else {
                                        aVarA = null;
                                    }
                                }
                                dVar.f29325s = aVarA;
                                dVar.p();
                            }
                            return mVar;
                        }
                    } else if (str3 != null) {
                        dVar2 = this.this$0;
                        kotlinx.coroutines.sync.d dVar4 = dVar2.c;
                        b bVar5 = this.$account;
                        long j9 = this.$generation;
                        this.L$0 = dVar4;
                        this.L$1 = dVar2;
                        this.L$2 = bVar5;
                        this.J$0 = j9;
                        this.label = 1;
                        if (dVar4.c(this) != coroutineSingletons) {
                            bVar2 = bVar5;
                            j2 = j9;
                            aVar = dVar4;
                            aVar4 = aVar;
                            if (d.c(dVar2, bVar2, j2)) {
                                this.L$0 = aVar;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 2;
                                if (d.b(dVar2, bVar2, this) != coroutineSingletons) {
                                    aVar3 = aVar;
                                    aVar4 = aVar3;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                return mVar;
            }
            if (i3 == 1) {
                j2 = this.J$0;
                bVar2 = (b) this.L$2;
                dVar2 = (d) this.L$1;
                kotlinx.coroutines.sync.a aVar7 = (kotlinx.coroutines.sync.a) this.L$0;
                kotlin.f.b(obj);
                aVar = aVar7;
                try {
                    aVar4 = aVar;
                    if (d.c(dVar2, bVar2, j2)) {
                        this.L$0 = aVar;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 2;
                        if (d.b(dVar2, bVar2, this) != coroutineSingletons) {
                            aVar3 = aVar;
                            aVar4 = aVar3;
                        }
                        return coroutineSingletons;
                    }
                } catch (Throwable th2) {
                    aVar2 = aVar;
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    bVar = (b) this.L$3;
                    dVar = (d) this.L$2;
                    kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) this.L$1;
                    String str4 = (String) this.L$0;
                    kotlin.f.b(obj);
                    aVar5 = aVar8;
                    str = str4;
                    try {
                        if (d.c(dVar, bVar, j)) {
                            aVar6 = dVar.f29325s;
                            if (aVar6 == null) {
                                aVarA = null;
                            } else {
                                if (aVar6.f29303a.equals(bVar.c)) {
                                    str2 = aVar6.f29304b;
                                    bVar3 = dVar.f29321o;
                                    if (bVar3 != null) {
                                        strQ = d.q(bVar3);
                                    } else {
                                        strQ = null;
                                    }
                                    if (kotlin.jvm.internal.h.b(str2, strQ) || !dVar.f29317i.h(aVar6.f29305d)) {
                                        aVar6 = null;
                                    }
                                } else {
                                    aVar6 = null;
                                }
                                if (aVar6 != null) {
                                    aVarA = a.a(aVar6, str);
                                } else {
                                    aVarA = null;
                                }
                            }
                            dVar.f29325s = aVarA;
                            dVar.p();
                        }
                        return mVar;
                    } finally {
                        ((kotlinx.coroutines.sync.d) aVar5).e(null);
                    }
                }
                aVar2 = (kotlinx.coroutines.sync.a) this.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar3 = aVar2;
                    aVar4 = aVar3;
                } catch (Throwable th3) {
                    th = th3;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            ((kotlinx.coroutines.sync.d) aVar4).e(null);
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(str, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$startIdentityObservation$1(String str, d dVar, b bVar, long j, Continuation<? super DefaultMimiFeatureFacade$startIdentityObservation$1> continuation) {
        super(2, continuation);
        this.$initialAnonymousId = str;
        this.this$0 = dVar;
        this.$account = bVar;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DefaultMimiFeatureFacade$startIdentityObservation$1(this.$initialAnonymousId, this.this$0, this.$account, this.$generation, continuation);
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m mVar = m.f33901a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = this.$initialAnonymousId;
        d dVar = this.this$0;
        com.ugreen.mimi.sdk.d dVar2 = dVar.f29313e;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, this.$account, this.$generation, ref$ObjectRef, null);
        this.label = 1;
        if (!dVar2.f29373g) {
            throw new IllegalStateException("Mimi SDK has not been started");
        }
        Object objC = io.mimi.sdk.common.observable.e.a(((io.mimi.sdk.core.internal.user.a) io.mimi.sdk.core.d.f31337b.e()).f31629h).c(new com.ugreen.mimi.sdk.c(anonymousClass1, dVar2, 0), this);
        if (objC != coroutineSingletons) {
            objC = mVar;
        }
        return objC == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DefaultMimiFeatureFacade$startIdentityObservation$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

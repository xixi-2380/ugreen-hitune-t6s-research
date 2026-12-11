package com.ugreen.mimi.api;

import K9.l;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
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
@Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$2", f = "MimiFeatureFacade.kt", l = {480}, m = "invokeSuspend")
final class DefaultMimiFeatureFacade$startIdentityObservation$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $account;
    final /* synthetic */ long $generation;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "currentResultIds", "Lkotlin/m;", "<anonymous>", "(Ljava/util/Set;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.mimi.api.DefaultMimiFeatureFacade$startIdentityObservation$2$1", f = "MimiFeatureFacade.kt", l = {717, 492}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ b $account;
        final /* synthetic */ long $generation;
        final /* synthetic */ Ref$ObjectRef<Set<String>> $presetResultIds;
        long J$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, b bVar, long j, Ref$ObjectRef<Set<String>> ref$ObjectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dVar;
            this.$account = bVar;
            this.$generation = j;
            this.$presetResultIds = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$account, this.$generation, this.$presetResultIds, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v11 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v9, types: [T] */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r8;
            long j;
            d dVar;
            Ref$ObjectRef<Set<String>> ref$ObjectRef;
            b bVar;
            ?? r14;
            kotlinx.coroutines.sync.a aVar;
            l lVar;
            kotlinx.coroutines.sync.a aVar2;
            d dVar2;
            kotlinx.coroutines.sync.a aVar3;
            ?? r10;
            kotlinx.coroutines.sync.a aVar4;
            kotlinx.coroutines.sync.a aVar5;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            m mVar = m.f33901a;
            try {
                try {
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        Set set = (Set) this.L$0;
                        if (!d.c(this.this$0, this.$account, this.$generation)) {
                            return mVar;
                        }
                        d dVar3 = this.this$0;
                        kotlinx.coroutines.sync.d dVar4 = dVar3.c;
                        b bVar2 = this.$account;
                        long j2 = this.$generation;
                        Ref$ObjectRef<Set<String>> ref$ObjectRef2 = this.$presetResultIds;
                        this.L$0 = set;
                        this.L$1 = dVar4;
                        this.L$2 = dVar3;
                        this.L$3 = bVar2;
                        this.L$4 = ref$ObjectRef2;
                        this.J$0 = j2;
                        this.label = 1;
                        if (dVar4.c(this) != coroutineSingletons) {
                            j = j2;
                            dVar = dVar3;
                            ref$ObjectRef = ref$ObjectRef2;
                            bVar = bVar2;
                            aVar = dVar4;
                            r14 = set;
                        }
                        return coroutineSingletons;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        lVar = (l) this.L$4;
                        ref$ObjectRef = (Ref$ObjectRef) this.L$3;
                        dVar2 = (d) this.L$2;
                        aVar2 = (kotlinx.coroutines.sync.a) this.L$1;
                        Set set2 = (Set) this.L$0;
                        try {
                            kotlin.f.b(obj);
                            aVar3 = aVar2;
                            r10 = set2;
                            dVar = dVar2;
                            r14 = r10;
                            aVar = aVar3;
                            ref$ObjectRef.element = r14;
                            dVar.p();
                            aVar5 = aVar;
                            aVar4 = aVar5;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Throwable unused) {
                            dVar2.f29314f.k(lVar);
                            aVar4 = aVar2;
                        }
                        ((kotlinx.coroutines.sync.d) aVar4).e(null);
                        return mVar;
                    }
                    long j3 = this.J$0;
                    ref$ObjectRef = (Ref$ObjectRef) this.L$4;
                    bVar = (b) this.L$3;
                    dVar = (d) this.L$2;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.L$1;
                    Set set3 = (Set) this.L$0;
                    kotlin.f.b(obj);
                    r14 = set3;
                    j = j3;
                    aVar = aVar6;
                    aVar5 = aVar;
                    if (d.c(dVar, bVar, j)) {
                        Iterable iterable = (Iterable) r14;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it = iterable.iterator();
                            while (it.hasNext()) {
                                if (!ref$ObjectRef.element.contains((String) it.next())) {
                                    l lVar2 = (l) dVar.f29314f.getValue();
                                    try {
                                        com.ugreen.mimi.sdk.b bVar3 = dVar.f29317i;
                                        this.L$0 = r14;
                                        this.L$1 = aVar;
                                        this.L$2 = dVar;
                                        this.L$3 = ref$ObjectRef;
                                        this.L$4 = lVar2;
                                        this.label = 2;
                                        if (bVar3.i(this) != coroutineSingletons) {
                                            aVar3 = aVar;
                                            dVar2 = dVar;
                                            r10 = r14;
                                            dVar = dVar2;
                                            r14 = r10;
                                            aVar = aVar3;
                                            break;
                                        }
                                        return coroutineSingletons;
                                    } catch (CancellationException e11) {
                                        throw e11;
                                    } catch (Throwable unused2) {
                                        lVar = lVar2;
                                        aVar2 = aVar;
                                        dVar2 = dVar;
                                        dVar2.f29314f.k(lVar);
                                        aVar4 = aVar2;
                                    }
                                }
                            }
                        }
                        ref$ObjectRef.element = r14;
                        dVar.p();
                        aVar5 = aVar;
                    }
                    aVar4 = aVar5;
                    ((kotlinx.coroutines.sync.d) aVar4).e(null);
                    return mVar;
                } catch (Throwable th) {
                    th = th;
                    r8 = aVar;
                    ((kotlinx.coroutines.sync.d) r8).e(null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r8 = 1;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Set<String> set, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(set, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultMimiFeatureFacade$startIdentityObservation$2(d dVar, b bVar, long j, Continuation<? super DefaultMimiFeatureFacade$startIdentityObservation$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$account = bVar;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DefaultMimiFeatureFacade$startIdentityObservation$2(this.this$0, this.$account, this.$generation, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        ref$ObjectRef.element = !this.this$0.f29313e.f29373g ? EmptySet.INSTANCE : com.ugreen.mimi.sdk.d.n((MimiTestResults) ((Oa.a) ((fb.a) io.mimi.sdk.core.d.f31337b.d()).f30396g.f31322a.getValue()).f3916a);
        d dVar = this.this$0;
        com.ugreen.mimi.sdk.d dVar2 = dVar.f29313e;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(dVar, this.$account, this.$generation, ref$ObjectRef, null);
        this.label = 1;
        if (!dVar2.f29373g) {
            throw new IllegalStateException("Mimi SDK has not been started");
        }
        Object objC = io.mimi.sdk.common.observable.e.a(((fb.a) io.mimi.sdk.core.d.f31337b.d()).f30396g).c(new com.ugreen.mimi.sdk.c(anonymousClass1, dVar2, 1), this);
        if (objC != coroutineSingletons) {
            objC = mVar;
        }
        return objC == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DefaultMimiFeatureFacade$startIdentityObservation$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}

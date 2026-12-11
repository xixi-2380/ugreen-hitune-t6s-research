package io.mimi.sdk.processing.internal;

import io.mimi.sdk.processing.ProcessingParameterApplicatorFailedException;
import io.mimi.sdk.processing.d;
import io.mimi.sdk.processing.e;
import io.mimi.sdk.processing.f;
import io.mimi.sdk.processing.g;
import io.mimi.sdk.processing.j;
import io.mimi.sdk.processing.k;
import io.mimi.sdk.processing.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f31670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f31671b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f31672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.mimi.sdk.common.observable.c f31673e;

    /* JADX WARN: Type inference failed for: r3v2, types: [io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$observable$1, kotlin.jvm.internal.Lambda] */
    public b(Object obj, Function2 applicator, long j, Function1 function1, d dVar, String str) {
        h.g(applicator, "applicator");
        this.f31670a = function1;
        this.f31671b = dVar;
        this.c = str;
        this.f31672d = new c(new a(obj), applicator, j);
        io.mimi.sdk.common.observable.c cVar = new io.mimi.sdk.common.observable.c(new j(obj, k.f31682b), str);
        cVar.f31324d = new Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$observable$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((j) obj2);
                return m.f33901a;
            }

            public final void invoke(j it) {
                h.g(it, "it");
                Function1 function2 = this.this$0.f31670a;
                if (function2 != null) {
                    function2.invoke(it.f31680a);
                }
            }
        };
        this.f31673e = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        if (r8 == r2) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(io.mimi.sdk.processing.internal.b r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            io.mimi.sdk.processing.f r0 = r6.f31671b
            boolean r1 = r8 instanceof io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$1
            if (r1 == 0) goto L15
            r1 = r8
            io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$1 r1 = (io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$1 r1 = new io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$1
            r1.<init>(r6, r8)
        L1a:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L4a
            if (r3 == r5) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r6 = r1.L$0
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L32
            goto Lae
        L32:
            r6 = move-exception
            goto Lb1
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            java.lang.Object r6 = r1.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r1.L$0
            io.mimi.sdk.processing.internal.b r6 = (io.mimi.sdk.processing.internal.b) r6
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L32
            goto L9f
        L4a:
            kotlin.f.b(r8)
            if (r0 != 0) goto L85
            io.mimi.sdk.processing.ProcessingParameterDataSourceUndefinedException r8 = new io.mimi.sdk.processing.ProcessingParameterDataSourceUndefinedException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProcessingParameter: ("
            r0.<init>(r1)
            java.lang.String r1 = r6.c
            if (r1 != 0) goto L64
            int r6 = r6.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
        L64:
            java.lang.String r6 = java.lang.String.valueOf(r1)
            r0.append(r6)
            java.lang.String r6 = ") is not configured with a data source"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r8.<init>(r6)
            io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$2 r6 = new io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$2
            r6.<init>()
            r7.invoke(r6)
            io.mimi.sdk.processing.g r6 = new io.mimi.sdk.processing.g
            r6.<init>(r8)
            return r6
        L85:
            io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3 r8 = new kotlin.jvm.functions.Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3
                static {
                    /*
                        io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3 r0 = new io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3) io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3.INSTANCE io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                public final io.mimi.sdk.processing.j invoke(io.mimi.sdk.processing.j r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.h.g(r3, r0)
                        io.mimi.sdk.processing.k r0 = io.mimi.sdk.processing.k.c
                        java.lang.Object r3 = r3.f31680a
                        io.mimi.sdk.processing.j r1 = new io.mimi.sdk.processing.j
                        r1.<init>(r3, r0)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3.invoke(io.mimi.sdk.processing.j):io.mimi.sdk.processing.j");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        io.mimi.sdk.processing.j r1 = (io.mimi.sdk.processing.j) r1
                        io.mimi.sdk.processing.j r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$3.invoke(java.lang.Object):java.lang.Object");
                }
            }     // Catch: java.lang.Exception -> L32
            r7.invoke(r8)     // Catch: java.lang.Exception -> L32
            java.lang.Object r8 = r6.getValue()     // Catch: java.lang.Exception -> L32
            r1.L$0 = r6     // Catch: java.lang.Exception -> L32
            r1.L$1 = r7     // Catch: java.lang.Exception -> L32
            r1.label = r5     // Catch: java.lang.Exception -> L32
            io.mimi.sdk.core.internal.processing.datasource.a r0 = (io.mimi.sdk.core.internal.processing.datasource.a) r0     // Catch: java.lang.Exception -> L32
            io.mimi.sdk.processing.model.Personalization$PersonalizationPreset r8 = (io.mimi.sdk.processing.model.Personalization.PersonalizationPreset) r8     // Catch: java.lang.Exception -> L32
            java.lang.Object r8 = r0.a(r8, r1)     // Catch: java.lang.Exception -> L32
            if (r8 != r2) goto L9f
            goto Lad
        L9f:
            r1.L$0 = r7     // Catch: java.lang.Exception -> L32
            r0 = 0
            r1.L$1 = r0     // Catch: java.lang.Exception -> L32
            r1.label = r4     // Catch: java.lang.Exception -> L32
            r0 = 0
            java.lang.Object r8 = r6.d(r8, r0, r7, r1)     // Catch: java.lang.Exception -> L32
            if (r8 != r2) goto Lae
        Lad:
            return r2
        Lae:
            io.mimi.sdk.processing.i r8 = (io.mimi.sdk.processing.i) r8     // Catch: java.lang.Exception -> L32
            return r8
        Lb1:
            io.mimi.sdk.processing.ProcessingParameterDataSourceException r8 = new io.mimi.sdk.processing.ProcessingParameterDataSourceException
            r8.<init>(r6)
            io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$4 r6 = new io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$loadAndApply$4
            r6.<init>()
            r7.invoke(r6)
            io.mimi.sdk.processing.g r6 = new io.mimi.sdk.processing.g
            r6.<init>(r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.processing.internal.b.b(io.mimi.sdk.processing.internal.b, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.mimi.sdk.processing.e
    public final Object a(Continuation continuation) {
        return this.f31673e.d("synchronizeApplicators", new MimiProcessingParameterImpl$synchronizeApplicator$2(this, null), continuation);
    }

    public final Object c(Continuation continuation) {
        return this.f31673e.d("load", new MimiProcessingParameterImpl$load$2(this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(final Object obj, boolean z10, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        MimiProcessingParameterImpl$performApply$1 mimiProcessingParameterImpl$performApply$1;
        if (continuationImpl instanceof MimiProcessingParameterImpl$performApply$1) {
            mimiProcessingParameterImpl$performApply$1 = (MimiProcessingParameterImpl$performApply$1) continuationImpl;
            int i3 = mimiProcessingParameterImpl$performApply$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiProcessingParameterImpl$performApply$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiProcessingParameterImpl$performApply$1 = new MimiProcessingParameterImpl$performApply$1(this, continuationImpl);
            }
        } else {
            mimiProcessingParameterImpl$performApply$1 = new MimiProcessingParameterImpl$performApply$1(this, continuationImpl);
        }
        Object objB = mimiProcessingParameterImpl$performApply$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiProcessingParameterImpl$performApply$1.label;
        io.mimi.sdk.processing.h hVar = io.mimi.sdk.processing.h.f31668a;
        if (i10 == 0) {
            kotlin.f.b(objB);
            c cVar = this.f31672d;
            if (cVar.f31674a.equals(new a(obj)) && !z10) {
                function1.invoke(new Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$performApply$2
                    @Override // kotlin.jvm.functions.Function1
                    public final j invoke(j it) {
                        h.g(it, "it");
                        return new j(it.f31680a, k.f31682b);
                    }
                });
                return hVar;
            }
            function1.invoke(new Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$performApply$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final j invoke(j it) {
                    h.g(it, "it");
                    return new j(it.f31680a, new l(obj));
                }
            });
            mimiProcessingParameterImpl$performApply$1.L$0 = obj;
            mimiProcessingParameterImpl$performApply$1.L$1 = function1;
            mimiProcessingParameterImpl$performApply$1.label = 1;
            objB = cVar.b(obj, mimiProcessingParameterImpl$performApply$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) mimiProcessingParameterImpl$performApply$1.L$1;
            obj = mimiProcessingParameterImpl$performApply$1.L$0;
            kotlin.f.b(objB);
        }
        io.mimi.sdk.processing.c cVar2 = (io.mimi.sdk.processing.c) objB;
        if (!(cVar2 instanceof io.mimi.sdk.processing.a)) {
            function1.invoke(new Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$performApply$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final j invoke(j it) {
                    h.g(it, "it");
                    return new j(obj, k.f31682b);
                }
            });
            return hVar;
        }
        final ProcessingParameterApplicatorFailedException processingParameterApplicatorFailedException = new ProcessingParameterApplicatorFailedException(((io.mimi.sdk.processing.a) cVar2).f31663a);
        function1.invoke(new Function1() { // from class: io.mimi.sdk.processing.internal.MimiProcessingParameterImpl$performApply$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final j invoke(j it) {
                h.g(it, "it");
                return new j(it.f31680a, new io.mimi.sdk.processing.m(obj, processingParameterApplicatorFailedException));
            }
        });
        return new g(processingParameterApplicatorFailedException);
    }

    @Override // io.mimi.sdk.processing.e
    public final Object e(Object obj, ContinuationImpl continuationImpl) {
        return this.f31673e.d("apply", new MimiProcessingParameterImpl$apply$2(this, obj, null), continuationImpl);
    }

    @Override // io.mimi.sdk.processing.e
    public final Object f(Function1 function1, Continuation continuation) {
        CoroutineSingletons coroutineSingletonsC = this.f31673e.c(null, new io.mimi.sdk.common.observable.d(function1, 1), continuation);
        return coroutineSingletonsC == CoroutineSingletons.COROUTINE_SUSPENDED ? coroutineSingletonsC : m.f33901a;
    }

    @Override // io.mimi.sdk.processing.e
    public final Object getValue() {
        return ((j) this.f31673e.f31322a.getValue()).f31680a;
    }
}

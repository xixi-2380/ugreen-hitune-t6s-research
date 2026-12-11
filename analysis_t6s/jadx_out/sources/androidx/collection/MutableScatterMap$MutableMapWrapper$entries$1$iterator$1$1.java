package androidx.collection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"K", "V", "Lkotlin/sequences/l;", "", "Lkotlin/m;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", l = {1328}, m = "invokeSuspend")
final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 extends RestrictedSuspendLambda implements Function2 {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ t this$0;
    final /* synthetic */ s this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(t tVar, s sVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 = new MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(this.this$0, null, continuation);
        mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.L$0 = obj;
        return mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0057 -> B:26:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0059 -> B:18:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006f -> B:21:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r14.label
            r1 = 0
            r2 = 8
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 != r3) goto L30
            int r0 = r14.I$3
            int r4 = r14.I$2
            long r5 = r14.J$0
            int r7 = r14.I$1
            int r8 = r14.I$0
            java.lang.Object r9 = r14.L$3
            long[] r9 = (long[]) r9
            java.lang.Object r10 = r14.L$2
            androidx.collection.t r10 = (androidx.collection.t) r10
            java.lang.Object r10 = r14.L$1
            if (r10 != 0) goto L2a
            java.lang.Object r10 = r14.L$0
            kotlin.sequences.l r10 = (kotlin.sequences.l) r10
            kotlin.f.b(r15)
            goto L71
        L2a:
            java.lang.ClassCastException r15 = new java.lang.ClassCastException
            r15.<init>()
            throw r15
        L30:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L38:
            kotlin.f.b(r15)
            java.lang.Object r15 = r14.L$0
            kotlin.sequences.l r15 = (kotlin.sequences.l) r15
            androidx.collection.t r15 = r14.this$0
            long[] r15 = r15.f8093a
            int r0 = r15.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L80
            r4 = r1
        L49:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L7b
            int r7 = r4 - r0
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = r7
            r7 = r4
            r4 = r8
            r9 = r15
            r8 = r0
            r0 = r1
        L66:
            if (r0 >= r4) goto L76
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 < 0) goto L74
        L71:
            long r5 = r5 >> r2
            int r0 = r0 + r3
            goto L66
        L74:
            r15 = 0
            throw r15
        L76:
            if (r4 != r2) goto L80
            r4 = r7
            r0 = r8
            r15 = r9
        L7b:
            if (r4 == r0) goto L80
            int r4 = r4 + 1
            goto L49
        L80:
            kotlin.m r15 = kotlin.m.f33901a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlin.sequences.l lVar, Continuation<? super kotlin.m> continuation) {
        return ((MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1) create(lVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

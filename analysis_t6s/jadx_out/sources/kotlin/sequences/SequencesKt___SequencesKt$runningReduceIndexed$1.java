package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "Lkotlin/sequences/l;", "Lkotlin/m;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", l = {2509, 2513}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ p051dc.o $operation;
    final /* synthetic */ j $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(j jVar, p051dc.o oVar, Continuation<? super SequencesKt___SequencesKt$runningReduceIndexed$1> continuation) {
        super(2, continuation);
        this.$this_runningReduceIndexed = jVar;
        this.$operation = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, continuation);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Iterator it;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        int i10 = 1;
        if (i3 == 0) {
            kotlin.f.b(obj);
            lVar = (l) this.L$0;
            it = this.$this_runningReduceIndexed.iterator();
            if (it.hasNext()) {
                next = it.next();
                this.L$0 = lVar;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 1;
                if (lVar.a(next, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return kotlin.m.f33901a;
        }
        if (i3 == 1) {
            next = this.L$2;
            it = (Iterator) this.L$1;
            lVar = (l) this.L$0;
            kotlin.f.b(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.I$0;
            Object obj2 = this.L$2;
            it = (Iterator) this.L$1;
            lVar = (l) this.L$0;
            kotlin.f.b(obj);
            i10 = i11;
            next = obj2;
        }
        while (it.hasNext()) {
            p051dc.o oVar = this.$operation;
            int i12 = i10 + 1;
            if (i10 < 0) {
                t.g0();
                throw null;
            }
            Object objInvoke = oVar.invoke(new Integer(i10), next, it.next());
            this.L$0 = lVar;
            this.L$1 = it;
            this.L$2 = objInvoke;
            this.I$0 = i12;
            this.label = 2;
            if (lVar.a(objInvoke, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            next = objInvoke;
            i10 = i12;
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(l lVar, Continuation<? super kotlin.m> continuation) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(lVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}

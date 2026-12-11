package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "singleOrNull")
final class FlowKt__ReduceKt$singleOrNull$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$singleOrNull$1(Continuation<? super FlowKt__ReduceKt$singleOrNull$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2075e0 c2075e0;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e10;
        T t3;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        T t8 = (T) kotlinx.coroutines.flow.internal.b.f35227b;
        int i10 = i3 - Integer.MIN_VALUE;
        this.label = i10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2075e0 = (C2075e0) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            try {
                kotlin.f.b(obj);
            } catch (AbortFlowException e11) {
                e10 = e11;
                if (e10.owner != c2075e0) {
                    throw e10;
                }
            }
            t3 = ref$ObjectRef.element;
            if (t3 == t8) {
                return null;
            }
            return t3;
        }
        kotlin.f.b(obj);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = t8;
        c2075e0 = new C2075e0(ref$ObjectRef2);
        try {
            this.L$0 = ref$ObjectRef2;
            this.L$1 = c2075e0;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e12) {
            ref$ObjectRef = ref$ObjectRef2;
            e10 = e12;
        }
        if (e10.owner != c2075e0) {
            throw e10;
        }
        t3 = ref$ObjectRef.element;
        if (t3 == t8) {
            return null;
        }
        return t3;
    }
}

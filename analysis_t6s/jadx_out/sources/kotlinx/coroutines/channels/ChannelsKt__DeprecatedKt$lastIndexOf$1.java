package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {517}, m = "lastIndexOf")
final class ChannelsKt__DeprecatedKt$lastIndexOf$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastIndexOf$1(Continuation<? super ChannelsKt__DeprecatedKt$lastIndexOf$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelsKt__DeprecatedKt$lastIndexOf$1<E> channelsKt__DeprecatedKt$lastIndexOf$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            channelsKt__DeprecatedKt$lastIndexOf$1 = this;
        } else {
            channelsKt__DeprecatedKt$lastIndexOf$1 = new ChannelsKt__DeprecatedKt$lastIndexOf$1<>(this);
        }
        Object objA = channelsKt__DeprecatedKt$lastIndexOf$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelsKt__DeprecatedKt$lastIndexOf$1.label;
        r rVar = null;
        if (i10 == 0) {
            kotlin.f.b(objA);
            new Ref$IntRef().element = -1;
            new Ref$IntRef();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) channelsKt__DeprecatedKt$lastIndexOf$1.L$4;
            r rVar2 = (r) channelsKt__DeprecatedKt$lastIndexOf$1.L$3;
            Ref$IntRef ref$IntRef = (Ref$IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$2;
            Ref$IntRef ref$IntRef2 = (Ref$IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$1;
            Object obj2 = channelsKt__DeprecatedKt$lastIndexOf$1.L$0;
            try {
                kotlin.f.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    if (kotlin.jvm.internal.h.b(obj2, bVar.c())) {
                        ref$IntRef2.element = ref$IntRef.element;
                    }
                    ref$IntRef.element++;
                    channelsKt__DeprecatedKt$lastIndexOf$1.L$0 = obj2;
                    channelsKt__DeprecatedKt$lastIndexOf$1.L$1 = ref$IntRef2;
                    channelsKt__DeprecatedKt$lastIndexOf$1.L$2 = ref$IntRef;
                    channelsKt__DeprecatedKt$lastIndexOf$1.L$3 = rVar2;
                    channelsKt__DeprecatedKt$lastIndexOf$1.L$4 = bVar;
                    channelsKt__DeprecatedKt$lastIndexOf$1.label = 1;
                    objA = bVar.a(channelsKt__DeprecatedKt$lastIndexOf$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                rVar2.a(null);
                return new Integer(ref$IntRef2.element);
            } catch (Throwable th2) {
                th = th2;
                rVar = rVar2;
            }
        }
        try {
            throw th;
        } catch (Throwable th3) {
            l.e(rVar, th);
            throw th3;
        }
    }
}

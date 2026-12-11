package kotlinx.coroutines.channels;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = Opcodes.ARETURN)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {82}, m = "consumeEach")
final class ChannelsKt__Channels_commonKt$consumeEach$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$consumeEach$1(Continuation<? super ChannelsKt__Channels_commonKt$consumeEach$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelsKt__Channels_commonKt$consumeEach$1<E> channelsKt__Channels_commonKt$consumeEach$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            channelsKt__Channels_commonKt$consumeEach$1 = this;
        } else {
            channelsKt__Channels_commonKt$consumeEach$1 = new ChannelsKt__Channels_commonKt$consumeEach$1<>(this);
        }
        Object objA = channelsKt__Channels_commonKt$consumeEach$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelsKt__Channels_commonKt$consumeEach$1.label;
        r rVar = null;
        if (i10 == 0) {
            kotlin.f.b(objA);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) channelsKt__Channels_commonKt$consumeEach$1.L$2;
            r rVar2 = (r) channelsKt__Channels_commonKt$consumeEach$1.L$1;
            Function1 function1 = (Function1) channelsKt__Channels_commonKt$consumeEach$1.L$0;
            try {
                kotlin.f.b(objA);
                while (((Boolean) objA).booleanValue()) {
                    function1.invoke(bVar.c());
                    channelsKt__Channels_commonKt$consumeEach$1.L$0 = function1;
                    channelsKt__Channels_commonKt$consumeEach$1.L$1 = rVar2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$2 = bVar;
                    channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                    objA = bVar.a(channelsKt__Channels_commonKt$consumeEach$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                rVar2.a(null);
                return kotlin.m.f33901a;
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

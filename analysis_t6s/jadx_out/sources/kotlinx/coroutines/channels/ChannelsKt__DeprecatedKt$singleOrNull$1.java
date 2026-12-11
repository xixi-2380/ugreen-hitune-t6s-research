package kotlinx.coroutines.channels;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {179, Opcodes.INVOKEVIRTUAL}, m = "singleOrNull")
final class ChannelsKt__DeprecatedKt$singleOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$singleOrNull$1(Continuation<? super ChannelsKt__DeprecatedKt$singleOrNull$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelsKt__DeprecatedKt$singleOrNull$1<E> channelsKt__DeprecatedKt$singleOrNull$1;
        Object obj2;
        r rVar;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            channelsKt__DeprecatedKt$singleOrNull$1 = this;
        } else {
            channelsKt__DeprecatedKt$singleOrNull$1 = new ChannelsKt__DeprecatedKt$singleOrNull$1<>(this);
        }
        Object obj3 = channelsKt__DeprecatedKt$singleOrNull$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelsKt__DeprecatedKt$singleOrNull$1.label;
        r rVar2 = null;
        if (i10 != 0) {
            if (i10 == 1) {
                b bVar = (b) channelsKt__DeprecatedKt$singleOrNull$1.L$1;
                r rVar3 = (r) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
                try {
                    kotlin.f.b(obj3);
                    if (!((Boolean) obj3).booleanValue()) {
                        rVar3.a(null);
                        return null;
                    }
                    Object objC = bVar.c();
                    channelsKt__DeprecatedKt$singleOrNull$1.L$0 = rVar3;
                    channelsKt__DeprecatedKt$singleOrNull$1.L$1 = objC;
                    channelsKt__DeprecatedKt$singleOrNull$1.label = 2;
                    Object objA = bVar.a(channelsKt__DeprecatedKt$singleOrNull$1);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj2 = objC;
                    obj3 = objA;
                    rVar = rVar3;
                } catch (Throwable th) {
                    th = th;
                    rVar2 = rVar3;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = channelsKt__DeprecatedKt$singleOrNull$1.L$1;
                rVar = (r) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
                try {
                    kotlin.f.b(obj3);
                } catch (Throwable th2) {
                    th = th2;
                    rVar2 = rVar;
                }
            }
            if (((Boolean) obj3).booleanValue()) {
                rVar.a(null);
                return null;
            }
            rVar.a(null);
            return obj2;
        }
        kotlin.f.b(obj3);
        try {
            throw null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            throw th;
        } catch (Throwable th4) {
            l.e(rVar2, th);
            throw th4;
        }
    }
}

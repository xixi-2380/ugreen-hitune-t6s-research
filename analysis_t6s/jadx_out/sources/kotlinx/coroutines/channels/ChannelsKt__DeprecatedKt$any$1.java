package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.apache.commons.codec.language.bm.Languages;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {434}, m = Languages.ANY)
final class ChannelsKt__DeprecatedKt$any$1<E> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$any$1(Continuation<? super ChannelsKt__DeprecatedKt$any$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChannelsKt__DeprecatedKt$any$1<E> channelsKt__DeprecatedKt$any$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            channelsKt__DeprecatedKt$any$1 = this;
        } else {
            channelsKt__DeprecatedKt$any$1 = new ChannelsKt__DeprecatedKt$any$1<>(this);
        }
        Object obj2 = channelsKt__DeprecatedKt$any$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelsKt__DeprecatedKt$any$1.label;
        r rVar = null;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r rVar2 = (r) channelsKt__DeprecatedKt$any$1.L$0;
            try {
                kotlin.f.b(obj2);
                rVar2.a(null);
                return obj2;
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

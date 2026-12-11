package kotlinx.coroutines.channels;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {112}, m = "toList")
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$toList$1(Continuation<? super ChannelsKt__Channels_commonKt$toList$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        r rVar = null;
        if (i3 == 0) {
            kotlin.f.b(obj);
            kotlin.reflect.full.a.p();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.L$3;
            r rVar2 = (r) this.L$2;
            List list = (List) this.L$1;
            List builder = (List) this.L$0;
            try {
                kotlin.f.b(obj);
                while (((Boolean) obj).booleanValue()) {
                    list.add(bVar.c());
                    this.L$0 = builder;
                    this.L$1 = list;
                    this.L$2 = rVar2;
                    this.L$3 = bVar;
                    this.label = 1;
                    obj = bVar.a(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                rVar2.a(null);
                kotlin.jvm.internal.h.g(builder, "builder");
                return ((ListBuilder) builder).build();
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

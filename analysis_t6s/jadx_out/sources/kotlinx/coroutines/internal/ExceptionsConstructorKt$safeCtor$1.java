package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "e", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class ExceptionsConstructorKt$safeCtor$1 extends Lambda implements Function1 {
    final /* synthetic */ Function1 $block;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExceptionsConstructorKt$safeCtor$1(Function1 function1) {
        super(1);
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Throwable invoke(Throwable th) {
        Object objM708constructorimpl;
        try {
            Throwable th2 = (Throwable) this.$block.invoke(th);
            if (!kotlin.jvm.internal.h.b(th.getMessage(), th2.getMessage()) && !kotlin.jvm.internal.h.b(th2.getMessage(), th.toString())) {
                th2 = null;
            }
            objM708constructorimpl = Result.m708constructorimpl(th2);
        } catch (Throwable th3) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th3));
        }
        return (Throwable) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
    }
}

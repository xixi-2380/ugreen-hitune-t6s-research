package kotlinx.coroutines.reactive;

import com.quick.qt.analytics.pro.az;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", az.aH, "Lkotlin/coroutines/h;", "ctx", "Lkotlin/m;", "invoke", "(Ljava/lang/Throwable;Lkotlin/coroutines/h;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PublishKt$DEFAULT_HANDLER$1 extends Lambda implements Function2 {
    public static final PublishKt$DEFAULT_HANDLER$1 INSTANCE = new PublishKt$DEFAULT_HANDLER$1();

    public PublishKt$DEFAULT_HANDLER$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Throwable) obj, (kotlin.coroutines.h) obj2);
        return m.f33901a;
    }

    public final void invoke(Throwable th, kotlin.coroutines.h hVar) {
        if (th instanceof CancellationException) {
            return;
        }
        D.u(th, hVar);
    }
}

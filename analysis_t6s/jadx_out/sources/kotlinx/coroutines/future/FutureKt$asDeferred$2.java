package kotlinx.coroutines.future;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.concurrent.CompletionException;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.C2130t;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00032\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u0001H\u0003H\u00032\u000e\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", TmpConstant.PROPERTY_VALUE, "exception", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class FutureKt$asDeferred$2 extends Lambda implements Function2 {
    final /* synthetic */ InterfaceC2127p $result;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FutureKt$asDeferred$2(InterfaceC2127p interfaceC2127p) {
        super(2);
        this.$result = interfaceC2127p;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Throwable th) {
        boolean zY;
        Throwable cause;
        try {
            if (th == null) {
                zY = ((C2128q) this.$result).Y(obj);
            } else {
                InterfaceC2127p interfaceC2127p = this.$result;
                CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
                if (completionException != null && (cause = completionException.getCause()) != null) {
                    th = cause;
                }
                C2128q c2128q = (C2128q) interfaceC2127p;
                c2128q.getClass();
                zY = c2128q.Y(new C2130t(th, false));
            }
            return Boolean.valueOf(zY);
        } catch (Throwable th2) {
            D.u(th2, EmptyCoroutineContext.INSTANCE);
            return m.f33901a;
        }
    }
}

package kotlinx.coroutines;

import java.io.Closeable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class X extends AbstractC2133w implements Closeable {
    static {
        ExecutorCoroutineDispatcher$Key$1 safeCast = new Function1() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher$Key$1
            @Override // kotlin.jvm.functions.Function1
            public final X invoke(kotlin.coroutines.f fVar) {
                if (fVar instanceof X) {
                    return (X) fVar;
                }
                return null;
            }
        };
        C2132v baseKey = AbstractC2133w.f35416b;
        kotlin.jvm.internal.h.g(baseKey, "baseKey");
        kotlin.jvm.internal.h.g(safeCast, "safeCast");
    }
}

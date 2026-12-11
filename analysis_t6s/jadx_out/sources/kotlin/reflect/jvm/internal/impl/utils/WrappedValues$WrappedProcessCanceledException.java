package kotlin.reflect.jvm.internal.impl.utils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class WrappedValues$WrappedProcessCanceledException extends RuntimeException {
    public WrappedValues$WrappedProcessCanceledException(Throwable th) {
        super("Rethrow stored exception", th);
    }
}
